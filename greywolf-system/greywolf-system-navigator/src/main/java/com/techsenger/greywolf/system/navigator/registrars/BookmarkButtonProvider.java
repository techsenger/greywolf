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

package com.techsenger.greywolf.system.navigator.registrars;

import atlantafx.base.theme.Styles;
import com.techsenger.annotations.Nullable;
import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.system.navigator.i18n.AppNavigatorBundle;
import com.techsenger.greywolf.system.navigator.toolbar.ToolBarView;
import com.techsenger.shellfx.base.i18n.I18nUtils;
import com.techsenger.shellfx.core.registries.SimpleControlProvider;
import com.techsenger.shellfx.core.window.WindowType;
import com.techsenger.shellfx.material.UiExecutor;
import com.techsenger.shellfx.material.icon.FontIconView;
import com.techsenger.shellfx.material.style.StyleClasses;
import com.techsenger.shellfx.storage.base.FileOperations;
import com.techsenger.shellfx.storage.base.StorageFile;
import com.techsenger.shellfx.storage.base.StorageListener;
import com.techsenger.shellfx.storage.ui.bookmark.BookmarkSupport;
import com.techsenger.shellfx.storage.ui.bookmark.SimpleBookmarkDialogOpener;
import com.techsenger.shellfx.storage.ui.style.StorageIcons;
import javafx.beans.value.ChangeListener;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.Tooltip;

/**
 * Provides the toggle button that shows whether the current directory of the navigator is bookmarked. It bookmarks
 * the directory, asking the user for the group and the name, or opens the editing of its bookmarks.
 *
 * @author Pavel Castornii
 */
final class BookmarkButtonProvider extends SimpleControlProvider<ToolBarView, ToggleButton> {

    private final GreyWolfApp app;

    private final StorageListener bookmarkListener = (uri, operation, operationType) -> {
        if (operation != FileOperations.LIST) {
            UiExecutor.execute(this::updateState);
        }
    };

    private final ChangeListener<StorageFile> directoryListener = (ov, oldV, newV) -> updateState();

    private @Nullable ToolBarView view;

    private @Nullable BookmarkSupport support;

    BookmarkButtonProvider(GreyWolfApp app) {
        this.app = app;
    }

    @Override
    public void initialize(ToolBarView view) {
        super.initialize(view);
        this.view = view;
        var opener = new SimpleBookmarkDialogOpener(app,
                dialog -> view.getComposer().getDialogContainer().addDialog(dialog));
        var bookmarkSupport = new BookmarkSupport(opener, app, WindowType.NESTED);
        this.support = bookmarkSupport;
        var button = new ToggleButton(null, new FontIconView(StorageIcons.BOOKMARK));
        button.getStyleClass().addAll(StyleClasses.SQUARE, Styles.FLAT);
        button.setOnAction(e -> {
            var dir = view.getComposer().getAreaPort().getDirectory();
            if (dir != null) {
                bookmarkSupport.toggle(dir);
            }
            // the state follows the bookmarks only: a cancelled dialog leaves the button as it was
            updateState();
        });
        setControl(button);
        app.getFileStorageRegistry().getBookmarkStorage().ifPresent(s -> s.addListener(bookmarkListener));
        view.getComposer().getAreaPort().directoryProperty().addListener(directoryListener);
        updateState();
    }

    @Override
    public void deinitialize(ToolBarView view) {
        app.getFileStorageRegistry().getBookmarkStorage().ifPresent(s -> s.removeListener(bookmarkListener));
        view.getComposer().getAreaPort().directoryProperty().removeListener(directoryListener);
        this.view = null;
        this.support = null;
        super.deinitialize(view);
    }

    /**
     * Shows whether the current directory can be bookmarked and whether it is bookmarked now. Does nothing once the
     * button is deinitialized, as a change of the bookmarks may still be on its way to the UI thread.
     */
    private void updateState() {
        var toolBar = this.view;
        var bookmarkSupport = this.support;
        if (toolBar == null || bookmarkSupport == null) {
            return;
        }
        var dir = toolBar.getComposer().getAreaPort().getDirectory();
        var bookmarkable = false;
        var bookmarked = false;
        if (dir != null && app.getFileStorageRegistry().getBookmarkStorage().isPresent()
                && BookmarkSupport.isBookmarkable(dir)) {
            bookmarkable = true;
            bookmarked = bookmarkSupport.isBookmarked(dir);
        }
        var button = getControl();
        button.setDisable(!bookmarkable);
        button.setSelected(bookmarked);
        button.setTooltip(new Tooltip(I18nUtils.getText(app.getBundleRegistry(), bookmarked
                ? AppNavigatorBundle.Registrars.REMOVE_BOOKMARK
                        : AppNavigatorBundle.Registrars.ADD_BOOKMARK)));
    }
}
