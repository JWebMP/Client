/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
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
