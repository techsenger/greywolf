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

import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.registrar.AbstractAppControlRegistrar;
import com.techsenger.greywolf.storage.ui.slots.ActionFileOwnerSlots;
import com.techsenger.greywolf.system.terminal.i18n.AppTerminalBundle;
import com.techsenger.greywolf.system.terminal.style.TerminalIcons;
import com.techsenger.shellfx.core.registries.SimpleControlProvider;
import com.techsenger.shellfx.material.icon.FontIconView;
import com.techsenger.shellfx.storage.base.StorageCategory;
import com.techsenger.shellfx.storage.base.StorageFile;
import com.techsenger.shellfx.storage.ui.view.ActionFileOwnerView;
import javafx.scene.control.MenuItem;

/**
 * Registers the controls the Terminal plugin contributes to the components that own a file for actions - the
 * &quot;Open in Terminal&quot; and &quot;Run in Terminal&quot; items, which only the Terminal plugin can create.
 *
 * @author Pavel Castornii
 */
public class ActionFileOwnerControlRegistrar extends AbstractAppControlRegistrar {

    public ActionFileOwnerControlRegistrar(GreyWolfApp app) {
        super(app);
    }

    @Override
    public void register() {
        register(ActionFileOwnerSlots.RUN_GROUP, 200, () -> new SimpleControlProvider<ActionFileOwnerView<?>, MenuItem>(
                new MenuItem(getI18nText(AppTerminalBundle.Registrars.RUN_IN_TERMINAL),
                new FontIconView(TerminalIcons.TERMINAL))) {

            @Override
            public void initialize(ActionFileOwnerView<?> view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                var file = viewModel.actionFileProperty();
                getControl().visibleProperty().bind(file.map(StorageFile::isRunnable));
                getControl().setOnAction(new RunInTerminalItemHandler(getApp(), () -> view));
            }

            @Override
            public void deinitialize(ActionFileOwnerView<?> view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
                getControl().setOnAction(null);
            }
        });

        register(ActionFileOwnerSlots.OPEN_GROUP, 400,
                () -> new SimpleControlProvider<ActionFileOwnerView<?>, MenuItem>(
                        new MenuItem(getI18nText(AppTerminalBundle.Registrars.OPEN_IN_TERMINAL),
                        new FontIconView(TerminalIcons.TERMINAL))) {

            @Override
            public void initialize(ActionFileOwnerView<?> view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                var file = viewModel.actionFileProperty();
                getControl().visibleProperty().bind(file.map(
                        f -> f.isDirectory() && f.getStorage().getCategory() == StorageCategory.SYSTEM));
                getControl().setOnAction(new OpenInTerminalItemHandler(getApp(), () -> view));
            }

            @Override
            public void deinitialize(ActionFileOwnerView<?> view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
                getControl().setOnAction(null);
            }
        });
    }
}
