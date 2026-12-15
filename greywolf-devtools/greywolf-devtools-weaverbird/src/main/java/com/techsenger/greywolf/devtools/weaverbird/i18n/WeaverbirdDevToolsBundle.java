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

package com.techsenger.greywolf.devtools.weaverbird.i18n;

import com.techsenger.shellfx.base.i18n.TextBundle;
import com.techsenger.shellfx.base.i18n.TextKey;

/**
 * The bundle of the texts of the module: the keys of its texts. The texts of a package are grouped in the
 * class named after it, the texts of no single package are the constants of this class.
 *
 * @author Pavel Castornii
 */
public final class WeaverbirdDevToolsBundle implements TextBundle {

    /**
     * The texts of the {@code registrars} package.
     */
    public static final class Registrars {

        public static final TextKey CONSOLE = new TextKey(WeaverbirdDevToolsBundle.class, "registrars.console");

        public static final TextKey DIAGRAMS = new TextKey(WeaverbirdDevToolsBundle.class, "registrars.diagrams");

        private Registrars() {
            // empty
        }
    }

    private WeaverbirdDevToolsBundle() {
        // empty
    }
}
