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

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import com.guicedee.client.IGuiceContext;
import com.guicedee.modules.services.jsonrepresentation.ObjectBinderKeys;
import com.guicedee.modules.services.jsonrepresentation.IJsonRepresentation;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import lombok.extern.java.Log;

import java.io.IOException;
import java.io.Serializable;
import java.util.*;
import java.util.logging.Level;

/**
 * DTO for angular variable transfers forward and back
 *
 * @author GedMarc
 * @since 08 May 2016
 */
@SuppressWarnings({"JavaDoc", "unused"})
@Log
public class JsonVariable extends JavaScriptPart<JsonVariable> {

    /**
     * The variable name to use
     */
    private String variableName;
    /**
     * The object to assign
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @JsonDeserialize(using = ObjectToStringDeserialize.class)
    @JsonSerialize(using = AlwaysEmptySerializer.class)
    private String variableText;
    /**
     * The actual variable object
     */
    private Object variable;
    /**
     * The owner id of this DTO
     */
    @JsonProperty(value = "$jwid")
    private String ownerId;

    /**
     * Constructs a blank object
     */
    public JsonVariable() {}

    /**
     * Constructs a new instance with a given name and object
     *
     * @param variableName   The variable name to apply
     * @param variableObject The JSON object to use
     */
    public JsonVariable(String variableName, String variableObject) {
        this.variableName = variableName;
        variableText = variableObject;
        variable = variableText;
    }

    /**
     * Constructs a new instance with a given name and object
     *
     * @param variableName   The variable name to apply
     * @param variableObject The JSON object to use
     */
    public JsonVariable(String variableName, Object variableObject) {
        this.variableName = variableName;
        variable = variableObject;
    }

    /**
     * Constructs a new instance with a given name and object
     *
     * @param variableName   The variable name to apply
     * @param variableObject The JSON object to use
     */
    public JsonVariable(String variableName, JavaScriptPart<?> variableObject) {
        this.variableName = variableName;
        variable = variableObject;
    }

    /**
     * Gets the DTO Form of this object
     *
     * @param <T>       The type this object actually is
     * @param classType The class type to return
     * @return The DTO direct from the call
     * @throws IOException
     */
    public <T extends Serializable> T getDto(Class<T> classType) throws IOException {
        T output = IJsonRepresentation.From(variableText, classType);
        variable = output;
        return output;
    }

    /**
     * @return the variable name, or {@code null} if unset
     */
    public String getVariableName() {
        return variableName;
    }

    /**
     * Sets the variable name used for identity in {@link #equals(Object)} and {@link #hashCode()}.
     *
     * @param variableName the new name, or {@code null} to clear it
     */
    public void setVariableName(String variableName) {
        this.variableName = variableName;
    }

    /**
     * @return the separately stored object value, or {@code null} if unset
     */
    public Object getVariable() {
        return variable;
    }

    /**
     * Replaces the object value. The stored JSON text retains its current value.
     *
     * @param variable the serializable object value, or {@code null} to clear it
     * @return this variable
     */
    public JsonVariable setVariable(Serializable variable) {
        this.variable = variable;
        return this;
    }

    /**
     * @return the owning component identifier carried as {@code $jwid}, or {@code null} if unset
     */
    @Override
    public String getReferenceId() {
        return ownerId;
    }

    /**
     * @param referenceId the owning component identifier to send as {@code $jwid}, or {@code null} to clear it
     */
    @Override
    public void setReferenceId(String referenceId) {
        ownerId = referenceId;
    }

    /**
     * @return
     */
    @SuppressWarnings("Convert2Diamond")
    public Map<String, Object> asMap() {
        String variableText = getVariableText();
        TypeReference<HashMap<String, Object>> typeRef = new TypeReference<HashMap<String, Object>>() {};
        try {
            return IGuiceContext.get(ObjectBinderKeys.DefaultObjectMapper).readValue(variableText, typeRef);
        } catch (JacksonException e) {
            return new HashMap<>();
        }
    }

    /**
     * @return
     */
    @SuppressWarnings("Convert2Diamond")
    public List<Map<String, Object>> asListMap() {
        String variableText = getVariableText();
        TypeReference<List<Map<String, Object>>> typeRef = new TypeReference<List<Map<String, Object>>>() {};
        try {
            return IGuiceContext.get(ObjectBinderKeys.DefaultObjectMapper).readValue(variableText, typeRef);
        } catch (JacksonException e) {
            return new ArrayList<>();
        }
    }

    /**
     * Returns the variable object in the format requested
     *
     * @param <T>       Generic type of JavaScript part
     * @param classType
     * @return
     */
    public <T> T as(Class<T> classType) {
        try {
            T instance = IGuiceContext.get(classType);
            return IJsonRepresentation.From(getVariableText(), classType);
        } catch (Exception e) {
            log.log(Level.WARNING, "Error in decoding Ajax Response Variable", e);
            return null;
        }
    }

    /**
     * @return the stored JSON text used by the decoding methods, or {@code null} if unset
     */
    public String getVariableText() {
        return variableText;
    }

    /**
     * Replaces the JSON text for subsequent decoding. The stored object value retains its current value.
     *
     * @param variableText the serialized content, or {@code null} to clear it
     * @return this variable
     */
    public JsonVariable setVariableText(String variableText) {
        this.variableText = variableText;
        return this;
    }

    /**
     * Returns the variable object in the format requested
     *
     * @param <T> Generic type of JavaScript part
     * @return
     */
    public <T> T update(T object) {
        try {
            ObjectMapper om = IGuiceContext.get(ObjectMapper.class);
            om.readerForUpdating(object).readValue(getVariableText());
            return object;
        } catch (Exception e) {
            log.log(Level.WARNING, "Error in decoding Ajax Response Variable", e);
            return null;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        JsonVariable that = (JsonVariable) o;
        return Objects.equals(getVariableName(), that.getVariableName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getVariableName());
    }
}
