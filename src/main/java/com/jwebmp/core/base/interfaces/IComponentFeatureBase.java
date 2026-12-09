/*
 * Copyright (C) 2017 GedMarc
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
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
