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
 * The attribute enumeration for the input button type
 * <p>
 *
 * @author GedMarc
 */
public enum InputSearchTypeAttributes implements AttributeDefinitions {
    AutoComplete,
    /**
     * Sets or returns the value of the autocomplete attribute of a search field
     */
    AutoCocus,
    /**
     * Sets or returns whether a search field should automatically get focus when the page loads
     */
    DefaultValue,
    /**
     * Sets or returns the default value of a search field
     */
    Disabled,
    /**
     * Sets or returns whether a search field is disabled, or not
     */
    Form,
    /**
     * Returns a reference to the form that contains the search field
     */
    List,
    /**
     * Returns a reference to the datalist that contains the search field
     */
    MaxLength,
    /**
     * Sets or returns the value of the maxlength attribute of a search field
     */
    Name,
    /**
     * Sets or returns the value of the name attribute of a search field
     */
    Pattern,
    /**
     * Sets or returns the value of the pattern attribute of a search field
     */
    PlaceHolder,
    /**
     * Sets or returns the value of the placeholder attribute of a search field
     */
    ReadOnly,
    /**
     * Sets or returns whether the search field is read-only, or not
     */
    Required,
    /**
     * Sets or returns whether the search field must be filled out before submitting a form
     */
    Size,
    /**
     * Sets or returns the value of the size attribute of the search field
     */
    Type,
    /**
     * Returns which type of form element the search field is
     */
    Value,
    ;

    @Override
    public boolean isKeyword() {
        return false;
    }

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
