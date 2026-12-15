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

package com.techsenger.greywolf.system.terminal.registrars;

import com.techsenger.annotations.Nullable;
import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.AppShellView;
import com.techsenger.greywolf.core.panels.DualPanelsTabView;
import com.techsenger.greywolf.core.registrar.AbstractAppControlRegistrar;
import com.techsenger.greywolf.core.slots.AppShellSlots;
import com.techsenger.greywolf.storage.ui.view.ActionFileTabView;
import com.techsenger.greywolf.system.terminal.i18n.AppTerminalBundle;
import com.techsenger.greywolf.system.terminal.style.TerminalIcons;
import com.techsenger.shellfx.core.registries.SimpleControlProvider;
import com.techsenger.shellfx.core.tab.TabView;
import com.techsenger.shellfx.material.icon.FontIconView;
import com.techsenger.shellfx.storage.base.StorageCategory;
import com.techsenger.shellfx.storage.base.StorageFile;
import com.techsenger.shellfx.storage.ui.view.ActionFileOwnerPort;
import com.techsenger.shellfx.storage.ui.view.ActionFileOwnerView;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.MenuItem;

/**
 * Registers the controls the Terminal plugin contributes to the GreyWolf shell - the &quot;Terminal&quot; item in the
 * New group of the File menu and the &quot;Run in Terminal&quot; and &quot;Open in Terminal&quot; items in the same
 * menu, which act on the file view that the selected top-level tab provides, if it provides one.
 *
 * @author Pavel Castornii
 */
public class ShellControlRegistrar extends AbstractAppControlRegistrar {

    private static ObservableValue<@Nullable ActionFileOwnerView<?>> observeActionFileOwner(AppShellView shell) {
        var workspace = shell.getComposer().getWorkspace();
        return workspace.getComposer().selectedTabProperty().flatMap(tab -> {
            if (tab instanceof DualPanelsTabView dualPanels) {
                return dualPanels.getComposer().currentTabProperty().map(ShellControlRegistrar::getActionFileOwner);
            }
            return new SimpleObjectProperty<@Nullable ActionFileOwnerView<?>>(getActionFileOwner(tab));
        });
    }

    private static @Nullable ActionFileOwnerView<?> getActionFileOwner(@Nullable TabView<?> tab) {
        if (tab instanceof ActionFileTabView<?> actionFileTab) {
            return actionFileTab.getComposer().getActionFileOwner();
        }
        return null;
    }

    public ShellControlRegistrar(GreyWolfApp app) {
        super(app);
    }

    @Override
    public void register() {
        registerTerminalItem();
        registerRunInTerminalItem();
        registerOpenInTerminalItem();
    }

    private void registerTerminalItem() {
        register(AppShellSlots.FileMenu.NEW_GROUP, 200, () -> {
            var item = new MenuItem(getI18nText(AppTerminalBundle.Registrars.TERMINAL),
                    new FontIconView(TerminalIcons.TERMINAL));
            item.setOnAction(new TerminalItemHandler(getApp()));
            return new SimpleControlProvider<>(item);
        });
    }

    private void registerRunInTerminalItem() {
        register(AppShellSlots.FileMenu.RUN_GROUP, 200, () -> new SimpleControlProvider<AppShellView, MenuItem>(
                new MenuItem(getI18nText(AppTerminalBundle.Registrars.RUN_IN_TERMINAL),
                new FontIconView(TerminalIcons.TERMINAL))) {

            @Override
            public void initialize(AppShellView shell) {
                super.initialize(shell);
                var fileOwner = observeActionFileOwner(shell);
                getControl().visibleProperty().bind(fileOwner
                        .<ActionFileOwnerPort>map(view -> view.getViewModel())
                        .flatMap(ActionFileOwnerPort::actionFileProperty)
                        .map(StorageFile::isRunnable)
                        .orElse(false));
                getControl().setOnAction(new RunInTerminalItemHandler(getApp(), fileOwner::getValue));
            }

            @Override
            public void deinitialize(AppShellView shell) {
                super.deinitialize(shell);
                getControl().visibleProperty().unbind();
                getControl().setOnAction(null);
            }
        });
    }

    private void registerOpenInTerminalItem() {
        register(AppShellSlots.FileMenu.OPEN_GROUP, 400, () -> new SimpleControlProvider<AppShellView, MenuItem>(
                new MenuItem(getI18nText(AppTerminalBundle.Registrars.OPEN_IN_TERMINAL),
                new FontIconView(TerminalIcons.TERMINAL))) {

            @Override
            public void initialize(AppShellView shell) {
                super.initialize(shell);
                var fileView = observeActionFileOwner(shell);
                getControl().visibleProperty().bind(fileView
                        .<ActionFileOwnerPort>map(view -> view.getViewModel())
                        .flatMap(ActionFileOwnerPort::actionFileProperty)
                        .map(file -> file.isDirectory() && file.getStorage().getCategory() == StorageCategory.SYSTEM)
                        .orElse(false));
                getControl().setOnAction(new OpenInTerminalItemHandler(getApp(), fileView::getValue));
            }

            @Override
            public void deinitialize(AppShellView shell) {
                super.deinitialize(shell);
                getControl().visibleProperty().unbind();
                getControl().setOnAction(null);
            }
        });
    }
}
