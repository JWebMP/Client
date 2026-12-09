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
package com.jwebmp.core.base.servlets.interfaces;

import com.jwebmp.core.base.html.interfaces.*;
import com.jwebmp.core.base.interfaces.*;

/**
 * Specifies a feature that can be added to a component A feature is a client side script that runs. Essentially is JavaScript commands that get added to a system.
 *
 * @author GedMarc
 * @version 1.8
 * 		<p>
 * 		1.0 - Initial Creation 1.2 Added minified support 1.3 CSS file additional support
 * @since 2011/05/03
 */
public interface IFeature<F extends GlobalFeatures, J extends IFeature<F, J>>
        extends GlobalFeatures, IComponentFeatureBase<F, J> {}
