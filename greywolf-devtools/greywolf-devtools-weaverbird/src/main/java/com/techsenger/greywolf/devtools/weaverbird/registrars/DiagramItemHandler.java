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
import com.techsenger.weaverbird.gui.diagram.DiagramTabConfig;
import com.techsenger.weaverbird.gui.diagram.DiagramTabParams;
import com.techsenger.weaverbird.gui.settings.DiagramSettings;
import javafx.event.ActionEvent;

/**
 *
 * @author Pavel Castornii
 */
public class DiagramItemHandler extends AbstractAppHandler<ActionEvent> {

    private final DiagramSettings settings;

    public DiagramItemHandler(GreyWolfApp app, DiagramSettings settings) {
        super(app);
        this.settings = settings;
    }

    @Override
    public void handle(ActionEvent event) {
        var app = getApp();
        var shell = getShell();
        var workspace = shell.getComposer().getWorkspace();

        var config = app.getConfigManager().getOrCreateConfig(DiagramTabConfig.class, DiagramTabConfig::new);
        var params = new DiagramTabParams(config, app.getWeaverbird(), null, null, settings);
        var view = GuiComponentFactory.createDiagramTab(shell, params);
        workspace.getComposer().addTab(view);
    }
}
