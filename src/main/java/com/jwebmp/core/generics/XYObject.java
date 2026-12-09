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
package com.jwebmp.core.generics;

import com.fasterxml.jackson.annotation.*;
import com.guicedee.modules.services.jsonrepresentation.json.*;
import org.apache.commons.lang3.*;

import java.io.*;
import java.text.*;
import java.util.*;

/**
 * This Class is basic XY Co-Ordinates
 *
 * @param <X>
 * 		x Co-Ordinate Class
 * @param <Y>
 * 		y Co-Ordinate class
 *
 * @author GedMarc
 * @since 25 Dec 2015
 */
public class XYObject<X extends Serializable, Y extends Serializable> {

    private final SimpleDateFormat outputFormat;

    @JsonIgnore
    private X X;

    @JsonIgnore
    private Y Y;

    /**
     * Constructs a blank XY Object
     */
    public XYObject() {
        outputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    }

    /**
     * Constructs with this XY Object
     *
     * @param X
     * @param Y
     */
    public XYObject(X X, Y Y) {
        outputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.X = X;
        this.Y = Y;
    }

    /**
     * An Array Representation [X,Y]
     *
     * @return
     */
    @Override
    @JsonValue
    @JsonRawValue
    public String toString() {
        if (getX() != null && getY() != null) {
            if (!StringUtils.isNumericSpace(getX().toString())) {
                if (getX() instanceof Date) {
                    return "['" + outputFormat.format((Date) getX()) + "'," + getY() + "]";
                } else if (getX() instanceof String) {
                    return "['" + getX() + "'," + getY() + "]";
                }
            }
            return "[" + getX() + StaticStrings.STRING_COMMNA + getY() + "]";
        }
        return "[]";
    }

    /**
     * Returns the first coordinate.
     *
     * @return the stored X value
     */
    public X getX() {
        return X;
    }

    /**
     * Replaces the first coordinate.
     *
     * @param X the new X value, which may be {@code null}
     */
    public void setX(X X) {
        this.X = X;
    }

    /**
     * Returns the second coordinate.
     *
     * @return the stored Y value
     */
    public Y getY() {
        return Y;
    }

    /**
     * Replaces the second coordinate.
     *
     * @param Y the new Y value, which may be {@code null}
     */
    public void setY(Y Y) {
        this.Y = Y;
    }
}
