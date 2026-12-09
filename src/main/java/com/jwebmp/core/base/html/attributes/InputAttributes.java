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
package com.jwebmp.core.base.html.attributes;

import com.jwebmp.core.base.html.interfaces.*;

/**
 * Attributes valid for the Input Tag
 *
 * @author MMagon
 * @version 1.0
 * @since 2014/05/18
 */
public enum InputAttributes implements AttributeDefinitions {
    /**
     * Specifies the types of files that the server accepts (only for type="file")
     */
    Accept,
    /**
     * Specifies an alternate text for images (only for type="image")
     */
    Alt,
    /**
     * Specifies that an input element should be pre-selected when the page loads (for type="checkbox" or type="radio")
     */
    Checked,
    /**
     * Specifies that an &gt;input&lt; element should be disabled
     */
    Disabled,
    /**
     * Specifies the maximum number of characters allowed in an &gt;input&lt; element
     */
    MaxLength,
    /**
     * Specifies the width, in characters, of an input element
     */
    Size,
    /**
     * Specifies the URL of the image to use as a submit button (only for type="image")
     */
    Src,
    /**
     * Specifies the type input element to display
     */
    Type,
    /**
     * Specifies the value of an input element
     */
    Value;

    @Override
    public boolean isKeyword() {
        return false;
    }

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
