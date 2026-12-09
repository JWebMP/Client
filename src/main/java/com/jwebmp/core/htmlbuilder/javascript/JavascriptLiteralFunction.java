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
package com.jwebmp.core.htmlbuilder.javascript;

import com.jwebmp.core.base.interfaces.*;
import com.jwebmp.core.base.servlets.interfaces.*;

import java.util.*;

/**
 * This Class renders a base function with sections denoted for dynamic building
 *
 * @author GedMarc
 * @since 30 Dec 2015
 */
public abstract class JavascriptLiteralFunction<J extends JavascriptLiteralFunction<J>> extends JavascriptFunction<J> {
    /**
     * The closing string '}'
     */
    private final StringBuilder literalFunctionEndingString = new StringBuilder("}");
    /**
     * The first rendered starting string
     */
    private StringBuilder literalFunctionStartingString;
    /**
     * Any arguments to be passed into the function
     */
    private List<String> functionArugments;

    /**
     * An actual function
     */
    public JavascriptLiteralFunction() {}

    /**
     * Adds the component, and all of its children's JavaScript into this function
     *
     * @param c The root component to start at
     */
    public void addComponentsJavascript(IComponentHierarchyBase<?, ?> c) {
        addComponentsJavascript(c, true);
    }

    /**
     * Adds the component, and all of its children's JavaScript into this function
     *
     * @param c               The root component to start at
     * @param includeChildren Whether or not to include children
     */
    @SuppressWarnings("unused")
    public void addComponentsJavascript(IComponentHierarchyBase<?, ?> c, boolean includeChildren) {
        StringBuilder sb = new StringBuilder();
        sb.append(c.renderJavascriptAll());
        getLiteralFunction().append(sb);
    }

    /**
     * @return the literal JavaScript content supplied by a concrete renderer
     */
    public abstract StringBuilder getLiteralFunction();

    /**
     * @return the configured prefix builder for this literal function
     */
    public StringBuilder getLiteralFunctionStartingString() {
        return literalFunctionStartingString;
    }

    /**
     * @param literalFunctionStartingString the replacement prefix builder to store by reference
     */
    public void setLiteralFunctionStartingString(StringBuilder literalFunctionStartingString) {
        this.literalFunctionStartingString = literalFunctionStartingString;
    }

    /**
     * @return the live list of argument strings, initialized to an empty mutable list when unset
     */
    public final List<String> getFunctionArugments() {
        if (functionArugments == null) {
            functionArugments = new ArrayList<>();
        }
        return functionArugments;
    }

    /**
     * @param functionArugments the replacement argument list to store by reference, or {@code null} to reset it
     */
    public final void setFunctionArugments(List<String> functionArugments) {
        this.functionArugments = functionArugments;
    }

    /**
     * Returns this functions output string
     *
     * @return
     */
    @Override
    public String toString() {
        return renderFunction();
    }

    /**
     * Renders this function (calls to string)
     *
     * @return
     */
    @Override
    public String renderFunction() {
        StringBuilder returnable = new StringBuilder();
        literalFunctionStartingString = new StringBuilder(
                "function (" + functionArugments.toString().replace("[", "").replace("]", "") + ") {");
        returnable.append(literalFunctionStartingString);
        returnable.append(getLiteralFunction());
        returnable.append(literalFunctionEndingString);
        return returnable.toString();
    }
}
