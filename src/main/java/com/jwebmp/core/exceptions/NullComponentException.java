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
package com.jwebmp.core.exceptions;

/**
 * Exception thrown when a component cannot be null
 *
 * @author GedMarc
 * @since 29 Jul 2016
 */
public class NullComponentException extends RuntimeException {

    /**
     * Exception thrown when a component cannot be null
     */
    public NullComponentException() {}

    /**
     * Exception thrown when a component cannot be null
     *
     * @param message
     * 		a message for the exception
     */
    public NullComponentException(String message) {
        super(message);
    }

    /**
     * Exception thrown when a component cannot be null
     *
     * @param message
     * 		A message for the exception
     * @param cause
     * 		the exception
     */
    public NullComponentException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Exception thrown when a component cannot be null
     *
     * @param cause
     * 		the exception that caused this
     */
    public NullComponentException(Throwable cause) {
        super(cause);
    }

    /**
     * Exception thrown when a component cannot be null
     *
     * @param message
     * 		The message for the exception
     * @param cause
     * 		the exception that caused it
     * @param enableSuppression
     * 		enable suppression
     * @param writableStackTrace
     * 		make the stack trace writable
     */
    public NullComponentException(
            String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
