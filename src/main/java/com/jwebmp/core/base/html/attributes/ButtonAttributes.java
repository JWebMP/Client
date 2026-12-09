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
 * Defines The Attributes that are valid for Buttons
 * <p>
 *
 * @author GedMarc
 * @since 2014/12/20
 */
public enum ButtonAttributes implements AttributeDefinitions {

    /**
     * Specifies that a button should automatically get focus when the page loads
     */
    AutoFocus,
    /**
     * Specifies one or more forms the button belongs to
     */
    Form,
    /**
     * Specifies where to send the form-data when a form is submitted. Only for type="submit"
     */
    FormAction,
    /**
     * Specifies how form-data should be encoded before sending it to a server. Only for type="submit".
     * <p>
     * application/ x-www-form-urlencoded multipart/ form-data text/ plain
     */
    FormEncType,
    /**
     * Specifies how to send the form-data (which HTTP method to use). Only for type="submit". Get or Post
     */
    FormMethod,
    /**
     * Specifies that the form-data should not be validated on submission. Only for type="submit"
     */
    FormNoValidate,
    /**
     * Specifies where to display the response after submitting the form. Only for type="submit"
     */
    FormTarget,
    /**
     * Specifies a name for the button
     */
    Name,
    /**
     * Specifies the type of button
     * <p>
     * button reset submit
     */
    Type,
    /**
     * Specifies an initial value for the button
     */
    Value,
    /**
     * Sets the toggle
     */
    Data_Toggle,
    /**
     * Sets the target
     */
    Data_Target,
    /**
     * What to dismiss
     */
    Data_Dismiss;

    @Override
    public boolean isKeyword() {
        return false;
    }

    @Override
    public String toString() {
        return name().toLowerCase().replace('_', '-');
    }
}
