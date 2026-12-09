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
package com.jwebmp.core.base.interfaces;

/**
 * @param <J>
 *
 * @author GedMarc
 * @since Sep 26, 2016
 */
public interface IComponentHTMLOptionsBase<J extends IComponentHTMLOptionsBase<J>> {
    /**
     * Adds an attribute value to the attribute collection, and marks it with a GlobalOption Enumeration.
     * <p>
     *
     * @param attribute
     * 		The GlobalOption to set the attribute to
     * @param value
     * 		The value of the attribute
     *
     * @return
     */
    J addOption(String attribute, String value);

    /**
     * This component cloned
     * @return
     */
    J cloneComponent();

    /**
     * Gets this list of decoded attribute values
     * <p>
     *
     * @param attributeValue
     * 		The Valid Local Option to Return
     * 		<p>
     *
     * @return A String of the attribute value currently set
     */
    String getOption(String attributeValue);

    /**
     * Gets this list of decoded attribute values
     * <p>
     *
     * @param attributeValue
     * 		The decoded value to Return
     * @param uselessInt
     * 		A useless parameter purely to return the type integer
     * 		<p>
     *
     * @return A HashMap if this components local attributes. Never null
     */
    Integer getOption(String attributeValue, Integer uselessInt);

    /**
     * Gets this list of decoded attribute values
     * <p>
     *
     * @param attributeValue
     * 		The decoded value to Return
     * @param uselessInt
     * 		A useless parameter purely to return the type Boolean
     * 		<p>
     *
     * @return A HashMap if this components local attributes. Never null
     */
    Boolean getOption(String attributeValue, Boolean uselessInt);

    /**
     * This class with the associated exposed methods
     *
     * @return This component type-casted
     */
    default IComponentHTMLBase<?> asTagBase() {
        return (IComponentHTMLBase<?>) this;
    }

    /**
     * This class with the associated exposed methods
     *
     * @return This component type-casted
     */
    default IComponentEventBase<?, ?> asEventBase() {
        return (IComponentEventBase<?, ?>) this;
    }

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
