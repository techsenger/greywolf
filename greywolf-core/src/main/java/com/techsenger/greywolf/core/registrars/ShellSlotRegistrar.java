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

import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.slots.AppShellSlots;
import com.techsenger.greywolf.core.registrar.AbstractAppSlotRegistrar;

/**
 * Builds the tree of slots of GreyWolf' own shell menus - permanently, since greywolf-core is never
 * deactivated.
 *
 * @author Pavel Castornii
 */
public class ShellSlotRegistrar extends AbstractAppSlotRegistrar {

    public ShellSlotRegistrar(GreyWolfApp app) {
        super(app);
    }

    @Override
    public void register() {
        register(AppShellSlots.MAIN_MENU, 100, AppShellSlots.FileMenu.MENU);
        register(AppShellSlots.MAIN_MENU, 300, AppShellSlots.ViewMenu.MENU);
        register(AppShellSlots.MAIN_MENU, 400, AppShellSlots.ToolsMenu.MENU);
        register(AppShellSlots.MAIN_MENU, 600, AppShellSlots.HelpMenu.MENU);

        register(AppShellSlots.FileMenu.MENU, 100, AppShellSlots.FileMenu.NEW_GROUP);
        register(AppShellSlots.FileMenu.MENU, 200, AppShellSlots.FileMenu.RUN_GROUP);
        register(AppShellSlots.FileMenu.MENU, 300, AppShellSlots.FileMenu.OPEN_GROUP);
        register(AppShellSlots.FileMenu.MENU, 10000, AppShellSlots.FileMenu.LIFECYCLE_GROUP);

        register(AppShellSlots.ToolsMenu.MENU, 100, AppShellSlots.ToolsMenu.BASE_GROUP);
        register(AppShellSlots.ToolsMenu.MENU, 10000, AppShellSlots.ToolsMenu.PLUGINS_GROUP);
        register(AppShellSlots.ToolsMenu.MENU, 10100, AppShellSlots.ToolsMenu.SETTINGS_GROUP);
        register(AppShellSlots.ToolsMenu.BASE_GROUP, 10000, AppShellSlots.DevToolsMenu.MENU);

        register(AppShellSlots.DevToolsMenu.MENU, 100, AppShellSlots.DevToolsMenu.BASE_GROUP);

        register(AppShellSlots.HelpMenu.MENU, 100, AppShellSlots.HelpMenu.BASE_GROUP);
    }
}
