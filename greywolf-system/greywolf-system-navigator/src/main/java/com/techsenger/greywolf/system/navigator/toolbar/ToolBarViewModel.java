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

import com.techsenger.greywolf.core.panels.AbstractPanelToolBarViewModel;
import com.techsenger.shellfx.core.settings.ShellSettings;
import com.techsenger.shellfx.storage.base.StorageFile;
import com.techsenger.shellfx.storage.base.registries.FileStorageRegistry;

/**
 *
 * @author Pavel Castornii
 */
public final class ToolBarViewModel extends AbstractPanelToolBarViewModel<ToolBarComposer> implements ToolBarPort {

    private final FileStorageRegistry storageRegistry;

    private final ShellSettings settings;

    public ToolBarViewModel(ToolBarParams params) {
        super(params);
        this.storageRegistry = params.getStorageRegistry();
        this.settings = params.getSettings();
    }

    @Override
    public ToolBarPort.ComposerAccess getComposerAccess() {
        return getComposer();
    }

    @Override
    protected ToolBarParams getParams() {
        return (ToolBarParams) super.getParams();
    }

    FileStorageRegistry getStorageRegistry() {
        return storageRegistry;
    }

    ShellSettings getSettings() {
        return settings;
    }

    StorageFile getInitialDirectory() {
        return getParams().getInitialDirectory();
    }
}
