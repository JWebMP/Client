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
package com.jwebmp.core.services;

import com.guicedee.client.services.IDefaultService;
import com.jwebmp.core.base.ajax.AjaxCall;
import com.jwebmp.core.base.ajax.AjaxResponse;
import com.jwebmp.core.base.client.Browsers;
import com.jwebmp.core.base.client.HTMLVersions;
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.interfaces.children.BodyChildren;
import com.jwebmp.core.base.html.interfaces.children.PageChildren;
import com.jwebmp.core.base.interfaces.IComponentHTMLAttributeBase;
import com.jwebmp.core.base.interfaces.IComponentHTMLBase;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.interfaces.IComponentStyleBase;
import com.jwebmp.core.base.references.CSSReference;
import com.jwebmp.core.base.references.JavascriptReference;
import com.jwebmp.core.base.servlets.enumarations.DevelopmentEnvironments;

/**
 * Defines a page for use with IPage
 *
 * @author GedMarc
 * @since Nov 21, 2016
 */
public interface IPage<J extends IPage<J> & IComponentHierarchyBase<PageChildren, J>>
        extends IDefaultService<J>,
                IComponentStyleBase<J>,
                IComponentHTMLAttributeBase<NoAttributes, J>,
                IHtml<PageChildren, J> {

    /**
     * {@inheritDoc}
     */
    DevelopmentEnvironments getRunningEnvironment();

    /**
     * Returns the document type that will be rendered with this HTML page real-time
     * <p>
     *
     * @return Document Type
     */
    @SuppressWarnings("unused")
    IComponentHTMLBase<?> getDocumentType();

    @SuppressWarnings("unused")
    AjaxResponse<?> onConnect(AjaxCall<?> call, AjaxResponse<?> response);

    /**
     * Returns the fields available for entry on this page
     *
     * @return The Page Fields object
     */
    // PageOptions<?> getOptions();

    /**
     * If the page is currently in mobile or smart tablet
     *
     * @return If the page is mobile or smart tablet
     */
    boolean isMobileOrSmartTablet();

    /**
     * Renders the pages HTML
     *
     * @param renderHtml If to render the html, just a place holder, must always render
     * @return The output HTML for this page
     */
    String toString(boolean renderHtml);

    /**
     * {@inheritDoc}
     */
    Browsers getBrowser();

    /**
     * {@inheritDoc}
     */
    J setBrowser(Browsers browser);

    /**
     * {@inheritDoc}
     */
    HTMLVersions getHtmlVersion();

    /**
     * {@inheritDoc}
     */
    IComponentHierarchyBase<BodyChildren, ?> getBody();

    J addCssReference(CSSReference cssReference);

    J addJavaScriptReference(JavascriptReference jsReference);
}
