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
 * Valid IFrame attribute entries
 * <p>
 *
 * @author MMagon
 * @version 1.0
 * @since 23 Sep 2013
 */
public enum IFrameAttributes implements AttributeDefinitions {

    /**
     * Not supported in HTML5. Specifies the alignment of an iframe according to surrounding elements
     * <p>
     *
     * @deprecated
     */
    @Deprecated
    Align,
    /**
     * Not supported in HTML5. Specifies whether or not to display a border around an &lt;iframe&gt;
     * <p>
     *
     * @deprecated
     */
    @Deprecated
    FrameBorder,
    /**
     * Specifies the height of an &lt;iframe&gt;
     * <p>
     */
    Height,
    /**
     * Specifies a page that contains a long description of the content of an &lt;iframe&gt;
     * <p>
     */
    LongDesc,
    /**
     * Not supported in HTML5. Specifies the top and bottom margins of the content of an &lt;iframe&gt;
     * <p>
     *
     * @deprecated
     */
    @Deprecated
    MarginHeight,
    /**
     * Not supported in HTML5. Specifies the left and right margins of the content of an &lt;iframe&gt;
     * <p>
     *
     * @deprecated
     */
    @Deprecated
    MarginWidth,
    /**
     * Specifies the name of an &lt;iframe&gt;
     * <p>
     */
    Name,
    /**
     * Enables an extra set of restrictions for the content in an &lt;iframe&gt; allow-forms
     * <p>
     * allow-pointer-lock
     * <p>
     * allow-popups
     * <p>
     * allow-same-origin
     * <p>
     * allow-scripts
     * <p>
     * allow-top-navigation
     * <p>
     */
    Sandbox,
    /**
     * Not supported in HTML5. Specifies whether or not to display scrollbars in an &lt;iframe&gt;
     * <p>
     *
     * @deprecated
     */
    @Deprecated
    Scrolling,
    /**
     * Specifies that the &lt;iframe&gt; should look like it is a part of the containing document
     * <p>
     */
    Seamless,
    /**
     * Specifies the address of the document to embed in the &lt;iframe&gt;
     * <p>
     */
    Src,
    /**
     * Specifies the HTML content of the page to show in the &lt;iframe&gt;
     * <p>
     */
    SrcDoc,
    /**
     * Specifies the width of an &lt;iframe&gt;
     * <p>
     */
    Width;

    /**
     * Returns the name in lowercase form
     *
     * @return The actual string
     */
    @Override
    public String toString() {
        return name().toLowerCase();
    }

    /**
     * Reports whether this attribute is rendered as a standalone keyword by JWebMP.
     *
     * @return {@code false} for every iframe attribute
     */
    @Override
    public boolean isKeyword() {
        return false;
    }
}
