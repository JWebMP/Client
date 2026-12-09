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
package com.jwebmp.core.htmlbuilder.css.enumarations;

import com.jwebmp.core.base.client.*;

/**
 * Definition and Usage
 * <p>
 * The background-repeat property sets if/how a background image will be repeated.
 * <p>
 * By default, a background-image is repeated both vertically and horizontally.<p>
 * Tip: The background image is placed according to the background-position property.
 * <p>
 * If no background-position is specified, the image is always placed at the element's top left corner.
 * <p>
 * Default value: repeat
 * <p>
 * Inherited: no
 * <p>
 * Animatable: no. Read about animatable
 * <p>
 * Version: CSS1
 * <p>
 * JavaScript syntax: object.style.backgroundRepeat="repeat-x"
 * <p>
 * Try it
 * <p>
 * Browser Support
 * <p>
 * <p>
 * The numbers in the table specify the first browser version that fully supports the property.
 * <p>
 * Property
 * <p>
 * background-repeat 1.0 12.0 4.0 1.0 1.0 3.5
 *
 * @author GedMarc
 * @since 17 Jan 2016
 */
public enum Repeats implements CSSEnumeration {
    /**
     * The background image will be repeated both vertically and horizontally. This is default
     */
    Repeat,
    /**
     * The background image will be repeated only horizontally
     */
    Repeat_x,
    /**
     * The background image will be repeated only vertically
     */
    Repeat_y,
    /**
     * The background-image will not be repeated
     */
    No_Repeat,
    /**
     * Sets this property to its default value
     * <p>
     * see http://www.w3schools.com/cssref/css_initial.asp
     */
    Initial,
    /**
     * Inherits this property from its parent element.
     * <p>
     * see http://www.w3schools.com/cssref/css_inherit.asp
     */
    Inherit,
    Unset;

    @Override
    public String toString() {
        return name().toLowerCase().replace('_', '-');
    }

    @Override
    public String getJavascriptSyntax() {
        return "style.backgroundRepeat";
    }

    @Override
    public CSSVersions getCSSVersion() {
        return CSSVersions.CSS1;
    }

    @Override
    public String getValue() {
        return name();
    }

    @Override
    public CSSEnumeration getDefault() {
        return Unset;
    }
}
