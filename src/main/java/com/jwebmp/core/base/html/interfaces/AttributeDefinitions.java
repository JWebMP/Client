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

import com.fasterxml.jackson.annotation.*;

/**
 * This interface marks a class or enumeration as a valid attribute value set
 *
 * @author MMagon
 * @version 1.0
 * @since 21 Jul 2013
 */
@FunctionalInterface
public interface AttributeDefinitions {

    /**
     * returns the attribute tag name to use
     *
     * @return
     */
    @JsonValue
    @Override
    String toString();

    /**
     * Reports whether the renderer treats this attribute as a standalone keyword.
     *
     * @return {@code true} when the attribute uses keyword rendering
     */
    boolean isKeyword();
}
