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

package com.techsenger.greywolf.core.slots;

import com.techsenger.greywolf.core.AppShellView;
import com.techsenger.shellfx.material.slot.ContextMenuSlot;
import com.techsenger.shellfx.material.slot.GroupSlot;
import com.techsenger.shellfx.material.slot.MenuBarSlot;
import com.techsenger.shellfx.material.slot.MenuSlot;
import javafx.scene.control.MenuItem;

/**
 * The slots - menus and menu groups - GreyWolf' own shell menu bar offers.
 *
 * @author Pavel Castornii
 */
public final class AppShellSlots {

    public static final class FileMenu {

        public static final MenuSlot<AppShellView> MENU = new MenuSlot<>(AppShellView.class, "File");

        public static final GroupSlot<AppShellView, MenuItem> NEW_GROUP =
                new GroupSlot<>(AppShellView.class, "New");

        public static final GroupSlot<AppShellView, MenuItem> RUN_GROUP =
                new GroupSlot<>(AppShellView.class, "Run");

        public static final GroupSlot<AppShellView, MenuItem> OPEN_GROUP =
                new GroupSlot<>(AppShellView.class, "Open");

        public static final GroupSlot<AppShellView, MenuItem> LIFECYCLE_GROUP =
                new GroupSlot<>(AppShellView.class, "Lifecycle");

        private FileMenu() {
            // empty
        }
    }

    public static final class ViewMenu {

        public static final MenuSlot<AppShellView> MENU = new MenuSlot<>(AppShellView.class, "View");

        private ViewMenu() {
            // empty
        }
    }

    public static final class ToolsMenu {

        public static final MenuSlot<AppShellView> MENU = new MenuSlot<>(AppShellView.class, "Tools");

        public static final GroupSlot<AppShellView, MenuItem> BASE_GROUP =
                new GroupSlot<>(AppShellView.class, "Base");

        public static final GroupSlot<AppShellView, MenuItem> PLUGINS_GROUP =
                new GroupSlot<>(AppShellView.class, "Plugins");

        public static final GroupSlot<AppShellView, MenuItem> SETTINGS_GROUP =
                new GroupSlot<>(AppShellView.class, "Settings");

        private ToolsMenu() {
            // empty
        }
    }

    public static final class DevToolsMenu {

        public static final MenuSlot<AppShellView> MENU =
                new MenuSlot<>(AppShellView.class, "DevTools");

        public static final GroupSlot<AppShellView, MenuItem> BASE_GROUP =
                new GroupSlot<>(AppShellView.class, "Base");

        private DevToolsMenu() {
            // empty
        }
    }

    public static final class HelpMenu {

        public static final MenuSlot<AppShellView> MENU = new MenuSlot<>(AppShellView.class, "Help");

        public static final GroupSlot<AppShellView, MenuItem> BASE_GROUP =
                new GroupSlot<>(AppShellView.class, "Base");

        private HelpMenu() {
            // empty
        }
    }

    /**
     * The popup the &quot;+&quot; button of the top-level workspace shows, letting plugins (navigator, terminal,
     * ...) contribute a &quot;New Xxx&quot; item that opens a top-level tab.
     */
    public static final class NewMenu {

        public static final ContextMenuSlot<AppShellView> MENU =
                new ContextMenuSlot<>(AppShellView.class, "New");

        public static final GroupSlot<AppShellView, MenuItem> DEFAULT_GROUP =
                new GroupSlot<>(AppShellView.class, "Default");

        private NewMenu() {
            // empty
        }
    }

    /**
     * The menu bar of {@link AppShellView}; the File/View/Tools/Help menus, and those of plugins, are put
     * into it.
     */
    public static final MenuBarSlot<AppShellView> MAIN_MENU =
            new MenuBarSlot<>(AppShellView.class, "MainMenu");

    private AppShellSlots() {
        // empty
    }
}
