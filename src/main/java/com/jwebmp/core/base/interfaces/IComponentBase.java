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
package com.jwebmp.core.base.interfaces;

import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import com.jwebmp.core.base.servlets.interfaces.IComponent;
import com.guicedee.modules.services.jsonrepresentation.IJsonRepresentation;
import com.guicedee.modules.services.jsonrepresentation.JsonRenderException;
import tools.jackson.databind.JsonNode;

import java.io.Serializable;
import java.util.Map;

/**
 * Neater way of accessing the component methods
 *
 * @param <J> Always this component
 * @author GedMarc
 * @since 2016/09/26
 */
public interface IComponentBase<J extends IComponentBase<J>> extends Cloneable, Serializable {
    /**
     * Clones this component and assigns a new ID
     * <p>
     *
     * @return The cloned component
     */
    J cloneComponent();

    /**
     * @return the component identifier
     */
    String getID();

    /**
     * @param jQueryHolder unused selector overload argument
     * @return the component identifier prefixed with {@code #}
     */
    String getID(boolean jQueryHolder);

    /**
     * @return a jQuery selector expression for the component ID, ending with a dot for chaining
     */
    String getJQueryID();

    /**
     * @return the rendering newline, or the empty string when compact rendering is enabled
     */
    String getNewLine();

    /**
     * @return the user-defined properties associated with this component
     */
    Map<String, Object> getProperties();

    /**
     * @param tabCounts the indentation depth passed through the rendering API
     * @return a builder containing the component's raw text
     */
    StringBuilder getText(int tabCounts);

    /**
     * @return whether the component has been marked configured
     */
    boolean isConfigured();

    /**
     * @return whether compact HTML rendering is enabled
     */
    boolean isTiny();

    /**
     * @param configured whether to mark the component configured
     * @return this component
     */
    J setConfigured(boolean configured);

    /**
     * @param id the identifier to assign
     * @return this component
     */
    J setID(String id);

    /**
     * @param properties the replacement user-defined properties
     * @return this component
     */
    J setProperties(Map<String, Object> properties);

    /**
     * Appends the text to the raw text
     *
     * @param text
     * @return
     */
    @SuppressWarnings("unchecked")
    default J appendText(String text) {
        setText(getText(0) + text);
        return (J) this;
    }

    /**
     * @param text the raw text content
     * @return this component
     */
    J setText(String text);

    /**
     * @param text the builder whose current string content is copied
     * @return this component
     * @throws NullPointerException if text is null
     */
    J setText(StringBuilder text);

    /**
     * @param tiny whether to emit compact HTML
     * @return this component
     */
    J setTiny(boolean tiny);

    /**
     * @return whether the component is marked for an AJAX refresh
     */
    boolean isTouched();

    /**
     * @param touched whether to mark the component for an AJAX refresh
     * @return this component
     */
    J setTouched(boolean touched);

    /**
     * @return the component type used by the framework
     */
    ComponentTypes getComponentType();

    /**
     * @return whether the renderer has marked this component as a rendering entry point
     */
    boolean isStartOfRender();

    /**
     * @param startOfRender whether to mark this component as a rendering entry point
     * @return this component
     */
    J setStartOfRender(boolean startOfRender);

    /**
     * Reconstructs the concrete component named by the {@code componentClass} property in a component JSON document.
     *
     * @param json the component JSON produced by {@code ComponentBase#toJson()}
     * @return the reconstructed component
     * @throws JsonRenderException if the document has no valid component class or cannot be deserialized
     */
    static IComponent<?> from(String json) {
        try {
            JsonNode root = IJsonRepresentation.getObjectMapper().readTree(json);
            JsonNode componentClass = root == null ? null : root.get("componentClass");
            if (componentClass == null || !componentClass.isTextual()) {
                throw new JsonRenderException("Component JSON must contain a textual componentClass property");
            }

            String className = componentClass.asText();
            Class<?> type = Class.forName(className, false, componentClassLoader());
            if (!IComponent.class.isAssignableFrom(type)) {
                throw new JsonRenderException("Component class does not implement IComponent: " + className);
            }

            return (IComponent<?>) IJsonRepresentation.From(json, type.asSubclass(IComponent.class));
        } catch (JsonRenderException e) {
            throw e;
        } catch (Exception e) {
            throw new JsonRenderException("Unable to deserialize component JSON", e);
        }
    }

    private static ClassLoader componentClassLoader() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        return contextClassLoader == null ? IComponentBase.class.getClassLoader() : contextClassLoader;
    }
}
