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

package com.techsenger.greywolf.samples.plugin.registrars;

import com.techsenger.greywolf.core.GreyWolfApp;
import com.techsenger.greywolf.core.registrar.AbstractAppHandler;
import com.techsenger.greywolf.samples.plugin.i18n.SamplePluginBundle;
import com.techsenger.greywolf.system.navigator.area.NavigatorAreaPort;
import com.techsenger.greywolf.system.navigator.area.NavigatorAreaView;
import com.techsenger.shellfx.base.i18n.I18nUtils;
import com.techsenger.shellfx.core.window.WindowType;
import com.techsenger.shellfx.dialogs.alert.AlertDialogParams;
import com.techsenger.shellfx.dialogs.alert.AlertDialogType;
import javafx.event.ActionEvent;

/**
 * Shows the name of the file that is currently selected in the area, or a note that no file is selected.
 *
 * <p>A control acts on the level of a view, so the handler works with the view of the area, not with its port. A port
 * gives state and operations of a component, but only the composer of a view can add a new component, such as a
 * dialog, and put it where it must be shown. The same handler serves every control of the plugin, such as the tool
 * bar button and the item of the area context menu, that trigger this action.
 *
 * @author Pavel Castornii
 */
public class ShowFileItemHandler extends AbstractAppHandler<ActionEvent> {

    private final NavigatorAreaView areaView;

    public ShowFileItemHandler(GreyWolfApp app, NavigatorAreaView areaView) {
        super(app);
        this.areaView = areaView;
    }

    @Override
    public void handle(ActionEvent event) {
        var app = getApp();
        var registry = app.getBundleRegistry();
        NavigatorAreaPort areaPort = areaView.getViewModel();
        var file = areaPort.getFile();
        var params = new AlertDialogParams(app, WindowType.NESTED, AlertDialogType.INFO);
        var dialogPort = areaView.getComposer().openAlertDialog(params);
        dialogPort.setMessage(file != null
                ? I18nUtils.getText(registry, SamplePluginBundle.Registrars.CURRENT_FILE).formatted(file.getName())
                : I18nUtils.getText(registry, SamplePluginBundle.Registrars.NO_FILE));
        dialogPort.setVisible(true);
    }
}
