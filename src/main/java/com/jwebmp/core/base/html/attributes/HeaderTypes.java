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

import com.fasterxml.jackson.annotation.*;
import com.jwebmp.core.base.html.interfaces.*;
import com.jwebmp.core.base.servlets.enumarations.*;

/**
 * An enumeration of the available header types
 * <p>
 *
 * @author GedMarc
 */
public enum HeaderTypes implements AttributeDefinitions {

    /**
     * The Header 1 Size
     */
    H1(ComponentTypes.Header1),
    /**
     * The HeaderText 2 Size
     */
    H2(ComponentTypes.Header2),
    /**
     * The HeaderText 3 Size
     */
    H3(ComponentTypes.Header3),
    /**
     * The HeaderText 4 Size
     */
    H4(ComponentTypes.Header4),
    /**
     * The HeaderText 5 Size
     */
    H5(ComponentTypes.Header5),
    /**
     * The HeaderText 6 Size
     */
    H6(ComponentTypes.Header6);

    private final ComponentTypes linkedComponent;

    /**
     * Constructs with linked Component
     * <p>
     *
     * @param linkedComponent
     * 		The linked component
     */
    HeaderTypes(ComponentTypes linkedComponent) {
        this.linkedComponent = linkedComponent;
    }

    /**
     * Get Linked Component
     * <p>
     *
     * @return The linked component
     */
    public ComponentTypes getLinkedComponent() {
        return linkedComponent;
    }

    @JsonValue
    @Override
    public String toString() {
        return name().toLowerCase();
    }

    @Override
    public boolean isKeyword() {
        return false;
    }
}
