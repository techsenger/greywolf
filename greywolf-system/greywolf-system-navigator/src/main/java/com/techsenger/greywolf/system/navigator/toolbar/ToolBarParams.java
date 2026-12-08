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

package com.techsenger.greywolf.system.navigator.toolbar;

import com.techsenger.shellfx.core.area.AreaParams;
import com.techsenger.shellfx.core.settings.ShellSettings;
import com.techsenger.shellfx.storage.base.StorageFile;
import com.techsenger.shellfx.storage.base.registries.FileStorageRegistry;

/**
 *
 * @author Pavel Castornii
 */
public class ToolBarParams extends AreaParams {

    private final FileStorageRegistry storageRegistry;

    private final ShellSettings settings;

    private final StorageFile initialDirectory;

    /**
     * Creates params.
     *
     * @param storageRegistry the registry whose storages the location bar offers
     * @param settings the settings of the shell
     * @param initialDirectory the directory the location bar shows before the area has read it
     */
    public ToolBarParams(FileStorageRegistry storageRegistry, ShellSettings settings, StorageFile initialDirectory) {
        super(null);
        this.storageRegistry = storageRegistry;
        this.settings = settings;
        this.initialDirectory = initialDirectory;
    }

    public FileStorageRegistry getStorageRegistry() {
        return storageRegistry;
    }

    public ShellSettings getSettings() {
        return settings;
    }

    public StorageFile getInitialDirectory() {
        return initialDirectory;
    }
}
