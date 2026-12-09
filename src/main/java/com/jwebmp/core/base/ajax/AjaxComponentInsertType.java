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
 * @author GedMarc
 * @since 22 Apr 2017
 */
public enum AjaxComponentInsertType {
    Replace,
    Append,
    Prepend,
    Insert,
    Remove,
    Insert_Last("InsertLast");
    /**
     * Any sub data
     */
    private String data;

    /**
     * A new AjaxComponentInsertType
     */
    AjaxComponentInsertType() {}

    /**
     * A new AjaxComponentInsertType with data
     */
    AjaxComponentInsertType(String data) {}

    /**
     * Returns the name or the data contained within
     *
     * @return
     */
    @Override
    public String toString() {
        if (data != null && !data.isEmpty()) {
            return data;
        } else {
            return name();
        }
    }
}
