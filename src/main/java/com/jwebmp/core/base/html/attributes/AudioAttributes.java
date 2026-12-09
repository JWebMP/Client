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
 * @author MMagon
 */
public enum AudioAttributes implements AttributeDefinitions {
    /**
     * Specifies that the audio will start playing as soon as it is ready
     */
    Autoplay,
    /**
     * Specifies that audio controls should be displayed (such as a play/pause button etc)
     */
    Controls,
    /**
     * Specifies that the audio will start over again, every time it is finished
     */
    Loop,
    /**
     * Specifies that the audio output should be muted
     */
    Muted,
    /**
     * Specifies if and how the author thinks the audio should be loaded when the page loads
     */
    Preload,
    /**
     * Specifies the URL of the audio file
     */
    Src;

    @Override
    public String toString() {
        return super.toString().toLowerCase();
    }

    @Override
    public boolean isKeyword() {
        return false;
    }

    public enum AudioPreloadTypes {
        Auto,
        Metadata,
        None
    }
}
