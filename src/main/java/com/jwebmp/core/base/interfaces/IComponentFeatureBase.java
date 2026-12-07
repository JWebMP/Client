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

import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.LifeCycle;
import com.jwebmp.core.base.references.CSSReference;
import com.jwebmp.core.base.references.JavascriptReference;
import com.jwebmp.core.base.servlets.enumarations.RequirementsPriority;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;

import java.util.Set;

/**
 * @param <F>
 * @param <J>
 * @author GedMarc
 * @since 2016/09/26
 */
public interface IComponentFeatureBase<F extends GlobalFeatures, J extends IComponentFeatureBase<F, J>>
        extends LifeCycle, GlobalFeatures {
    /**
     * Adds a feature to the collection
     *
     * @param feature
     * @return
     */
    J addFeature(IComponentFeatureBase<?, ?> feature);

    /**
     * Adds a variable to the collection
     *
     * @param variable
     */
    J addVariable(String variable);

    /**
     * @return the stylesheet references required by this feature and its nested features
     */
    Set<CSSReference> getCssReferencesAll();

    /**
     * @return the script references required by this feature and its nested features
     */
    Set<JavascriptReference> getJavascriptReferencesAll();

    /**
     * Returns the name of this feature
     *
     * @return the name of this feature
     */
    String getName();

    /**
     * @return the JavaScript options associated with this feature, when provided by the implementation
     */
    JavaScriptPart<?> getOptions();

    /**
     * @return the asset and feature render priority
     */
    RequirementsPriority getPriority();

    /**
     * @return the generated JavaScript query fragments associated with this feature
     */
    Set<StringBuilder> getQueriesAll();

    /**
     * @return the ordering value used when rendering this feature
     */
    Integer getSortOrder();

    /**
     * @return the registered JavaScript variable declarations
     */
    Set<String> getVariables();

    /**
     * @return whether the feature requests rendering in the document-ready script
     */
    boolean isRenderAfterLoad();

    /**
     * Removes a feature from the components collection
     * <p>
     *
     * @param feature The feature to be removed
     *                <p>
     * @return True or false on whether it could be removed, e.g. if it ever
     * existed.
     */
    J removeFeature(F feature);

    /**
     * Removes a variable from the collection
     *
     * @param variable
     */
    J removeVariable(String variable);

    /**
     * Renders the JavaScript for this Builder
     *
     * @return A string builder containing the raw JavaScript to send
     */
    StringBuilder renderJavascript();

    /**
     * Specifies whether or not this feature actually contains some JavaScript lines or is just a link
     *
     * @return True if a script is located inside the feature
     */
    boolean scriptAvailable();

    /**
     * @return the features associated with this component
     */
    Set<F> getFeatures();

    /**
     * Checks if this feature has been configured and rendered with all the features
     */
    void checkAssignedFunctions();

    /**
     * @param component the associated component
     * @return this feature
     */
    J setComponent(IComponentHierarchyBase<?, ?> component);

    /**
     * @return the component associated with this feature, or {@code null} if unset
     */
    IComponentHierarchyBase<?, ?> getComponent();
}
