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

package com.techsenger.greywolf.system.navigator.actions;

import com.techsenger.greywolf.system.navigator.i18n.AppNavigatorBundle;
import com.techsenger.shellfx.base.i18n.Multilingual;
import com.techsenger.shellfx.base.i18n.TextKey;
import com.techsenger.shellfx.core.action.Action;
import com.techsenger.shellfx.core.action.ActionGroupName;
import com.techsenger.shellfx.core.action.ActionName;
import java.util.List;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;

/**
 * The actions of the Navigator plugin: what a user can do with files and with the way they are shown. Every item
 * of a menu of the plugin stands for one action, so all the items of an action, in the main menu and in the context
 * menu, follow the same hotkey. The names of the actions and of their groups are also the keys of their texts.
 *
 * @author Pavel Castornii
 */
public final class NavigatorActions {

    /**
     * The name of the bundle with the texts of the actions and of their groups.
     */
    @SuppressWarnings("ImmutableEnumChecker")
    public enum Group implements ActionGroupName, Multilingual {

        FILE(AppNavigatorBundle.Actions.FILE_GROUP),

        MARK(AppNavigatorBundle.Actions.MARK_GROUP),

        CLIPBOARD(AppNavigatorBundle.Actions.CLIPBOARD_GROUP),

        OPEN(AppNavigatorBundle.Actions.OPEN_GROUP),

        OTHER_PANEL(AppNavigatorBundle.Actions.OTHER_PANEL_GROUP),

        VIEW(AppNavigatorBundle.Actions.VIEW_GROUP);

        private final TextKey textKey;

        Group(TextKey textKey) {
            this.textKey = textKey;
        }

        @Override
        public TextKey getTextKey() {
            return textKey;
        }

        @Override
        public String getText() {
            return name();
        }
    }

    /**
     * The names of the actions; each name is also the key of the text of its action.
     */
    @SuppressWarnings("ImmutableEnumChecker")
    public enum Name implements ActionName, Multilingual {

        NEW_NAVIGATOR(AppNavigatorBundle.Actions.NEW_NAVIGATOR),

        CREATE_FOLDER(AppNavigatorBundle.Actions.CREATE_FOLDER),

        CREATE_FILE(AppNavigatorBundle.Actions.CREATE_FILE),

        COPY(AppNavigatorBundle.Actions.COPY),

        MOVE(AppNavigatorBundle.Actions.MOVE),

        RENAME(AppNavigatorBundle.Actions.RENAME),

        DELETE(AppNavigatorBundle.Actions.DELETE),

        PROPERTIES(AppNavigatorBundle.Actions.PROPERTIES),

        MARK(AppNavigatorBundle.Actions.MARK),

        UNMARK(AppNavigatorBundle.Actions.UNMARK),

        INVERT_MARKING(AppNavigatorBundle.Actions.INVERT_MARKING),

        MARK_ALL(AppNavigatorBundle.Actions.MARK_ALL),

        UNMARK_ALL(AppNavigatorBundle.Actions.UNMARK_ALL),

        COPY_TO_CLIPBOARD(AppNavigatorBundle.Actions.COPY_TO_CLIPBOARD),

        CUT_TO_CLIPBOARD(AppNavigatorBundle.Actions.CUT_TO_CLIPBOARD),

        PASTE_FROM_CLIPBOARD(AppNavigatorBundle.Actions.PASTE_FROM_CLIPBOARD),

        PASTE_INTO_FOLDER(AppNavigatorBundle.Actions.PASTE_INTO_FOLDER),

        RUN(AppNavigatorBundle.Actions.RUN),

        OPEN(AppNavigatorBundle.Actions.OPEN),

        OPEN_IN_NEW_TAB(AppNavigatorBundle.Actions.OPEN_IN_NEW_TAB),

        OPEN_IN_SYSTEM(AppNavigatorBundle.Actions.OPEN_IN_SYSTEM),

        SEND_TO(AppNavigatorBundle.Actions.SEND_TO),

        SEND_CURRENT(AppNavigatorBundle.Actions.SEND_CURRENT),

        MODE_LIST(AppNavigatorBundle.Actions.MODE_LIST),

        MODE_TILES(AppNavigatorBundle.Actions.MODE_TILES),

        MODE_DETAILS(AppNavigatorBundle.Actions.MODE_DETAILS),

        COLUMN_SIZE(AppNavigatorBundle.Actions.COLUMN_SIZE),

        COLUMN_TYPE(AppNavigatorBundle.Actions.COLUMN_TYPE),

        COLUMN_LAST_MODIFIED(AppNavigatorBundle.Actions.COLUMN_LAST_MODIFIED),

        LOCATION_TREE(AppNavigatorBundle.Actions.LOCATION_TREE),

        LOCATION_PLACES(AppNavigatorBundle.Actions.LOCATION_PLACES),

        LOCATION_TREE_AND_PLACES(AppNavigatorBundle.Actions.LOCATION_TREE_AND_PLACES);

        private final TextKey textKey;

        Name(TextKey textKey) {
            this.textKey = textKey;
        }

        @Override
        public TextKey getTextKey() {
            return textKey;
        }

        @Override
        public String getText() {
            return name();
        }
    }

    /**
     * Creates the actions of the plugin with their default hotkeys, one for every name.
     *
     * @return a new list, so every activation of the plugin starts from the defaults
     */
    public static List<Action> createActions() {
        return List.of(
                new Action(Name.NEW_NAVIGATOR, Group.FILE,
                        new KeyCodeCombination(KeyCode.B, KeyCombination.CONTROL_DOWN)),
                new Action(Name.CREATE_FOLDER, Group.FILE, new KeyCodeCombination(KeyCode.F7)),
                new Action(Name.CREATE_FILE, Group.FILE, new KeyCodeCombination(KeyCode.F4, KeyCombination.SHIFT_DOWN)),
                new Action(Name.COPY, Group.FILE, new KeyCodeCombination(KeyCode.F5)),
                new Action(Name.MOVE, Group.FILE, new KeyCodeCombination(KeyCode.F6)),
                new Action(Name.RENAME, Group.FILE, new KeyCodeCombination(KeyCode.F2)),
                new Action(Name.DELETE, Group.FILE, new KeyCodeCombination(KeyCode.F8)),
                new Action(Name.PROPERTIES, Group.FILE, null),
                new Action(Name.MARK, Group.MARK, new KeyCodeCombination(KeyCode.ADD)),
                new Action(Name.UNMARK, Group.MARK, new KeyCodeCombination(KeyCode.SUBTRACT)),
                new Action(Name.INVERT_MARKING, Group.MARK, new KeyCodeCombination(KeyCode.MULTIPLY)),
                new Action(Name.MARK_ALL, Group.MARK, new KeyCodeCombination(KeyCode.A, KeyCombination.CONTROL_DOWN)),
                new Action(Name.UNMARK_ALL, Group.MARK, new KeyCodeCombination(KeyCode.D, KeyCombination.CONTROL_DOWN)),
                new Action(Name.COPY_TO_CLIPBOARD, Group.CLIPBOARD, null),
                new Action(Name.CUT_TO_CLIPBOARD, Group.CLIPBOARD, null),
                new Action(Name.PASTE_FROM_CLIPBOARD, Group.CLIPBOARD, null),
                new Action(Name.PASTE_INTO_FOLDER, Group.CLIPBOARD, null),
                new Action(Name.RUN, Group.OPEN, null),
                new Action(Name.OPEN, Group.OPEN, null),
                new Action(Name.OPEN_IN_NEW_TAB, Group.OPEN, null),
                new Action(Name.OPEN_IN_SYSTEM, Group.OPEN, null),
                new Action(Name.SEND_TO, Group.OTHER_PANEL,
                        new KeyCodeCombination(KeyCode.K, KeyCombination.CONTROL_DOWN)),
                new Action(Name.SEND_CURRENT, Group.OTHER_PANEL,
                        new KeyCodeCombination(KeyCode.K, KeyCombination.CONTROL_DOWN, KeyCombination.SHIFT_DOWN)),
                new Action(Name.MODE_LIST, Group.VIEW, null),
                new Action(Name.MODE_TILES, Group.VIEW, null),
                new Action(Name.MODE_DETAILS, Group.VIEW, null),
                new Action(Name.COLUMN_SIZE, Group.VIEW, null),
                new Action(Name.COLUMN_TYPE, Group.VIEW, null),
                new Action(Name.COLUMN_LAST_MODIFIED, Group.VIEW, null),
                new Action(Name.LOCATION_TREE, Group.VIEW, null),
                new Action(Name.LOCATION_PLACES, Group.VIEW, null),
                new Action(Name.LOCATION_TREE_AND_PLACES, Group.VIEW, null));
    }

    /**
     * Loads the bundle with the texts of the actions for the language of the application.
     *
     * @return the bundle, to be registered under {@link Bundle#NAVIGATOR}
     */
    private NavigatorActions() {
        // empty
    }
}
