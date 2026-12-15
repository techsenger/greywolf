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

package com.techsenger.greywolf.system.terminal.area;

import com.techsenger.greywolf.system.terminal.i18n.AppTerminalBundle;
import com.techsenger.shellfx.base.i18n.Multilingual;
import com.techsenger.shellfx.base.i18n.TextKey;

/**
 *
 * @author Pavel Castornii
 */
@SuppressWarnings("ImmutableEnumChecker")
public enum TerminalPaletteType implements Multilingual {

    /**
     * 16 colors.
     */
    THEME_16(AppTerminalBundle.Area.THEME_16),

    /**
     * 32 colors high contrast.
     */
    THEME_32_HC(AppTerminalBundle.Area.THEME_32_HC),

    /**
     * 32 colors low contrast.
     */
    THEME_32_LC(AppTerminalBundle.Area.THEME_32_LC);

    private final TextKey textKey;

    TerminalPaletteType(TextKey textKey) {
        this.textKey = textKey;
    }

    @Override
    public TextKey getTextKey() {
        return textKey;
    }
}
