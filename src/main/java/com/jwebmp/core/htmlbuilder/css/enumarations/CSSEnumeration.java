/*
 * Copyright (C) 2016 GedMarc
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
