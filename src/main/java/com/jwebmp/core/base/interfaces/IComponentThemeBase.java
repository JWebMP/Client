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
package com.jwebmp.core.base.interfaces;

import com.jwebmp.core.base.references.*;
import com.jwebmp.core.htmlbuilder.css.themes.*;

import java.util.*;

/**
 * @author GedMarc
 * @since Sep 26, 2016
 */
public interface IComponentThemeBase<J extends IComponentThemeBase<J>> {
    /**
     * Returns stylesheets required by the component and its active themes.
     *
     * @return the stylesheet dependency set, including theme stylesheets
     */
    Set<CSSReference> getCssReferencesAll();

    /**
     * Returns scripts required by the component and its active themes.
     *
     * @return the script dependency set, including theme scripts
     */
    Set<JavascriptReference> getJavascriptReferencesAll();

    /**
     * Returns the parents theme or the applied theme
     * <p>
     *
     * @return The theme
     */
    Set<Theme> getThemes();
}
