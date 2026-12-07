package com.jwebmp.core.services;

import com.jwebmp.core.base.html.interfaces.children.BodyFeatures;

public interface IBody<F extends BodyFeatures, J extends IBody<F, J>> {
    /**
     * Applies full-width and full-height styling to the body and its page in Core, with zero margins.
     *
     * @return this body
     */
    J setFullScreen();

    /**
     * Returns the stored script-rendering status.
     *
     * @return {@code true} if scripts are marked rendered, initially {@code false} in Core
     */
    boolean isRenderedScripts();

    /**
     * Records whether the body scripts have been rendered.
     *
     * @param renderedScripts {@code true} to mark the scripts rendered, or {@code false} to clear the marker
     * @return this body
     */
    J setRenderedScripts(boolean renderedScripts);
}
