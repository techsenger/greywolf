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
import com.techsenger.greywolf.storage.ui.slots.ActionFileOwnerSlots;
import com.techsenger.greywolf.system.navigator.i18n.AppNavigatorBundle;
import com.techsenger.greywolf.system.navigator.utils.ComponentUtils;
import com.techsenger.shellfx.core.registries.SimpleControlProvider;
import com.techsenger.shellfx.storage.ui.location.LocationBarView;
import com.techsenger.shellfx.storage.ui.slots.LocationBarSlots.SegmentMenu;
import javafx.scene.control.MenuItem;

/**
 * Registers the items of the context menu of a segment of the location bar: open, open in a new tab,
 * and send to the other panel, all acting on the folder the menu was requested for. The menu
 * and its groups are registered by the shared module.
 *
 * @author Pavel Castornii
 */
public class LocationBarControlRegistrar extends AbstractAppControlRegistrar {

    /**
     * The class the items of the open group are registered for; the group is declared for any view that shows files,
     * so the items are told apart by the class of the view.
     */
    @SuppressWarnings("unchecked")
    private static final Class<LocationBarView<?>> VIEW_CLASS =
            (Class<LocationBarView<?>>) (Class<?>) LocationBarView.class;

    public LocationBarControlRegistrar(GreyWolfApp app) {
        super(app);
    }

    @Override
    public void register() {
        register(ActionFileOwnerSlots.OPEN_GROUP, 100, VIEW_CLASS, () -> new SimpleControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.OPEN))) {

            @Override
            public void initialize(LocationBarView<?> view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().setOnAction(new OpenInItemHandler(getApp(),
                        () -> ComponentUtils.getAreaPort(view), area -> viewModel.getActionFile()));
            }
        });

        register(ActionFileOwnerSlots.OPEN_GROUP, 200, VIEW_CLASS, () -> new SimpleControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.OPEN_IN_NEW_TAB))) {

            @Override
            public void initialize(LocationBarView<?> view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().setOnAction(new OpenInNewTabItemHandler(getApp(),
                        () -> ComponentUtils.getAreaPort(view), area -> viewModel.getActionFile()));
            }
        });

        register(SegmentMenu.SEND_GROUP, 100, () -> new SimpleControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.SEND_TO))) {

            @Override
            public void initialize(LocationBarView<?> view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().setOnAction(new SendItemHandler(getApp(),
                        () -> ComponentUtils.getAreaPort(view), area -> viewModel.getActionFile()));
            }
        });
    }
}
