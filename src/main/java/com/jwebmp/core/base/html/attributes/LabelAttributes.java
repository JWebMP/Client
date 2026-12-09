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
 */
public enum LabelAttributes implements AttributeDefinitions {

    /**
     * Legacy token corresponding to the DOM control property.
     * Use {@link #For} to associate a label with a control in HTML.
     */
    Control,
    /**
     * Legacy token retained for form association metadata.
     * The browser determines a label's form from its associated control.
     */
    Form,
    /**
     * The HTML {@code for} attribute, whose value identifies the labeled control.
     *
     * @see <a href="https://html.spec.whatwg.org/multipage/forms.html#attr-label-for">HTML for attribute</a>
     */
    For,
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
