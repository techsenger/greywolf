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

package com.techsenger.greywolf.devtools.weaverbird.registrars;

import com.techsenger.shellfx.base.registrar.AbstractRegistrar;
import com.techsenger.shellfx.core.registries.StylesheetRegistry;
import com.techsenger.weaverbird.gui.style.WeaverbirdIconStylesheets;

/**
 * Registers the stylesheets with the icons of the module.
 *
 * @author Pavel Castornii
 */
public class StylesheetRegistrar extends AbstractRegistrar<StylesheetRegistry> {

    public StylesheetRegistrar(StylesheetRegistry registry) {
        super(registry);
    }

    @Override
    public void register() {
        addRegistration(getRegistry().register(WeaverbirdIconStylesheets.getAll()));
    }
}
