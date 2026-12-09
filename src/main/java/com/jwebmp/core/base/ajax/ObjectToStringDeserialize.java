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
package com.jwebmp.core.base.ajax;

import tools.jackson.core.*;
import tools.jackson.databind.*;
import com.jwebmp.core.htmlbuilder.javascript.*;

/**
 * Deserializes a field returned in JSON as an object into a string
 *
 * @author GedMarc
 * @since Nov 9, 2016
 */
class ObjectToStringDeserialize extends ValueDeserializer<Object> {
    /**
     * An instant to serialize everything as tostring
     */
    public ObjectToStringDeserialize() {
        // No config needed
    }

    @Override
    public Object deserialize(JsonParser jp, DeserializationContext dc) {
        JsonNode node = jp.readValueAsTree();
        return new JavaScriptPart().objectAsString(node);
    }
}
