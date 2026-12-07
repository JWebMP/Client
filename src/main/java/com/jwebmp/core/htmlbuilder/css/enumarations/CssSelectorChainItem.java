package com.jwebmp.core.htmlbuilder.css.enumarations;

/**
 * Defines a specific CSS Type
 *
 * @author GedMarc
 */
public enum CssSelectorChainItem {
    /**
     * element element div p Selects all p elements where the parent is a div element
     */
    Parent(2.0, ">", CSSTypePosition.Middle),
    /**
     * [attribute] [target] Selects all elements with a target attribute
     */
    Attribute(2.0, "[]", CSSTypePosition.Wrap),
    /**
     * [attribute=value] [target=_blank] Selects all elements with target="_blank"
     */
    AttributeEquals(2.0, "=", CSSTypePosition.Middle),
    /**
     * [attribute~=value] [title~=flower] Selects all elements with a title attribute containing the word "flower"
     */
    AttributeContaining(2.0, "~=", CSSTypePosition.Middle),
    /**
     * [attribute|=value] [lang|=en] Selects all elements with a lang attribute value starting with "en"
     */
    AttributeStartsWith(2.0, "|=", CSSTypePosition.Middle),
    ;

    /**
     * Where to place the position
     */
    private final CSSTypePosition cssPosition;
    /**
     * The physical version of this CSS
     */
    private double cssVersion;
    /**
     * The name to represent
     */
    private String cssName;

    CssSelectorChainItem(double cssVersion, String cssName, CSSTypePosition cssPosition) {
        this.cssVersion = cssVersion;
        this.cssName = cssName;
        this.cssPosition = cssPosition;
    }

    /**
     * Returns the CSS version metadata stored on this selector chain item.
     *
     * @return the configured version number
     */
    public double getCssVersion() {
        return cssVersion;
    }

    /**
     * Changes the CSS version metadata on this selector chain item.
     *
     * @param cssVersion the replacement version number
     */
    public void setCssVersion(double cssVersion) {
        this.cssVersion = cssVersion;
    }

    /**
     * Returns the CSS representation stored on this selector chain item.
     *
     * @return the configured selector text
     */
    public String getCssName() {
        return cssName;
    }

    /**
     * Replaces the CSS representation stored on this selector chain item.
     *
     * @param cssName the replacement selector text, which may be {@code null}
     */
    public void setCssName(String cssName) {
        this.cssName = cssName;
    }

    /**
     * Returns the placement rule for this selector chain item.
     *
     * @return the position used to place the item in the selector chain
     */
    public CSSTypePosition getCssPosition() {
        return cssPosition;
    }
}
