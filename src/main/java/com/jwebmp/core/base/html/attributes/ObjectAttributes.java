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
 * @version 1.0
 * @since Feb 9, 2015
 */
public enum ObjectAttributes implements AttributeDefinitions {

    /**
     * Specifies the URL of the resource to be used by the object
     */
    Data,
    /**
     * Specifies one or more forms the object belongs to
     */
    Form,
    /**
     * Specifies the height of the object
     */
    Height,
    /**
     * Specifies a name for the object
     */
    Name,
    /**
     * Specifies the media type of data specified in the data attribute
     */
    Type,
    /**
     * Specifies the name of a client-side image map to be used with the object
     */
    UseMap,
    /**
     * Specifies the width in pixels
     */
    Width;

    @Override
    public boolean isKeyword() {
        return false;
    }

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
