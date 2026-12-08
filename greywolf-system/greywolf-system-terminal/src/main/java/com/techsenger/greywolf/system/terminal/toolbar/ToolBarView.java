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

package com.techsenger.greywolf.system.terminal.toolbar;

import com.google.errorprone.annotations.concurrent.LazyInit;
import com.techsenger.annotations.Nullable;
import com.techsenger.greywolf.core.panels.AbstractPanelToolBarView;
import com.techsenger.greywolf.core.panels.Placement;
import com.techsenger.greywolf.system.terminal.TerminalTabPort;
import com.techsenger.greywolf.system.terminal.TerminalTabView;
import com.techsenger.greywolf.system.terminal.area.TerminalAreaPort;
import com.techsenger.greywolf.system.terminal.slots.ToolBarSlots;
import com.techsenger.shellfx.core.area.AbstractAreaView;
import com.techsenger.shellfx.core.registries.ControlBuilder;
import com.techsenger.shellfx.core.registries.Controls;
import com.techsenger.shellfx.material.style.StyleClasses;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.VBox;

/**
 *
 * @author Pavel Castornii
 */
public final class ToolBarView extends AbstractPanelToolBarView<ToolBarViewModel> {

    public class Composer extends AbstractAreaView<ToolBarViewModel>.Composer implements ToolBarComposer {

        @LazyInit
        private TerminalAreaPort area;

        @Override
        public @Nullable TerminalTabView getParent() {
            return (TerminalTabView) super.getParent();
        }

        @Override
        public @Nullable TerminalTabPort getParentPort() {
            var parent = getParent();
            return parent == null ? null : parent.getViewModel();
        }

        @Override
        public TerminalAreaPort getAreaPort() {
            return area;
        }

        private void setAreaPort(TerminalAreaPort area) {
            this.area = area;
        }
    }

    private final ControlBuilder controlBuilder;

    private final VBox box = new VBox();

    @LazyInit
    private Controls<ToolBarView, ToolBar> controls;

    public ToolBarView(ToolBarViewModel viewModel, ControlBuilder controlBuilder, TerminalAreaPort areaPort) {
        super(viewModel);
        this.controlBuilder = controlBuilder;
        getComposer().setAreaPort(areaPort);
    }

    @Override
    public void requestFocus() {

    }

    @Override
    public Composer getComposer() {
        return (Composer) super.getComposer();
    }

    @Override
    public VBox getNode() {
        return box;
    }

    @Override
    protected Composer createComposer() {
        return new ToolBarView.Composer();
    }

    @Override
    protected void build() {
        super.build();
        buildToolBar(getViewModel().getPlacement());
    }

    @Override
    protected void unbuild() {
        controls.deinitializeAll(this);
        super.unbuild();
    }

    @Override
    protected void addListeners() {
        super.addListeners();
        getViewModel().placementProperty().addListener((ov, oldV, newV) -> updatePlacement(newV));
    }

    /**
     * Makes the tool bar small when the tab is added to a panel, and builds it again when the tab is moved to the
     * workspace, as the size of an icon is frozen into it when it is first resolved. Ignores {@code null}.
     */
    private void updatePlacement(@Nullable Placement placement) {
        if (placement == Placement.WORKSPACE) {
            controls.deinitializeAll(this);
            buildToolBar(placement);
        } else if (placement != null) {
            addSizeStyle(controls.root(), StyleClasses.SIZE_S);
        }
    }

    private void buildToolBar(@Nullable Placement placement) {
        this.controls = controlBuilder.buildToolBar(this, ToolBarSlots.TOOL_BAR);
        var toolBar = controls.root();
        if (placement != null && placement.isPanel()) {
            addSizeStyle(toolBar, StyleClasses.SIZE_S);
        }
        this.box.getChildren().setAll(toolBar);
    }
}
