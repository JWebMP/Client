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
package com.jwebmp.core.base.servlets.interfaces;

import com.jwebmp.core.base.references.*;

import java.io.*;

/**
 * @author GedMarc
 * @since Oct 24, 2016
 */
public interface IReferencePool<J extends IReferencePool<J>> extends Serializable {

    /**
     * Returns the stylesheet reference registered in this pool.
     *
     * @return the stylesheet reference, or {@code null} if none is assigned
     */
    CSSReference getCssReference();

    /**
     * Assigns a stylesheet reference to this pool.
     *
     * @param cssReference the stylesheet reference to assign
     */
    void setCssReference(CSSReference cssReference);

    /**
     * Returns the script reference registered in this pool.
     *
     * @return the JavaScript reference, or {@code null} if none is assigned
     */
    JavascriptReference getJavaScriptReference();

    /**
     * Assigns a script reference to this pool.
     *
     * @param javaScriptReference the JavaScript reference to assign
     */
    void setJavaScriptReference(JavascriptReference javaScriptReference);
}
