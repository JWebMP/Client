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

package com.jwebmp.core.htmlbuilder.css.enumarations;

/**
 * Defines a specific CSS Type
 *
 * @author GedMarc
 */
public enum CSSTypes {
    /**
     * Specifies don't render any additional details
     */
    None(1.0, "", CSSTypePosition.After),
    /**
     * Formats the CSS for a link object.
     */
    Link(1.0, ":link", CSSTypePosition.After),
    /**
     * Formats the CSS for a link object.
     */
    Visited(1.0, ":visited", CSSTypePosition.After),
    /**
     * Formats the CSS for a link object.
     */
    Active(1.0, ":active", CSSTypePosition.After),
    /**
     * Formats the CSS for a link object.
     */
    Hover(1.0, ":hover", CSSTypePosition.After),
    /**
     * The first letter of anything
     */
    First_Letter(1.0, "::first-letter", CSSTypePosition.After),
    /**
     * The first line of anything
     */
    First_Line(1.0, "::first-line", CSSTypePosition.After),
    /**
     * Everything
     */
    Asterix(2.0, "*", CSSTypePosition.Before),
    /**
     * ::after p::after Insert something after the content of each p element
     */
    After(2.0, "::after", CSSTypePosition.After),
    /**
     * ::before p::before Insert something before the content of each p element
     */
    Before(2.0, "::before", CSSTypePosition.After),
    /**
     * :first-child p:first-child Selects every p element that is the first child of its parent
     */
    First_Child(2.0, ":first-child", CSSTypePosition.After),
    /**
     * :focus input:focus Selects the input element which has focus
     */
    Focus(2.0, "*", CSSTypePosition.After);
    private final SelectorMetadata selector;

    /**
     * Constructs a new CSS Render Type
     *
     * @param cssVersion
     * 		The version the CSS Render type works on
     * @param cssName
     * 		The physical display name of the selector
     * @param cssPosition
     * 		Where to place the type
     */
    CSSTypes(double cssVersion, String cssName, CSSTypePosition cssPosition) {
        selector = new SelectorMetadata(cssVersion, cssName, cssPosition);
    }

    /**
     * Returns the CSS version metadata stored on this selector type.
     *
     * @return the configured version number
     */
    public double getCssVersion() {
        return selector.version;
    }

    /**
     * Changes the CSS version metadata on this selector type.
     *
     * @param cssVersion the replacement version number
     */
    public void setCssVersion(double cssVersion) {
        selector.version = cssVersion;
    }

    /**
     * Returns the CSS representation stored on this selector type.
     *
     * @return the configured selector text
     */
    public String getCssName() {
        return selector.name;
    }

    /**
     * Replaces the CSS representation stored on this selector type.
     *
     * @param cssName the replacement selector text, which may be {@code null}
     */
    public void setCssName(String cssName) {
        selector.name = cssName;
    }

    /**
     * Returns the placement rule for this selector type.
     *
     * @return the position used to place the item in the selector chain
     */
    public CSSTypePosition getCssPosition() {
        return selector.position;
    }
}
