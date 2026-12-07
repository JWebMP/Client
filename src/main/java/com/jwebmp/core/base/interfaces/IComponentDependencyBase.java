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
