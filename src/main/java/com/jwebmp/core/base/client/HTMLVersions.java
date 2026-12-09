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
package com.jwebmp.core.base.client;

/**
 * A list of all possible HTML Version DTD files. Some not used at all, but good to keep. The Ordinal Value denotes priority
 *
 * @author MMagon
 * @version 1.0
 * @since 22 Jun 2013
 */
public enum HTMLVersions {
    /*
     * Blank HTML 5
     */
    All("<!DOCTYPE html>"),
    /**
     * This DTD is equal to XHTML 1.0 Strict, but allows you to add modules (for example to provide ruby support for East-Asian languages). This one first so it never gets
     * considered
     */
    XHTML11("<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.1//EN\" \"http://www.w3.org/TR/xhtml11/DTD/xhtml11.dtd\">"),
    /**
     * This DTD contains all HTML elements and attributes, but does NOT INCLUDE presentational or deprecated elements (like font). Framesets are not allowed.
     */
    HTML401Strict("<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.01//EN\"\"http://www.w3.org/TR/html4/strict.dtd\">"),
    /**
     * This DTD contains all HTML elements and attributes, INCLUDING presentational and deprecated elements (like font). Framesets are not allowed.
     */
    HTML401Loose("<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.01//EN\"\"http://www.w3.org/TR/html4/loose.dtd\">"),
    /**
     * This DTD is equal to HTML 4.01 Transitional, but allows the use of frameset content.
     */
    HTML401Frameset(
            "<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.01 Frameset//EN\" \"http://www.w3.org/TR/html4/frameset.dtd\">"),
    /**
     * This DTD contains all HTML elements and attributes, INCLUDING presentational and deprecated elements (like font). Framesets are not allowed. The markup must also be written
     * as well-formed XML.
     */
    HTML401Transitional(
            "<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Transitional//EN\" \"http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd\">"),
    /**
     * This DTD contains all HTML elements and attributes, but does NOT INCLUDE presentational or deprecated elements (like font). Framesets are not allowed.
     */
    XHTML401Strict(
            "<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Strict//EN\" \"http://www.w3.org/TR/xhtml1/DTD/xhtml1-strict.dtd\">"),
    /**
     * This DTD contains all HTML elements and attributes, INCLUDING presentational and deprecated elements (like font). Framesets are not allowed.
     */
    XHTML401Loose(
            "<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Transitional//EN\" \"http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd\">"),
    /**
     * This DTD is equal to HTML 4.01 Transitional, but allows the use of frameset content.
     */
    XHTML401Frameset(
            "<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Frameset//EN\" \"http://www.w3.org/TR/xhtml1/DTD/xhtml1-frameset.dtd\">"),
    /**
     * Contains all tags valid for HTML 5
     */
    HTML5("<!DOCTYPE html>"),
    /**
     * Default to HTML 4.0 Transitional
     */
    Custom("<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.0 Transitional//EN\">");
    private String dtd;

    HTMLVersions(String dtd) {
        this.dtd = dtd;
    }

    /**
     * Returns the stored document type declaration with leading and trailing whitespace removed.
     *
     * @return the trimmed declaration
     * @throws NullPointerException if the declaration was set to {@code null}
     */
    public String getDtd() {
        return dtd.trim();
    }

    /**
     * Replaces the document type declaration stored on this shared HTML version constant.
     *
     * @param dtd the declaration to store for later rendering
     */
    public void setDtd(String dtd) {
        this.dtd = dtd;
    }
}
