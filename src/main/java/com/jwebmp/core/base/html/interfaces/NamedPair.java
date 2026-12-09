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
 * @param <S>
 * 		The Left Field Type
 * @param <T>
 * 		The Right Field Typ
 * 		Denotes a named pair
 *
 * @author MMagon
 * @version 1.0
 * @since 2014/12/09
 */
public interface NamedPair<S, T> {
    /**
     * Returns the first value of the pair.
     *
     * @return the left value, which may be {@code null}
     */
    S getLeft();

    /**
     * Returns the second value of the pair.
     *
     * @return the right value, which may be {@code null}
     */
    T getRight();
}
