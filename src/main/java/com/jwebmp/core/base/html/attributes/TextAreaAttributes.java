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
 * @author GedMarc
 * @version 1.0
 * @since Mar 1, 2015
 */
public enum TextAreaAttributes implements AttributeDefinitions {

    /**
     * Sets or returns whether a text area should automatically get focus when the page loads
     */
    AutoFocus,
    /**
     * Sets or returns the value of the cols attribute of a text area
     */
    Cols,
    /**
     * Sets or returns the default value of a text area
     */
    DefaultValue,
    /**
     * Sets or returns whether the text area is disabled, or not
     */
    Disabled,
    /**
     * Returns a reference to the form that contains the text area
     */
    Form,
    /**
     * Sets or returns the value of the maxlength attribute of a text area
     */
    MaxLength,
    /**
     * Sets or returns the value of the name attribute of a text area
     */
    Name,
    /**
     * Sets or returns the value of the placeholder attribute of a text area
     */
    PlaceHolder,
    /**
     * Sets or returns whether the contents of a text area is read-only
     */
    ReadOnly,
    /**
     * Sets or returns whether the text area must be filled out before submitting a form
     */
    Required,
    /**
     * Sets or returns the value of the rows attribute of a text area
     */
    Rows,
    /**
     * Returns the type of the form element the text area is
     */
    Type,
    /**
     * Sets or returns the contents of a text area
     */
    Value,
    /**
     * sets or returns the value of the wrap attribute of a text area
     */
    Wrap;

    @Override
    public boolean isKeyword() {
        return false;
    }

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
