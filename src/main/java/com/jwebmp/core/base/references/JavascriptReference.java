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
package com.jwebmp.core.base.references;

import com.jwebmp.core.base.servlets.enumarations.RequirementsPriority;
import com.jwebmp.core.generics.WebReference;

/**
 * This class is a Java Reference
 *
 * @author MMagon
 * @version 1.0
 * @since 2014/12/09
 */
@SuppressWarnings("unused")
public class JavascriptReference extends WebReference<JavascriptReference> {
    private boolean defer;
    private boolean async;
    private String scriptType = "text/javascript";

    /**
     * @param name
     * 		The name of the reference
     * @param version
     * 		The version of the reference
     * @param localReference
     * 		The local reference
     * @param remoteReference
     * 		The remote reference
     */
    public JavascriptReference(String name, Double version, String localReference, String remoteReference) {
        super(name, version, localReference, remoteReference);
    }

    /**
     * @param name
     * 		The name of the reference
     * @param version
     * 		The version of the reference
     * @param localReference
     * 		The local reference
     */
    public JavascriptReference(String name, Double version, String localReference) {
        super(name, version, localReference, localReference);
    }

    /**
     * @param name
     * 		The name of the reference
     * @param version
     * 		The version of the reference
     * @param localReference
     * 		The local reference
     * @param priority
     * 		The priority to apply
     */
    @SuppressWarnings("")
    public JavascriptReference(String name, Double version, String localReference, RequirementsPriority priority) {
        super(name, version, localReference, localReference);
        setPriority(priority);
    }

    /**
     * @param name
     * 		The name of the reference
     * @param version
     * 		The version of the reference
     * @param localReference
     * 		The local reference
     * @param sortOrder
     * 		Default Sort Order
     * 		<p>
     * 		0 - Root (JQuery) 5 - Core 10 - Core Accompanied 15 - Stand Alone Components 20 - Complex Components 500k - Default 600k - Atmosphere Reserved
     */
    public JavascriptReference(String name, Double version, String localReference, Integer sortOrder) {
        super(name, version, localReference, localReference);
        setSortOrder(sortOrder);
    }

    /**
     * @param name
     * 		The name of the reference
     * @param version
     * 		The version of the reference
     * @param localReference
     * 		The local reference
     * @param remoteReference
     * 		The remote reference
     * @param sortOrder
     * 		Default Sort Order
     * 		<p>
     * 		0 - Root (JQuery) 5 - Core 10 - Core Accompanied 15 - Stand Alone Components 20 - Complex Components 500k - Default 600k - Atmosphere Reserved
     */
    public JavascriptReference(
            String name, Double version, String localReference, String remoteReference, Integer sortOrder) {
        super(name, version, localReference, remoteReference);
        setSortOrder(sortOrder);
    }

    /**
     * <p>
     * 0 - Root (JQuery) 5 - Core 10 - Core Accompanied 15 - Stand Alone Components 20 - Complex Components 500k - Default 600k - Atmosphere Reserved
     *
     * @param name
     * 		The name of the reference
     * @param version
     * 		The version of the reference
     * @param localReference
     * 		The local reference
     * @param remoteReference
     * 		The remote reference
     * @param sortOrder
     * 		Default Sort Order
     * @param priority
     * 		The priority to apply
     */
    @SuppressWarnings("")
    public JavascriptReference(
            String name,
            Double version,
            String localReference,
            String remoteReference,
            Integer sortOrder,
            RequirementsPriority priority) {
        super(name, version, localReference, remoteReference);
        setSortOrder(sortOrder);
        setPriority(priority);
    }

    /**
     * If this reference should render with defer
     *
     * @return If defer is enabled
     */
    public boolean isDefer() {
        return defer;
    }

    /**
     * Adds or removes the HTML {@code defer} attribute. For a classic external script,
     * this schedules execution after document parsing when {@code async} is absent.
     *
     * @param defer whether to emit the attribute, false by default
     * @return this reference
     * @see <a href="https://html.spec.whatwg.org/multipage/scripting.html#attr-script-defer">HTML defer attribute</a>
     */
    public JavascriptReference setDefer(boolean defer) {
        this.defer = defer;
        if (defer) {
            getAdditionalOptions().add("defer");
        } else {
            getAdditionalOptions().remove("defer");
        }
        return this;
    }

    /**
     * Reports whether this reference is configured to emit the HTML {@code async} attribute.
     *
     * @return {@code true} if async is enabled
     */
    public boolean isAsync() {
        return async;
    }

    /**
     * Adds or removes the HTML {@code async} attribute so a supported script executes as soon as it is available.
     *
     * @param async whether to emit the attribute, false by default
     * @return this reference
     * @see <a href="https://html.spec.whatwg.org/multipage/scripting.html#attr-script-async">HTML async attribute</a>
     */
    public JavascriptReference setAsync(boolean async) {
        this.async = async;
        if (async) {
            getAdditionalOptions().add("async");
        } else {
            getAdditionalOptions().remove("async");
        }
        return this;
    }

    /**
     * @return the configured HTML script type, initially {@code text/javascript}
     */
    public String getScriptType() {
        return scriptType;
    }

    /**
     * Sets the value used for the HTML {@code script} element's {@code type} attribute.
     *
     * @param scriptType the script type, such as {@code text/javascript} or {@code module}
     * @return this reference
     * @see <a href="https://html.spec.whatwg.org/multipage/scripting.html#attr-script-type">HTML script type attribute</a>
     */
    public JavascriptReference setScriptType(String scriptType) {
        this.scriptType = scriptType;
        return this;
    }
}
