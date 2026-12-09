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
package com.jwebmp.core.base.html.interfaces;

import com.jwebmp.core.base.interfaces.*;

/**
 * Defines a collection of features available on most component types
 *
 * @author MMagon
 */
public interface GlobalFeatures {
    /**
     * This class with the associated exposed methods
     *
     * @return This component type-casted
     */
    default IComponentFeatureBase<?, ?> asFeatureBase() {
        return (IComponentFeatureBase<?, ?>) this;
    }

    /**
     * Returns the components exposed dependency methods
     *
     * @return This component type-casted
     */
    default IComponentDependencyBase<?> asDependencyBase() {
        return (IComponentDependencyBase<?>) this;
    }

    /**
     * Returns the base exposed methods
     *
     * @return This component type-casted
     */
    default IComponentBase<?> asBase() {
        return (IComponentBase<?>) this;
    }
}
