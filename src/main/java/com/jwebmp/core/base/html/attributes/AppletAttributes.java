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
 * @since @version @author MMagon
 */
public enum AppletAttributes implements AttributeDefinitions {
    /**
     * Alignment Type
     */
    Align,
    /**
     * Specifies the file name of a Java applet
     */
    Code,
    /**
     * Specifies a reference to a serialized representation of an applet
     */
    Object,
    /**
     * Specifies an alternate text for an applet
     */
    Alt,
    /**
     * Specifies the location of an archive file
     */
    Archive,
    /**
     * Specifies a relative base URL for applets specified in the code attribute
     */
    CodeBase,
    /**
     * Specifies the height of an applet
     */
    Height,
    /**
     * Defines the horizontal spacing around an applet
     */
    Hspace,
    /**
     * Defines the vertical spacing around an applet
     */
    Vspace,
    /**
     * Specifies the width of an applet
     */
    Width;

    @Override
    public boolean isKeyword() {
        return false;
    }

    @Override
    public String toString() {
        return super.toString().toLowerCase();
    }
}
