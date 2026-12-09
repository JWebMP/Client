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

import com.jwebmp.core.base.html.attributes.GlobalAttributes;
import com.jwebmp.core.base.html.interfaces.AttributeDefinitions;

import java.util.Map;

/**
 * @param <A>
 * @param <J>
 * @author GedMarc
 * @since Sep 26, 2016
 */
public interface IComponentHTMLAttributeBase<
                A extends Enum<?> & AttributeDefinitions, J extends IComponentHTMLAttributeBase<A, J>>
        extends CastableComponent<J> {
    /**
     * Adds an attribute value to the attribute collection, and marks it with a GlobalAttribute Enumeration.
     * <p>
     *
     * @param attribute The GlobalAttribute to set the attribute to
     * @param value     The value of the attribute
     * @return
     */
    J addAttribute(GlobalAttributes attribute, String value);

    J addAttribute(GlobalAttributes attribute, Object value);

    /**
     * Sets the quote style used to render attribute values.
     *
     * @param invertColonRender {@code true} to wrap attribute values in single quotes and replace internal single
     *     quotes with double quotes, or {@code false} for double quotes around values and single quotes inside
     * @return this component
     */
    public @org.jspecify.annotations.NonNull J setInvertColonRender(boolean invertColonRender);

    /**
     * Adds an attribute value to the attribute collection, and marks it with a GlobalAttribute Enumeration.
     * <p>
     *
     * @param attribute The GlobalAttribute to set the attribute to
     * @param value     The value of the attribute
     * @return
     */
    J addAttribute(A attribute, String value);

    /**
     * Adds an attribute value to the attribute collection, and marks it with a GlobalAttribute Enumeration.
     * <p>
     *
     * @param attribute The GlobalAttribute to set the attribute to
     * @param value     The value of the attribute
     * @return
     */
    J addAttribute(String attribute, String value);

    /**
     * Adds an attribute value to the attribute collection, and marks it with a GlobalAttribute Enumeration.
     * <p>
     *
     * @param attribute The GlobalAttribute to set the attribute to
     * @param value     The value of the attribute
     * @return
     */
    J addAttribute(A attribute, Integer value);

    /**
     * Adds an attribute value to the attribute collection, and marks it with a GlobalAttribute Enumeration.
     * <p>
     *
     * @param attribute The valid Local Attribute to add
     * @param value     The value of the attribute
     * @return
     */
    J addAttribute(A attribute, Boolean value);

    /**
     * This component cloned
     *
     * @return
     */
    J cloneComponent();

    /**
     * If the attribute is present
     *
     * @param attribute
     * @return
     */
    boolean hasAttribute(String attribute);

    /**
     * Returns an enumerated HashMap for ease of access
     * <p>
     *
     * @param attribute The Global Attribute to apply
     * @param bop       Place Holder for return type boolean
     *                  <p>
     * @return HashMap of Attributes with GlobalAttributes Enumeration as Identifier
     */
    Boolean getAttribute(GlobalAttributes attribute, Boolean bop);

    /**
     * Returns an enumerated HashMap for ease of access
     * <p>
     *
     * @param attribute The Global Attribute to apply
     * @param bop       Place Holder for return type integer
     *                  <p>
     * @return HashMap of Attributes with GlobalAttributes Enumeration as Identifier
     */
    Integer getAttribute(GlobalAttributes attribute, Integer bop);

    /**
     * Returns an enumerated HashMap for ease of access
     * <p>
     *
     * @param attribute The Global Attribute to apply
     *                  <p>
     * @return HashMap of Attributes with GlobalAttributes Enumeration as Identifier
     */
    String getAttribute(GlobalAttributes attribute);

    /**
     * Gets this list of local attribute values
     * <p>
     *
     * @param attributeValue The Valid Local Attribute to Return
     *                       <p>
     * @return A String of the attribute value currently set
     */
    String getAttribute(A attributeValue);

    /**
     * Gets this list of decoded attribute values
     * <p>
     *
     * @param attributeValue The Valid Local Attribute to Return
     *                       <p>
     * @return A String of the attribute value currently set
     */
    String getAttribute(String attributeValue);

    /**
     * Gets this list of decoded attribute values
     * <p>
     *
     * @param attributeValue The decoded value to Return
     * @param uselessInt     A useless parameter purely to return the type integer
     *                       <p>
     * @return A HashMap if this components local attributes. Never null
     */
    Integer getAttribute(String attributeValue, Integer uselessInt);

    /**
     * Gets this list of decoded attribute values
     * <p>
     *
     * @param attributeValue The decoded value to Return
     * @param uselessInt     A useless parameter purely to return the type Boolean
     *                       <p>
     * @return A HashMap if this components local attributes. Never null
     */
    Boolean getAttribute(String attributeValue, Boolean uselessInt);

    /**
     * Gets this list of local attribute values
     * <p>
     *
     * @param attributeValue The Valid Local Attribute to Return
     * @param uselessInt     A useless parameter purely to return the type integer
     *                       <p>
     * @return A HashMap if this components local attributes. Never null
     */
    Integer getAttribute(A attributeValue, Integer uselessInt);

    /**
     * Gets this list of local attribute values
     * <p>
     *
     * @param attributeValue The Valid Local Attribute to Return
     * @param uselessInt     A useless parameter purely to return the type Boolean
     *                       <p>
     * @return A HashMap if this components local attributes. Never null
     */
    Boolean getAttribute(A attributeValue, Boolean uselessInt);

    /**
     * Returns the component's configured attributes.
     *
     * @return the mutable map of attribute names to configured values
     */
    Map<String, String> getAttributes();

    /**
     * Returns attributes that take precedence during rendering.
     *
     * @return the mutable map of explicit overrides by attribute name
     */
    Map<String, String> getOverrideAttributes();
}
