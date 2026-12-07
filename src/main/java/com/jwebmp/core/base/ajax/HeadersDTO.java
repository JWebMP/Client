package com.jwebmp.core.base.ajax;

import com.fasterxml.jackson.annotation.*;

import java.util.*;

/**
 * Request header metadata carried by an AJAX call. New instances have no assigned metadata.
 * Unknown JSON properties are retained for round trips through the request DTO.
 */
@JsonAutoDetect(
        fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE,
        setterVisibility = JsonAutoDetect.Visibility.NONE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class HeadersDTO {
    public String useragent;
    public String referer;
    public String myIP;
    public String appClassName;

    /**
     * @return the supplied User-Agent value, or {@code null} if unset
     */
    public String getUseragent() {
        return useragent;
    }

    /**
     * @param useragent the User-Agent value, or {@code null} to clear it
     * @return this header record
     */
    public HeadersDTO setUseragent(String useragent) {
        this.useragent = useragent;
        return this;
    }

    /**
     * @return the supplied Referer value, or {@code null} if unset
     */
    public String getReferer() {
        return referer;
    }

    /**
     * @param referer the Referer value, or {@code null} to clear it
     * @return this header record
     */
    public HeadersDTO setReferer(String referer) {
        this.referer = referer;
        return this;
    }

    /**
     * @return the address recorded for the request, or {@code null} if unset
     */
    public String getMyIP() {
        return myIP;
    }

    /**
     * @param myIP the address to record, or {@code null} to clear it
     * @return this header record
     */
    public HeadersDTO setMyIP(String myIP) {
        this.myIP = myIP;
        return this;
    }

    private Map<String, Object> unknownFields = new HashMap<>();

    /**
     * @return the mutable map of additional JSON properties, initially empty
     */
    @JsonAnyGetter
    public Map<String, Object> getUnknownFields() {
        return unknownFields;
    }

    /**
     * Stores an additional JSON property, replacing the value for an existing name.
     *
     * @param name the property name
     * @param value the decoded JSON value, which may be null
     */
    @JsonAnySetter
    public void setOtherField(String name, Object value) {
        unknownFields.put(name, value);
    }

    /**
     * @return the recorded application class name, or {@code null} if unset
     */
    public String getAppClassName() {
        return appClassName;
    }

    /**
     * @param appClassName the application class name to record, or {@code null} to clear it
     * @return this header record
     */
    public HeadersDTO setAppClassName(String appClassName) {
        this.appClassName = appClassName;
        return this;
    }
}
