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

package com.techsenger.greywolf.storage.base.i18n;

import com.techsenger.shellfx.base.i18n.TextBundle;
import com.techsenger.shellfx.base.i18n.TextKey;

/**
 * The bundle of the texts of the module: the keys of its texts. The texts of a package are grouped in the
 * class named after it, the texts of no single package are the constants of this class.
 *
 * @author Pavel Castornii
 */
public final class AppStorageBaseBundle implements TextBundle {

    /**
     * The texts of the {@code delete} package.
     */
    public static final class Delete {

        public static final TextKey ACCESS_DENIED = new TextKey(AppStorageBaseBundle.class, "delete.accessDenied");

        public static final TextKey NOT_EMPTY = new TextKey(AppStorageBaseBundle.class, "delete.notEmpty");

        public static final TextKey FAILED = new TextKey(AppStorageBaseBundle.class, "delete.failed");

        private Delete() {
            // empty
        }
    }

    /**
     * The texts of the {@code transfer} package.
     */
    public static final class Transfer {

        public static final TextKey ACCESS_DENIED = new TextKey(AppStorageBaseBundle.class, "transfer.accessDenied");

        public static final TextKey NOT_FOUND = new TextKey(AppStorageBaseBundle.class, "transfer.notFound");

        public static final TextKey FAILED = new TextKey(AppStorageBaseBundle.class, "transfer.failed");

        public static final TextKey LINKS_NOT_SUPPORTED =
                new TextKey(AppStorageBaseBundle.class, "transfer.linksNotSupported");

        private Transfer() {
            // empty
        }
    }

    private AppStorageBaseBundle() {
        // empty
    }
}
