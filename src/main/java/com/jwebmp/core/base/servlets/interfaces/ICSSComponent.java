package com.jwebmp.core.base.servlets.interfaces;

/**
 * A Marker for the Css Component type
 *
 * @param <J>
 */
public interface ICSSComponent<J extends ICSSComponent<J>> extends IComponent<J> {
    /**
     * Returns the identifier supplied by the CSS component.
     *
     * @return the component identifier used for CSS lookup or rendering
     */
    String getID();
}
