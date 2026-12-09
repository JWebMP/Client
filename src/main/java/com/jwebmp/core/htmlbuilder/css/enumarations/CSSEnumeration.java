/*
 * Copyright (C) 2016 GedMarc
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
package com.jwebmp.core.htmlbuilder.css.enumarations;

import com.jwebmp.core.base.client.*;

/**
 * Defines an enumeration as CSS
 * Fills all the information required for a CSS Field
 *
 * @author GedMarc
 * @since 17 Jan 2016
 */
@CSSAnnotationType
public interface CSSEnumeration<T extends CSSEnumeration> {

    /**
     * Returns the Enumeration Name in its clean form
     *
     * @return The Formatted Output for the enumeration
     */
    @Override
    String toString();

    /**
     * Returns the JavaScript style expression associated with this CSS value.
     *
     * @return the style expression, or a null or empty value when the implementation supplies none
     * @throws UnsupportedOperationException if the implementation does not support JavaScript style expressions
     */
    String getJavascriptSyntax();

    /**
     * Returns the CSS version metadata assigned by JWebMP.
     *
     * @return the associated CSS version, or {@code null} if unspecified
     * @throws UnsupportedOperationException if the implementation does not expose version metadata
     */
    CSSVersions getCSSVersion();

    /**
     * Returns the underlying value exposed by this CSS enumeration. Formatting for CSS output is supplied by
     *     {@link #toString()}.
     *
     * @return the value as supplied by the implementation
     */
    String getValue();

    /**
     * Returns the default, AKA exclude render
     *
     * @return The member to never render, as it is the default
     */
    T getDefault();
}
