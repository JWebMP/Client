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
 * The attribute enumeration for the input text type
 * <p>
 *
 * @author GedMarc
 */
public enum InputTextAttributes implements AttributeDefinitions {

    /**
     * Sets or returns the value of the autocomplete attribute of a text field
     */
    AutoComplete,
    /**
     * Sets or returns whether a text field should automatically get focus when the page loads
     */
    AutoFocus,
    /**
     * Sets or returns the default value of a text field
     */
    DefaultValue,
    /**
     * Sets or returns whether the text field is disabled, or not
     */
    Disabled,
    /**
     * Returns a reference to the form that contains the text field
     */
    Form,
    /**
     * Returns a reference to the datalist that contains the text field
     */
    List,
    /**
     * Sets or returns the value of the maxlength attribute of a text field
     */
    MaxLength,
    /**
     * Sets or returns the value of the name attribute of a text field
     */
    Name,
    /**
     * Sets or returns the value of the pattern attribute of a text field
     */
    Pattern,
    /**
     * Sets or returns the value of the placeholder attribute of a text field
     */
    PlaceHolder,
    /**
     * Sets or returns whether a text field is read-only, or not
     */
    ReadOnly,
    /**
     * Sets or returns whether the text field must be filled out before submitting a form
     */
    Required,
    /**
     * Sets or returns the value of the size attribute of a text field
     */
    Size,
    /**
     * Returns which type of form element a text field is
     */
    Type,
    /**
     * Sets or returns the value of the value attribute of the text field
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
