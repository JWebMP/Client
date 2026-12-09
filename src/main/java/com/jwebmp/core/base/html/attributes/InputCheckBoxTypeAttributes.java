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
 *
 * @author GedMarc
 */
public enum InputCheckBoxTypeAttributes implements AttributeDefinitions {
    /**
     * The alternative text or tooltip to display
     */
    Alt,
    /**
     * HTML 5 Only
     * Specifies whether an input element should have auto-complete enabled
     */
    AutoComplete,
    /**
     * HTML 5 Only
     * Specifies that an input element should automatically get focus when the page loads
     */
    AutoFocus,
    /**
     * The value of the field
     */
    Value,
    /**
     * A reference to the form that contain the button
     */
    Form,
    /**
     * Sets the value of the name attribute of an input button
     */
    Name,
    /**
     * Sets if the the type is checked. Use a boolean value.
     */
    Checked,
    /**
     * Sets the default checked value of the check box
     */
    DefaultChecked,
    /**
     * Sets the default value of the check box
     */
    DefaultValue,
    /**
     * Sets or returns whether a check box is disabled, or not
     */
    Disabled,
    /**
     * Sets the indeterminate value of a check box
     * HTML 5 Only
     */
    Indeterminate,
    /**
     * Sets the required value of the Check Box
     * HTML 5 Only
     */
    Required,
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
