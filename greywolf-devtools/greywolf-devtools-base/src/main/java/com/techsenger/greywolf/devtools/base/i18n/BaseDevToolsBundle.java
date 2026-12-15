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

package com.techsenger.greywolf.devtools.base.i18n;

import com.techsenger.shellfx.base.i18n.TextBundle;
import com.techsenger.shellfx.base.i18n.TextKey;

/**
 * The bundle of the texts of the module: the keys of its texts. The texts of a package are grouped in the
 * class named after it, the texts of no single package are the constants of this class.
 *
 * @author Pavel Castornii
 */
public final class BaseDevToolsBundle implements TextBundle {

    /**
     * The texts of the {@code registrars} package.
     */
    public static final class Registrars {

        public static final TextKey CREATE_FILE = new TextKey(BaseDevToolsBundle.class, "registrars.createFile");

        public static final TextKey CREATE_FOLDER = new TextKey(BaseDevToolsBundle.class, "registrars.createFolder");

        public static final TextKey MARK = new TextKey(BaseDevToolsBundle.class, "registrars.mark");

        public static final TextKey PROPERTIES = new TextKey(BaseDevToolsBundle.class, "registrars.properties");

        public static final TextKey SOURCE = new TextKey(BaseDevToolsBundle.class, "registrars.source");

        public static final TextKey TARGET = new TextKey(BaseDevToolsBundle.class, "registrars.target");

        public static final TextKey CONFLICT = new TextKey(BaseDevToolsBundle.class, "registrars.conflict");

        public static final TextKey OPERATION_ERROR =
                new TextKey(BaseDevToolsBundle.class, "registrars.operationError");

        public static final TextKey TRANSFERRING = new TextKey(BaseDevToolsBundle.class, "registrars.transferring");

        public static final TextKey DELETING = new TextKey(BaseDevToolsBundle.class, "registrars.deleting");

        public static final TextKey RENAME = new TextKey(BaseDevToolsBundle.class, "registrars.rename");

        public static final TextKey NAVIGATOR_MENU = new TextKey(BaseDevToolsBundle.class, "registrars.navigatorMenu");

        public static final TextKey ACCESS_DENIED = new TextKey(BaseDevToolsBundle.class, "registrars.accessDenied");

        private Registrars() {
            // empty
        }
    }

    private BaseDevToolsBundle() {
        // empty
    }
}
