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
package com.jwebmp.core.plugins;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Any specific component
 *
 * @author GedMarc
 * @since 19 Feb 2017
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ComponentInformation {

    /**
     * The name of the component
     *
     * @return
     */
    String name();

    /**
     * The description of the component
     *
     * @return
     */
    String description();

    /**
     * The URL of the component
     *
     * @return
     */
    String url() default "https://github.com/GedMarc/JWebMP";

    /**
     * The wiki url of the component
     *
     * @return
     */
    String wikiUrl() default "https://github.com/GedMarc/JWebMP/wiki";

    /**
     * The icon of the component
     *
     * @return
     */
    String icon() default "";
}
