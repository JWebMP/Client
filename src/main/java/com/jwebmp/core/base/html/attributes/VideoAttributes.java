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
public enum VideoAttributes implements AttributeDefinitions {

    /**
     * Specifies that the video will start playing as soon as it is ready
     */
    AutoPlay,
    /**
     * Specifies that video controls should be displayed (such as a play/pause button etc).
     */
    Controls,
    /**
     * Sets the height of the video player
     */
    Height,
    /**
     * Specifies that the video will start over again, every time it is finished
     */
    Loop,
    /**
     * Specifies that the audio output of the video should be muted
     */
    Muted,
    /**
     * Specifies an image to be shown while the video is downloading, or until the user hits the play button
     */
    Poster,
    /**
     * Specifies if and how the author thinks the video should be loaded when the page loads
     */
    Preload,
    /**
     * Specifies the URL of the video file
     */
    Src,
    /**
     * Sets the width of the video player
     */
    Width,
    /**
     * The specific volume
     */
    Volume;

    @Override
    public boolean isKeyword() {
        return false;
    }

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
