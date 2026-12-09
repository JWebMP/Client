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
 * All the valid area attributes
 * Not including HTML 5
 *
 * @author MMagon
 * @version 1.0
 * @since 2013/11/22
 */
public enum AreaAttributes implements AttributeDefinitions {
    /**
     * Specifies an alternate text for the area. Required if the HRef attribute is present
     */
    Alt,
    /**
     * Specifies the coordinates of the area
     */
    Coords,
    /**
     * Specifies the hyper-link target for the area
     */
    HRef,
    /**
     * Specifies the shape of the area
     */
    Shape,
    /**
     * Specifies where to open the target URL
     * <p>
     */
    Target,
    /**
     * The attribute for use with the map highlighting
     */
    Data_MapHilight,
    /**
     * A specific element type
     */
    Element,
    /**
     * Any data element
     */
    Data;

    @Override
    public boolean isKeyword() {
        return false;
    }

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
