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
package com.jwebmp.core.base.servlets.enumarations;

import java.util.Properties;

/**
 * Configures the global generation type
 *
 * @author mmagon
 * @version 1.0
 * @since 2013/11/20
 */
public enum DevelopmentEnvironments {
    /**
     * All commenting and everything
     */
    Local(null),
    /**
     * Lots of commenting
     */
    Sandbox(null),
    /**
     * Always pretty print HTML
     */
    Development,
    /**
     * Allows for pretty print of HTML
     */
    QA,
    /**
     * UI Test Environment
     */
    UITest,
    /**
     * PreProduction Environment
     */
    PreProduction,
    /**
     * Forces tiny HTML to be rendered
     */
    Production;

    private Properties environmentProperties;

    DevelopmentEnvironments() {
        environmentProperties = null;
    }

    /**
     * Constructs with a default properties set
     *
     * @param environmentProperties
     */
    DevelopmentEnvironments(Properties environmentProperties) {
        this.environmentProperties = environmentProperties;
    }

    /**
     * Returns the properties associated with this shared environment constant, creating an empty set on first
     *     access or after reset.
     *
     * @return the live properties for this environment
     */
    public Properties getEnvironmentProperties() {
        if (environmentProperties == null) {
            environmentProperties = new Properties();
        }
        return environmentProperties;
    }

    /**
     * Replaces the properties associated with this shared environment constant. The properties are retained by
     *     reference.
     *
     * @param environmentProperties the replacement properties, or {@code null} to reset them
     */
    @SuppressWarnings("unused")
    public void setEnvironmentProperties(Properties environmentProperties) {
        this.environmentProperties = environmentProperties;
    }
}
