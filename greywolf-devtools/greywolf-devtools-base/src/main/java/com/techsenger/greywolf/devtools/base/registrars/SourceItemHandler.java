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
import com.techsenger.greywolf.storage.ui.transfer.SourceDialogConfig;
import com.techsenger.greywolf.storage.ui.transfer.SourceDialogParams;
import com.techsenger.greywolf.storage.ui.transfer.SourceDialogPort;
import com.techsenger.greywolf.storage.ui.transfer.TransferOperationType;
import com.techsenger.shellfx.storage.base.FileEntryType;
import com.techsenger.shellfx.storage.base.UriUtils;
import java.util.stream.Stream;
import javafx.event.ActionEvent;

/**
 * Opens {@code SourceDialog} nested directly in the shell window, outside its normal folder-tab trigger,
 * for styling/layout work - the editable-target variant used by Dual Panels' Copy/Move-to-other-panel; shown
 * fabricated data since it needs no real marked files or target to display.
 *
 * @author Pavel Castornii
 */
public class SourceItemHandler extends AbstractAppHandler<ActionEvent> {

    public SourceItemHandler(GreyWolfApp app) {
        super(app);
    }

    @Override
    public void handle(ActionEvent event) {
        var app = getApp();
        var config = app.getConfigManager().getOrCreateConfig(SourceDialogConfig.class,
                SourceDialogConfig::new);
        var storage = app.getFileStorageRegistry().getPrimaryStorage().orElseThrow();
        var sourceFiles = Stream.of("dummy-file-1.txt", "dummy-file-2.txt", "dummy-file-3.txt")
                .map(name -> storage.createVirtual(
                        UriUtils.resolvePath(storage.getUri(), name, false), FileEntryType.FILE, name))
                .toList();
        var params = new SourceDialogParams(config, app.getSettings(), app.getConfigManager(),
                TransferOperationType.COPY, sourceFiles, storage.getRoot(),
                () -> app.getFileStorageRegistry().getAllStorages(), null);
        var view = AppStorageComponentFactory.createSourceDialog(app.getStylesheetRegistry(), params);
        app.getShell().getComposer().addDialog(view);
        SourceDialogPort port = view.getViewModel();
        port.setVisible(true);
    }
}
