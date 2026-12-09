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
 * @since Mar 1, 2015
 */
public enum TrackAttributes implements AttributeDefinitions {

    /**
     * Sets or returns the default state of the track
     */
    Default,
    /**
     * Sets or returns the value of the kind attribute of the track
     */
    Kind,
    /**
     * Sets or returns the value of the label attribute of the track
     */
    Label,
    /**
     * Returns the current state of the track resource
     */
    ReadyState,
    /**
     * Sets or returns the value of the src attribute of the track
     */
    Src,
    /**
     * Sets or returns the value of the srclang attribute of the track
     */
    Srclang,
    /**
     * Returns a TextTrack object representing the track element's text track data
     */
    Track;

    @Override
    public boolean isKeyword() {
        return false;
    }

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
