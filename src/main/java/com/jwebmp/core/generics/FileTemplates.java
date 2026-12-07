/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.jwebmp.core.generics;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;
import lombok.extern.java.Log;
import org.apache.commons.io.IOUtils;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.regex.Matcher;

import static java.lang.String.format;

/**
 * Contains a cached set of file templates usually per page
 *
 * @author GedMarc
 * @since A long time ago in a galaxy far away
 */
@Log
public class FileTemplates {
    /**
     * All registered templates
     */
    @JsonIgnore
    private static final Map<String, StringBuilder> TemplateScripts = new ConcurrentHashMap<>();
    /**
     * All registered variables
     */
    @JsonIgnore
    private static final Map<String, StringBuilder> TemplateVariables = new ConcurrentHashMap<>();

    private FileTemplates() {
        // no config
    }

    /**
     * Removes a template
     *
     * @param templateName
     */
    public static void removeTemplate(String templateName) {
        TemplateScripts.remove(templateName);
    }

    /**
     * Looks up a template without loading a resource.
     *
     * @param templateName the registered cache key
     * @return the cached mutable buffer, or {@code null} when the key is absent
     * @throws NullPointerException if {@code templateName} is {@code null}
     */
    public static StringBuilder getTemplateScript(String templateName) {
        return TemplateScripts.get(templateName);
    }

    /**
     * Get the map of all the template scripts
     *
     * @param template
     *
     * @return A final HashMap
     */
    public static StringBuilder renderTemplateScripts(String template) {
        if (TemplateScripts.containsKey(template) && TemplateScripts.get(template) != null) {
            return processTemplate(template, getTemplateScripts().get(template).toString());
        }

        return new StringBuilder();
    }

    /**
     * Replaces all instances of the following
     *
     * @param templateName
     * 		The name of the template being processed
     * @param template
     * 		The physical string to process
     *
     * @return
     */
    public static StringBuilder processTemplate(String templateName, String template) {
        String templateOutput = template;
        for (String templateVariable : getTemplateVariables().keySet()) {
            String templateScript = null;
            try {
                templateScript = Matcher.quoteReplacement(
                        getTemplateVariables().get(templateVariable).toString());
                templateOutput = templateOutput.replaceAll(
                        StaticStrings.STRING_EMPTY + templateVariable + StaticStrings.STRING_EMPTY, templateScript);
            } catch (NullPointerException iae) {
                log.log(
                        Level.FINER,
                        "[Error]-[Unable to find specified template];[Script]-[" + templateVariable + "]",
                        iae);
            } catch (IllegalArgumentException iae) {
                log.log(
                        Level.WARNING,
                        format(
                                "[Error]-[Invalid Variable Name for Regular Expression Search];[Variable]-[{0}];[Script]-[{1}]",
                                templateVariable, templateScript),
                        iae);
            }
        }
        return new StringBuilder(templateOutput);
    }

    // public boolean doesFileExist()

    /**
     * Returns the cache used by template lookup and resource loading.
     *
     * @return the live concurrent cache of template names to mutable script buffers
     */
    public static Map<String, StringBuilder> getTemplateScripts() {
        return TemplateScripts;
    }

    /**
     * Returns the variables used by template substitution.
     *
     * @return the live concurrent map of replacement expressions to mutable value buffers
     */
    public static Map<String, StringBuilder> getTemplateVariables() {
        return TemplateVariables;
    }

    /**
     * Replaces all instances of the following
     * <p>
     * %%APP%% - the angular module application name %%DIRECTIVES%% - the angular directives %%MODULES%% the modules generates
     * %%CONTROLLER%% the modules generates
     *
     * @param templateName
     * 		The template name
     * @param template
     * 		the template to build
     *
     * @return the name
     */
    public static StringBuilder compileTemplate(String templateName, String template) {
        return processTemplate(templateName, template);
    }

    /**
     * Replaces all instances of the following
     * <p>
     * %%APP%% - the angular module application name %%DIRECTIVES%% - the angular directives %%MODULES%% the modules generates
     * %%CONTROLLER%% the modules generates
     *
     * @param referenceClass
     * 		The class to find where the file is at
     * @param templateName
     * 		the template to use
     *
     * @return the name
     */
    public static StringBuilder compileTemplate(Class<?> referenceClass, String templateName) {
        String template = getFileTemplate(referenceClass, templateName).toString();
        return processTemplate(templateName, template);
    }

    /**
     * Loads a classpath resource, using the resource name as its cache key.
     *
     * @param referenceClass the class used to resolve the resource
     * @param templateName the cache key and resource name
     * @return the cached or loaded template, or {@code null} if the resource cannot be loaded and the cache has no entry
     * @throws NullPointerException if {@code templateName} is {@code null}
     */
    public static StringBuilder getFileTemplate(Class<?> referenceClass, String templateName) {
        return getFileTemplate(referenceClass, templateName, templateName);
    }

    /**
     * Returns a cached template or loads the named classpath resource.
     *
     * @param referenceClass the class used to resolve the resource
     * @param templateName the cache key
     * @param fileName the resource name, relative to the class or absolute with a leading slash
     * @return the cached or loaded template, or {@code null} if loading fails and the cache has no entry
     * @throws NullPointerException if the cache key is null, or if the resource name is null when a load is required
     */
    public static StringBuilder getFileTemplate(Class<?> referenceClass, String templateName, String fileName) {
        return getFileTemplate(referenceClass, templateName, fileName, false);
    }

    /**
     * Reads a UTF-8 classpath resource and caches it by name when a load is required. Missing recognized extensions
     * default to {@code .js}, and a name ending in {@code .min} gains {@code .js}.
     *
     * @param referenceClass the class used to resolve the resource
     * @param templateName the cache key
     * @param fileName the resource name, relative to the class or absolute with a leading slash
     * @param alwaysRefresh {@code true} to reload even when the cache already contains the key
     * @return the live cached template buffer, including the previous entry if a refresh fails, or {@code null}
     *     if no entry exists
     * @throws NullPointerException if the cache key is null, or if the resource name is null when a load is required
     */
    public static StringBuilder getFileTemplate(
            Class<?> referenceClass, String templateName, String fileName, boolean alwaysRefresh) {
        StringBuilder template = TemplateScripts.get(templateName);
        if (template == null || alwaysRefresh) {
            String templateFileName = fileName;
            if (!(fileName.contains(".html")
                    || fileName.contains(".htm")
                    || fileName.contains(".js")
                    || fileName.contains(".css")
                    || fileName.contains(".min")
                    || fileName.contains(".txt"))) {
                templateFileName += ".js";
            }
            if (templateFileName.endsWith(".min")) {
                templateFileName = templateFileName + ".js";
            }
            try {
                String contents = IOUtils.toString(
                        referenceClass.getResourceAsStream(templateFileName), StaticStrings.UTF_CHARSET);
                setTemplateScript(templateName, new StringBuilder(contents));
            } catch (FileNotFoundException ex) {
                log.log(
                        Level.SEVERE,
                        "[Error]-[unable to find template file];[TemplateFile]-[" + templateName + "];[TemplatePath]-["
                                + referenceClass.getResource(templateName).getPath() + "]",
                        ex);
            } catch (IOException ex) {
                log.log(Level.SEVERE, "Unable to read file contents jwangular template File", ex);
            } catch (NullPointerException npe) {
                log.log(Level.SEVERE, "template file [" + templateFileName + "] not found.", npe);
            } catch (Exception npe) {
                log.log(Level.SEVERE, "Exception Rendering Template", npe);
            }
        }
        return TemplateScripts.get(templateName);
    }

    /**
     * Registers or replaces a cached template. The supplied mutable buffer is shared with later lookups.
     *
     * @param templateName the cache key
     * @param templateScript the buffer to store
     * @throws NullPointerException if either argument is {@code null}
     */
    public static void setTemplateScript(String templateName, StringBuilder templateScript) {
        TemplateScripts.put(templateName, templateScript);
    }
}
