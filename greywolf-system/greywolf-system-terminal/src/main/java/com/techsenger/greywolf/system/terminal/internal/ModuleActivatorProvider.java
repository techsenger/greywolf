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

package com.techsenger.greywolf.system.terminal.internal;

import com.google.errorprone.annotations.concurrent.LazyInit;
import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.config.AbstractConfigModuleActivator;
import com.techsenger.greywolf.system.terminal.registrars.ActionFileOwnerControlRegistrar;
import com.techsenger.greywolf.system.terminal.registrars.BundleRegistrar;
import com.techsenger.greywolf.system.terminal.registrars.PanelControlRegistrar;
import com.techsenger.greywolf.system.terminal.registrars.ShellControlRegistrar;
import com.techsenger.greywolf.system.terminal.registrars.ToolBarControlRegistrar;
import com.techsenger.greywolf.system.terminal.registrars.ToolBarSlotRegistrar;
import com.techsenger.greywolf.system.terminal.registrars.WorkspaceControlRegistrar;
import com.techsenger.shellfx.base.registrar.RegistrarManager;
import com.techsenger.weaverbird.core.spi.module.ModuleContext;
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
        var app = GreyWolfApp.getInstance(mc.getFramework().getContext());
        registrarManager = new RegistrarManager(List.of(
                new BundleRegistrar(app.getBundleRegistry()),
                new ToolBarSlotRegistrar(app),
                new ShellControlRegistrar(app),
                new PanelControlRegistrar(app),
                new ActionFileOwnerControlRegistrar(app),
                new WorkspaceControlRegistrar(app),
                new ToolBarControlRegistrar(app)));
        registrarManager.registerAll();
    }

    @Override
    public void deactivate(ModuleContext mc) throws Exception {
        registrarManager.unregisterAll();
        super.deactivate(mc);
    }
}
