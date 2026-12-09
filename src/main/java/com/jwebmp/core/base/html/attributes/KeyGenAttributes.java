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
 * Definition and Usage
 * <p>
 * The &gt;keygen&lt; tag specifies a key-pair generator field used for forms.
 * <p>
 * When the form is submitted, the private key is stored locally, and the public key is sent to the server. Browser Support
 * <p>
 * The numbers in the table specify the first browser version that fully supports the element. Element &gt;keygen&lt; 1.0 Not supported 1.0 1.2 3.0
 *
 * @author GedMarc
 * @version 1.0
 * 		<p>
 * @since Feb 9, 2015
 */
public enum KeyGenAttributes implements AttributeDefinitions {

    /**
     * Sets or returns whether a keygen field automatically gets focus when the page loads, or not
     */
    AutoFocus,
    /**
     * Sets or returns the value of the challenge attribute of a keygen field
     */
    Challenge,
    /**
     * Sets or returns whether a keygen field is disabled, or not
     */
    Disabled,
    /**
     * Returns a reference to the form that contains the keygen field
     * <p>
     */
    Form,
    /**
     * Sets or returns the value of the keytype attribute of a keygen field
     */
    KeyType,
    /**
     * Sets or returns the value of the name attribute of a keygen field
     */
    Name,
    /**
     * Returns which type of form element the keygen field is
     */
    Type;

    @Override
    public boolean isKeyword() {
        return false;
    }

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
