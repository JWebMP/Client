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
 * Attributes valid for the header link tag
 *
 * @author MMagon
 * @version 1.0
 * @since 2013/11/13
 */
public enum CSSLinkAttributes implements AttributeDefinitions {
    /**
     * THe charset for the link
     */
    Charset,
    /**
     * The link
     */
    HRef,
    /**
     * The language of the link
     */
    HRefLang,
    /**
     * The relationship to the document
     */
    Rel,
    /**
     * The media type
     */
    Media,
    /**
     * The link is reversed
     */
    Rev,
    /**
     * Specifies that the target resource should be cached
     */
    PreFetch,
    /**
     * The target frame
     */
    Target,
    /**
     * The type
     */
    Type;

    /**
     * Returns the lower case variant of the name;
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
