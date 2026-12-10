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

import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.registrar.AbstractAppHandler;
import com.techsenger.weaverbird.gui.GuiComponentFactory;
import com.techsenger.weaverbird.gui.console.ConsoleTabConfig;
import com.techsenger.weaverbird.gui.console.ConsoleTabParams;
import javafx.event.ActionEvent;

/**
 *
 * @author Pavel Castornii
 */
public class ConsoleItemHandler extends AbstractAppHandler<ActionEvent> {

    public ConsoleItemHandler(GreyWolfApp app) {
        super(app);
    }

    @Override
    public void handle(ActionEvent event) {
        var app = getApp();
        var shell = getShell();
        var workspace = shell.getComposer().getWorkspace();

        var config = app.getConfigManager().getOrCreateConfig(ConsoleTabConfig.class, ConsoleTabConfig::new);
        var params = new ConsoleTabParams(config, app.getWeaverbird(), null, null);
        var view = GuiComponentFactory.createConsoleTab(shell, params);
        workspace.getComposer().addTab(view);
    }
}
