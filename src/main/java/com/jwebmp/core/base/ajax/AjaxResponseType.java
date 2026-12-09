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
package com.jwebmp.core.base.ajax;

/**
 * The list of bootstrap dialogue message types, used globally because its a complete list
 *
 * @author GedMarc
 * @since 09 May 2016
 */
public enum AjaxResponseType {
    Default("Default"),
    Primary("Primary"),
    Success("Success"),
    Info("Information"),
    Warning("Warning"),
    Danger("Danger");

    private String valueString;

    /**
     * Constructs with the given value string
     *
     * @param valueString
     */
    AjaxResponseType(String valueString) {
        this.valueString = valueString;
    }

    /**
     * Returns the value string associated with this type
     *
     * @return
     */
    @Override
    public String toString() {
        return valueString;
    }
}
