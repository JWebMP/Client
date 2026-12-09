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

import com.fasterxml.jackson.annotation.*;
import com.jwebmp.core.base.html.interfaces.*;
import com.jwebmp.core.base.html.interfaces.events.*;
import com.jwebmp.core.base.references.*;
import com.jwebmp.core.services.*;

import java.util.*;

/**
 * @param <E> This classes capable event type
 * @param <J> This type
 * @author GedMarc
 * @since $(date)
 */
public interface IComponentEventBase<E extends GlobalEvents, J extends IComponentEventBase<E, J>>
        extends GlobalEvents<J>, LifeCycle {
    /**
     * Checks if this feature has been configured and rendered with all the features
     */
    void checkAssignedFunctions();

    /**
     * Adds an event to this object
     * <p>
     *
     * @param event The Event to add
     * @return
     */
    J addEvent(E event);

    /**
     * @return the stylesheet references needed when rendering registered events and features
     */
    Set<CSSReference> getCssReferencesAll();

    /**
     * @return the event type reported by the component
     */
    @JsonProperty(value = "eventType")
    IEventTypes<?> getEventTypes();

    /**
     * @return the registered events
     */
    Set<E> getEvents();

    /**
     * @param eventType the event type to select
     * @return the matching events
     */
    Set<IComponentEventBase<?, ?>> getEventsFor(IEventTypes<?> eventType);

    /**
     * @return the script references needed when rendering registered events and features
     */
    Set<JavascriptReference> getJavascriptReferencesAll();

    /**
     * @return the generated JavaScript fragments for features and registered events
     */
    Set<StringBuilder> getQueriesAll();

    /**
     * Events are types of feature that have server side support. These are referenced using the Ajax Receiver.
     * <p>
     *
     * @param event The event to be removed
     *              <p>
     * @return currently false
     * <p>
     */
    J removeEvent(E event);

    /**
     * @param eventType the event type to assign
     * @return this component
     */
    J setEventType(IEventTypes<?> eventType);

    /**
     * @param tiny whether to use compact HTML for this component and its events
     * @return this component
     */
    J setTiny(boolean tiny);

    /**
     * Returns an event with the given Id
     *
     * @param eventId
     * @return
     */
    IComponentEventBase<?, ?> findEvent(String eventId);
}
