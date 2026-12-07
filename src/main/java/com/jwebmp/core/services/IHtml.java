package com.jwebmp.core.services;

import com.jwebmp.core.base.client.Browsers;
import com.jwebmp.core.base.client.HTMLVersions;
import com.jwebmp.core.base.html.interfaces.children.BodyChildren;
import com.jwebmp.core.base.html.interfaces.children.HeadChildren;
import com.jwebmp.core.base.html.interfaces.children.HtmlChildren;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.DevelopmentEnvironments;

public interface IHtml<C extends HtmlChildren, J extends IComponentHierarchyBase<C, J>> {
    /**
     * Returns the document's body component.
     *
     * @return the body component, which Core creates on first access when unset
     * @see <a href="https://html.spec.whatwg.org/multipage/sections.html#the-body-element">HTML body element</a>
     */
    IComponentHierarchyBase<BodyChildren, ?> getBody();

    /**
     * Returns the browser configured for markup rendering.
     *
     * @return the configured browser, defaulting to {@link Browsers#Firefox19} in Core
     */
    Browsers getBrowser();

    /**
     * Sets the browser used to select the rendered document type.
     *
     * @param browser the target browser, or {@code null} to use the default on the next lookup in Core
     * @return this HTML component
     */
    J setBrowser(Browsers browser);

    /**
     * Returns the HTML version chosen at construction.
     *
     * @return the version associated with the browser supplied at construction in Core
     */
    HTMLVersions getHtmlVersion();

    /**
     * Returns the configured environment for this document.
     *
     * @return the environment setting, initially {@link DevelopmentEnvironments#Development} in Core
     */
    DevelopmentEnvironments getRunningEnvironment();

    /**
     * Sets the environment for this document.
     *
     * @param runningEnvironmentSetting the environment to store, which may be {@code null} in Core
     * @return this HTML component
     */
    J setRunningEnvironment(DevelopmentEnvironments runningEnvironmentSetting);

    /**
     * Returns the document's metadata container.
     *
     * @return the head component, which Core creates when unset
     * @see <a href="https://html.spec.whatwg.org/multipage/semantics.html#the-head-element">HTML head element</a>
     */
    IComponentHierarchyBase<HeadChildren, ?> getHead();

    /**
     * Replaces the document's body component.
     *
     * @param body the new body, or {@code null} to have Core create a default body on the next lookup
     * @return this HTML component
     * @throws ClassCastException in Core if a non-null argument is not a Core body component
     */
    J setBody(IBody<?, ?> body);

    /**
     * Replaces the document's metadata container.
     *
     * @param head the new head, or {@code null} to have Core create a default head on the next lookup
     * @return this HTML component
     * @throws ClassCastException in Core if a non-null argument is not a Core head component
     */
    J setHead(IHead head);
}
