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

import com.techsenger.greywolf.core.GreyWolf;
import com.techsenger.greywolf.core.registrar.AbstractGreyWolfHandler;
import com.techsenger.shellfx.core.window.WindowType;
import com.techsenger.shellfx.storage.ui.bookmark.BookmarksDialogConfig;
import com.techsenger.shellfx.storage.ui.bookmark.BookmarksDialogParams;
import com.techsenger.shellfx.storage.ui.bookmark.BookmarksDialogView;
import com.techsenger.shellfx.storage.ui.bookmark.BookmarksDialogViewModel;
import javafx.event.ActionEvent;
import javafx.stage.Modality;

/**
 * Opens the modal dialog that edits the bookmarks of the user over the shell; does nothing if the application has
 * no bookmark storage.
 *
 * @author Pavel Castornii
 */
public class BookmarksItemHandler extends AbstractGreyWolfHandler<ActionEvent> {

    public BookmarksItemHandler(GreyWolf greyWolf) {
        super(greyWolf);
    }

    @Override
    public void handle(ActionEvent event) {
        var greyWolf = getGreyWolf();
        var storageRegistry = greyWolf.getFileStorageRegistry();
        if (storageRegistry.getBookmarkStorage().isEmpty()) {
            return;
        }
        var configManager = greyWolf.getConfigManager();
        var config = configManager.getOrCreateConfig(BookmarksDialogConfig.class, BookmarksDialogConfig::new);
        var params = new BookmarksDialogParams(config, WindowType.TOP_LEVEL, greyWolf.getSettings(), storageRegistry,
                configManager);
        var viewModel = new BookmarksDialogViewModel<>(params);
        var view = new BookmarksDialogView<>(viewModel, greyWolf);
        view.initialize();
        view.getWindow().initOwner(getShell().getWindow());
        view.getWindow().initModality(Modality.APPLICATION_MODAL);
        viewModel.setOnResult(buttonName -> viewModel.closeSafely());
        viewModel.setVisible(true);
    }
}
