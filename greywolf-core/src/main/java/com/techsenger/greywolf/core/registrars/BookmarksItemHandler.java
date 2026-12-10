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

package com.techsenger.greywolf.core.registrars;

import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.registrar.AbstractAppHandler;
import com.techsenger.shellfx.core.window.WindowType;
import com.techsenger.shellfx.storage.ui.StorageComponentFactory;
import com.techsenger.shellfx.storage.ui.bookmark.BookmarksDialogConfig;
import com.techsenger.shellfx.storage.ui.bookmark.BookmarksDialogParams;
import com.techsenger.shellfx.storage.ui.bookmark.BookmarksDialogPort;
import javafx.event.ActionEvent;
import javafx.stage.Modality;

/**
 * Opens the modal dialog that edits the bookmarks of the user over the shell; does nothing if the application has
 * no bookmark storage.
 *
 * @author Pavel Castornii
 */
public class BookmarksItemHandler extends AbstractAppHandler<ActionEvent> {

    public BookmarksItemHandler(GreyWolfApp app) {
        super(app);
    }

    @Override
    public void handle(ActionEvent event) {
        var app = getApp();
        var storageRegistry = app.getFileStorageRegistry();
        if (storageRegistry.getBookmarkStorage().isEmpty()) {
            return;
        }
        var configManager = app.getConfigManager();
        var config = configManager.getOrCreateConfig(BookmarksDialogConfig.class, BookmarksDialogConfig::new);
        var params = new BookmarksDialogParams(config, WindowType.TOP_LEVEL, app.getSettings(), storageRegistry,
                configManager);
        var view = StorageComponentFactory.createBookmarksDialog(app, params);
        view.getWindow().initOwner(getShell().getWindow());
        view.getWindow().initModality(Modality.APPLICATION_MODAL);
        BookmarksDialogPort port = view.getViewModel();
        port.setOnResult(buttonName -> port.closeSafely());
        port.setVisible(true);
    }
}
