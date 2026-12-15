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

package com.techsenger.greywolf.core.registrar;

import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.AppShellView;
import com.techsenger.shellfx.base.i18n.I18nUtils;
import com.techsenger.shellfx.base.i18n.TextKey;
import com.techsenger.shellfx.core.registrars.AbstractControlRegistrar;

/**
 * Base control registrar for GreyWolf.
 *
 * @author Pavel Castornii
 */
public abstract class AbstractAppControlRegistrar extends AbstractControlRegistrar {

    private final GreyWolfApp app;

    public AbstractAppControlRegistrar(GreyWolfApp app) {
        super(app.getControlRegistry());
        this.app = app;
    }

    public GreyWolfApp getApp() {
        return app;
    }

    public AppShellView getShell() {
        return this.app.getShell();
    }

    protected final String getI18nText(TextKey key) {
        return I18nUtils.getText(getApp().getBundleRegistry(), key);
    }
}
