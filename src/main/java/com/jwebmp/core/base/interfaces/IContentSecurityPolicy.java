package com.jwebmp.core.base.interfaces;

import java.util.*;

/**
 * Access to the directive values collected by a Content Security Policy implementation.
 *
 * @param <J> the concrete policy type used by fluent methods
 * @see <a href="https://www.w3.org/TR/CSP3/#directives">CSP directives</a>
 */
public interface IContentSecurityPolicy<J extends IContentSecurityPolicy<J>> {

    J registerSelf();

    /**
     * @return the configured {@code default-src} entries for fallback sources for fetch directives
     */
    Set<String> getDefaultSrc();

    /**
     * @return the configured {@code script-src} entries for permitted script sources
     */
    Set<String> getScriptSrc();

    /**
     * @return the configured {@code style-src} entries for permitted stylesheet sources
     */
    Set<String> getStyleSrc();

    /**
     * @return the configured {@code img-src} entries for permitted image sources
     */
    Set<String> getImgSrc();

    /**
     * @return the configured {@code connect-src} entries for permitted connection endpoints
     */
    Set<String> getConnectSrc();

    /**
     * @return the configured {@code font-src} entries for permitted font sources
     */
    Set<String> getFontSrc();

    /**
     * @return the configured {@code object-src} entries for permitted embedded object sources
     */
    Set<String> getObjectSrc();

    /**
     * @return the configured {@code media-src} entries for permitted audio and video sources
     */
    Set<String> getMediaSrc();

    /**
     * @return the configured {@code frame-src} entries for permitted sources of nested browsing contexts
     */
    Set<String> getFrameSrc();

    /**
     * @return the configured {@code sandbox} entries for sandbox exceptions
     */
    Set<String> getSandbox();

    /**
     * @return the configured legacy violation-reporting destinations
     */
    Set<String> getReportUi();

    /**
     * @return the configured {@code child-src} entries for permitted child browsing context and worker sources
     */
    Set<String> getChildSrc();

    /**
     * @return the configured {@code form-action} entries for permitted form submission destinations
     */
    Set<String> getFormAction();

    /**
     * @return the configured {@code frame-ancestors} entries for permitted embedding ancestors
     */
    Set<String> getFrameAncestors();
}
