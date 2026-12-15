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

import com.techsenger.annotations.Nullable;
import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.AppShellView;
import com.techsenger.greywolf.core.panels.PanelTabDockView;
import com.techsenger.greywolf.core.registrar.AbstractAppControlRegistrar;
import com.techsenger.greywolf.core.slots.AppShellSlots;
import com.techsenger.greywolf.core.slots.PanelTabDockSlots;
import com.techsenger.greywolf.system.navigator.NavigatorFileColumns;
import com.techsenger.greywolf.system.navigator.actions.NavigatorActions;
import com.techsenger.greywolf.system.navigator.area.NavigatorAreaPort;
import com.techsenger.greywolf.system.navigator.area.NavigatorAreaView;
import com.techsenger.greywolf.system.navigator.area.ViewModeType;
import com.techsenger.greywolf.system.navigator.i18n.AppNavigatorBundle;
import com.techsenger.greywolf.system.navigator.location.LocationMode;
import com.techsenger.greywolf.system.navigator.location.LocationTabPort;
import com.techsenger.greywolf.system.navigator.location.LocationTabView;
import com.techsenger.greywolf.system.navigator.mark.MarkOperationType;
import com.techsenger.greywolf.system.navigator.slots.NavigatorShellSlots;
import com.techsenger.greywolf.system.navigator.style.NavigatorIcons;
import com.techsenger.greywolf.system.navigator.utils.AcceleratorUtils;
import com.techsenger.greywolf.system.navigator.utils.ComponentUtils;
import com.techsenger.shellfx.base.i18n.TextKey;
import com.techsenger.shellfx.core.registries.SimpleControlProvider;
import com.techsenger.shellfx.core.registries.SimpleGroupProvider;
import com.techsenger.shellfx.material.icon.FontIconView;
import com.techsenger.shellfx.material.menu.DynamicMenu;
import com.techsenger.shellfx.material.table.TableColumnName;
import com.techsenger.shellfx.storage.base.StorageFile;
import com.techsenger.shellfx.storage.ui.FileColumns;
import com.techsenger.shellfx.storage.ui.i18n.StorageUiBundle;
import java.util.Objects;
import java.util.function.Predicate;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;

/**
 * Registers the controls the Navigator plugin contributes to the GreyWolf shell - its own menus (Mark, Mode,
 * Columns), items in the shared View and File menus, and the &quot;New Navigator&quot; item in every panel
 * dock's popup. Where they sit is set by {@link ShellSlotRegistrar}.
 *
 * @author Pavel Castornii
 */
public class ShellControlRegistrar extends AbstractAppControlRegistrar {

    private static boolean isFolder(StorageFile file) {
        return file.isDirectory() || file.isDirectoryLink();
    }

    /**
     * Returns {@code true} while the area of the focused tab has a selected entry the item can act on.
     */
    private static ObservableValue<Boolean> fileMatches(FocusedControlProvider<?> provider,
            Predicate<StorageFile> applicable) {
        return provider.observeArea()
                .<NavigatorAreaPort>map(NavigatorAreaView::getViewModel)
                .flatMap(NavigatorAreaPort::fileProperty)
                .map(applicable::test)
                .orElse(false);
    }

    /**
     * Returns {@code true} while the item must be disabled: the selected entry is not one the item can act on.
     */
    private static ObservableValue<Boolean> disabledUnless(FocusedControlProvider<?> provider,
            Predicate<StorageFile> applicable) {
        return fileMatches(provider, applicable).map(matches -> !matches);
    }

    public ShellControlRegistrar(GreyWolfApp app) {
        super(app);
    }

    @Override
    public void register() {
        registerShellControls();
    }

    private void registerShellControls() {
        registerShellNavigatorItem();

        registerFileMenuGroups();
        registerRunItem();
        registerOpenItems();
        registerSendToItem();
        registerSendCurrentItem();
        registerPropertiesItem();

        registerMarkMenu();
        registerMarkAllItem();
        registerUnmarkAllItem();
        registerMarkItem();
        registerUnmarkItem();
        registerInvertItem();

        registerViewMenuGroup();
        registerModeMenu();
        registerModeItem(ViewModeType.LIST, NavigatorActions.Name.MODE_LIST, AppNavigatorBundle.Registrars.MODE_LIST,
                100);
        registerModeItem(ViewModeType.TILES, NavigatorActions.Name.MODE_TILES,
                AppNavigatorBundle.Registrars.MODE_TILES, 200);
        registerModeItem(ViewModeType.DETAILS, NavigatorActions.Name.MODE_DETAILS,
                AppNavigatorBundle.Registrars.MODE_DETAILS, 300);
        registerColumnsMenu();
        registerColumnItem(FileColumns.SIZE, StorageUiBundle.SIZE_COLUMN, NavigatorActions.Name.COLUMN_SIZE, 100);
        registerColumnItem(NavigatorFileColumns.TYPE, AppNavigatorBundle.TYPE_COLUMN,
                NavigatorActions.Name.COLUMN_TYPE, 200);
        registerColumnItem(FileColumns.LAST_MODIFIED, StorageUiBundle.MODIFIED_COLUMN,
                NavigatorActions.Name.COLUMN_LAST_MODIFIED, 300);
        registerLocationModeItem(LocationMode.TREE, NavigatorActions.Name.LOCATION_TREE,
                AppNavigatorBundle.Registrars.LOCATION_TREE, 300);
        registerLocationModeItem(LocationMode.PLACES, NavigatorActions.Name.LOCATION_PLACES,
                AppNavigatorBundle.Registrars.LOCATION_PLACES, 400);
        registerLocationModeItem(LocationMode.TREE_AND_PLACES, NavigatorActions.Name.LOCATION_TREE_AND_PLACES,
                AppNavigatorBundle.Registrars.LOCATION_TREE_AND_PLACES, 500);

        registerPanelNavigatorItem();
    }

    private void registerShellNavigatorItem() {
        register(AppShellSlots.FileMenu.NEW_GROUP, 100, () -> {
            var item = new MenuItem(getI18nText(AppNavigatorBundle.Registrars.NAVIGATOR),
                    new FontIconView(NavigatorIcons.NAVIGATOR));
            AcceleratorUtils.bindHotkey(item, NavigatorActions.Name.NEW_NAVIGATOR, getApp().getActionRegistry());
            item.setOnAction(new ShellNavigatorItemHandler(getApp()));
            return new SimpleControlProvider<>(item);
        });
    }

    private void registerFileMenuGroups() {
        register(NavigatorShellSlots.FileMenu.OTHER_PANEL_GROUP, SimpleGroupProvider::new);
        register(NavigatorShellSlots.FileMenu.PROPERTIES_GROUP, SimpleGroupProvider::new);
    }

    private void registerRunItem() {
        register(AppShellSlots.FileMenu.RUN_GROUP, 100, () -> new FocusedControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.RUN)), NavigatorActions.Name.RUN, getShell()) {

            @Override
            public void initialize(AppShellView v) {
                super.initialize(v);
                getControl().visibleProperty().bind(fileMatches(this, StorageFile::isRunnable));
                getControl().setOnAction(new RunItemHandler(getApp(), ShellControlRegistrar.this::currentArea));
            }
        });
    }

    private void registerOpenItems() {
        register(AppShellSlots.FileMenu.OPEN_GROUP, 100, () -> new FocusedControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.OPEN)), NavigatorActions.Name.OPEN, getShell()) {

            @Override
            public void initialize(AppShellView v) {
                super.initialize(v);
                getControl().disableProperty().bind(disabledUnless(this, ShellControlRegistrar::isFolder));
                getControl().setOnAction(new OpenItemHandler(getApp(), ShellControlRegistrar.this::currentArea));
            }

            @Override
            public void deinitialize(AppShellView v) {
                super.deinitialize(v);
                getControl().disableProperty().unbind();
            }
        });

        register(AppShellSlots.FileMenu.OPEN_GROUP, 200, () -> new FocusedControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.FILE_OPEN_IN_NEW_TAB)),
                NavigatorActions.Name.OPEN_IN_NEW_TAB, getShell()) {

            @Override
            public void initialize(AppShellView v) {
                super.initialize(v);
                getControl().disableProperty().bind(disabledUnless(this, ShellControlRegistrar::isFolder));
                getControl().setOnAction(new OpenInNewTabItemHandler(
                        getApp(), ShellControlRegistrar.this::currentArea, NavigatorAreaPort::getFile));
            }

            @Override
            public void deinitialize(AppShellView v) {
                super.deinitialize(v);
                getControl().disableProperty().unbind();
            }
        });

        register(AppShellSlots.FileMenu.OPEN_GROUP, 300, () -> new FocusedControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.OPEN_IN_SYSTEM)),
                NavigatorActions.Name.OPEN_IN_SYSTEM, getShell()) {

            @Override
            public void initialize(AppShellView v) {
                super.initialize(v);
                getControl().disableProperty().bind(disabledUnless(this, file -> !file.isParentEntry()));
                getControl().setOnAction(new OpenInSystemItemHandler(
                        getApp(), ShellControlRegistrar.this::currentArea));
            }

            @Override
            public void deinitialize(AppShellView v) {
                super.deinitialize(v);
                getControl().disableProperty().unbind();
            }
        });
    }

    private void registerPropertiesItem() {
        register(NavigatorShellSlots.FileMenu.PROPERTIES_GROUP, 100, () -> new FocusedControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.FILE_PROPERTIES)),
                NavigatorActions.Name.PROPERTIES, getShell()) {

            @Override
            public void initialize(AppShellView v) {
                super.initialize(v);
                getControl().disableProperty().bind(disabledUnless(this, file -> !file.isParentEntry()));
                getControl().setOnAction(new PropertiesItemHandler(
                        getApp(), ShellControlRegistrar.this::currentArea));
            }

            @Override
            public void deinitialize(AppShellView v) {
                super.deinitialize(v);
                getControl().disableProperty().unbind();
            }
        });
    }

    private void registerSendToItem() {
        register(NavigatorShellSlots.FileMenu.OTHER_PANEL_GROUP, 100, () -> new FocusedControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.SEND_TO)),
                NavigatorActions.Name.SEND_TO, getShell()) {

            @Override
            public void initialize(AppShellView v) {
                super.initialize(v);
                getControl().setOnAction(new SendItemHandler(
                        getApp(), ShellControlRegistrar.this::currentArea, NavigatorAreaPort::getFile));
            }
        });
    }

    private void registerSendCurrentItem() {
        register(NavigatorShellSlots.FileMenu.OTHER_PANEL_GROUP, 200, () -> new FocusedControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.SEND_CURRENT)),
                NavigatorActions.Name.SEND_CURRENT, getShell()) {

            @Override
            public void initialize(AppShellView v) {
                super.initialize(v);
                // it is here only to carry the hotkey of the action, so it is never shown
                getControl().visibleProperty().unbind();
                getControl().setVisible(false);
                getControl().setOnAction(new SendItemHandler(
                        getApp(), ShellControlRegistrar.this::currentArea, NavigatorAreaPort::getDirectory));
            }
        });
    }

    private void registerMarkMenu() {
        register(NavigatorShellSlots.MarkMenu.MENU, () -> new SimpleControlProvider<>(
                new DynamicMenu(getI18nText(AppNavigatorBundle.Registrars.MARK_MENU))));
        register(NavigatorShellSlots.MarkMenu.DEFAULT_GROUP, SimpleGroupProvider::new);
    }

    private void registerMarkItem() {
        register(NavigatorShellSlots.MarkMenu.DEFAULT_GROUP, 100, () -> new FocusedControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.MARK_ITEM)),
                NavigatorActions.Name.MARK, getShell()) {

            @Override
            public void initialize(AppShellView v) {
                super.initialize(v);
                getControl().setOnAction(new MarkDialogItemHandler(
                        getApp(), ShellControlRegistrar.this::currentArea, MarkOperationType.MARK));
            }
        });
    }

    private void registerUnmarkItem() {
        register(NavigatorShellSlots.MarkMenu.DEFAULT_GROUP, 200, () -> new FocusedControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.UNMARK)),
                NavigatorActions.Name.UNMARK, getShell()) {

            @Override
            public void initialize(AppShellView v) {
                super.initialize(v);
                getControl().setOnAction(new MarkDialogItemHandler(
                        getApp(), ShellControlRegistrar.this::currentArea, MarkOperationType.UNMARK));
            }
        });
    }

    private void registerInvertItem() {
        register(NavigatorShellSlots.MarkMenu.DEFAULT_GROUP, 300, () -> new FocusedControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.INVERT_MARKING)),
                NavigatorActions.Name.INVERT_MARKING, getShell()) {

            @Override
            public void initialize(AppShellView v) {
                super.initialize(v);
                getControl().setOnAction(new InvertMarkItemHandler(
                        getApp(), ShellControlRegistrar.this::currentArea));
            }
        });
    }

    private void registerMarkAllItem() {
        register(NavigatorShellSlots.MarkMenu.DEFAULT_GROUP, 400, () -> new FocusedControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.MARK_ALL)),
                NavigatorActions.Name.MARK_ALL, getShell()) {

            @Override
            public void initialize(AppShellView v) {
                super.initialize(v);
                getControl().setOnAction(new MarkItemHandler(
                        getApp(), ShellControlRegistrar.this::currentArea, true));
            }
        });
    }

    private void registerUnmarkAllItem() {
        register(NavigatorShellSlots.MarkMenu.DEFAULT_GROUP, 500, () -> new FocusedControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.UNMARK_ALL)),
                NavigatorActions.Name.UNMARK_ALL, getShell()) {

            @Override
            public void initialize(AppShellView v) {
                super.initialize(v);
                getControl().setOnAction(new MarkItemHandler(
                        getApp(), ShellControlRegistrar.this::currentArea, false));
            }
        });
    }

    private void registerViewMenuGroup() {
        register(NavigatorShellSlots.ViewMenu.NAVIGATOR_GROUP, SimpleGroupProvider::new);
    }

    private void registerColumnsMenu() {
        register(NavigatorShellSlots.ColumnsMenu.MENU,
                () -> new SimpleControlProvider<>(new DynamicMenu(getI18nText(
                        AppNavigatorBundle.Registrars.COLUMNS_MENU))));
        register(NavigatorShellSlots.ColumnsMenu.DEFAULT_GROUP, SimpleGroupProvider::new);
    }

    private void registerColumnItem(TableColumnName columnName, TextKey textKey, NavigatorActions.Name actionName,
            int position) {
        register(NavigatorShellSlots.ColumnsMenu.DEFAULT_GROUP, position, () -> new SelectedControlProvider<>(
                new CheckMenuItem(getI18nText(textKey)), getShell(), actionName, CheckMenuItem::setSelected) {

            @Override
            protected ObservableValue<Boolean> observeSelected() {
                return observeArea()
                        .<NavigatorAreaPort>map(NavigatorAreaView::getViewModel)
                        .flatMap(port -> Objects.requireNonNull(port.getColumnInfos().get(columnName))
                                .visibleProperty())
                        .orElse(false);
            }

            @Override
            public void initialize(AppShellView v) {
                super.initialize(v);
                getControl().disableProperty().bind(observeArea()
                        .map(NavigatorAreaView::getViewModel)
                        .flatMap(NavigatorAreaPort::viewModeTypeProperty)
                        .map(type -> type != ViewModeType.DETAILS)
                        .orElse(true));
                getControl().setOnAction(new ColumnItemHandler(
                        getApp(), ShellControlRegistrar.this::currentArea, getControl(), columnName));
            }

            @Override
            public void deinitialize(AppShellView v) {
                super.deinitialize(v);
                getControl().disableProperty().unbind();
            }
        });
    }

    private void registerModeMenu() {
        register(NavigatorShellSlots.ModeMenu.MENU, () -> new SimpleControlProvider<>(
                new DynamicMenu(getI18nText(AppNavigatorBundle.Registrars.MODE_MENU))));
        register(NavigatorShellSlots.ModeMenu.DEFAULT_GROUP, SimpleGroupProvider::new);
    }

    private void registerModeItem(ViewModeType modeType, NavigatorActions.Name actionName, TextKey textKey,
            int position) {
        register(NavigatorShellSlots.ModeMenu.DEFAULT_GROUP, position, () -> new SelectedControlProvider<>(
                new RadioMenuItem(getI18nText(textKey)), getShell(), actionName, RadioMenuItem::setSelected) {

            @Override
            protected ObservableValue<Boolean> observeSelected() {
                return observeArea()
                        .map(NavigatorAreaView::getViewModel)
                        .flatMap(NavigatorAreaPort::viewModeTypeProperty)
                        .map(type -> type == modeType)
                        .orElse(false);
            }

            @Override
            public void initialize(AppShellView v) {
                super.initialize(v);
                getControl().setOnAction(new ModeItemHandler(
                        getApp(), ShellControlRegistrar.this::currentArea, modeType));
            }
        });
    }

    private void registerLocationModeItem(LocationMode mode, NavigatorActions.Name actionName, TextKey textKey,
            int position) {
        register(NavigatorShellSlots.ViewMenu.NAVIGATOR_GROUP, position, () -> new SelectedControlProvider<>(
                new CheckMenuItem(getI18nText(textKey)), getShell(), actionName, CheckMenuItem::setSelected) {

            @Override
            protected ObservableValue<Boolean> observeSelected() {
                return observeTab()
                        .flatMap(managerTab -> managerTab.getComposer().locationTabProperty())
                        .map(LocationTabView::getViewModel)
                        .flatMap(LocationTabPort::modeProperty)
                        .map(locationMode -> locationMode == mode)
                        .orElse(false);
            }

            @Override
            public void initialize(AppShellView v) {
                super.initialize(v);
                getControl().setOnAction(new LocationModeItemHandler(getApp(), getControl(), mode));
            }
        });
    }

    private void registerPanelNavigatorItem() {
        register(PanelTabDockSlots.NewMenu.DEFAULT_GROUP, 100,
                () -> new SimpleControlProvider<PanelTabDockView, MenuItem>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.NEW_NAVIGATOR),
                new FontIconView(NavigatorIcons.NAVIGATOR))) {

            @Override
            public void initialize(PanelTabDockView view) {
                super.initialize(view);
                getControl().setOnAction(new PanelNavigatorItemHandler(getApp(), view));
            }
        });
    }

    private @Nullable NavigatorAreaPort currentArea() {
        var area = ComponentUtils.getCurrentArea(getShell());
        return area == null ? null : area.getViewModel();
    }
}
