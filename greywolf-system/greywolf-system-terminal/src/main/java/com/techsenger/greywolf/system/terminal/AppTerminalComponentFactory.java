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

package com.techsenger.greywolf.system.terminal;

import com.techsenger.greywolf.system.terminal.area.TerminalAreaParams;
import com.techsenger.greywolf.system.terminal.area.TerminalAreaPort;
import com.techsenger.greywolf.system.terminal.area.TerminalAreaView;
import com.techsenger.greywolf.system.terminal.area.TerminalAreaViewModel;
import com.techsenger.greywolf.system.terminal.find.FindPanelParams;
import com.techsenger.greywolf.system.terminal.find.FindPanelView;
import com.techsenger.greywolf.system.terminal.find.FindPanelViewModel;
import com.techsenger.greywolf.system.terminal.toolbar.ToolBarParams;
import com.techsenger.greywolf.system.terminal.toolbar.ToolBarView;
import com.techsenger.greywolf.system.terminal.toolbar.ToolBarViewModel;
import com.techsenger.jeditermfx.ui.TerminalPanel;
import com.techsenger.shellfx.core.ShellView;
import com.techsenger.shellfx.core.registries.ControlBuilder;
import com.techsenger.shellfx.core.tab.TabContainerView;

/**
 * Creates the components of this module with their default view models and views, already initialized, so that the
 * caller doesn't need to know how every view is built. A composer may use it in its {@code create*} methods.
 *
 * @author Pavel Castornii
 */
public final class AppTerminalComponentFactory {

    /**
     * Creates the tab of the terminal that runs a shell session in the directory given in the params.
     *
     * @param shell the shell the tab belongs to
     * @param tabContainer the container the tab is added to, in which the tab opens its new terminals
     * @param params the params of the tab
     * @return the initialized view
     */
    public static TerminalTabView createTerminalTab(ShellView<?> shell, TabContainerView<?> tabContainer,
            TerminalTabParams params) {
        var viewModel = new TerminalTabViewModel(params);
        var view = new TerminalTabView(viewModel, shell, tabContainer);
        view.initialize();
        return view;
    }

    /**
     * Creates the area of the terminal that shows the widget of the terminal and its find panel.
     *
     * @param params the params of the area
     * @return the initialized view
     */
    public static TerminalAreaView createTerminalArea(TerminalAreaParams params) {
        var viewModel = new TerminalAreaViewModel(params);
        var view = new TerminalAreaView(viewModel);
        view.initialize();
        return view;
    }

    /**
     * Creates the panel that finds a text in the buffer of the terminal and highlights the found results.
     *
     * @param terminalPanel the panel of the terminal the results are shown in
     * @param params the params of the find panel
     * @return the initialized view
     */
    public static FindPanelView createFindPanel(TerminalPanel terminalPanel, FindPanelParams params) {
        var viewModel = new FindPanelViewModel(params);
        var view = new FindPanelView(viewModel, terminalPanel);
        view.initialize();
        return view;
    }

    /**
     * Creates the tool bar of the terminal with the controls registered for its groups.
     *
     * @param controlBuilder builds the controls registered for the groups of the tool bar
     * @param areaPort the port of the terminal area the tool bar works with
     * @param params the params of the tool bar
     * @return the initialized view
     */
    public static ToolBarView createToolBar(ControlBuilder controlBuilder, TerminalAreaPort areaPort,
            ToolBarParams params) {
        var viewModel = new ToolBarViewModel(params);
        var view = new ToolBarView(viewModel, controlBuilder, areaPort);
        view.initialize();
        return view;
    }

    private AppTerminalComponentFactory() {
        // empty
    }
}
