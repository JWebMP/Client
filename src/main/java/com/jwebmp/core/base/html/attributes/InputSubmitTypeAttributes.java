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
 * The attribute enumeration for the input submit type
 * <p>
 *
 * @author GedMarc
 */
public enum InputSubmitTypeAttributes implements AttributeDefinitions {

    /**
     * Sets or returns whether a submit button should automatically get focus when the page loads
     */
    AutoFocus,
    /**
     * Sets or returns the default value of a submit button
     */
    DefaultValue,
    /**
     * Sets or returns whether the submit button is disabled, or not
     */
    Ddisabled,
    /**
     * Returns a reference to the form that contains the submit button
     */
    Form,
    /**
     * Sets or returns the value of the formaction attribute of a submit button
     */
    FormAction,
    /**
     * Sets or returns the value of the formenctype attribute of a submit button
     */
    FormEnctype,
    /**
     * Sets or returns the value of the formmethod attribute of a submit button
     */
    FormMethod,
    /**
     * Sets or returns whether the form-data should be validated or not, on submission
     */
    FormNoValidate,
    /**
     * Sets or returns the value of the formtarget attribute of a submit button
     */
    FormTarget,
    /**
     * Sets or returns the value of the name attribute of a submit button
     */
    Name,
    /**
     * Returns which type of form element the submit button is
     */
    Type,
    /**
     * Sets or returns the value of the value attribute of the submit button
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
