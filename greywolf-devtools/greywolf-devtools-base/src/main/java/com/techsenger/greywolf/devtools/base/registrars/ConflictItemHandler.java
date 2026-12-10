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
import com.techsenger.greywolf.storage.ui.transfer.ConflictDialogConfig;
import com.techsenger.greywolf.storage.ui.transfer.ConflictDialogParams;
import com.techsenger.greywolf.storage.ui.transfer.ConflictDialogPort;
import com.techsenger.shellfx.storage.base.UriUtils;
import javafx.event.ActionEvent;

/**
 * Opens {@code ConflictDialog} nested directly in the shell window, outside its normal folder-tab trigger, for
 * styling/layout work; shown a fabricated conflict since it needs no real one to display.
 *
 * @author Pavel Castornii
 */
public class ConflictItemHandler extends AbstractAppHandler<ActionEvent> {

    public ConflictItemHandler(GreyWolfApp app) {
        super(app);
    }

    @Override
    public void handle(ActionEvent event) {
        var app = getApp();
        var config = app.getConfigManager().getOrCreateConfig(ConflictDialogConfig.class,
                ConflictDialogConfig::new);
        var params = new ConflictDialogParams(config, app.getSettings());
        var view = AppStorageComponentFactory.createConflictDialog(app.getStylesheetRegistry(), params);
        var viewModel = view.getViewModel();
        app.getShell().getComposer().addDialog(view);
        ConflictDialogPort dialog = viewModel;
        var storage = app.getFileStorageRegistry().getPrimaryStorage().orElseThrow();
        // Long enough to force the readonly path field to scroll past its start, verifying it lands on the end.
        var targetUri = UriUtils.resolvePath(storage.getUri(),
                "very/deeply/nested/example/directory/structure/for/testing/the/path/field/scrolling/to/its/"
                        + "very/end/example-file-with-a-rather-long-name.txt", false);
        dialog.setFilePath(targetUri.toString());
        viewModel.setVisible(true);
    }
}
