/*
 * Copyright 2026 Pavel Castornii.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.techsenger.greywolf.storage.base.transfer;

/**
 * Thrown when a folder would be transferred into itself or one of its own subfolders.
 *
 * @author Pavel Castornii
 */
public class SelfTransferException extends IllegalArgumentException {

    private static final long serialVersionUID = 1L;

    private final String sourceName;

    SelfTransferException(String sourceName) {
        super("Can't transfer '" + sourceName + "' into itself or one of its own subfolders.");
        this.sourceName = sourceName;
    }

    public String getSourceName() {
        return sourceName;
    }
}
