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

/**
 * To prioritize sorted references into groups, very good for loading
 *
 * @author GedMarc
 * @since 16 Apr 2016
 */
public enum RequirementsPriority implements Comparable<RequirementsPriority> {
    /**
     * Loads it at the top (in the head)
     */
    Top_Shelf,
    /**
     * Run in First Group
     */
    First,
    /**
     * Run in Second Group
     */
    Second,
    /**
     * Run in Third Group
     */
    Third,
    /**
     * Run in Fourth Group
     */
    Fourth,
    /**
     * Run in Fifth Group
     */
    Fifth,
    /**
     * Somewhere in the middle, sorted, but who cares
     */
    DontCare,
    /**
     * Somewhere after the don't care section
     */
    Last,
    /**
     * The very last section. Usually at the end of the page, before or at the scripts section of body
     */
    VeryLast,
    /**
     * After all the dynamic scripts, just before body close tag
     */
    StoneLast;

    RequirementsPriority() {}
}
