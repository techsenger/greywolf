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

package com.techsenger.greywolf.storage.ui.properties;

import com.techsenger.greywolf.storage.ui.i18n.AppStorageUiBundle;
import com.techsenger.shellfx.storage.base.StorageFile;
import com.techsenger.greywolf.storage.ui.style.StorageUiIcons;
import com.techsenger.shellfx.base.i18n.I18nUtils;
import com.techsenger.shellfx.base.registries.BundleRegistry;
import com.techsenger.shellfx.core.close.CloseCheckResult;
import com.techsenger.shellfx.core.close.ClosePreparationResult;
import com.techsenger.shellfx.core.dialog.AbstractDialogViewModel;
import com.techsenger.shellfx.core.window.WindowComposer;
import java.util.function.Consumer;

/**
 *
 * @author Pavel Castornii
 */
public final class FilePropertiesDialogViewModel<C extends WindowComposer> extends AbstractDialogViewModel<C> {

    public FilePropertiesDialogViewModel(FilePropertiesDialogParams params) {
        super(params);
    }

    public BundleRegistry getBundleRegistry() {
        return getParams().getContextAccess().getBundleRegistry();
    }

    @Override
    public CloseCheckResult isReadyToClose() {
        return CloseCheckResult.READY;
    }

    @Override
    public void prepareToClose(Consumer<ClosePreparationResult> resultCallback) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public StorageFile getFile() {
        return getParams().getFile();
    }

    @Override
    protected FilePropertiesDialogParams getParams() {
        return (FilePropertiesDialogParams) super.getParams();
    }

    @Override
    protected void postInitialize() {
        super.postInitialize();
        setTitle(I18nUtils.getText(getBundleRegistry(), AppStorageUiBundle.Properties.TITLE));
        setIcon(StorageUiIcons.PROPERTIES);
        setResizable(true);
        setRightButtons(FilePropertiesDialogButtons.CLOSE);
    }
}
