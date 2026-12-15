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

package com.techsenger.greywolf.system.terminal.i18n;

import com.techsenger.shellfx.base.i18n.TextBundle;
import com.techsenger.shellfx.base.i18n.TextKey;

/**
 * The bundle of the texts of the module: the keys of its texts. The texts of a package are grouped in the
 * class named after it, the texts of no single package are the constants of this class.
 *
 * @author Pavel Castornii
 */
public final class AppTerminalBundle implements TextBundle {

    /**
     * The texts of the {@code area} package.
     */
    public static final class Area {

        public static final TextKey THEME_16 = new TextKey(AppTerminalBundle.class, "area.theme16");

        public static final TextKey THEME_32_HC = new TextKey(AppTerminalBundle.class, "area.theme32Hc");

        public static final TextKey THEME_32_LC = new TextKey(AppTerminalBundle.class, "area.theme32Lc");

        private Area() {
            // empty
        }
    }

    /**
     * The texts of the {@code registrars} package.
     */
    public static final class Registrars {

        public static final TextKey TERMINAL = new TextKey(AppTerminalBundle.class, "registrars.terminal");

        public static final TextKey NEW_TERMINAL = new TextKey(AppTerminalBundle.class, "registrars.newTerminal");

        public static final TextKey RUN_IN_TERMINAL = new TextKey(AppTerminalBundle.class, "registrars.runInTerminal");

        public static final TextKey OPEN_IN_TERMINAL =
                new TextKey(AppTerminalBundle.class, "registrars.openInTerminal");

        public static final TextKey NEW_TOOL_TIP = new TextKey(AppTerminalBundle.class, "registrars.newToolTip");

        public static final TextKey CLEAR = new TextKey(AppTerminalBundle.class, "registrars.clear");

        public static final TextKey COPY = new TextKey(AppTerminalBundle.class, "registrars.copy");

        public static final TextKey PASTE = new TextKey(AppTerminalBundle.class, "registrars.paste");

        public static final TextKey SELECT_ALL =
                new TextKey(AppTerminalBundle.class, "registrars.selectAll");

        public static final TextKey FIND = new TextKey(AppTerminalBundle.class, "registrars.find");

        public static final TextKey PAGE_UP = new TextKey(AppTerminalBundle.class, "registrars.pageUp");

        public static final TextKey PAGE_DOWN =
                new TextKey(AppTerminalBundle.class, "registrars.pageDown");

        public static final TextKey LINE_UP = new TextKey(AppTerminalBundle.class, "registrars.lineUp");

        public static final TextKey LINE_DOWN =
                new TextKey(AppTerminalBundle.class, "registrars.lineDown");

        public static final TextKey PALETTE =
                new TextKey(AppTerminalBundle.class, "registrars.palette");

        private Registrars() {
            // empty
        }
    }

    public static final TextKey TITLE = new TextKey(AppTerminalBundle.class, "title");

    private AppTerminalBundle() {
        // empty
    }
}
