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

package com.techsenger.greywolf.system.terminal.registrars;

import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.panels.PanelTabDockView;
import com.techsenger.greywolf.core.registrar.AbstractAppHandler;
import com.techsenger.greywolf.system.terminal.AppTerminalComponentFactory;
import com.techsenger.greywolf.system.terminal.TerminalTabConfig;
import com.techsenger.greywolf.system.terminal.TerminalTabParams;
import com.techsenger.greywolf.system.terminal.TerminalTabView;
import javafx.event.ActionEvent;

/**
 * Opens a {@link TerminalTabView} embedded in whichever panel's dock the user clicked the &quot;+&quot;
 * button on, unlike the File menu item, which opens a standalone, top-level one.
 *
 * @author Pavel Castornii
 */
public class NewTerminalItemHandler extends AbstractAppHandler<ActionEvent> {

    private final PanelTabDockView panelTabDock;

    public NewTerminalItemHandler(GreyWolfApp app, PanelTabDockView panelTabDock) {
        super(app);
        this.panelTabDock = panelTabDock;
    }

    @Override
    public void handle(ActionEvent event) {
        var shell = getShell();
        var config = shell.getContext().getConfigManager()
                .getOrCreateConfig(TerminalTabConfig.class, TerminalTabConfig::new);
        var params = new TerminalTabParams(config, shell.getContext().getBundleRegistry(),
                System.getProperty("user.home"));
        var view = AppTerminalComponentFactory.createTerminalTab(shell, panelTabDock, params);
        panelTabDock.getComposer().addTab(view);
        view.requestFocus();
    }
}
