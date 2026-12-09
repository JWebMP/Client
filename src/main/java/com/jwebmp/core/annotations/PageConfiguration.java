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
package com.jwebmp.core.annotations;

import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

import java.lang.annotation.*;

/**
 * @author GedMarc
 * @since 05 Apr 2017
 */
@Target({ElementType.TYPE, ElementType.TYPE_USE})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@Documented
public @interface PageConfiguration {
    /**
     * Specifies the URL that this page serves
     *
     * @return
     */
    String url() default StaticStrings.STRING_FORWARD_SLASH;

    /**
     * Specifies the type this page serves (best to leave it alone - or only use one page for error types etc)
     *
     * @return
     */
    PageTypes type() default PageTypes.Default;

    /**
     * If this configuration should be ignored on deployed
     *
     * @return
     */
    boolean ignore() default false;
}
