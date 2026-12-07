package com.jwebmp.core.base.ajax;

import com.guicedee.modules.services.jsonrepresentation.IJsonRepresentation;

import java.io.Serializable;
import java.util.Map;

public interface IAjaxResponse<J extends AjaxResponse<J>> extends Serializable, IJsonRepresentation<J> {
    /**
     * @return the response properties, initially empty, or {@code null} if explicitly cleared
     */
    Map<String, String> getProperties();

    /**
     * Associates a serializable value with a named listener, replacing any existing value.
     *
     * @param listener the listener name
     * @param json the value to serialize
     * @return this response
     */
    J addDataResponse(String listener, IJsonRepresentation<?> json);

    /**
     * Associates a map with a named listener, replacing any existing value.
     *
     * @param listener the listener name
     * @param json the map to serialize
     * @return this response
     * @throws Exception if an implementation cannot add the response
     */
    J addDataResponse(String listener, Map json) throws Exception;

    /**
     * Associates a string with a named listener, replacing any existing value.
     *
     * @param listener the listener name
     * @param result the string value
     * @return this response
     */
    J addDataResponse(String listener, String result);

    /**
     * @return whether the response reports a successful action, true by default
     */
    boolean isSuccess();

    /**
     * @param success whether to report a successful action
     */
    void setSuccess(boolean success);

    /**
     * @return the browser local storage entries to send, initialized to an empty mutable map if unset
     */
    Map<String, String> getLocalStorage();

    /**
     * @param localStorage the replacement map of browser local storage entries, or {@code null} to reset it
     */
    void setLocalStorage(Map<String, String> localStorage);

    /**
     * @return the browser session storage entries to send, initialized to an empty mutable map if unset
     */
    Map<String, String> getSessionStorage();

    /**
     * @param sessionStorage the replacement map of browser session storage entries, or {@code null} to reset it
     */
    void setSessionStorage(Map<String, String> sessionStorage);

    /**
     * @return the mutable listener data map, initially empty
     */
    Map<String, Object> getDataReturns();
}
