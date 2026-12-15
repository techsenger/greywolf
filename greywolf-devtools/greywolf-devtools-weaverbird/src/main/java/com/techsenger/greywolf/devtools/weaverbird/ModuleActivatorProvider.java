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

package com.techsenger.greywolf.devtools.weaverbird;

import com.google.errorprone.annotations.concurrent.LazyInit;
import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.config.AbstractConfigModuleActivator;
import com.techsenger.greywolf.devtools.weaverbird.registrars.BundleRegistrar;
import com.techsenger.greywolf.devtools.weaverbird.registrars.ShellControlRegistrar;
import com.techsenger.greywolf.devtools.weaverbird.registrars.StylesheetRegistrar;
import com.techsenger.shellfx.base.registrar.RegistrarManager;
import com.techsenger.toolkit.fx.color.ColorUtils;
import com.techsenger.weaverbird.core.spi.module.ModuleContext;
import com.techsenger.weaverbird.gui.registrars.GuiBundleRegistrar;
import com.techsenger.weaverbird.gui.settings.DiagramSettings;
import com.techsenger.weaverbird.gui.settings.LayoutEngine;
import com.techsenger.weaverbird.gui.settings.LineType;
import java.util.List;

/**
 *
 * @author Pavel Castornii
 */
public class ModuleActivatorProvider extends AbstractConfigModuleActivator {

    @LazyInit
    private RegistrarManager registrarManager;

    @Override
    public void activate(ModuleContext mc) throws Exception {
        super.activate(mc);
        var settings = new DiagramSettings(); // TEMP TEMP TEMP
        settings.setLayoutEngine(LayoutEngine.SMETANA);
        settings.setLimitSize(10000);
        settings.setLineType(LineType.ORTHO);
        var app = GreyWolfApp.getInstance(mc.getFramework().getContext());
        var appContext = app.getShell().getContext();
        var appearance = appContext.getSettings().getAppearance();
        settings.setLayerColor(ColorUtils.toColor(appearance.getTheme().getPalette().getAccent3Color()));
        settings.setModuleColor(ColorUtils.toColor(appearance.getTheme().getPalette().getDanger3Color()));
        registrarManager = new RegistrarManager(List.of(
                new GuiBundleRegistrar(app.getBundleRegistry()),
                new BundleRegistrar(app.getBundleRegistry()),
                new StylesheetRegistrar(app.getStylesheetRegistry()),
                new ShellControlRegistrar(app, settings)));
        registrarManager.registerAll();
    }

    @Override
    public void deactivate(ModuleContext mc) throws Exception {
        registrarManager.unregisterAll();
        super.deactivate(mc);
    }
}
