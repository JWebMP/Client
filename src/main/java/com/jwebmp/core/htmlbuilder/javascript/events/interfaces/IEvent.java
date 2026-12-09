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

package com.jwebmp.core.htmlbuilder.javascript.events.interfaces;

import com.jwebmp.core.base.ajax.*;
import com.jwebmp.core.base.html.interfaces.*;
import com.jwebmp.core.base.html.interfaces.events.*;
import com.jwebmp.core.base.servlets.interfaces.*;
import io.smallrye.mutiny.Uni;

/**
 * The interface denoting an event type
 * <p>
 *
 * @author GedMarc
 */
public interface IEvent<F extends GlobalFeatures, J extends IEvent<F, J>> extends IFeature<F, J>, GlobalEvents<J> {
    /**
     * The method that is fired on call
     *
     * @param call     The component that made the call
     * @param response The Response Object Being Returned
     * @return
     */
    Uni<Void> fireEvent(AjaxCall<?> call, AjaxResponse<?> response);
}
