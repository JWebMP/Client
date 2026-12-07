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
package com.jwebmp.core.generics;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;
import com.jwebmp.core.base.html.interfaces.NamedPair;
import com.jwebmp.core.base.servlets.enumarations.RequirementsPriority;
import lombok.extern.java.Log;

import java.io.Serializable;
import java.util.*;
import java.util.logging.Level;

/**
 * Denotes a specific Web Reference, either remotely or locally
 *
 * @param <J> The type implementation
 * @author MMagon
 * <p>
 * 2.0 Added Sorting
 * @version 2.0
 * @since Forever
 */
@SuppressWarnings("unused")
@Log
public class WebReference<J extends WebReference<J>>
        implements NamedPair<String, String>, Serializable, Comparator<J>, Comparable<J> {

    /**
     * If the reference is local
     */
    private static boolean isLocal = true;
    /**
     * To use min at the end or not
     */
    private static boolean useMinAtEndOfExtension = false;
    /**
     * If the version number should be appended for caching
     */
    private static boolean useVersionIdentifier = false;
    /**
     * The left side
     */
    @JsonIgnore
    private String left;
    /**
     * The right side
     */
    @JsonIgnore
    private String right;
    /**
     * If this must reference with the left side only
     */
    @JsonIgnore
    private boolean leftOnly = true;
    /**
     * The ridiculous sort order
     */
    @JsonIgnore
    private Integer sortOrder;
    /**
     * The default priority
     */
    @JsonIgnore
    private RequirementsPriority priority = RequirementsPriority.DontCare;
    /**
     * If the client can minify at the remote source
     */
    @JsonIgnore
    private boolean canMinifyAtRemote = true;
    /**
     * If this reference is a cordova reference, e.g. does it render in the dynamic site loader
     */
    private boolean cordovaRequired = false;
    /**
     * The name of the reference
     */
    private String name;
    /**
     * The specified version
     */
    private Double version;
    /**
     * The local reference
     */
    @JsonIgnore
    private String localReference;
    /**
     * The remote reference
     */
    @JsonIgnore
    private String remoteReference;
    /**
     * A specified class name that can identify these classes on the html
     */
    private String specifiedClassName;
    /**
     * Any additional options to be rendered with the reference
     */
    private Set<String> additionalOptions;

    private String linkId;
    private final Map<String, String> additionalAttributes = new LinkedHashMap<>();

    /**
     * Sets this JavaScript Reference with the Name, the Version
     *
     * @param name            The Name of the Plugin
     * @param version         The version of the Plugin
     * @param localReference  The local Reference
     * @param remoteReference The Remote Reference
     */
    public WebReference(String name, Double version, String localReference, String remoteReference) {
        this(name, version, localReference, remoteReference, 500000);
    }

    /**
     * Sets this JavaScript Reference with the Name, the Version
     *
     * @param name            The Name of the Plugin
     * @param version         The version of the Plugin
     * @param localReference  The local Reference
     * @param remoteReference The Remote Reference
     * @param sortOrder       The Sorting Order for the Reference
     */
    public WebReference(String name, Double version, String localReference, String remoteReference, int sortOrder) {
        left = localReference;
        right = remoteReference;

        this.name = name;
        this.version = version;
        this.localReference = localReference;
        this.remoteReference = remoteReference;

        this.sortOrder = sortOrder;
    }

    /**
     * @return the shared filename minification setting, false by default
     */
    public static boolean isUseMinAtEndOfExtension() {
        return useMinAtEndOfExtension;
    }

    /**
     * Controls whether rendered URLs insert {@code .min} before the filename extension.
     * Remote references also require {@link #isCanMinifyAtRemote()}.
     *
     * @param useMinAtEndOfExtension the shared minification setting for all references
     */
    public static void setUseMinAtEndOfExtension(boolean useMinAtEndOfExtension) {
        WebReference.useMinAtEndOfExtension = useMinAtEndOfExtension;
    }

    /**
     * Sorts an Array List of References
     *
     * @param arrayList The list to apply
     * @return the sorted list
     */
    public static List<WebReference<?>> sort(List<WebReference<?>> arrayList) {
        arrayList.sort(WebReference::compareTo);
        return arrayList;
    }

    /**
     * Gets the local reference
     *
     * @return A dummy sortable
     */
    @Override
    public String getLeft() {
        return localReference;
    }

    /**
     * Sets the local reference
     *
     * @param left Left side, local reference
     * @return Always this
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setLeft(String left) {
        this.left = left;
        localReference = left;
        return (J) this;
    }

    /**
     * Sets the local reference
     *
     * @return Right side remote reference
     */
    @Override
    public String getRight() {
        return remoteReference;
    }

    /**
     * Sets the remote reference
     *
     * @param right The remote reference
     * @return Always this
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setRight(String right) {
        this.right = right;
        remoteReference = right;
        return (J) this;
    }

    /**
     * Returns if this pair is set to validate on the left field only
     *
     * @return Local only
     */
    public boolean isLeftOnly() {
        return leftOnly;
    }

    /**
     * Sets if this pair should validate on the left pair only
     *
     * @param leftOnly if local only
     * @return always this
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setLeftOnly(boolean leftOnly) {
        this.leftOnly = leftOnly;
        return (J) this;
    }

    /**
     * Gets the double version of this reference
     *
     * @return the version double
     */
    public Double getVersion() {
        return version;
    }

    /**
     * Sets the double version of this reference
     *
     * @param version the version of the reference
     * @return Always this
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setVersion(Double version) {
        this.version = version;
        return (J) this;
    }

    /**
     * Compares two references to each other on sort order
     *
     * @param o1 Compares
     * @param o2 Copmares
     * @return 0,-1,or 1
     */
    @Override
    public int compare(WebReference o1, WebReference o2) {
        if (o1.getSortOrder().compareTo(o2.getSortOrder()) == 0) {
            return o1.toString().compareTo(o2.toString());
        }
        return o1.getSortOrder().compareTo(o2.getSortOrder());
    }

    /**
     * Default Sort Order
     * <p>
     * 0 - Root (JQuery)
     * 5 - Core
     * 10 - Core Accompanied
     * 15 - Stand Alone Components
     * 20 - Complex Components
     * 500k - Default
     * 600k -  Atmosphere Reserved
     *
     * @return The current sort order
     */
    public Integer getSortOrder() {
        return sortOrder;
    }

    /**
     * Default Sort Order
     * <p>
     * 0 - Root (JQuery) 5 - Core 10 - Core Accompanied 15 - Stand Alone Components 20 - Complex Components 500k - Default 600k -
     * Atmosphere Reserved
     * <p>
     *
     * @param sortOrder The sort order to apply
     * @return Always this
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
        return (J) this;
    }

    /**
     * Returns either the local or remote reference depending on configuration
     * <p>
     *
     * @return Always this
     */
    @Override
    @JsonProperty("reference")
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (isIsLocal()) {
            sb.append(getLocalReference());
            if (useMinAtEndOfExtension && !sb.toString().contains(".min.")) {
                sb.insert(sb.lastIndexOf(StaticStrings.STRING_DOT), ".min");
            }

            try {
                if ((!(sb.toString().toLowerCase().startsWith("http://")
                        || sb.toString().toLowerCase().startsWith("https://")
                        || sb.toString().startsWith("//")))) {
                    sb = renderUrlString(sb);
                }

            } catch (NoClassDefFoundError | Exception e) {
                log.log(Level.WARNING, "Error in getting url to append to the web reference", e);
            }
        } else {
            sb.append(getRemoteReference());
            if (useMinAtEndOfExtension
                    && isCanMinifyAtRemote()
                    && !sb.toString().contains(".min.")) {
                sb.insert(sb.lastIndexOf(StaticStrings.STRING_DOT), ".min");
            }
        }
        sb.append("?");
        if (isUseVersionIdentifier()) {
            sb.append("v=").append(version);
        }

        return sb.toString();
    }

    /**
     * @return whether URL rendering uses local references, true by default
     */
    @JsonProperty("local")
    public static boolean isIsLocal() {
        return isLocal;
    }

    /**
     * @param isLocal the shared setting to use local URLs when true and remote URLs when false
     */
    public static void setIsLocal(boolean isLocal) {
        WebReference.isLocal = isLocal;
    }

    /**
     * Gets the physical local reference
     *
     * @return The local reference
     */
    public String getLocalReference() {
        return localReference;
    }

    /**
     * Sets the physical local reference
     *
     * @param localReference The local reference
     * @return Always this
     */
    @SuppressWarnings({"unchecked", "UnusedReturnValue"})
    public @org.jspecify.annotations.NonNull J setLocalReference(String localReference) {
        setLeft(localReference);
        this.localReference = localReference;
        return (J) this;
    }

    /**
     * Renders the actual URL String
     *
     * @param sb The string builder
     * @return The url to build
     */
    private StringBuilder renderUrlString(StringBuilder sb) {
        /*try
        {
            String url = SessionHelper.getServerPath();
            if (url == null)
            {
                url = StaticStrings.STRING_EMPTY;
            }
            else
            {
                url += StaticStrings.STRING_EMPTY;
            }
            sb = sb.insert(0, url);
            return sb;
        }
        catch (Exception e)
        {
            log.log(Level.WARNING, "Error in getting url reference", e);
        }*/
        return sb;
    }

    /**
     * Gets the physical remote reference
     *
     * @return The remote reference
     */
    public String getRemoteReference() {
        return remoteReference;
    }

    /**
     * Sets the remote physical reference
     *
     * @param remoteReference The remote reference
     * @return Always this
     */
    @SuppressWarnings({"unchecked", "UnusedReturnValue"})
    public @org.jspecify.annotations.NonNull J setRemoteReference(String remoteReference) {
        setRight(remoteReference);
        this.remoteReference = remoteReference;
        return (J) this;
    }

    /**
     * Specifies if the remote has a min file
     *
     * @return if minify with remote reference is allowed
     */
    @SuppressWarnings("WeakerAccess")
    public boolean isCanMinifyAtRemote() {
        return canMinifyAtRemote;
    }

    /**
     * @return whether rendered URLs include the version parameter, false by default
     */
    @SuppressWarnings("WeakerAccess")
    public static boolean isUseVersionIdentifier() {
        return useVersionIdentifier;
    }

    /**
     * @param useVersionIdentifier the shared setting to include the version as a URL query parameter
     */
    public static void setUseVersionIdentifier(boolean useVersionIdentifier) {
        WebReference.useVersionIdentifier = useVersionIdentifier;
    }

    /**
     * Specifies if the remote has a min file
     *
     * @param canMinifyAtRemote If verifying on remote is allowed
     * @return Always this
     */
    @SuppressWarnings({"unchecked", "UnusedReturnValue"})
    public @org.jspecify.annotations.NonNull J setCanMinifyAtRemote(boolean canMinifyAtRemote) {
        this.canMinifyAtRemote = canMinifyAtRemote;
        return (J) this;
    }

    /**
     * Return the priority of the reference
     *
     * @return The current priority
     */
    public RequirementsPriority getPriority() {
        return priority;
    }

    /**
     * Sets the priority of the reference
     *
     * @param priority The given priority to apply
     * @return Always this
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setPriority(RequirementsPriority priority) {
        this.priority = priority;
        return (J) this;
    }

    /**
     * @return whether the reference is marked as requiring Cordova, false by default
     */
    public boolean isCordovaRequired() {
        return cordovaRequired;
    }

    /**
     * If this reference is a cordova reference, e.g. does it render in the dynamic site loader
     *
     * @param cordovaRequired If cordova is requierd
     * @return Always this
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setCordovaRequired(boolean cordovaRequired) {
        this.cordovaRequired = cordovaRequired;
        return (J) this;
    }

    /**
     * A specified class name that can identify these classes on the html
     *
     * @return A name to apply to the "class" attribute
     */
    public String getSpecifiedClassName() {
        return specifiedClassName;
    }

    /**
     * @param specifiedClassName the class attribute value supplied to resource renderers, or {@code null} to clear it
     * @return this reference
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setSpecifiedClassName(String specifiedClassName) {
        this.specifiedClassName = specifiedClassName;
        return (J) this;
    }

    @Override
    @SuppressWarnings("all")
    public int compareTo(WebReference o) {
        if (o == null) {
            return 1;
        }
        if (getSortOrder().compareTo(o.getSortOrder()) == 0) {
            return getName().compareTo(o.getName());
        }
        return getSortOrder().compareTo(o.getSortOrder());
    }

    /**
     * Gets the name of this reference
     *
     * @return the name of this reference
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of this reference
     *
     * @param name The name of this reference
     * @return Always this
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setName(String name) {
        this.name = name;
        return (J) this;
    }

    /**
     * Returns any additional items in the tag that should be rendered
     *
     * @return The set
     */
    public Set<String> getAdditionalOptions() {
        if (additionalOptions == null) {
            additionalOptions = new LinkedHashSet<>();
        }
        return additionalOptions;
    }

    /**
     * Sets the options to something specific
     *
     * @param additionalOptions The options to add to the tag
     * @return The tag
     */
    @SuppressWarnings("unchecked")
    public J setAdditionalOptions(Set<String> additionalOptions) {
        this.additionalOptions = additionalOptions;
        return (J) this;
    }

    /**
     * @return the identifier supplied to resource renderers, or {@code null} if unset
     */
    public String getLinkId() {
        return linkId;
    }

    /**
     * @param linkId the rendered element identifier, or {@code null} to clear it
     * @return this reference
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setLinkId(String linkId) {
        this.linkId = linkId;
        return (J) this;
    }

    /**
     * Adds a new attribute to be rendered
     *
     * @param key
     * @param value
     * @return
     */
    @SuppressWarnings("unchecked")
    public J addAttribute(String key, String value) {
        additionalAttributes.put(key, value);
        return (J) this;
    }

    /**
     * @return the mutable insertion-ordered map of additional resource attributes, initially empty
     */
    public Map<String, String> getAdditionalAttributes() {
        return additionalAttributes;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        WebReference<?> that = (WebReference<?>) o;
        return Objects.equals(getName(), that.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getName());
    }
}
