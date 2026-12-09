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

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;

/**
 * A JSON Class for component updates
 */
public class AjaxComponentUpdates<J extends AjaxComponentUpdates<J>> extends JavaScriptPart<J> {
    /**
     * The stored HTML
     */
    @JsonProperty("html")
    private String html;
    /**
     * An assigned ID for a component action
     */
    @JsonProperty("id")
    private String id;
    /**
     * The type for an action, defaulted to Replace
     */
    @JsonProperty("insertType")
    private AjaxComponentInsertType insertType;

    /**
     * Constructs an update class from a given component
     *
     * @param component
     */
    public AjaxComponentUpdates(IComponentHierarchyBase<?, ?> component) {
        component.setTiny(true);
        html = component.toString(true);
        id = component.asBase().getID();
        insertType = AjaxComponentInsertType.Replace;
    }

    /**
     * @return the markup to send for the update, or {@code null} if unset
     */
    public String getHtml() {
        return html;
    }

    /**
     * @param html the markup to send to the client, or {@code null} to clear it
     * @return this update
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setHtml(String html) {
        this.html = html;
        return (J) this;
    }

    /**
     * @return the target component identifier, or {@code null} if unset
     */
    public String getId() {
        return id;
    }

    /**
     * @param id the target component identifier, or {@code null} to clear it
     * @return this update
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setId(String id) {
        this.id = id;
        return (J) this;
    }

    /**
     * @return the operation to apply to the target, or {@code null} if unset
     */
    public AjaxComponentInsertType getInsertType() {
        return insertType;
    }

    /**
     * @param insertType the operation to apply, or {@code null} to clear it
     * @return this update
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setInsertType(AjaxComponentInsertType insertType) {
        this.insertType = insertType;
        return (J) this;
    }
}
