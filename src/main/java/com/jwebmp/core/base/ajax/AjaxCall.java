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

import com.fasterxml.jackson.annotation.*;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import com.google.common.base.Strings;
import com.guicedee.client.IGuiceContext;
import com.guicedee.modules.services.jsonrepresentation.ObjectBinderKeys;
import com.guicedee.client.scopes.CallScope;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.core.services.IEventTypes;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * This class handles the decoding of an AJAX call being received
 * <p>
 *
 * @author GedMarc
 * @since 04 May 2015
 */
@SuppressWarnings({"JavaDoc", "unused"})
@JsonAutoDetect(
        fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE,
        setterVisibility = JsonAutoDetect.Visibility.NONE)
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@CallScope
public class AjaxCall<J extends AjaxCall<J>> extends JavaScriptPart<J> implements IAjaxCall<J> {
    /**
     * The component ID that was sent back
     */
    private String componentId;
    /**
     * The date of the client event - used to measure network congestion.
     */
    private Date datetime;
    /**
     * The event type
     */
    private IEventTypes<?> eventType;

    private HeadersDTO headers;

    private Map<String, Object> attributes;

    /**
     * The current history state
     */
    private Map<String, Object> state;
    /**
     * The component object that this call is linked to
     */
    @JsonIgnore
    private IComponentHierarchyBase<?, ?> component;
    /**
     * The parameters associated with the call
     */
    private Map<String, String> parameters;

    /**
     * The parameters associated with the call
     */
    private Map<String, String> sessionStorage;
    /**
     * The parameters associated with the call
     */
    private Map<String, String> localStorage;

    /**
     * The class to create
     */
    @JsonAlias({"classname", "eventClass"})
    private String className;
    /**
     * The given hash bang
     */
    @JsonAlias("hashbang")
    private String hashBang;
    /**
     * The given path route for the application
     */
    private String route;

    /**
     * If this is a page or a supporting servlet call
     */
    private boolean pageCall;

    private HashMap<String, Object> unknownFields = new HashMap<>();
    private HashMap<String, Object> history = new HashMap<>();

    /**
     * JSon Jackson Constructor
     */
    public AjaxCall() {
        // set nothing
    }

    /**
     * Converts the submitted value with {@link Object#toString()}.
     *
     * @param attribute the attribute name
     * @return the string value, or {@code null} if the attribute is absent or its value is null
     */
    public String getAttribute(String attribute) {
        if (getAttributes() != null && getAttributes().get(attribute) != null) {
            return getAttributes().get(attribute).toString();
        }
        return null;
    }

    /**
     * Parses a submitted attribute string as a JSON object.
     *
     * @param attributeName the attribute name
     * @return a decoded map, an empty map for absent, empty or invalid JSON, or {@code null} for JSON null
     */
    @SuppressWarnings("Convert2Diamond")
    public Map<String, Object> getAttributeAsMap(String attributeName) {
        String variableText = getAttribute(attributeName);
        if (Strings.isNullOrEmpty(variableText)) {
            return new HashMap<>();
        }
        TypeReference<HashMap<String, Object>> typeRef = new TypeReference<HashMap<String, Object>>() {};
        try {
            return IGuiceContext.get(ObjectBinderKeys.DefaultObjectMapper).readValue(variableText, typeRef);
        } catch (JacksonException e) {
            return new HashMap<>();
        }
    }

    /**
     * @return the browser-submitted hash-bang value, or {@code null} when unset
     */
    public String getHashBang() {
        return hashBang;
    }

    /**
     * @param hashBang the browser-submitted hash-bang value, or {@code null} to clear it
     */
    public void setHashBang(String hashBang) {
        this.hashBang = hashBang;
    }

    @Override
    public final String getComponentId() {
        return componentId;
    }

    @Override
    @SuppressWarnings("unchecked")
    public J fromCall(AjaxCall<?> incoming) {
        setComponent(incoming.getComponent());
        setComponentId(incoming.getComponentId());
        setDatetime(incoming.getDatetime());
        setEventType(incoming.getEventType());
        setReferenceId(incoming.getReferenceId());
        setClassName(incoming.getClassName());
        setParameters(incoming.getParameters());
        setLocalStorage(incoming.getLocalStorage());
        setSessionStorage(incoming.getSessionStorage());
        setHashBang(incoming.getHashBang());
        setRoute(incoming.getRoute());
        attributes = incoming.attributes == null ? null : new HashMap<>(incoming.attributes);
        state = incoming.state == null ? null : new HashMap<>(incoming.state);
        history = incoming.history == null ? null : new HashMap<>(incoming.history);
        unknownFields = new HashMap<>(incoming.unknownFields);

        return (J) this;
    }

    @Override
    public Date getDatetime() {
        return datetime;
    }

    @Override
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setComponent(IComponentHierarchyBase<?, ?> component) {
        this.component = component;
        return (J) this;
    }

    @Override
    public IEventTypes<?> getEventType() {
        return eventType;
    }

    @Override
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setComponentId(String componentId) {
        this.componentId = componentId;
        return (J) this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setDatetime(Date datetime) {
        this.datetime = datetime;
        return (J) this;
    }

    @Override
    public IComponentHierarchyBase<?, ?> getComponent() {
        return component;
    }

    @Override
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setEventType(IEventTypes<?> eventType) {
        this.eventType = eventType;
        return (J) this;
    }

    @Override
    public Map<String, String> getParameters() {
        if (parameters == null) {
            parameters = new HashMap<>();
        }
        return parameters;
    }

    @Override
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setParameters(Map<String, String> parameters) {
        this.parameters = parameters;
        return (J) this;
    }

    @Override
    public String getClassName() {
        return className;
    }

    @Override
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setClassName(String className) {
        this.className = className;
        return (J) this;
    }

    /**
     * @return {@code true} if the caller marked this as a page request, false by default
     */
    public boolean isPageCall() {
        return pageCall;
    }

    /**
     * @param pageCall whether to mark this as a page request
     * @return this call
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setPageCall(boolean pageCall) {
        this.pageCall = pageCall;
        return (J) this;
    }

    /**
     * @return the submitted session storage map, initialized to an empty mutable map on first access if unset
     */
    public Map<String, String> getSessionStorage() {
        if (sessionStorage == null) {
            sessionStorage = new HashMap<>();
        }
        return sessionStorage;
    }

    /**
     * @param sessionStorage the session storage map to store by reference, or {@code null} to reset it
     * @return this call
     */
    public @org.jspecify.annotations.NonNull J setSessionStorage(Map<String, String> sessionStorage) {
        this.sessionStorage = sessionStorage;
        return (J) this;
    }

    /**
     * @return the submitted local storage map, initialized to an empty mutable map on first access if unset
     */
    public Map<String, String> getLocalStorage() {
        if (localStorage == null) {
            localStorage = new HashMap<>();
        }
        return localStorage;
    }

    /**
     * @param localStorage the local storage map to store by reference, or {@code null} to reset it
     * @return this call
     */
    public @org.jspecify.annotations.NonNull J setLocalStorage(Map<String, String> localStorage) {
        this.localStorage = localStorage;
        return (J) this;
    }

    /**
     * @return the mutable map of JSON fields outside the declared request properties, initially empty
     */
    @JsonAnyGetter
    public Map<String, Object> getUnknownFields() {
        return unknownFields;
    }

    /**
     * Stores or replaces an extension field for JSON round trips.
     *
     * @param name the JSON property name
     * @param value its decoded value, which may be null
     */
    @JsonAnySetter
    public void setOtherField(String name, Object value) {
        unknownFields.put(name, value);
    }

    /**
     * @return the mutable map of submitted element attributes, initialized on first access
     */
    public Map<String, Object> getAttributes() {
        if (attributes == null) {
            attributes = new HashMap<>();
        }
        return attributes;
    }

    /**
     * @param attributes the replacement attribute map, or {@code null} to reset it
     * @return this call
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setAttributes(Map<String, Object> attributes) {
        this.attributes = attributes;
        return (J) this;
    }

    /**
     * @return the transport-supplied headers, or {@code null} when unset
     */
    public HeadersDTO getHeaders() {
        return headers;
    }

    /**
     * @param headers the transport-supplied headers, or {@code null} to clear them
     * @return this call
     */
    @SuppressWarnings("unchecked")
    public J setHeaders(HeadersDTO headers) {
        this.headers = headers;
        return (J) this;
    }

    /**
     * @return the browser-supplied route, or {@code null} when absent
     */
    public String getRoute() {
        return route;
    }

    /**
     * @param route the browser-supplied route, or {@code null} when absent
     * @return this call
     */
    @SuppressWarnings("unchecked")
    public J setRoute(String route) {
        this.route = route;
        return (J) this;
    }

    /**
     * @return the submitted browser state, or {@code null} when absent
     */
    public Map<String, Object> getState() {
        return state;
    }

    /**
     * @param state the browser state map, or {@code null} when absent
     * @return this call
     */
    @SuppressWarnings("unchecked")
    public J setState(Map<String, Object> state) {
        this.state = state;
        return (J) this;
    }

    /**
     * @return the browser history metadata, initially empty and {@code null} if explicitly cleared
     */
    public Map<String, Object> getHistory() {
        return history;
    }

    /**
     * @param history the browser history metadata map, or {@code null} to clear it
     * @return this call
     */
    @SuppressWarnings("unchecked")
    public J setHistory(HashMap<String, Object> history) {
        this.history = history;
        return (J) this;
    }
}
