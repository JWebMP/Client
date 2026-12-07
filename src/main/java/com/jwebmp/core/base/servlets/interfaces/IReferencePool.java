/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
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
