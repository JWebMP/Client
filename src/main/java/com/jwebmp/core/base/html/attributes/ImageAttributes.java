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
 * Valid attributes for images
 *
 * @author MMagon
 * @version 1.0
 * @since 23 Sep 2013
 */
public enum ImageAttributes implements AttributeDefinitions {
    /**
     * Specifies the URL of an image
     */
    Src,
    /**
     * Specifies an alternate text for an image
     */
    ImageReplacementText,
    /**
     * Specifies an image as a server-side image-map
     */
    IsMap,
    /**
     * Specifies an image as a client-side image-map
     */
    UseMap,
    /**
     * Alternative text to display
     */
    Alt,
    /**
     * Specifies width as an attribute
     */
    Width,
    /**
     * Specifies height as an attribute
     */
    Height;

    /**
     * Returns the lowercase variant
     *
     * @return
     */
    @Override
    public String toString() {
        return name().toLowerCase();
    }

    @Override
    public boolean isKeyword() {
        return false;
    }
}
