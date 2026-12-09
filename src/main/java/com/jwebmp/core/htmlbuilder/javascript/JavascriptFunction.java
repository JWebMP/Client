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

import com.fasterxml.jackson.annotation.*;

/**
 * This Class renders the given function as the result for a given json property
 *
 * @author GedMarc
 * @since 14 Dec 2015
 */
public abstract class JavascriptFunction<J extends JavascriptFunction<J>> extends JavaScriptPart<J> {

    /**
     * Constructs a new function
     */
    public JavascriptFunction() {
        // Nothing needed
    }

    /**
     * Renders the to function method as the JSON Value
     *
     * @return
     */
    @JsonValue
    @JsonRawValue
    @Override
    public String toString() {
        return renderFunction();
    }

    /**
     * Render the full function including function(){};
     *
     * @return
     */
    public abstract String renderFunction();
}
