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

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.guicedee.client.scopes.CallScope;
import com.guicedee.modules.services.jsonrepresentation.IJsonRepresentation;
import com.jwebmp.core.base.servlets.interfaces.IFeature;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;

import java.util.*;

/**
 * A response sent back to the client
 *
 * @author GedMarc
 * @since 27 Apr 2016
 */
@SuppressWarnings("MissingClassJavaDoc")
@CallScope
public class AjaxResponse<J extends AjaxResponse<J>> extends JavaScriptPart<J> implements IAjaxResponse<J> {
    /**
     * Whether or not the response is a success or not
     */
    @JsonProperty("success")
    private boolean success = true;

    /**
     * All relevant client reactions to perform
     */
    @JsonProperty("reactions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Set<AjaxResponseReaction<?>> reactions;

    /**
     * An additional list of features that can fire
     */
    @JsonIgnore
    private Set<IFeature<?, ?>> features;

    /**
     * A list of local storage items and their keys
     */
    private Map<String, String> localStorage;

    /**
     * A list of local storage items and their keys
     */
    private Map<String, String> sessionStorage;

    private Map<String, String> properties = new HashMap<>();

    @Override
    public Map<String, String> getProperties() {
        return properties;
    }

    @JsonProperty("data")
    private Map<String, Object> dataReturns = new HashMap<>();

    @Override
    public J addDataResponse(String listener, IJsonRepresentation<?> json) {
        dataReturns.put(listener, json);
        return (J) this;
    }

    @Override
    public J addDataResponse(String listener, Map json) throws Exception {
        dataReturns.put(listener, json);
        return (J) this;
    }

    @Override
    public J addDataResponse(String listener, String result) {
        dataReturns.put(listener, result);
        return (J) this;
    }

    /**
     * @param properties the properties map to store by reference, or {@code null} to clear it
     * @return this response
     */
    @SuppressWarnings("unchecked")
    public J setProperties(Map<String, String> properties) {
        this.properties = properties;
        return (J) this;
    }

    /**
     * Returns all the feature queries for the given response
     *
     * @return
     */
    @JsonProperty("features")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @SuppressWarnings("unused")
    protected Set<String> getFeatureQueries() {
        Set<String> list = new LinkedHashSet<>();
        getFeatures().forEach(feature -> {
            feature.toString();
            list.add(feature.renderJavascript().toString());
        });
        return list;
    }

    /**
     * @return the response features, initialized to an empty sorted set if unset
     */
    public Set<IFeature<?, ?>> getFeatures() {
        if (features == null) {
            features = new TreeSet<>();
        }
        return features;
    }

    /**
     * @param features the replacement feature set, or {@code null} to reset it
     */
    public void setFeatures(Set<IFeature<?, ?>> features) {
        this.features = features;
    }

    @Override
    public boolean isSuccess() {
        return success;
    }

    @Override
    public void setSuccess(boolean success) {
        this.success = success;
    }

    /**
     * Convenience method to add a feature to the feature group
     *
     * @param feature The feature to add
     * @return J Always this
     */
    @SuppressWarnings("unchecked")
    public J addFeature(IFeature<?, ?> feature) {
        getFeatures().add(feature);
        return (J) this;
    }

    /**
     * Adds a reaction to the set of actions sent to the client.
     *
     * @param reaction the action to send
     * @return this response
     */
    @SuppressWarnings("unchecked")
    public J addReaction(AjaxResponseReaction<?> reaction) {
        getReactions().add(reaction);
        return (J) this;
    }

    /**
     * @return the mutable reaction set, initialized to an empty insertion-ordered set if unset
     */
    public Set<AjaxResponseReaction<?>> getReactions() {
        if (reactions == null) {
            reactions = new LinkedHashSet<>();
        }
        return reactions;
    }

    @Override
    public Map<String, String> getLocalStorage() {
        if (localStorage == null) {
            localStorage = new HashMap<>();
        }
        return localStorage;
    }

    @Override
    public void setLocalStorage(Map<String, String> localStorage) {
        this.localStorage = localStorage;
    }

    @Override
    public Map<String, String> getSessionStorage() {
        if (sessionStorage == null) {
            sessionStorage = new HashMap<>();
        }
        return sessionStorage;
    }

    @Override
    public void setSessionStorage(Map<String, String> sessionStorage) {
        this.sessionStorage = sessionStorage;
    }

    @Override
    public Map<String, Object> getDataReturns() {
        if (dataReturns == null) {
            dataReturns = new HashMap<>();
        }
        return dataReturns;
    }
}
