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

/**
 * Specifies all the 8 point Compass Points
 *
 * @author MMagon
 * 		<p>
 * 		History : Previously Resize Handler Points
 * @version 1.0
 * @since 2014/05/16
 */
public enum CompassPoints {
    /**
     * North
     */
    N,
    /**
     * East
     */
    E,
    /**
     * South
     */
    S,
    /**
     * West
     */
    W,
    /**
     * North-East
     */
    NE,
    /**
     * South-East
     */
    SE,
    /**
     * South West
     */
    SW,
    /**
     * North West
     */
    NW,
    /**
     * All Handles
     */
    ALL;

    /**
     * Returns the name of this Resize Handler
     *
     * @return Lowercase Name
     */
    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
