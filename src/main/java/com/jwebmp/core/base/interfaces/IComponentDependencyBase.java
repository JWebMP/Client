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

import com.jwebmp.core.base.references.*;
import com.jwebmp.core.base.servlets.enumarations.*;

import java.util.*;

/**
 * @param <J>
 * 		Always this object
 *
 * @author GedMarc
 */
public interface IComponentDependencyBase<J extends IComponentBase<J>> {

    /**
     * Adds a CSS Reference to the collection
     *
     * @param cssReference
     *
     * @return
     */
    J addCssReference(CSSReference cssReference);

    /**
     * Adds a JavaScript Reference to the collection
     *
     * @param jsReference
     *
     * @return
     */
    J addJavaScriptReference(JavascriptReference jsReference);

    /**
     * Returns a clone of the given component type
     *
     * @return
     */
    J cloneComponent();

    /**
     * Returns the strings of the CSS Links this will use
     * <p>
     *
     * @return ArrayList of all CSS File Links in String format
     */
    Set<CSSReference> getCssReferences();

    /**
     * Returns stylesheet dependencies, including any added by an overriding component implementation.
     *
     * @return the stylesheet references for rendering
     */
    Set<CSSReference> getCssReferencesAll();

    /**
     * Collects stylesheet references whose configured priority matches the argument.
     *
     * @param priority the priority to select
     * @return a separate set containing the matching stylesheet references
     */
    Set<CSSReference> getCssReferencesAll(RequirementsPriority priority);

    /**
     * Returns the script references attached directly to the component.
     *
     * @return the component's JavaScript references
     */
    Set<JavascriptReference> getJavascriptReferences();

    /**
     * Returns script dependencies, including any added by an overriding component implementation.
     *
     * @return the JavaScript references for rendering
     */
    Set<JavascriptReference> getJavascriptReferencesAll();

    /**
     * Collects script references whose configured priority matches the argument.
     *
     * @param priority the priority to select
     * @return a separate set containing the matching JavaScript references
     */
    Set<JavascriptReference> getJavascriptReferencesAll(RequirementsPriority priority);

    /**
     * Removes the CSS Reference from the Component
     *
     * @param cssReference
     *
     * @return
     */
    J removeCssReference(CSSReference cssReference);

    /**
     * Removes the CSS Reference from the Component
     *
     * @param jsReference
     *
     * @return
     */
    J removeJavaScriptReference(JavascriptReference jsReference);
}
