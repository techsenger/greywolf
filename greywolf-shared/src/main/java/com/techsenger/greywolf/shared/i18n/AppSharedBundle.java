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

package com.techsenger.greywolf.shared.i18n;

import com.techsenger.shellfx.base.i18n.TextBundle;
import com.techsenger.shellfx.base.i18n.TextKey;

/**
 * The bundle of the texts of the module: the keys of its texts. The texts of a package are grouped in the
 * class named after it, the texts of no single package are the constants of this class.
 *
 * @author Pavel Castornii
 */
public final class AppSharedBundle implements TextBundle {

    /**
     * The texts of the {@code registrars} package.
     */
    public static final class Registrars {

        public static final TextKey REFRESH = new TextKey(AppSharedBundle.class, "registrars.refresh");

        public static final TextKey SHOW_HIDDEN_FILES =
                new TextKey(AppSharedBundle.class, "registrars.showHiddenFiles");

        public static final TextKey PROPERTIES = new TextKey(AppSharedBundle.class, "registrars.properties");

        public static final TextKey PASTE_INTO_FOLDER =
                new TextKey(AppSharedBundle.class, "registrars.pasteIntoFolder");

        private Registrars() {
            // empty
        }
    }

    private AppSharedBundle() {
        // empty
    }
}
