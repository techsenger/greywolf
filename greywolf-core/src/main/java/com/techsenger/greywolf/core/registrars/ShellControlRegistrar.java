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

import com.techsenger.annotations.Nullable;
import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.AppShellView;
import com.techsenger.greywolf.core.i18n.AppCoreBundle;
import com.techsenger.greywolf.core.registrar.AbstractAppControlRegistrar;
import com.techsenger.greywolf.core.slots.AppShellSlots;
import com.techsenger.greywolf.core.style.CoreIcons;
import com.techsenger.shellfx.core.registries.SimpleControlProvider;
import com.techsenger.shellfx.core.registries.SimpleGroupProvider;
import com.techsenger.shellfx.material.icon.FontIconView;
import com.techsenger.shellfx.material.menu.DynamicMenu;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;

/**
 * Registers the controls of GreyWolf' own shell menus - permanently, since greywolf-core is never deactivated.
 * Where they sit is set by {@link ShellSlotRegistrar}.
 *
 * @author Pavel Castornii
 */
public class ShellControlRegistrar extends AbstractAppControlRegistrar {

    /**
     * Provides a menu item with an optional accelerator and an action.
     */
    private static final class ItemProvider extends SimpleControlProvider<AppShellView, MenuItem> {

        ItemProvider(String text, @Nullable KeyCombination accelerator, EventHandler<ActionEvent> handler) {
            super(new MenuItem(text));
            getControl().setAccelerator(accelerator);
            getControl().setOnAction(handler);
        }
    }

    public ShellControlRegistrar(GreyWolfApp app) {
        super(app);
    }

    @Override
    public void register() {
        registerMainMenu();

        registerFileMenu();
        registerDualPanelsItem();
        registerNextThemeItem();
        registerExitItem();

        registerViewMenu();

        registerToolsMenu();
        registerPluginsItem();
        registerBookmarksItem();
        registerSettingsItem();

        registerDevToolsMenu();

        registerHelpMenu();
        registerAboutItem();
    }

    private void registerMainMenu() {
        register(AppShellSlots.MAIN_MENU, () -> new SimpleControlProvider<>(new MenuBar()));
    }

    private void registerFileMenu() {
        register(AppShellSlots.FileMenu.MENU,
                () -> new SimpleControlProvider<>(new DynamicMenu(getI18nText(AppCoreBundle.Registrars.FILE_MENU))));
        register(AppShellSlots.FileMenu.NEW_GROUP, SimpleGroupProvider::new);
        register(AppShellSlots.FileMenu.RUN_GROUP, SimpleGroupProvider::new);
        register(AppShellSlots.FileMenu.OPEN_GROUP, SimpleGroupProvider::new);
        register(AppShellSlots.FileMenu.LIFECYCLE_GROUP, SimpleGroupProvider::new);
    }

    private void registerDualPanelsItem() {
        register(AppShellSlots.FileMenu.NEW_GROUP, 300, () -> {
            var item = new MenuItem(getI18nText(AppCoreBundle.Registrars.DUAL_PANELS),
                    new FontIconView(CoreIcons.DUAL_PANELS));
            item.setAccelerator(
                    new KeyCodeCombination(KeyCode.N, KeyCombination.CONTROL_DOWN, KeyCodeCombination.SHIFT_DOWN));
            item.setOnAction(new DualPanelsItemHandler(getApp()));
            return new SimpleControlProvider<>(item);
        });
    }

    private void registerNextThemeItem() {
        register(AppShellSlots.ToolsMenu.SETTINGS_GROUP, 200,
                () -> new ItemProvider(getI18nText(AppCoreBundle.Registrars.NEXT_THEME), null,
                new NextThemeItemHandler(getApp())));
    }

    private void registerExitItem() {
        register(AppShellSlots.FileMenu.LIFECYCLE_GROUP, 1000,
                () -> new ItemProvider(getI18nText(AppCoreBundle.Registrars.EXIT),
                new KeyCodeCombination(KeyCode.Q, KeyCombination.CONTROL_DOWN),
                new ExitItemHandler(getApp())));
    }

    private void registerViewMenu() {
        register(AppShellSlots.ViewMenu.MENU,
                () -> new SimpleControlProvider<>(new DynamicMenu(getI18nText(AppCoreBundle.Registrars.VIEW_MENU))));
    }

    private void registerToolsMenu() {
        register(AppShellSlots.ToolsMenu.MENU,
                () -> new SimpleControlProvider<>(new DynamicMenu(getI18nText(AppCoreBundle.Registrars.TOOLS_MENU))));
        register(AppShellSlots.ToolsMenu.BASE_GROUP, SimpleGroupProvider::new);
        register(AppShellSlots.ToolsMenu.PLUGINS_GROUP, SimpleGroupProvider::new);
        register(AppShellSlots.ToolsMenu.SETTINGS_GROUP, SimpleGroupProvider::new);
    }

    private void registerPluginsItem() {
        register(AppShellSlots.ToolsMenu.PLUGINS_GROUP, 100,
                () -> new ItemProvider(getI18nText(AppCoreBundle.Registrars.PLUGINS), null,
                new PluginsItemHandler(getApp())));
    }

    private void registerBookmarksItem() {
        register(AppShellSlots.ToolsMenu.SETTINGS_GROUP, 100, () -> {
            var provider = new ItemProvider(getI18nText(AppCoreBundle.Registrars.BOOKMARKS), null,
                    new BookmarksItemHandler(getApp()));
            provider.getControl().setDisable(getApp().getFileStorageRegistry().getBookmarkStorage().isEmpty());
            return provider;
        });
    }

    private void registerSettingsItem() {
        register(AppShellSlots.ToolsMenu.SETTINGS_GROUP, 200, () -> {
            var item = new MenuItem(getI18nText(AppCoreBundle.Registrars.SETTINGS));
            // there is no settings dialog yet
            item.setDisable(true);
            return new SimpleControlProvider<>(item);
        });
    }

    private void registerDevToolsMenu() {
        register(AppShellSlots.DevToolsMenu.MENU, () -> new SimpleControlProvider<>(
                new DynamicMenu(getI18nText(AppCoreBundle.Registrars.DEVTOOLS_MENU))));
        register(AppShellSlots.DevToolsMenu.BASE_GROUP, SimpleGroupProvider::new);
    }

    private void registerHelpMenu() {
        register(AppShellSlots.HelpMenu.MENU,
                () -> new SimpleControlProvider<>(new DynamicMenu(getI18nText(AppCoreBundle.Registrars.HELP_MENU))));
        register(AppShellSlots.HelpMenu.BASE_GROUP, SimpleGroupProvider::new);
    }

    private void registerAboutItem() {
        register(AppShellSlots.HelpMenu.BASE_GROUP, 10000,
                () -> new ItemProvider(getI18nText(AppCoreBundle.Registrars.ABOUT), null,
                new AboutItemHandler(getApp())));
    }
}
