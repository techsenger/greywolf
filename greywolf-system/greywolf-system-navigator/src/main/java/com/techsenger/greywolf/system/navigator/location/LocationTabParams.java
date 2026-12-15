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

package com.techsenger.greywolf.system.navigator.location;

import com.techsenger.greywolf.core.AppShellContextAccess;
import com.techsenger.shellfx.core.tab.TabParams;

/**
 *
 * @author Pavel Castornii
 */
public class LocationTabParams extends TabParams {

    private final LocationMode mode;

    private final AppShellContextAccess contextAccess;

    /**
     * Creates params.
     *
     * @param mode the mode of the tab
     * @param contextAccess the access to the context of the shell, whose settings, texts and registry of the storages
     *     the tab and its components use
     */
    public LocationTabParams(AppShellContextAccess contextAccess, LocationMode mode) {
        super(null);
        this.mode = mode;
        this.contextAccess = contextAccess;
    }

    public LocationMode getMode() {
        return mode;
    }

    public AppShellContextAccess getContextAccess() {
        return contextAccess;
    }
}
