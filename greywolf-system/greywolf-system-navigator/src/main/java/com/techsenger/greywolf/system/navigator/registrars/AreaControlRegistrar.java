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
import com.techsenger.greywolf.core.registrar.AbstractAppControlRegistrar;
import com.techsenger.greywolf.system.navigator.actions.NavigatorActions;
import com.techsenger.greywolf.system.navigator.area.ContextTarget;
import com.techsenger.greywolf.system.navigator.area.NavigatorAreaPort;
import com.techsenger.greywolf.system.navigator.area.NavigatorAreaView;
import com.techsenger.greywolf.system.navigator.area.NavigatorAreaViewModel;
import com.techsenger.greywolf.system.navigator.slots.NavigatorAreaSlots;
import com.techsenger.greywolf.storage.ui.slots.ActionFileOwnerSlots;
import com.techsenger.greywolf.storage.ui.style.StorageUiIcons;
import com.techsenger.greywolf.system.navigator.i18n.AppNavigatorBundle;
import com.techsenger.shellfx.core.registries.ActionRegistry;
import com.techsenger.shellfx.core.registries.SimpleControlProvider;
import com.techsenger.shellfx.core.registries.SimpleGroupProvider;
import com.techsenger.shellfx.material.icon.FontIconView;
import com.techsenger.shellfx.material.menu.DynamicContextMenu;
import javafx.beans.binding.Bindings;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.MenuItem;

/**
 * Registers the controls of the context menu of the navigator area. The menu is built once with the area, and its
 * items keep their visibility actual themselves, depending on the entry the menu was requested for. Where the groups
 * sit is set by {@link AreaSlotRegistrar}.
 *
 * @author Pavel Castornii
 */
public class AreaControlRegistrar extends AbstractAppControlRegistrar {

    private static final class AreaMenuProvider
            extends SimpleControlProvider<NavigatorAreaView, DynamicContextMenu> {

        private @Nullable ObservableValue<Boolean> notParentEntry;

        AreaMenuProvider() {
            super(new DynamicContextMenu());
        }

        @Override
        public void initialize(NavigatorAreaView view) {
            super.initialize(view);
            var viewModel = view.getViewModel();
            var condition = Bindings.createBooleanBinding(() -> {
                var file = viewModel.getFile();
                return !(viewModel.getContextTarget() == ContextTarget.FILE && file != null && file.isParentEntry());
            }, viewModel.contextTargetProperty(), viewModel.fileProperty());
            notParentEntry = condition;
            getControl().addVisibleCondition(condition);
        }

        @Override
        public void deinitialize(NavigatorAreaView view) {
            super.deinitialize(view);
            if (notParentEntry != null) {
                getControl().removeVisibleCondition(notParentEntry);
                notParentEntry = null;
            }
        }
    }

    private static ObservableValue<Boolean> onFile(NavigatorAreaViewModel viewModel) {
        return viewModel.contextTargetProperty().map(target -> target == ContextTarget.FILE);
    }

    private static ObservableValue<Boolean> onFolder(NavigatorAreaViewModel viewModel) {
        return Bindings.createBooleanBinding(() -> {
            var file = viewModel.getFile();
            return viewModel.getContextTarget() == ContextTarget.FILE && file != null
                    && (file.isDirectory() || file.isDirectoryLink());
        }, viewModel.contextTargetProperty(), viewModel.fileProperty());
    }

    private static ObservableValue<Boolean> onRunnable(NavigatorAreaViewModel viewModel) {
        return Bindings.createBooleanBinding(() -> {
            var file = viewModel.getFile();
            return viewModel.getContextTarget() == ContextTarget.FILE && file != null && file.isRunnable();
        }, viewModel.contextTargetProperty(), viewModel.fileProperty());
    }

    private static ObservableValue<Boolean> onEmptyPlace(NavigatorAreaViewModel viewModel) {
        return viewModel.contextTargetProperty().map(target -> target == ContextTarget.SPACE);
    }

    private final ActionRegistry actionRegistry;

    public AreaControlRegistrar(GreyWolfApp app) {
        super(app);
        this.actionRegistry = app.getActionRegistry();
    }

    @Override
    public void register() {
        register(NavigatorAreaSlots.AreaMenu.MENU, AreaMenuProvider::new);
        register(ActionFileOwnerSlots.RUN_GROUP, SimpleGroupProvider::new);
        register(ActionFileOwnerSlots.OPEN_GROUP, SimpleGroupProvider::new);
        register(NavigatorAreaSlots.AreaMenu.CREATE_GROUP, SimpleGroupProvider::new);
        register(NavigatorAreaSlots.AreaMenu.CLIPBOARD_GROUP, SimpleGroupProvider::new);
        register(NavigatorAreaSlots.AreaMenu.OTHER_PANEL_GROUP, SimpleGroupProvider::new);
        register(NavigatorAreaSlots.AreaMenu.MODIFY_GROUP, SimpleGroupProvider::new);
        register(NavigatorAreaSlots.AreaMenu.MARK_GROUP, SimpleGroupProvider::new);
        register(NavigatorAreaSlots.AreaMenu.PROPERTIES_GROUP, SimpleGroupProvider::new);

        registerRunItems();
        registerOpenItems();
        registerCreateItems();
        registerClipboardItems();
        registerSendItems();
        registerModifyItems();
        registerMarkItems();
        registerPropertiesItems();
    }

    private void registerRunItems() {
        register(ActionFileOwnerSlots.RUN_GROUP, 100, NavigatorAreaView.class, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.RUN)),
                NavigatorActions.Name.RUN, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onRunnable(viewModel));
                getControl().setOnAction(new RunItemHandler(getApp(), () -> viewModel));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });
    }

    private void registerOpenItems() {
        register(ActionFileOwnerSlots.OPEN_GROUP, 100, NavigatorAreaView.class, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.OPEN)),
                NavigatorActions.Name.OPEN, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onFolder(viewModel));
                getControl().setOnAction(new OpenItemHandler(getApp(), () -> viewModel));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(ActionFileOwnerSlots.OPEN_GROUP, 200, NavigatorAreaView.class, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.OPEN_IN_NEW_TAB)),
                NavigatorActions.Name.OPEN_IN_NEW_TAB, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onFolder(viewModel));
                getControl().setOnAction(new OpenInNewTabItemHandler(
                        getApp(), () -> viewModel, NavigatorAreaPort::getFile));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(ActionFileOwnerSlots.OPEN_GROUP, 300, NavigatorAreaView.class, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.OPEN_IN_SYSTEM)),
                NavigatorActions.Name.OPEN_IN_SYSTEM, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onFile(viewModel));
                getControl().setOnAction(new OpenInSystemItemHandler(getApp(), () -> viewModel));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });
    }

    private void registerClipboardItems() {
        register(NavigatorAreaSlots.AreaMenu.CLIPBOARD_GROUP, 100, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.COPY), new FontIconView(StorageUiIcons.COPY)),
                NavigatorActions.Name.COPY_TO_CLIPBOARD, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onFile(viewModel));
                getControl().setOnAction(new ClipboardCopyItemHandler(getApp(), () -> viewModel));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.CLIPBOARD_GROUP, 200, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.CUT), new FontIconView(StorageUiIcons.CUT)),
                NavigatorActions.Name.CUT_TO_CLIPBOARD, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onFile(viewModel));
                getControl().setOnAction(new ClipboardCutItemHandler(getApp(), () -> viewModel));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.CLIPBOARD_GROUP, 300, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.PASTE), new FontIconView(StorageUiIcons.PASTE)),
                NavigatorActions.Name.PASTE_FROM_CLIPBOARD, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onEmptyPlace(viewModel));
                getControl().disableProperty().bind(AreaConditions.pasteDisabled(getApp().getClipboard()));
                getControl().setOnAction(new ClipboardPasteItemHandler(
                        getApp(), () -> viewModel, NavigatorAreaPort::getDirectory));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
                getControl().disableProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.CLIPBOARD_GROUP, 400, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.PASTE_INTO_FOLDER),
                new FontIconView(StorageUiIcons.PASTE)),
                NavigatorActions.Name.PASTE_INTO_FOLDER, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onFolder(viewModel));
                getControl().disableProperty().bind(AreaConditions.pasteDisabled(getApp().getClipboard()));
                getControl().setOnAction(new ClipboardPasteItemHandler(
                        getApp(), () -> viewModel, NavigatorAreaPort::getFile));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
                getControl().disableProperty().unbind();
            }
        });
    }

    private void registerCreateItems() {
        register(NavigatorAreaSlots.AreaMenu.CREATE_GROUP, 100, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.CREATE_FOLDER)),
                NavigatorActions.Name.CREATE_FOLDER, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onEmptyPlace(viewModel));
                getControl().setOnAction(new CreateFolderItemHandler(getApp(), () -> viewModel));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.CREATE_GROUP, 200, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.CREATE_FILE)), NavigatorActions.Name.CREATE_FILE,
                actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onEmptyPlace(viewModel));
                getControl().setOnAction(new CreateFileItemHandler(getApp(), () -> viewModel));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });
    }

    private void registerSendItems() {
        register(NavigatorAreaSlots.AreaMenu.OTHER_PANEL_GROUP, 100, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.COPY_TO_PANEL)),
                NavigatorActions.Name.COPY, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onFile(viewModel));
                getControl().setOnAction(new CopyItemHandler(getApp(), () -> viewModel));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.OTHER_PANEL_GROUP, 200, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.MOVE_TO_PANEL)),
                NavigatorActions.Name.MOVE, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onFile(viewModel));
                getControl().setOnAction(new MoveItemHandler(getApp(), () -> viewModel));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.OTHER_PANEL_GROUP, 300, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.SEND_TO)),
                NavigatorActions.Name.SEND_TO, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onFile(viewModel));
                getControl().setOnAction(new SendItemHandler(
                        getApp(), () -> viewModel, NavigatorAreaPort::getFile));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.OTHER_PANEL_GROUP, 400, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.SEND_CURRENT)),
                NavigatorActions.Name.SEND_CURRENT, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                // it is here only to carry the hotkey of the action, so it is never shown
                getControl().setVisible(false);
                getControl().setOnAction(new SendItemHandler(
                        getApp(), () -> viewModel, NavigatorAreaPort::getDirectory));
            }
        });
    }

    private void registerModifyItems() {
        register(NavigatorAreaSlots.AreaMenu.MODIFY_GROUP, 100, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.RENAME),
                        new FontIconView(StorageUiIcons.RENAME)),
                NavigatorActions.Name.RENAME, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onFile(viewModel));
                getControl().setOnAction(new RenameItemHandler(getApp(), () -> viewModel));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.MODIFY_GROUP, 200, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.DELETE),
                        new FontIconView(StorageUiIcons.DELETE)),
                NavigatorActions.Name.DELETE, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onFile(viewModel));
                getControl().setOnAction(new DeleteItemHandler(getApp(), () -> viewModel));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });
    }

    private void registerMarkItems() {
        register(NavigatorAreaSlots.AreaMenu.MARK_GROUP, 100, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.MARK_ALL)),
                NavigatorActions.Name.MARK_ALL, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().setOnAction(new MarkItemHandler(getApp(), () -> viewModel, true));
            }
        });

        register(NavigatorAreaSlots.AreaMenu.MARK_GROUP, 200, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.UNMARK_ALL)),
                NavigatorActions.Name.UNMARK_ALL, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().setOnAction(new MarkItemHandler(getApp(), () -> viewModel, false));
            }
        });

        register(NavigatorAreaSlots.AreaMenu.MARK_GROUP, 300, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.INVERT_MARKING)),
                NavigatorActions.Name.INVERT_MARKING, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().setOnAction(new InvertMarkItemHandler(getApp(), () -> viewModel));
            }
        });
    }

    private void registerPropertiesItems() {
        register(NavigatorAreaSlots.AreaMenu.PROPERTIES_GROUP, 100, () -> new ActionControlProvider<>(
                new MenuItem(getI18nText(AppNavigatorBundle.Registrars.PROPERTIES),
                        new FontIconView(StorageUiIcons.PROPERTIES)),
                NavigatorActions.Name.PROPERTIES, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                var viewModel = view.getViewModel();
                getControl().visibleProperty().bind(onFile(viewModel));
                getControl().setOnAction(new PropertiesItemHandler(getApp(), () -> viewModel));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });
    }
}
