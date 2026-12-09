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

import com.jwebmp.core.generics.*;

/**
 * This class is a CSS Reference
 *
 * @author MMagon
 * @version 1.0
 * @since 2014/12/09
 */
public class CSSReference extends WebReference<CSSReference> {
    /**
     * Construct a new CSS File Reference
     * <p>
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
     * 		The sort order for the reference
     */
    public CSSReference(String name, Double version, String localReference, String remoteReference, int sortOrder) {
        super(name, version, localReference, remoteReference, sortOrder);
    }

    /**
     * Construct a new CSS File Reference
     * <p>
     *
     * @param name
     * 		The name of the reference
     * @param version
     * 		The version of the reference
     * @param localReference
     * 		The local reference
     * @param remoteReference
     * 		The remote reference
     */
    public CSSReference(String name, Double version, String localReference, String remoteReference) {
        super(name, version, localReference, remoteReference);
    }

    /**
     * Construct a new CSS File Reference
     * <p>
     *
     * @param name
     * 		The name of the reference
     * @param version
     * 		The version of the reference
     * @param localReference
     * 		The local reference
     */
    public CSSReference(String name, Double version, String localReference) {
        super(name, version, localReference, localReference);
    }

    /**
     * Construct a new CSS File Reference
     * <p>
     *
     * @param name
     * 		The name of the reference
     * @param version
     * 		The version of the reference
     * @param localReference
     * 		The local reference
     * @param sortOrder
     * 		The sort order for the reference
     */
    public CSSReference(String name, Double version, String localReference, int sortOrder) {
        super(name, version, localReference, localReference, sortOrder);
    }
}
