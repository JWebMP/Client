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
public enum TableColumnAttributes implements AttributeDefinitions {

    /**
     * Specifies the alignment of the content related to a col element.
     * <p>
     * left right center justify char Not supported in HTML5.
     * <p>
     *
     * @deprecated
     */
    @Deprecated
    Align,
    /**
     * Not supported in HTML5.
     * <p>
     * Specifies the alignment of the content related to a col element to a character
     * <p>
     *
     * @deprecated
     */
    @Deprecated
    Char,
    /**
     * Not supported in HTML5. Specifies the number of characters the content will be aligned from the character specified by the char attribute
     * <p>
     *
     * @deprecated
     */
    @Deprecated
    CharOff,
    /**
     * Specifies the number of columns a col element should span
     */
    Span,
    /**
     * Not supported in HTML5.
     * <p>
     * Specifies the vertical alignment of the content related to a col element
     * <p>
     *
     * @deprecated
     */
    @Deprecated
    VAlign,
    /**
     * Not supported in HTML5.
     * <p>
     * Specifies the width of a col element
     *
     * @deprecated
     */
    @Deprecated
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
