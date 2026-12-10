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

package com.techsenger.greywolf.core;

import com.techsenger.greywolf.core.config.LayerConfigManager;
import com.techsenger.greywolf.core.internal.GreyWolfAppImpl;
import com.techsenger.weaverbird.core.api.FrameworkContext;

/**
 *
 * @author Pavel Castornii
 */
public interface GreyWolfApp extends AppShellContext {

    static GreyWolfApp getInstance(FrameworkContext context) {
        return GreyWolfAppImpl.getInstance(context);
    }

    AppShellView getShell();

    @Override
    LayerConfigManager getConfigManager();
}
