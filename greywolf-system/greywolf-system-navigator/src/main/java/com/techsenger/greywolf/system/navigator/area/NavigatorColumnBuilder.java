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

package com.techsenger.greywolf.system.navigator.area;

import com.techsenger.greywolf.system.navigator.NavigatorFileColumns;
import com.techsenger.greywolf.system.navigator.i18n.AppNavigatorBundle;
import com.techsenger.shellfx.base.i18n.I18nUtils;
import com.techsenger.shellfx.base.registries.BundleRegistry;
import com.techsenger.shellfx.storage.base.StorageFile;
import com.techsenger.shellfx.storage.ui.style.FileLabels;
import com.techsenger.shellfx.material.icon.FontIconView;
import com.techsenger.shellfx.material.table.NamedTableColumn;
import com.techsenger.shellfx.material.table.TextFieldTableCell;
import com.techsenger.shellfx.storage.ui.DecorationCellUtils;
import com.techsenger.shellfx.storage.ui.FileCellUpdater;
import com.techsenger.shellfx.storage.ui.FileColumnBuilder;
import com.techsenger.shellfx.storage.ui.FileColumns;
import com.techsenger.shellfx.storage.ui.FileStringConverter;
import com.techsenger.shellfx.storage.ui.i18n.StorageUiBundle;
import com.techsenger.shellfx.storage.ui.style.FileDecorator;
import java.util.Comparator;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.scene.control.TableCell;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;

/**
 *
 * @author Pavel Castornii
 */
final class NavigatorColumnBuilder extends FileColumnBuilder {

    private final BundleRegistry bundleRegistry;

    private static String getDisplayName(StorageFile file) {
        if (file.isParentEntry()) {
            return "..";
        }
        return file.getName();
    }

    NavigatorColumnBuilder(Font font, FileDecorator decorator, BundleRegistry bundleRegistry) {
        super(font, decorator, bundleRegistry);
        this.bundleRegistry = bundleRegistry;
    }

    @Override
    public NamedTableColumn<StorageFile, StorageFile> buildNameColumn() {
        var nameColumn = new NamedTableColumn<StorageFile, StorageFile>(FileColumns.NAME,
                I18nUtils.getText(bundleRegistry, StorageUiBundle.NAME_COLUMN));
        nameColumn.setCellValueFactory(data -> new ReadOnlyObjectWrapper<StorageFile>(data.getValue()));
        var converter = new FileStringConverter();
        nameColumn.setCellFactory(col -> new TextFieldTableCell<StorageFile, StorageFile>(converter) {

            private final FontIconView iconView = new FontIconView();

            private final FileCellUpdater updater = new FileCellUpdater(file ->
                    DecorationCellUtils.updateDecoration(this, iconView, getDecorator().getDecoration(file)));

            @Override
            public void updateItem(StorageFile file, boolean empty) {
                super.updateItem(file, empty);
                if (file == null || empty) {
                    updater.unobserve();
                    DecorationCellUtils.updateStyles(this, iconView, null);
                    setGraphic(null);
                    setText(null);
                } else {
                    getDecorator().decorate(file);
                    updater.observe(file, getDecorator()::decorationValue);
                    setGraphic(iconView);
                    setText(getDisplayName(file));
                }
            }

            @Override
            protected HBox buildEditGraphic() {
                return new HBox(iconView, getTextField());
            }

            @Override
            protected void updateDisplay() {
                var file = getItem();
                if (file != null) {
                    setGraphic(iconView);
                    setText(getDisplayName(file));
                }
            }
        });
        nameColumn.setComparator(Comparator.comparing(StorageFile::getName, String.CASE_INSENSITIVE_ORDER));
        return nameColumn;
    }

    public NamedTableColumn<StorageFile, StorageFile> buildTypeColumn() {
        var typeColumn = new NamedTableColumn<StorageFile, StorageFile>(NavigatorFileColumns.TYPE,
                I18nUtils.getText(bundleRegistry, AppNavigatorBundle.TYPE_COLUMN));
        typeColumn.setCellValueFactory(data -> new ReadOnlyObjectWrapper<StorageFile>(data.getValue()));
        typeColumn.setCellFactory(callBack -> new TableCell<StorageFile, StorageFile>() {

                private final FileCellUpdater updater = new FileCellUpdater(file -> {
                    DecorationCellUtils.updateDecoration(this, null, getDecorator().getDecoration(file));
                    setText(FileLabels.ofEntryOrFileType(bundleRegistry, file));
                });

                @Override
                protected void updateItem(StorageFile file, boolean empty) {
                    super.updateItem(file, empty);
                    if (file == null || empty) {
                        updater.unobserve();
                        DecorationCellUtils.updateStyles(this, null, null);
                        setText(null);
                    } else {
                        getDecorator().decorate(file);
                        updater.observe(file, getDecorator()::decorationValue, StorageFile::typeProperty);
                    }
                }
            }
        );
        typeColumn.setComparator(Comparator.comparing(
                (StorageFile f) -> FileLabels.ofEntryOrFileType(bundleRegistry, f),
                Comparator.nullsFirst(String.CASE_INSENSITIVE_ORDER)));
        typeColumn.setResizable(true);
        return typeColumn;
    }
}
