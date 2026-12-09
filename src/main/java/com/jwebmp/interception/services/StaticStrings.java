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

package com.jwebmp.interception.services;

import java.io.Serializable;

/**
 * Default set of strings
 */
@SuppressWarnings("MissingFieldJavaDoc")
public interface StaticStrings extends Serializable {
    String REQUEST_SITE_HEADER_NAME = "jwsiteurl";

    String HTML_HEADER_JSON = "text/json";
    String HTML_HEADER_JAVASCRIPT = "application/javascript";
    String HTML_HEADER_CSS = "text/css";
    String HTML_HEADER_DEFAULT_CONTENT_TYPE = "text/html";

    String STRING_ANGULAR_EVENT_START = "jwCntrl.perform($event,";
    String STRING_ANGULAR_EVENT_START_SHORT = "perform($event,";

    String JAVASCRIPT_LOCATION = "/jwjs";
    String AJAX_SCRIPT_LOCATION = "/jwajax";
    String CSS_LOCATION = "/jwcss";
    String ANGULAR_DATA_LOCATION = "/jwad";
    String ANGULAR_SCRIPT_LOCATION = "/jwas";
    String JW_SCRIPT_LOCATION = "/jwscr";
    String DATA_LOCATION = "/jwdata";

    /**
     * A default regex to identify query parameters
     */
    String QUERY_PARAMETERS_REGEX = "(\\?.*)?";

    String NOT_WEB_SOCKETS = "(?!wssocket)";

    String SESSION_STORAGE_TAB_KEY = "sessionkey";
    String SESSION_STORAGE_PARAMETER_KEY = "sessionid";
    String LOCAL_STORAGE_PARAMETER_KEY = "jwamsmk";
    String LOCAL_STORAGE_VARIABLE_KEY = "jwCntrl.jw.localstorage";
    String SESSION_STORAGE_VARIABLE_KEY = "jwCntrl.jw.sessionstorage";
    String LocalStorageSessionAttributeKey = "LocalStorage";
    String SessionStorageSessionAttributeKey = "SessionStorage";

    String ACCESS_CONTROL_ALLOW_ORIGIN_HEADER_NAME = "Access-Control-Allow-Origin";
    String ACCESS_CONTROL_ALLOW_CREDENTIALS_HEADER_NAME = "Access-Control-Allow-Credentials";
    String ACCESS_CONTROL_ALLOW_METHODS_HEADER_NAME = "Access-Control-Allow-Methods";
    String ACCESS_CONTROL_ALLOW_HEADERS_HEADER_NAME = "Access-Control-Allow-Headers";

    String DEFAULT_DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";
    String STRING_SELECTED = "selected";
    /**
     * The &times; string
     */
    String HTML_TIMES = "&times;";
    /**
     * The &nbsp; string
     */
    String HTML_TAB = "&nbsp;";

    String HTML_AMPERSAND = "&amp;";
    /**
     * Default text for Latin
     */
    String ShortLatin = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Pellentesque eleifend...";
    /**
     * Default Medium text for Latin
     */
    String MediumLatin =
            "Lorem ipsum dolor sit amet, consectetur adipisicing elit. Libero laboriosam dolor perspiciatis omnis "
                    + "exercitationem. Beatae, officia pariatur? Est cum veniam excepturi. Maiores praesentium, porro voluptas"
                    + " dicta, "
                    + "debitis...";
}
