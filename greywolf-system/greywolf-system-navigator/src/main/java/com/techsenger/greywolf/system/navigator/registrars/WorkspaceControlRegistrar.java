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

import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.registrar.AbstractAppControlRegistrar;
import com.techsenger.greywolf.core.slots.WorkspaceSlots;
import com.techsenger.greywolf.system.navigator.i18n.AppNavigatorBundle;
import com.techsenger.greywolf.system.navigator.style.NavigatorIcons;
import com.techsenger.shellfx.core.registries.SimpleControlProvider;
import com.techsenger.shellfx.material.icon.FontIconView;
import javafx.scene.control.MenuItem;

/**
 * Registers the controls the Navigator plugin contributes to the workspace - the &quot;New Navigator&quot;
 * item in its &quot;+&quot; popup.
 *
 * @author Pavel Castornii
 */
public class WorkspaceControlRegistrar extends AbstractAppControlRegistrar {

    public WorkspaceControlRegistrar(GreyWolfApp app) {
        super(app);
    }

    @Override
    public void register() {
        register(WorkspaceSlots.NewMenu.DEFAULT_GROUP, 100, () -> {
            var item = new MenuItem(getI18nText(AppNavigatorBundle.Registrars.NEW_NAVIGATOR),
                    new FontIconView(NavigatorIcons.NAVIGATOR));
            item.setOnAction(new ShellNavigatorItemHandler(getApp()));
            return new SimpleControlProvider<>(item);
        });
    }
}
