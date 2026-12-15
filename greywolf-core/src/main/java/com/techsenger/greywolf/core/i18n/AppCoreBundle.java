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

package com.techsenger.greywolf.core.i18n;

import com.techsenger.shellfx.base.i18n.TextBundle;
import com.techsenger.shellfx.base.i18n.TextKey;

/**
 * The bundle of the texts of the module: the keys of its texts. The texts of a package are grouped in the
 * class named after it, the texts of no single package are the constants of this class.
 *
 * @author Pavel Castornii
 */
public final class AppCoreBundle implements TextBundle {

    /**
     * The texts of the {@code about} package.
     */
    public static final class About {

        public static final TextKey TITLE = new TextKey(AppCoreBundle.class, "about.title");

        public static final TextKey COPYRIGHT = new TextKey(AppCoreBundle.class, "about.copyright");

        public static final TextKey PROJECT_PAGE = new TextKey(AppCoreBundle.class, "about.projectPage");

        public static final TextKey LICENSE = new TextKey(AppCoreBundle.class, "about.license");

        public static final TextKey SUPPORT = new TextKey(AppCoreBundle.class, "about.support");

        public static final TextKey CONTRIBUTE = new TextKey(AppCoreBundle.class, "about.contribute");

        public static final TextKey DONATE = new TextKey(AppCoreBundle.class, "about.donate");

        private About() {
            // empty
        }
    }

    /**
     * The texts of the {@code panels} package.
     */
    public static final class Panels {

        public static final TextKey DUAL_PANELS_TITLE = new TextKey(AppCoreBundle.class, "panels.dualPanelsTitle");

        public static final TextKey MOVE_TO_TOP_LEVEL = new TextKey(AppCoreBundle.class, "panels.moveToTopLevel");

        public static final TextKey MOVE_TO_OTHER_PANEL = new TextKey(AppCoreBundle.class, "panels.moveToOtherPanel");

        private Panels() {
            // empty
        }
    }

    /**
     * The texts of the {@code plugin} package.
     */
    public static final class Plugin {

        public static final TextKey TITLE = new TextKey(AppCoreBundle.class, "plugin.title");

        public static final TextKey NAME = new TextKey(AppCoreBundle.class, "plugin.name");

        public static final TextKey VERSION = new TextKey(AppCoreBundle.class, "plugin.version");

        public static final TextKey STATE = new TextKey(AppCoreBundle.class, "plugin.state");

        public static final TextKey CATEGORY = new TextKey(AppCoreBundle.class, "plugin.category");

        public static final TextKey VENDOR = new TextKey(AppCoreBundle.class, "plugin.vendor");

        public static final TextKey PRICING = new TextKey(AppCoreBundle.class, "plugin.pricing");

        public static final TextKey LICENSE = new TextKey(AppCoreBundle.class, "plugin.license");

        public static final TextKey HOMEPAGE = new TextKey(AppCoreBundle.class, "plugin.homepage");

        public static final TextKey DESCRIPTION = new TextKey(AppCoreBundle.class, "plugin.description");

        public static final TextKey CLOSE = new TextKey(AppCoreBundle.class, "plugin.close");

        public static final TextKey ADD = new TextKey(AppCoreBundle.class, "plugin.add");

        public static final TextKey REMOVE = new TextKey(AppCoreBundle.class, "plugin.remove");

        public static final TextKey INSTALL = new TextKey(AppCoreBundle.class, "plugin.install");

        public static final TextKey UNINSTALL = new TextKey(AppCoreBundle.class, "plugin.uninstall");

        public static final TextKey ACTIVATE = new TextKey(AppCoreBundle.class, "plugin.activate");

        public static final TextKey DEACTIVATE = new TextKey(AppCoreBundle.class, "plugin.deactivate");

        public static final TextKey REFRESH = new TextKey(AppCoreBundle.class, "plugin.refresh");

        public static final TextKey AVAILABLE = new TextKey(AppCoreBundle.class, "plugin.available");

        public static final TextKey INSTALLED = new TextKey(AppCoreBundle.class, "plugin.installed");

        public static final TextKey ACTIVATED = new TextKey(AppCoreBundle.class, "plugin.activated");

        public static final TextKey CATEGORY_SYSTEM = new TextKey(AppCoreBundle.class, "plugin.categorySystem");

        public static final TextKey CATEGORY_TOOLS = new TextKey(AppCoreBundle.class, "plugin.categoryTools");

        public static final TextKey CATEGORY_VIEWERS = new TextKey(AppCoreBundle.class, "plugin.categoryViewers");

        public static final TextKey CATEGORY_EDITORS = new TextKey(AppCoreBundle.class, "plugin.categoryEditors");

        public static final TextKey CATEGORY_STORAGES = new TextKey(AppCoreBundle.class, "plugin.categoryStorages");

        public static final TextKey CATEGORY_DEVTOOLS = new TextKey(AppCoreBundle.class, "plugin.categoryDevtools");

        public static final TextKey FREE = new TextKey(AppCoreBundle.class, "plugin.free");

        public static final TextKey PAID = new TextKey(AppCoreBundle.class, "plugin.paid");

        public static final TextKey THIRD_PARTY_WARNING = new TextKey(AppCoreBundle.class, "plugin.thirdPartyWarning");

        public static final TextKey READ_FAILED = new TextKey(AppCoreBundle.class, "plugin.readFailed");

        public static final TextKey ARCHIVE_FILTER = new TextKey(AppCoreBundle.class, "plugin.archiveFilter");

        public static final TextKey ALL_FILES_FILTER = new TextKey(AppCoreBundle.class, "plugin.allFilesFilter");

        public static final TextKey ADD_FAILED = new TextKey(AppCoreBundle.class, "plugin.addFailed");

        public static final TextKey REMOVING = new TextKey(AppCoreBundle.class, "plugin.removing");

        public static final TextKey INSTALLING = new TextKey(AppCoreBundle.class, "plugin.installing");

        public static final TextKey UNINSTALLING = new TextKey(AppCoreBundle.class, "plugin.uninstalling");

        public static final TextKey ACTIVATING = new TextKey(AppCoreBundle.class, "plugin.activating");

        public static final TextKey DEACTIVATING = new TextKey(AppCoreBundle.class, "plugin.deactivating");

        public static final TextKey REMOVE_FAILED = new TextKey(AppCoreBundle.class, "plugin.removeFailed");

        public static final TextKey INSTALL_FAILED = new TextKey(AppCoreBundle.class, "plugin.installFailed");

        public static final TextKey UNINSTALL_FAILED = new TextKey(AppCoreBundle.class, "plugin.uninstallFailed");

        public static final TextKey ACTIVATE_FAILED = new TextKey(AppCoreBundle.class, "plugin.activateFailed");

        public static final TextKey DEACTIVATE_FAILED = new TextKey(AppCoreBundle.class, "plugin.deactivateFailed");

        private Plugin() {
            // empty
        }
    }

    /**
     * The texts of the {@code registrars} package.
     */
    public static final class Registrars {

        public static final TextKey FILE_MENU = new TextKey(AppCoreBundle.class, "registrars.fileMenu");

        public static final TextKey DUAL_PANELS = new TextKey(AppCoreBundle.class, "registrars.dualPanels");

        public static final TextKey NEXT_THEME = new TextKey(AppCoreBundle.class, "registrars.nextTheme");

        public static final TextKey EXIT = new TextKey(AppCoreBundle.class, "registrars.exit");

        public static final TextKey VIEW_MENU = new TextKey(AppCoreBundle.class, "registrars.viewMenu");

        public static final TextKey TOOLS_MENU = new TextKey(AppCoreBundle.class, "registrars.toolsMenu");

        public static final TextKey PLUGINS = new TextKey(AppCoreBundle.class, "registrars.plugins");

        public static final TextKey BOOKMARKS = new TextKey(AppCoreBundle.class, "registrars.bookmarks");

        public static final TextKey SETTINGS = new TextKey(AppCoreBundle.class, "registrars.settings");

        public static final TextKey DEVTOOLS_MENU = new TextKey(AppCoreBundle.class, "registrars.devtoolsMenu");

        public static final TextKey HELP_MENU = new TextKey(AppCoreBundle.class, "registrars.helpMenu");

        public static final TextKey ABOUT = new TextKey(AppCoreBundle.class, "registrars.about");

        public static final TextKey UNTITLED_WINDOW = new TextKey(AppCoreBundle.class, "registrars.untitledWindow");

        public static final TextKey CLOSE_TABS = new TextKey(AppCoreBundle.class, "registrars.closeTabs");

        public static final TextKey CLOSE_WINDOWS = new TextKey(AppCoreBundle.class, "registrars.closeWindows");

        public static final TextKey CLOSE_TABS_AND_WINDOWS =
                new TextKey(AppCoreBundle.class, "registrars.closeTabsAndWindows");

        private Registrars() {
            // empty
        }
    }

    public static final TextKey NEW = new TextKey(AppCoreBundle.class, "new");

    private AppCoreBundle() {
        // empty
    }
}
