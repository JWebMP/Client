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
 * This class holds CSS Enumerations that are global across all HTML elements
 * <p>
 *
 * @author GedMarc
 */
public enum GlobalAttributes implements AttributeDefinitions {

    /**
     * Specifies a unique id for an element
     */
    ID(),
    /**
     * Specifies an in-line CSS style for an element
     */
    Style(),
    /**
     * Specifies extra information about an element
     */
    Title(),
    /**
     * Specifies the name of an anchor Not Supported in HTML5 use global attribute ID instead, but it is used everywhere by everything else. Just not by the HTML engine. and forms
     * have to have them
     */
    Name(),
    /**
     * Specifies one or more class-names for an element (refers to a class in a style sheet)
     */
    Class(),
    /**
     * Specifies a JWType handler for an element
     */
    JWType(),
    /**
     * Specifies a type
     */
    Type(),
    /**
     * The JW Event Mappings
     */
    Events(),
    /**
     * Generic Value Mapping
     */
    Value,
    /**
     * Screen Reader Labels
     */
    Aria_Label,
    /**
     * Screen Reader Invisible
     */
    Aria_Hidden,
    /**
     * Screen Reader to show pressed or not
     */
    Aria_Pressed,
    /**
     * Screen Reader to show disabled
     */
    Aria_Disabled,
    /**
     * Screen Reader described by
     */
    Aria_Describedby,
    /**
     * Expanded on screen reader mode
     */
    Aria_Expanded,
    /**
     * Screen reader has popup
     */
    Aria_HasPopup,
    /**
     * Screen Reader labelled by
     */
    Aria_LabelledBy,
    /**
     * The controls
     */
    Aria_Controls,
    /**
     * The Aria Live
     */
    Aria_Live,
    /**
     * Sets the aria atomic values
     */
    Aria_Atomic;

    GlobalAttributes() {}

    /**
     * Returns the lowercase
     * <p>
     *
     * @return
     */
    @Override
    public String toString() {
        return name().toLowerCase().replace('_', '-');
    }

    @Override
    public boolean isKeyword() {
        return false;
    }
}
