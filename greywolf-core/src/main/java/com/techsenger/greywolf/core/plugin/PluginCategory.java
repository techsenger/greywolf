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

package com.techsenger.greywolf.core.plugin;

import com.techsenger.greywolf.core.i18n.AppCoreBundle;
import com.techsenger.shellfx.base.i18n.Multilingual;
import com.techsenger.shellfx.base.i18n.TextKey;

/**
 *
 * @author Pavel Castornii
 */
@SuppressWarnings("ImmutableEnumChecker")
public enum PluginCategory implements Multilingual {

    /**
     * Foundational environment tools, such as a navigator, terminal, process manager, resource monitor,
     * services, and environment variables.
     */
    SYSTEM(AppCoreBundle.Plugin.CATEGORY_SYSTEM),

    /**
     * File copying, archiving, comparison, search, splitting, directory comparison, indexing, organizing files
     * by type, bookmarked navigation, backup, deduplication, and disk usage.
     */
    TOOLS(AppCoreBundle.Plugin.CATEGORY_TOOLS),

    /**
     * Tools for viewing file contents without editing them.
     */
    VIEWERS(AppCoreBundle.Plugin.CATEGORY_VIEWERS),

    /**
     * Tools for editing file contents.
     */
    EDITORS(AppCoreBundle.Plugin.CATEGORY_EDITORS),

    /**
     * Network file system providers, such as Samba, FTP, SFTP, WebDAV, and cloud storage.
     */
    STORAGES(AppCoreBundle.Plugin.CATEGORY_STORAGES),

    /**
     * Tools for inspecting and debugging GreyWolf itself and the frameworks it is built on.
     */
    DEVTOOLS(AppCoreBundle.Plugin.CATEGORY_DEVTOOLS);

    private final TextKey textKey;

    PluginCategory(TextKey textKey) {
        this.textKey = textKey;
    }

    @Override
    public TextKey getTextKey() {
        return textKey;
    }
}
