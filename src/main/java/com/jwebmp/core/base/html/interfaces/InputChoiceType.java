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

package com.jwebmp.core.base.html.interfaces;

/**
 * An input type that designates a choice - checkbox/radio
 */
@FunctionalInterface
public interface InputChoiceType<J> {

    /**
     * Sets the initial checked state of the choice input.
     *
     * @param checked {@code true} to mark the input checked or {@code false} to clear it
     * @return this choice input
     */
    J setChecked(boolean checked);
}
