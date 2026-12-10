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
package com.techsenger.greywolf.system.navigator;

import com.techsenger.greywolf.core.GreyWolfShellView;
import com.techsenger.greywolf.system.navigator.area.NavigatorAreaParams;
import com.techsenger.greywolf.system.navigator.area.NavigatorAreaPort;
import com.techsenger.greywolf.system.navigator.area.NavigatorAreaView;
import com.techsenger.greywolf.system.navigator.area.NavigatorAreaViewModel;
import com.techsenger.greywolf.system.navigator.mark.MarkDialogParams;
import com.techsenger.greywolf.system.navigator.mark.MarkDialogView;
import com.techsenger.greywolf.system.navigator.mark.MarkDialogViewModel;
import com.techsenger.greywolf.system.navigator.toolbar.ToolBarParams;
import com.techsenger.greywolf.system.navigator.toolbar.ToolBarView;
import com.techsenger.greywolf.system.navigator.toolbar.ToolBarViewModel;
import com.techsenger.shellfx.core.registries.ControlBuilder;
import com.techsenger.shellfx.core.registries.StylesheetRegistry;
import com.techsenger.shellfx.core.window.WindowContainerView;
import com.techsenger.shellfx.storage.ui.style.FileIconResolver;
import com.techsenger.shellfx.storage.ui.style.FileStyleResolver;

/**
 * Creates the components of this module with their default view models and views, already initialized, so that the
 * caller doesn't need to know how every view is built. A composer may use it in its {@code create*} methods.
 *
 * @author Pavel Castornii
 */
public final class GwNavigatorComponentFactory {

    /**
     * Creates the tab of the navigator, the tool for browsing and managing the files of the storages.
     *
     * @param shell the shell the tab belongs to
     * @param params the params of the tab
     * @return the initialized view
     */
    public static NavigatorTabView createNavigatorTab(GreyWolfShellView shell, NavigatorTabParams params) {
        var viewModel = new NavigatorTabViewModel(params);
        var view = new NavigatorTabView(viewModel, shell);
        view.initialize();
        return view;
    }

    /**
     * Creates the area of the navigator that shows the files of a directory, with the default icons and styles of
     * the navigator.
     *
     * @param tab the navigator tab the area belongs to
     * @param params the params of the area
     * @return the initialized view
     */
    public static NavigatorAreaView createNavigatorArea(NavigatorTabView tab, NavigatorAreaParams params) {
        var viewModel = new NavigatorAreaViewModel(params);
        var view = new NavigatorAreaView(viewModel, tab);
        view.initialize();
        return view;
    }

    /**
     * Creates the area of the navigator that shows the files of a directory, with the given resolvers of the icons
     * and styles of the files.
     *
     * @param tab the navigator tab the area belongs to
     * @param iconResolver resolves the icons of the files
     * @param styleResolver resolves the styles of the files
     * @param params the params of the area
     * @return the initialized view
     */
    public static NavigatorAreaView createNavigatorArea(NavigatorTabView tab, FileIconResolver iconResolver,
            FileStyleResolver styleResolver, NavigatorAreaParams params) {
        var viewModel = new NavigatorAreaViewModel(params);
        var view = new NavigatorAreaView(viewModel, tab, iconResolver, styleResolver);
        view.initialize();
        return view;
    }

    /**
     * Creates the dialog that asks the user for the pattern of the files to mark or unmark in the navigator area.
     *
     * @param stylesheetRegistry the registry of the stylesheets
     * @param params the params of the dialog
     * @return the initialized view
     */
    public static MarkDialogView createMarkDialog(StylesheetRegistry stylesheetRegistry, MarkDialogParams params) {
        var viewModel = new MarkDialogViewModel<>(params);
        var view = new MarkDialogView(viewModel, stylesheetRegistry);
        view.initialize();
        return view;
    }

    /**
     * Creates the tool bar of the navigator with the location bar and the controls registered for its groups.
     *
     * @param controlBuilder builds the controls registered for the groups of the tool bar
     * @param stylesheetRegistry the registry of the stylesheets
     * @param areaPort the port of the navigator area the tool bar works with
     * @param dialogContainer the container the dialogs of the tool bar are opened in
     * @param params the params of the tool bar
     * @return the initialized view
     */
    public static ToolBarView createToolBar(ControlBuilder controlBuilder, StylesheetRegistry stylesheetRegistry,
            NavigatorAreaPort areaPort, WindowContainerView.Composer dialogContainer, ToolBarParams params) {
        var viewModel = new ToolBarViewModel(params);
        var view = new ToolBarView(viewModel, controlBuilder, stylesheetRegistry, areaPort, dialogContainer);
        view.initialize();
        return view;
    }

    private GwNavigatorComponentFactory() {
        // empty
    }
}
