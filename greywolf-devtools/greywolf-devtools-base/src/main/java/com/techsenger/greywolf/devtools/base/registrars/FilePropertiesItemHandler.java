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

package com.techsenger.greywolf.devtools.base.registrars;

import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.registrar.AbstractAppHandler;
import com.techsenger.greywolf.storage.ui.AppStorageComponentFactory;
import com.techsenger.greywolf.storage.ui.properties.FilePropertiesDialogConfig;
import com.techsenger.greywolf.storage.ui.properties.FilePropertiesDialogParams;
import com.techsenger.shellfx.core.dialog.DialogPort;
import com.techsenger.shellfx.storage.base.FileEntryType;
import com.techsenger.shellfx.storage.base.UriUtils;
import javafx.event.ActionEvent;

/**
 * Opens {@code FilePropertiesDialog} nested directly in the shell window, outside its normal folder-tab trigger, for
 * styling/layout work; shown a fabricated file since it needs no real one to display.
 *
 * @author Pavel Castornii
 */
public class FilePropertiesItemHandler extends AbstractAppHandler<ActionEvent> {

    public FilePropertiesItemHandler(GreyWolfApp app) {
        super(app);
    }

    @Override
    public void handle(ActionEvent event) {
        var app = getApp();
        var config = app.getConfigManager().getOrCreateConfig(FilePropertiesDialogConfig.class,
                FilePropertiesDialogConfig::new);
        var storage = app.getFileStorageRegistry().getPrimaryStorage().orElseThrow();
        var file = storage.createVirtual(UriUtils.resolvePath(storage.getUri(), "dummy-file.txt", false),
                FileEntryType.FILE, "dummy-file.txt");
        var params = new FilePropertiesDialogParams(config, app, file);
        var view = AppStorageComponentFactory.createFilePropertiesDialog(app.getStylesheetRegistry(), params);
        app.getShell().getComposer().addDialog(view);
        DialogPort port = view.getViewModel();
        port.setVisible(true);
    }
}
