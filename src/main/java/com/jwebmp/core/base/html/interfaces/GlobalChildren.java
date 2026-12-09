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
package com.jwebmp.core.base.html.interfaces;

import com.jwebmp.core.base.interfaces.CastableComponent;

/**
 * Defines the general interface for components that is allowed on most components
 *
 * @author MMagon
 * @version 1.0
 * @since 2014/10/26
 */
public interface GlobalChildren {

    /**
     * Reports whether component configuration has completed.
     *
     * @return {@code true} once the component has been configured
     */
    boolean isConfigured();

    /**
     * Reports whether the component has completed initialization.
     *
     * @return {@code true} once the component has been initialized
     */
    boolean isInitialized();

    void destroy();

    /**
     * Access the casting methods for this object
     *
     * @return
     */
    default CastableComponent cast() {
        return (CastableComponent) this;
    }

    /**
     * Returns the HTML for the given object
     * <p>
     *
     * @param outputHtml Dummy holder for specifying HTML output
     * @return The class and the associated ID and children count
     */
    String toString(boolean outputHtml);

    /**
     * Returns this components HTML after configuration and pre-rendering
     *
     * @param tabCount The number of tabs to indent by
     * @return The sting with the given tab counts
     */
    String toString(Integer tabCount);
}
