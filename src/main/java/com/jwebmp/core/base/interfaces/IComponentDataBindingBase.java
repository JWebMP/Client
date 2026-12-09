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
package com.jwebmp.core.base.interfaces;

import java.util.Map;

/**
 * @param <J> This Type (Always this class)
 * @author GedMarc
 * @since Sep 26, 2016
 */
public interface IComponentDataBindingBase<J extends IComponentDataBindingBase<J>> extends CastableComponent<J> {
    /**
     * Adds an object for watching across an application
     *
     * @param name       The variable name to use
     * @param dataObject The data object to map
     * @return This for chain setting
     */
    J addDto(String name, Object dataObject);

    /**
     * Returns the named objects registered for JSON serialization by the component.
     *
     * @return the map of object names to their registered values
     */
    Map<String, Object> getJsonObjects();

    /**
     * Returns the DTO currently mapped
     *
     * @param <T>       JavascriptPart
     * @param name      The name of the DTO to map
     * @param classType The class type
     * @return Null if not available
     */
    <T> T getDto(String name, Class<T> classType);
}
