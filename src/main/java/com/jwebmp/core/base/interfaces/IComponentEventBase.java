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
