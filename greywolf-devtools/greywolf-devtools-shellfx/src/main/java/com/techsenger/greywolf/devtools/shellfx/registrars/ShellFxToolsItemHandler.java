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

package com.techsenger.greywolf.devtools.shellfx.registrars;

import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.AppShellView;
import com.techsenger.greywolf.core.registrar.AbstractAppHandler;
import com.techsenger.connectorfx.LocalConnector;
import com.techsenger.greywolf.devtools.shellfx.i18n.ShellFxDevToolsBundle;
import com.techsenger.shellfx.base.i18n.I18nUtils;
import com.techsenger.shellfx.core.tab.TabView;
import com.techsenger.shellfx.core.window.FrameWindowPort;
import com.techsenger.shellfx.core.window.WindowType;
import com.techsenger.shellfx.devtools.DevToolsComponentFactory;
import com.techsenger.shellfx.devtools.DevToolsHostType;
import com.techsenger.shellfx.devtools.DevToolsTabDockConfig;
import com.techsenger.shellfx.devtools.DevToolsTabDockParams;
import com.techsenger.shellfx.devtools.DevToolsTabDockPort;
import com.techsenger.shellfx.devtools.DevToolsTabDockView;
import com.techsenger.shellfx.devtools.DevToolsWindowConfig;
import com.techsenger.shellfx.devtools.DevToolsWindowParams;
import com.techsenger.shellfx.devtools.DevToolsWindowView;
import com.techsenger.shellfx.dialogs.DialogsComponentFactory;
import com.techsenger.shellfx.dialogs.alert.AlertDialogParams;
import com.techsenger.shellfx.dialogs.alert.AlertDialogPort;
import com.techsenger.shellfx.dialogs.alert.AlertDialogType;
import com.techsenger.shellfx.layout.dockhost.UtilityDockContainerView;
import javafx.event.ActionEvent;
import javafx.stage.Modality;

/**
 *
 * @author Pavel Castornii
 */
public class ShellFxToolsItemHandler extends AbstractAppHandler<ActionEvent> {

    public ShellFxToolsItemHandler(GreyWolfApp app) {
        super(app);
    }

    @Override
    public void handle(ActionEvent event) {
        var shell = getShell();
        var workspace = shell.getComposer().getWorkspace();
        var tab = workspace.getComposer().getSelectedTab();
        if (tab != null && tab instanceof UtilityDockContainerView<?> c) {
            if (containsDevTools(tab)) {
                showAlreadyOpenAlert(shell);
                return;
            }
            var devTools = createDevToolsDock(shell);
            DevToolsTabDockPort port = devTools.getViewModel();
            port.setDraggable(true);
            c.getComposer().addUtilityDock(devTools);
        } else {
            var devTools = createDevToolsWindow(shell);
            FrameWindowPort port = devTools.getViewModel();
            port.setMaximizable(false);
            devTools.getComposer().addTabDock();
            port.setVisible(true);
        }
    }

    private boolean containsDevTools(TabView<?> tab) {
        var iterator = tab.getComposer().depthFirstIterator();
        while (iterator.hasNext()) {
            if (iterator.next() instanceof DevToolsTabDockView<?>) {
                return true;
            }
        }
        return false;
    }

    private void showAlreadyOpenAlert(AppShellView shell) {
        var app = getApp();
        var params = new AlertDialogParams(app, WindowType.TOP_LEVEL, AlertDialogType.INFO);
        var view = DialogsComponentFactory.createAlertDialog(app.getStylesheetRegistry(), params);
        view.getWindow().initOwner(shell.getWindow());
        view.getWindow().initModality(Modality.APPLICATION_MODAL);
        AlertDialogPort port = view.getViewModel();
        port.setMessage(I18nUtils.getText(app.getBundleRegistry(), ShellFxDevToolsBundle.Registrars.ALREADY_OPEN));
        port.setVisible(true);
    }

    private DevToolsTabDockView<?> createDevToolsDock(AppShellView shell) {
        var context = shell.getContext();
        var connector = new LocalConnector(shell.getWindow(), null);
        var configManager = context.getConfigManager();
        var config = configManager.getOrCreateConfig(DevToolsTabDockConfig.class, DevToolsTabDockConfig::new);
        var params = new DevToolsTabDockParams(config, context, DevToolsHostType.SPLIT_SPACE, connector,
                shell.getWindow().hashCode());
        return DevToolsComponentFactory.createDevToolsTabDock(shell, shell, params);
    }

    private DevToolsWindowView<?> createDevToolsWindow(AppShellView shell) {
        var context = shell.getContext();
        var config = context.getConfigManager().getOrCreateConfig(DevToolsWindowConfig.class,
                DevToolsWindowConfig::new);
        var params = new DevToolsWindowParams(config, context);
        return DevToolsComponentFactory.createDevToolsWindow(shell, params);
    }
}
