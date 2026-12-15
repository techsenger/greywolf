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

package com.techsenger.greywolf.shared.registrars;

import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.clipboard.ClipboardFiles;
import com.techsenger.greywolf.core.registrar.AbstractAppControlRegistrar;
import com.techsenger.greywolf.shared.i18n.AppSharedBundle;
import com.techsenger.greywolf.storage.ui.style.StorageUiIcons;
import com.techsenger.shellfx.core.registries.SimpleControlProvider;
import com.techsenger.shellfx.core.registries.SimpleGroupProvider;
import com.techsenger.shellfx.material.icon.FontIconView;
import com.techsenger.shellfx.material.menu.DynamicContextMenu;
import com.techsenger.shellfx.storage.ui.location.LocationBarView;
import com.techsenger.shellfx.storage.ui.slots.LocationBarSlots.SegmentMenu;
import javafx.scene.control.MenuItem;

/**
 * Registers the context menu of a segment of the location bar and its groups, and the items that need nothing but
 * the location bar: properties and paste into a folder. The other items are registered by the plugins. Where the
 * groups sit is set by {@link LocationBarSlotRegistrar}.
 *
 * @author Pavel Castornii
 */
public class LocationBarControlRegistrar extends AbstractAppControlRegistrar {

    public LocationBarControlRegistrar(GreyWolfApp app) {
        super(app);
    }

    @Override
    public void register() {
        register(SegmentMenu.MENU, () -> new SimpleControlProvider<>(new DynamicContextMenu()));
        register(SegmentMenu.CLIPBOARD_GROUP, SimpleGroupProvider::new);
        register(SegmentMenu.SEND_GROUP, SimpleGroupProvider::new);
        register(SegmentMenu.PROPERTIES_GROUP, SimpleGroupProvider::new);

        register(SegmentMenu.PROPERTIES_GROUP, 100, () -> new SimpleControlProvider<>(
                new MenuItem(getI18nText(AppSharedBundle.Registrars.PROPERTIES))) {

            @Override
            public void initialize(LocationBarView<?> view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().setOnAction(new FilePropertiesItemHandler(getApp(), view, viewModel::getActionFile));
            }
        });

        register(SegmentMenu.CLIPBOARD_GROUP, 100, () -> new SimpleControlProvider<>(
                new MenuItem(getI18nText(AppSharedBundle.Registrars.PASTE_INTO_FOLDER),
                        new FontIconView(StorageUiIcons.PASTE))) {

            @Override
            public void initialize(LocationBarView<?> view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().disableProperty().bind(ClipboardFiles.presentIn(getApp().getClipboard()).not());
                getControl().setOnAction(new PasteIntoFolderItemHandler(getApp(), view, viewModel::getActionFile,
                        folder -> { }));
            }

            @Override
            public void deinitialize(LocationBarView<?> view) {
                super.deinitialize(view);
                getControl().disableProperty().unbind();
            }
        });
    }
}
