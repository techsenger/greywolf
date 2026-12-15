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
import com.techsenger.greywolf.core.registrar.AbstractAppControlRegistrar;
import com.techsenger.greywolf.devtools.base.slots.BaseDevToolsShellSlots;
import com.techsenger.greywolf.devtools.base.OptionalModules;
import com.techsenger.greywolf.devtools.base.i18n.BaseDevToolsBundle;
import com.techsenger.greywolf.system.navigator.NavigatorTabView;
import com.techsenger.shellfx.base.i18n.TextKey;
import com.techsenger.shellfx.core.registries.SimpleControlProvider;
import com.techsenger.shellfx.core.registries.SimpleGroupProvider;
import com.techsenger.shellfx.material.menu.DynamicMenu;
import java.util.function.Function;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.MenuItem;

/**
 * Contributes the controls of the "Navigator" submenu (Tools -> DevTools -> Navigator) with items that open
 * this module's dialogs directly, outside their normal triggers, for styling/layout work &mdash; only when the
 * optional {@code greywolf-system-navigator} module is actually present in this module's layer.
 *
 * @author Pavel Castornii
 */
public class ShellControlRegistrar extends AbstractAppControlRegistrar {

    public ShellControlRegistrar(GreyWolfApp app) {
        super(app);
    }

    @Override
    public void register() {
        if (OptionalModules.isPresent(() -> NavigatorTabView.class)) {
            registerNavigatorMenu();
            registerItem(100, BaseDevToolsBundle.Registrars.CREATE_FILE, CreateFileItemHandler::new);
            registerItem(200, BaseDevToolsBundle.Registrars.CREATE_FOLDER, CreateFolderItemHandler::new);
            registerItem(300, BaseDevToolsBundle.Registrars.MARK, MarkItemHandler::new);
            registerItem(400, BaseDevToolsBundle.Registrars.PROPERTIES, FilePropertiesItemHandler::new);
            registerItem(500, BaseDevToolsBundle.Registrars.SOURCE, SourceItemHandler::new);
            registerItem(600, BaseDevToolsBundle.Registrars.TARGET, TargetItemHandler::new);
            registerItem(700, BaseDevToolsBundle.Registrars.CONFLICT, ConflictItemHandler::new);
            registerItem(800, BaseDevToolsBundle.Registrars.OPERATION_ERROR, OperationErrorItemHandler::new);
            registerItem(900, BaseDevToolsBundle.Registrars.TRANSFERRING, TransferringItemHandler::new);
            registerItem(1000, BaseDevToolsBundle.Registrars.DELETING, DeletingItemHandler::new);
            registerItem(1100, BaseDevToolsBundle.Registrars.RENAME, RenameItemHandler::new);
        }
    }

    private void registerNavigatorMenu() {
        register(BaseDevToolsShellSlots.NavigatorMenu.MENU,
                () -> new SimpleControlProvider<>(
                new DynamicMenu(getI18nText(BaseDevToolsBundle.Registrars.NAVIGATOR_MENU))));
        register(BaseDevToolsShellSlots.NavigatorMenu.BASE_GROUP, SimpleGroupProvider::new);
    }

    private void registerItem(int position, TextKey textKey,
            Function<GreyWolfApp, EventHandler<ActionEvent>> handlerFactory) {
        register(BaseDevToolsShellSlots.NavigatorMenu.BASE_GROUP, position, () -> {
            var item = new MenuItem(getI18nText(textKey));
            item.setOnAction(handlerFactory.apply(getApp()));
            return new SimpleControlProvider<>(item);
        });
    }
}
