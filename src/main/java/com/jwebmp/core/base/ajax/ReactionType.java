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
package com.jwebmp.core.base.ajax;

/**
 * Reaction Types?
 *
 * @author GedMarc
 * @since 27 Apr 2016
 */
public enum ReactionType {
    /**
     * Displays a normal message using the System variables messages
     */
    MessageDisplay,
    /**
     * Displays a dialogue using the bootstrap dialog
     */
    DialogDisplay,
    /**
     * Navigates to a new page
     */
    RedirectUrl,
    /**
     * Creates a new window with the URL
     */
    PopoutUrl,
    /**
     * Refreshes the current page
     */
    RefreshPage,
    /**
     * Signals an event listener on a data component to trigger a data refresh
     */
    SignalDataTrigger,
    /**
     * Send the user back home
     */
    RedirectHome,
}
