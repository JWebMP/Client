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

import com.guicedee.client.services.IDefaultService;
import com.jwebmp.core.base.ajax.AjaxCall;
import com.jwebmp.core.base.ajax.AjaxResponse;

/**
 * Intercepts on the sites first call. Local Storage Session Storage and other items are not available
 *
 * @author GedMarc
 * @since 10 Apr 2017
 */
public interface SiteCallIntercepter<J extends SiteCallIntercepter<J>> extends IDefaultService<J> {
    void intercept(AjaxCall<?> call, AjaxResponse<?> response);
}
