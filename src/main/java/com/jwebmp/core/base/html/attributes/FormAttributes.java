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
 * A list of attributes valid for the form tag
 * <p>
 *
 * @author GedMarc
 */
public enum FormAttributes implements AttributeDefinitions {

    /**
     * Not supported in HTML5. Specifies a comma-separated list of file types that the server accepts (that can be submitted through the file upload)
     * <p>
     */
    Accept,
    /**
     * Specifies the character encodings that are to be used for the form submission
     */
    Accept_CharSet,
    /**
     * Specifies where to send the form-data when a form is submitted. URL
     */
    Action,
    /**
     * Specifies whether a form should have autocomplete on or off. Used with Data List
     */
    AutoComplete,
    /**
     * Specifies how the form-data should be encoded when submitting it to the server (only for method="post") application/x-www-form-url
     * <p>
     * encoded
     * <p>
     * multipart/form-data
     * <p>
     * text/plain
     */
    EncType,
    /**
     * Get/Post
     */
    Method,
    /**
     * In XHTML, the name attribute is deprecated. Use the global id attribute instead.
     * Specifies the name of a form
     */
    Name,
    /**
     * Specifies that the form should not be validated when submitted
     */
    NoValidate,
    /**
     * Specifies where to display the response that is received after submitting the form
     */
    Target;

    @Override
    public boolean isKeyword() {
        return false;
    }

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
