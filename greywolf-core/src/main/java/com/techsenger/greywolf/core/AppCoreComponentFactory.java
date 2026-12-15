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

package com.techsenger.greywolf.core;

import com.techsenger.greywolf.core.panels.DualPanelsTabParams;
import com.techsenger.greywolf.core.panels.DualPanelsTabView;
import com.techsenger.greywolf.core.panels.DualPanelsTabViewModel;
import com.techsenger.greywolf.core.panels.PanelTabDockParams;
import com.techsenger.greywolf.core.panels.PanelTabDockView;
import com.techsenger.greywolf.core.panels.PanelTabDockViewModel;
import com.techsenger.greywolf.core.workspace.WorkspaceView;
import com.techsenger.greywolf.core.workspace.WorkspaceViewModel;
import com.techsenger.shellfx.core.ShellContext;
import com.techsenger.shellfx.layout.tabhost.TabHostParams;
import javafx.stage.Stage;

/**
 * Creates the components of this module with their default view models and views, already initialized, so that the
 * caller doesn't need to know how every view is built. A composer may use it in its {@code create*} methods.
 *
 * @author Pavel Castornii
 */
public final class AppCoreComponentFactory {

    /**
     * Creates the main shell of the application that shows its menu bar, workspace and windows on the given stage.
     *
     * @param context the context of the shell
     * @param stage the stage of the shell
     * @param params the params of the shell
     * @return the initialized view
     */
    public static AppShellView createShell(AppShellContext context, Stage stage,
            AppShellParams params) {
        var viewModel = new AppShellViewModel(params);
        var view = new AppShellView(viewModel, context, stage);
        view.initialize();
        return view;
    }

    /**
     * Creates the workspace of the shell, the area with the tabs of the tools that the user opens.
     *
     * @param context the context of the shell
     * @param params the params of the workspace
     * @return the initialized view
     */
    public static WorkspaceView createWorkspace(ShellContext context, TabHostParams params) {
        var viewModel = new WorkspaceViewModel(params);
        var view = new WorkspaceView(viewModel, context);
        view.initialize();
        return view;
    }

    /**
     * Creates the tab with two panels, each of which is a dock with the tabs of the tools working side by side.
     *
     * @param shell the shell the tab belongs to
     * @param params the params of the tab
     * @return the initialized view
     */
    public static DualPanelsTabView createDualPanelsTab(AppShellView shell, DualPanelsTabParams params) {
        var viewModel = new DualPanelsTabViewModel(params);
        var view = new DualPanelsTabView(viewModel, shell);
        view.initialize();
        return view;
    }

    /**
     * Creates the dock of one panel of the dual panels tab, which holds the tabs of the tools of that panel.
     *
     * @param dualPanels the dual panels tab the dock belongs to
     * @param params the params of the dock
     * @return the initialized view
     */
    public static PanelTabDockView createPanelTabDock(DualPanelsTabView dualPanels, PanelTabDockParams params) {
        var viewModel = new PanelTabDockViewModel(params);
        var view = new PanelTabDockView(viewModel, dualPanels);
        view.initialize();
        return view;
    }

    private AppCoreComponentFactory() {
        // empty
    }
}
