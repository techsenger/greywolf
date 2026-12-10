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
import com.techsenger.greywolf.system.navigator.actions.NavigatorActions.Name;
import com.techsenger.greywolf.system.navigator.area.ContextTarget;
import com.techsenger.greywolf.system.navigator.area.NavigatorAreaPort;
import com.techsenger.greywolf.system.navigator.area.NavigatorAreaView;
import com.techsenger.greywolf.system.navigator.slots.NavigatorAreaSlots;
import com.techsenger.greywolf.storage.ui.slots.ActionFileOwnerSlots;
import com.techsenger.greywolf.storage.ui.style.StorageUiIcons;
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
            NavigatorAreaPort areaPort = view.getViewModel();
            var condition = Bindings.createBooleanBinding(() -> {
                var file = areaPort.getFile();
                return !(areaPort.getContextTarget() == ContextTarget.FILE && file != null && file.isParentEntry());
            }, areaPort.contextTargetProperty(), areaPort.fileProperty());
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

    private static ObservableValue<Boolean> onFile(NavigatorAreaPort areaPort) {
        return areaPort.contextTargetProperty().map(target -> target == ContextTarget.FILE);
    }

    private static ObservableValue<Boolean> onFolder(NavigatorAreaPort areaPort) {
        return Bindings.createBooleanBinding(() -> {
            var file = areaPort.getFile();
            return areaPort.getContextTarget() == ContextTarget.FILE && file != null
                    && (file.isDirectory() || file.isDirectoryLink());
        }, areaPort.contextTargetProperty(), areaPort.fileProperty());
    }

    private static ObservableValue<Boolean> onRunnable(NavigatorAreaPort areaPort) {
        return Bindings.createBooleanBinding(() -> {
            var file = areaPort.getFile();
            return areaPort.getContextTarget() == ContextTarget.FILE && file != null && file.isRunnable();
        }, areaPort.contextTargetProperty(), areaPort.fileProperty());
    }

    private static ObservableValue<Boolean> onEmptyPlace(NavigatorAreaPort areaPort) {
        return areaPort.contextTargetProperty().map(target -> target == ContextTarget.SPACE);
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
                new MenuItem("_Run"), Name.RUN, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onRunnable(areaPort));
                getControl().setOnAction(new RunItemHandler(getApp(), () -> areaPort));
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
                new MenuItem("_Open"), Name.OPEN, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onFolder(areaPort));
                getControl().setOnAction(new OpenItemHandler(getApp(), () -> areaPort));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(ActionFileOwnerSlots.OPEN_GROUP, 200, NavigatorAreaView.class, () -> new ActionControlProvider<>(
                new MenuItem("Open in New _Tab"), Name.OPEN_IN_NEW_TAB, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onFolder(areaPort));
                getControl().setOnAction(new OpenInNewTabItemHandler(
                        getApp(), () -> areaPort, NavigatorAreaPort::getFile));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(ActionFileOwnerSlots.OPEN_GROUP, 300, NavigatorAreaView.class, () -> new ActionControlProvider<>(
                new MenuItem("Open in _System"), Name.OPEN_IN_SYSTEM, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onFile(areaPort));
                getControl().setOnAction(new OpenInSystemItemHandler(getApp(), () -> areaPort));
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
                new MenuItem("_Copy", new FontIconView(StorageUiIcons.COPY)),
                Name.COPY_TO_CLIPBOARD, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onFile(areaPort));
                getControl().setOnAction(new ClipboardCopyItemHandler(getApp(), () -> areaPort));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.CLIPBOARD_GROUP, 200, () -> new ActionControlProvider<>(
                new MenuItem("Cu_t", new FontIconView(StorageUiIcons.CUT)),
                Name.CUT_TO_CLIPBOARD, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onFile(areaPort));
                getControl().setOnAction(new ClipboardCutItemHandler(getApp(), () -> areaPort));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.CLIPBOARD_GROUP, 300, () -> new ActionControlProvider<>(
                new MenuItem("_Paste", new FontIconView(StorageUiIcons.PASTE)),
                Name.PASTE_FROM_CLIPBOARD, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onEmptyPlace(areaPort));
                getControl().disableProperty().bind(AreaConditions.pasteDisabled(getApp().getClipboard()));
                getControl().setOnAction(new ClipboardPasteItemHandler(
                        getApp(), () -> areaPort, NavigatorAreaPort::getDirectory));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
                getControl().disableProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.CLIPBOARD_GROUP, 400, () -> new ActionControlProvider<>(
                new MenuItem("Paste into _Folder", new FontIconView(StorageUiIcons.PASTE)),
                Name.PASTE_INTO_FOLDER, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onFolder(areaPort));
                getControl().disableProperty().bind(AreaConditions.pasteDisabled(getApp().getClipboard()));
                getControl().setOnAction(new ClipboardPasteItemHandler(
                        getApp(), () -> areaPort, NavigatorAreaPort::getFile));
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
                new MenuItem("Create _Folder"), Name.CREATE_FOLDER, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onEmptyPlace(areaPort));
                getControl().setOnAction(new CreateFolderItemHandler(getApp(), () -> areaPort));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.CREATE_GROUP, 200, () -> new ActionControlProvider<>(
                new MenuItem("Create F_ile"), Name.CREATE_FILE, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onEmptyPlace(areaPort));
                getControl().setOnAction(new CreateFileItemHandler(getApp(), () -> areaPort));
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
                new MenuItem("Co_py to Other Panel"), Name.COPY, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onFile(areaPort));
                getControl().setOnAction(new CopyItemHandler(getApp(), () -> areaPort));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.OTHER_PANEL_GROUP, 200, () -> new ActionControlProvider<>(
                new MenuItem("_Move to Other Panel"), Name.MOVE, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onFile(areaPort));
                getControl().setOnAction(new MoveItemHandler(getApp(), () -> areaPort));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.OTHER_PANEL_GROUP, 300, () -> new ActionControlProvider<>(
                new MenuItem("Send _to Other Panel"), Name.SEND_TO, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onFile(areaPort));
                getControl().setOnAction(new SendItemHandler(
                        getApp(), () -> areaPort, NavigatorAreaPort::getFile));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.OTHER_PANEL_GROUP, 400, () -> new ActionControlProvider<>(
                new MenuItem("Send Current to _Other Panel"), Name.SEND_CURRENT, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                // it is here only to carry the hotkey of the action, so it is never shown
                getControl().setVisible(false);
                getControl().setOnAction(new SendItemHandler(
                        getApp(), () -> areaPort, NavigatorAreaPort::getDirectory));
            }
        });
    }

    private void registerModifyItems() {
        register(NavigatorAreaSlots.AreaMenu.MODIFY_GROUP, 100, () -> new ActionControlProvider<>(
                new MenuItem("_Rename", new FontIconView(StorageUiIcons.RENAME)),
                Name.RENAME, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onFile(areaPort));
                getControl().setOnAction(new RenameItemHandler(getApp(), () -> areaPort));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });

        register(NavigatorAreaSlots.AreaMenu.MODIFY_GROUP, 200, () -> new ActionControlProvider<>(
                new MenuItem("_Delete", new FontIconView(StorageUiIcons.DELETE)),
                Name.DELETE, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onFile(areaPort));
                getControl().setOnAction(new DeleteItemHandler(getApp(), () -> areaPort));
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
                new MenuItem("Mark _All"), Name.MARK_ALL, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().setOnAction(new MarkItemHandler(getApp(), () -> areaPort, true));
            }
        });

        register(NavigatorAreaSlots.AreaMenu.MARK_GROUP, 200, () -> new ActionControlProvider<>(
                new MenuItem("U_nmark All"), Name.UNMARK_ALL, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().setOnAction(new MarkItemHandler(getApp(), () -> areaPort, false));
            }
        });

        register(NavigatorAreaSlots.AreaMenu.MARK_GROUP, 300, () -> new ActionControlProvider<>(
                new MenuItem("_Invert Marking"), Name.INVERT_MARKING, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().setOnAction(new InvertMarkItemHandler(getApp(), () -> areaPort));
            }
        });
    }

    private void registerPropertiesItems() {
        register(NavigatorAreaSlots.AreaMenu.PROPERTIES_GROUP, 100, () -> new ActionControlProvider<>(
                new MenuItem("_Properties", new FontIconView(StorageUiIcons.PROPERTIES)),
                Name.PROPERTIES, actionRegistry) {

            @Override
            public void initialize(NavigatorAreaView view) {
                super.initialize(view);
                NavigatorAreaPort areaPort = view.getViewModel();
                getControl().visibleProperty().bind(onFile(areaPort));
                getControl().setOnAction(new PropertiesItemHandler(getApp(), () -> areaPort));
            }

            @Override
            public void deinitialize(NavigatorAreaView view) {
                super.deinitialize(view);
                getControl().visibleProperty().unbind();
            }
        });
    }
}
