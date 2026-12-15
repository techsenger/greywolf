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

package com.techsenger.greywolf.system.navigator.i18n;

import com.techsenger.shellfx.base.i18n.TextBundle;
import com.techsenger.shellfx.base.i18n.TextKey;

/**
 * The bundle of the texts of the module: the keys of its texts. The texts of a package are grouped in the
 * class named after it, the texts of no single package are the constants of this class.
 *
 * @author Pavel Castornii
 */
public final class AppNavigatorBundle implements TextBundle {

    /**
     * The texts of the {@code actions} package.
     */
    public static final class Actions {

        public static final TextKey NEW_NAVIGATOR = new TextKey(AppNavigatorBundle.class, "actions.newNavigator");

        public static final TextKey CREATE_FOLDER = new TextKey(AppNavigatorBundle.class, "actions.createFolder");

        public static final TextKey CREATE_FILE = new TextKey(AppNavigatorBundle.class, "actions.createFile");

        public static final TextKey COPY = new TextKey(AppNavigatorBundle.class, "actions.copy");

        public static final TextKey MOVE = new TextKey(AppNavigatorBundle.class, "actions.move");

        public static final TextKey RENAME = new TextKey(AppNavigatorBundle.class, "actions.rename");

        public static final TextKey DELETE = new TextKey(AppNavigatorBundle.class, "actions.delete");

        public static final TextKey PROPERTIES = new TextKey(AppNavigatorBundle.class, "actions.properties");

        public static final TextKey MARK = new TextKey(AppNavigatorBundle.class, "actions.mark");

        public static final TextKey UNMARK = new TextKey(AppNavigatorBundle.class, "actions.unmark");

        public static final TextKey INVERT_MARKING = new TextKey(AppNavigatorBundle.class, "actions.invertMarking");

        public static final TextKey MARK_ALL = new TextKey(AppNavigatorBundle.class, "actions.markAll");

        public static final TextKey UNMARK_ALL = new TextKey(AppNavigatorBundle.class, "actions.unmarkAll");

        public static final TextKey COPY_TO_CLIPBOARD =
                new TextKey(AppNavigatorBundle.class, "actions.copyToClipboard");

        public static final TextKey CUT_TO_CLIPBOARD = new TextKey(AppNavigatorBundle.class, "actions.cutToClipboard");

        public static final TextKey PASTE_FROM_CLIPBOARD =
                new TextKey(AppNavigatorBundle.class, "actions.pasteFromClipboard");

        public static final TextKey PASTE_INTO_FOLDER =
                new TextKey(AppNavigatorBundle.class, "actions.pasteIntoFolder");

        public static final TextKey RUN = new TextKey(AppNavigatorBundle.class, "actions.run");

        public static final TextKey OPEN = new TextKey(AppNavigatorBundle.class, "actions.open");

        public static final TextKey OPEN_IN_NEW_TAB = new TextKey(AppNavigatorBundle.class, "actions.openInNewTab");

        public static final TextKey OPEN_IN_SYSTEM = new TextKey(AppNavigatorBundle.class, "actions.openInSystem");

        public static final TextKey SEND_TO = new TextKey(AppNavigatorBundle.class, "actions.sendTo");

        public static final TextKey SEND_CURRENT = new TextKey(AppNavigatorBundle.class, "actions.sendCurrent");

        public static final TextKey MODE_LIST = new TextKey(AppNavigatorBundle.class, "actions.modeList");

        public static final TextKey MODE_TILES = new TextKey(AppNavigatorBundle.class, "actions.modeTiles");

        public static final TextKey MODE_DETAILS = new TextKey(AppNavigatorBundle.class, "actions.modeDetails");

        public static final TextKey COLUMN_SIZE = new TextKey(AppNavigatorBundle.class, "actions.columnSize");

        public static final TextKey COLUMN_TYPE = new TextKey(AppNavigatorBundle.class, "actions.columnType");

        public static final TextKey COLUMN_LAST_MODIFIED =
                new TextKey(AppNavigatorBundle.class, "actions.columnLastModified");

        public static final TextKey LOCATION_TREE = new TextKey(AppNavigatorBundle.class, "actions.locationTree");

        public static final TextKey LOCATION_PLACES = new TextKey(AppNavigatorBundle.class, "actions.locationPlaces");

        public static final TextKey LOCATION_TREE_AND_PLACES =
                new TextKey(AppNavigatorBundle.class, "actions.locationTreeAndPlaces");

        public static final TextKey FILE_GROUP = new TextKey(AppNavigatorBundle.class, "actions.fileGroup");

        public static final TextKey MARK_GROUP = new TextKey(AppNavigatorBundle.class, "actions.markGroup");

        public static final TextKey CLIPBOARD_GROUP = new TextKey(AppNavigatorBundle.class, "actions.clipboardGroup");

        public static final TextKey OPEN_GROUP = new TextKey(AppNavigatorBundle.class, "actions.openGroup");

        public static final TextKey OTHER_PANEL_GROUP =
                new TextKey(AppNavigatorBundle.class, "actions.otherPanelGroup");

        public static final TextKey VIEW_GROUP = new TextKey(AppNavigatorBundle.class, "actions.viewGroup");

        private Actions() {
            // empty
        }
    }

    /**
     * The texts of the {@code area} package.
     */
    public static final class Area {

        public static final TextKey CLIPBOARD_EMPTY = new TextKey(AppNavigatorBundle.class, "area.clipboardEmpty");

        public static final TextKey NOTHING_TO_DELETE = new TextKey(AppNavigatorBundle.class, "area.nothingToDelete");

        public static final TextKey NOTHING_TO_COPY = new TextKey(AppNavigatorBundle.class, "area.nothingToCopy");

        public static final TextKey NOTHING_TO_MOVE = new TextKey(AppNavigatorBundle.class, "area.nothingToMove");

        public static final TextKey NOTHING_SELECTED = new TextKey(AppNavigatorBundle.class, "area.nothingSelected");

        public static final TextKey RUN_FAILED = new TextKey(AppNavigatorBundle.class, "area.runFailed");

        public static final TextKey OPEN_FAILED = new TextKey(AppNavigatorBundle.class, "area.openFailed");

        public static final TextKey NAME_EMPTY = new TextKey(AppNavigatorBundle.class, "area.nameEmpty");

        public static final TextKey NAME_HAS_SEPARATOR = new TextKey(AppNavigatorBundle.class, "area.nameHasSeparator");

        public static final TextKey FILE_NAME_EMPTY = new TextKey(AppNavigatorBundle.class, "area.fileNameEmpty");

        public static final TextKey FILE_NAME_HAS_SEPARATOR =
                new TextKey(AppNavigatorBundle.class, "area.fileNameHasSeparator");

        public static final TextKey FOLDER_NAME_EMPTY = new TextKey(AppNavigatorBundle.class, "area.folderNameEmpty");

        public static final TextKey FOLDER_NAME_HAS_SEPARATOR =
                new TextKey(AppNavigatorBundle.class, "area.folderNameHasSeparator");

        public static final TextKey ENTRY_EXISTS = new TextKey(AppNavigatorBundle.class, "area.entryExists");

        public static final TextKey RENAME_DENIED = new TextKey(AppNavigatorBundle.class, "area.renameDenied");

        public static final TextKey GONE = new TextKey(AppNavigatorBundle.class, "area.gone");

        public static final TextKey RENAME_FAILED = new TextKey(AppNavigatorBundle.class, "area.renameFailed");

        public static final TextKey FILE_EXISTS = new TextKey(AppNavigatorBundle.class, "area.fileExists");

        public static final TextKey FOLDER_EXISTS = new TextKey(AppNavigatorBundle.class, "area.folderExists");

        public static final TextKey CREATE_FILE_DENIED = new TextKey(AppNavigatorBundle.class, "area.createFileDenied");

        public static final TextKey CREATE_FOLDER_DENIED =
                new TextKey(AppNavigatorBundle.class, "area.createFolderDenied");

        public static final TextKey CREATE_FILE_FAILED = new TextKey(AppNavigatorBundle.class, "area.createFileFailed");

        public static final TextKey CREATE_FOLDER_FAILED =
                new TextKey(AppNavigatorBundle.class, "area.createFolderFailed");

        private Area() {
            // empty
        }
    }

    /**
     * The texts of the {@code location} package.
     */
    public static final class Location {

        public static final TextKey FOLDER_TREE = new TextKey(AppNavigatorBundle.class, "location.folderTree");

        public static final TextKey USER_PLACES = new TextKey(AppNavigatorBundle.class, "location.userPlaces");

        public static final TextKey TREE = new TextKey(AppNavigatorBundle.class, "location.tree");

        public static final TextKey PLACES = new TextKey(AppNavigatorBundle.class, "location.places");

        public static final TextKey TREE_AND_PLACES = new TextKey(AppNavigatorBundle.class, "location.treeAndPlaces");

        private Location() {
            // empty
        }
    }

    /**
     * The texts of the {@code mark} package.
     */
    public static final class Mark {

        public static final TextKey MARKING = new TextKey(AppNavigatorBundle.class, "mark.marking");

        public static final TextKey UNMARKING = new TextKey(AppNavigatorBundle.class, "mark.unmarking");

        public static final TextKey MASK = new TextKey(AppNavigatorBundle.class, "mark.mask");

        public static final TextKey ENTRY_TYPE = new TextKey(AppNavigatorBundle.class, "mark.entryType");

        public static final TextKey FILE_TYPE = new TextKey(AppNavigatorBundle.class, "mark.fileType");

        public static final TextKey CANCEL = new TextKey(AppNavigatorBundle.class, "mark.cancel");

        public static final TextKey APPLY = new TextKey(AppNavigatorBundle.class, "mark.apply");

        public static final TextKey OK = new TextKey(AppNavigatorBundle.class, "mark.ok");

        private Mark() {
            // empty
        }
    }

    /**
     * The texts of the {@code registrars} package.
     */
    public static final class Registrars {

        public static final TextKey RUN = new TextKey(AppNavigatorBundle.class, "registrars.run");

        public static final TextKey OPEN = new TextKey(AppNavigatorBundle.class, "registrars.open");

        public static final TextKey OPEN_IN_NEW_TAB = new TextKey(AppNavigatorBundle.class, "registrars.openInNewTab");

        public static final TextKey FILE_OPEN_IN_NEW_TAB =
                new TextKey(AppNavigatorBundle.class, "registrars.fileOpenInNewTab");

        public static final TextKey OPEN_IN_SYSTEM = new TextKey(AppNavigatorBundle.class, "registrars.openInSystem");

        public static final TextKey COPY = new TextKey(AppNavigatorBundle.class, "registrars.copy");

        public static final TextKey CUT = new TextKey(AppNavigatorBundle.class, "registrars.cut");

        public static final TextKey PASTE = new TextKey(AppNavigatorBundle.class, "registrars.paste");

        public static final TextKey PASTE_INTO_FOLDER =
                new TextKey(AppNavigatorBundle.class, "registrars.pasteIntoFolder");

        public static final TextKey CREATE_FOLDER = new TextKey(AppNavigatorBundle.class, "registrars.createFolder");

        public static final TextKey CREATE_FILE = new TextKey(AppNavigatorBundle.class, "registrars.createFile");

        public static final TextKey COPY_TO_PANEL = new TextKey(AppNavigatorBundle.class, "registrars.copyToPanel");

        public static final TextKey MOVE_TO_PANEL = new TextKey(AppNavigatorBundle.class, "registrars.moveToPanel");

        public static final TextKey SEND_TO = new TextKey(AppNavigatorBundle.class, "registrars.sendTo");

        public static final TextKey SEND_CURRENT = new TextKey(AppNavigatorBundle.class, "registrars.sendCurrent");

        public static final TextKey RENAME = new TextKey(AppNavigatorBundle.class, "registrars.rename");

        public static final TextKey DELETE = new TextKey(AppNavigatorBundle.class, "registrars.delete");

        public static final TextKey MARK_ALL = new TextKey(AppNavigatorBundle.class, "registrars.markAll");

        public static final TextKey UNMARK_ALL = new TextKey(AppNavigatorBundle.class, "registrars.unmarkAll");

        public static final TextKey INVERT_MARKING = new TextKey(AppNavigatorBundle.class, "registrars.invertMarking");

        public static final TextKey PROPERTIES = new TextKey(AppNavigatorBundle.class, "registrars.properties");

        public static final TextKey FILE_PROPERTIES =
                new TextKey(AppNavigatorBundle.class, "registrars.fileProperties");

        public static final TextKey MARK_MENU = new TextKey(AppNavigatorBundle.class, "registrars.markMenu");

        public static final TextKey MARK_ITEM = new TextKey(AppNavigatorBundle.class, "registrars.markItem");

        public static final TextKey UNMARK = new TextKey(AppNavigatorBundle.class, "registrars.unmark");

        public static final TextKey NAVIGATOR = new TextKey(AppNavigatorBundle.class, "registrars.navigator");

        public static final TextKey NEW_NAVIGATOR = new TextKey(AppNavigatorBundle.class, "registrars.newNavigator");

        public static final TextKey MODE_MENU = new TextKey(AppNavigatorBundle.class, "registrars.modeMenu");

        public static final TextKey MODE_LIST = new TextKey(AppNavigatorBundle.class, "registrars.modeList");

        public static final TextKey MODE_TILES = new TextKey(AppNavigatorBundle.class, "registrars.modeTiles");

        public static final TextKey MODE_DETAILS = new TextKey(AppNavigatorBundle.class, "registrars.modeDetails");

        public static final TextKey COLUMNS_MENU = new TextKey(AppNavigatorBundle.class, "registrars.columnsMenu");

        public static final TextKey LOCATION_TREE = new TextKey(AppNavigatorBundle.class, "registrars.locationTree");

        public static final TextKey LOCATION_PLACES =
                new TextKey(AppNavigatorBundle.class, "registrars.locationPlaces");

        public static final TextKey LOCATION_TREE_AND_PLACES =
                new TextKey(AppNavigatorBundle.class, "registrars.locationTreeAndPlaces");

        public static final TextKey BACK = new TextKey(AppNavigatorBundle.class, "registrars.back");

        public static final TextKey FORWARD =
                new TextKey(AppNavigatorBundle.class, "registrars.forward");

        public static final TextKey UP = new TextKey(AppNavigatorBundle.class, "registrars.up");

        public static final TextKey REFRESH =
                new TextKey(AppNavigatorBundle.class, "registrars.refresh");

        public static final TextKey CUT_TOOL_TIP = new TextKey(AppNavigatorBundle.class, "registrars.cutToolTip");

        public static final TextKey COPY_TO_CLIPBOARD_TOOL_TIP =
                new TextKey(AppNavigatorBundle.class, "registrars.copyToClipboardToolTip");

        public static final TextKey PASTE_FROM_CLIPBOARD_TOOL_TIP =
                new TextKey(AppNavigatorBundle.class, "registrars.pasteFromClipboardToolTip");

        public static final TextKey CREATE_FOLDER_TOOL_TIP =
                new TextKey(AppNavigatorBundle.class, "registrars.createFolderToolTip");

        public static final TextKey CREATE_FILE_TOOL_TIP =
                new TextKey(AppNavigatorBundle.class, "registrars.createFileToolTip");

        public static final TextKey RENAME_TOOL_TIP = new TextKey(AppNavigatorBundle.class, "registrars.renameToolTip");

        public static final TextKey DELETE_TOOL_TIP = new TextKey(AppNavigatorBundle.class, "registrars.deleteToolTip");

        public static final TextKey COPY_TO_PANEL_TOOL_TIP =
                new TextKey(AppNavigatorBundle.class, "registrars.copyToPanelToolTip");

        public static final TextKey MOVE_TO_PANEL_TOOL_TIP =
                new TextKey(AppNavigatorBundle.class, "registrars.moveToPanelToolTip");

        public static final TextKey PROPERTIES_TOOL_TIP =
                new TextKey(AppNavigatorBundle.class, "registrars.propertiesToolTip");

        public static final TextKey COLUMN_COUNT =
                new TextKey(AppNavigatorBundle.class, "registrars.columnCount");

        public static final TextKey REMOVE_BOOKMARK =
                new TextKey(AppNavigatorBundle.class, "registrars.removeBookmark");

        public static final TextKey ADD_BOOKMARK =
                new TextKey(AppNavigatorBundle.class, "registrars.addBookmark");

        private Registrars() {
            // empty
        }
    }

    public static final TextKey TYPE_COLUMN = new TextKey(AppNavigatorBundle.class, "typeColumn");

    private AppNavigatorBundle() {
        // empty
    }
}
