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

import com.guicedee.modules.services.jsonrepresentation.IJsonRepresentation;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.services.IEventTypes;

import java.util.Date;
import java.util.Map;

public interface IAjaxCall<J extends AjaxCall<J>> extends IJsonRepresentation<J> {
    /**
     * @return the submitted component identifier, or {@code null} when unset
     */
    String getComponentId();

    /**
     * Copies the incoming event data into this call for event handling.
     * Attributes, state, history, and unrecognized JSON fields receive shallow map copies.
     * Parameters and browser storage are shared with the source.
     * Server-populated headers and the page-call flag retain their values on this call.
     *
     * @param incoming the source call
     * @return this call
     * @throws NullPointerException if {@code incoming} is {@code null}
     */
    J fromCall(AjaxCall<?> incoming);

    /**
     * @return the submitted event timestamp, or {@code null} when unset
     */
    Date getDatetime();

    /**
     * @param component the resolved server-side component, or {@code null} to clear it
     * @return this call
     */
    J setComponent(IComponentHierarchyBase<?, ?> component);

    /**
     * @return the event type, or {@code null} when unset
     */
    IEventTypes<?> getEventType();

    /**
     * @param componentId the identifier of the originating component, or {@code null} to clear it
     * @return this call
     */
    J setComponentId(String componentId);

    /**
     * @param datetime the submitted event timestamp, or {@code null} to clear it
     * @return this call
     */
    J setDatetime(Date datetime);

    /**
     * @return the resolved server-side component, or {@code null} before it is set
     */
    IComponentHierarchyBase<?, ?> getComponent();

    /**
     * @param eventType the event type, or {@code null} to clear it
     * @return this call
     */
    J setEventType(IEventTypes<?> eventType);

    /**
     * @return the parameter map, initialized to an empty mutable map on first access if unset
     */
    Map<String, String> getParameters();

    /**
     * @param parameters the parameter map to store by reference, or {@code null} to reset it
     * @return this call
     */
    J setParameters(Map<String, String> parameters);

    /**
     * @return the submitted event class name, or {@code null} when unset
     */
    String getClassName();

    /**
     * @param className the event class name, or {@code null} to clear it
     * @return this call
     */
    J setClassName(String className);
}
