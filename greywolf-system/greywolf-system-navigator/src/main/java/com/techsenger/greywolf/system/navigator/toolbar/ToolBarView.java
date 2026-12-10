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

package com.techsenger.greywolf.system.navigator.toolbar;

import com.google.errorprone.annotations.concurrent.LazyInit;
import com.techsenger.annotations.Nullable;
import com.techsenger.greywolf.core.panels.AbstractPanelToolBarView;
import com.techsenger.greywolf.core.panels.Placement;
import com.techsenger.greywolf.system.navigator.NavigatorTabPort;
import com.techsenger.greywolf.system.navigator.NavigatorTabView;
import com.techsenger.greywolf.system.navigator.area.NavigatorAreaPort;
import com.techsenger.greywolf.system.navigator.slots.ToolBarSlots;
import com.techsenger.shellfx.core.area.AbstractAreaView;
import com.techsenger.shellfx.core.registries.ControlBuilder;
import com.techsenger.shellfx.core.registries.Controls;
import com.techsenger.shellfx.core.registries.StylesheetRegistry;
import com.techsenger.shellfx.core.window.WindowContainerView;
import com.techsenger.shellfx.material.slot.Slot;
import com.techsenger.shellfx.material.slot.ToolBarSlot;
import com.techsenger.shellfx.material.style.StyleClasses;
import com.techsenger.shellfx.storage.ui.StorageComponentFactory;
import com.techsenger.shellfx.storage.ui.location.LocationBarParams;
import com.techsenger.shellfx.storage.ui.location.LocationBarPort;
import com.techsenger.shellfx.storage.ui.location.LocationBarView;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * The tool bar of a navigator tab, in two rows. The first row is the navigation tool bar, then the location bar, which
 * takes all the free width, then the location tool bar; the second row is the main tool bar. The panels group is
 * left out while the tab is in the workspace.
 *
 * @author Pavel Castornii
 */
public final class ToolBarView extends AbstractPanelToolBarView<ToolBarViewModel> {

    public class Composer extends AbstractAreaView<ToolBarViewModel>.Composer implements ToolBarComposer {

        @LazyInit
        private NavigatorAreaPort area;

        @LazyInit
        private LocationBarView<?> locationBar;

        @LazyInit
        private WindowContainerView.Composer dialogContainer;

        @Override
        public void compose() {
            super.compose();
            var viewModel = getViewModel();
            var storageRegistry = viewModel.getStorageRegistry();
            this.locationBar = createLocationBar(new LocationBarParams(() -> storageRegistry.getAllStorages(),
                    viewModel.getSettings()));
            var barPort = getLocationBarPort();
            barPort.setShowStorageIcon(false);
            // the path is shown without waiting for the area to read the directory; it is set before the listener
            // below, as the area opens the directory itself and needs no notice about it
            barPort.setDirectory(viewModel.getInitialDirectory());
            barPort.directoryProperty().addListener((ov, oldV, newV) -> {
                if (newV != null) {
                    area.setDirectory(newV);
                }
            });
            getModifiableChildren().add(locationBar);
            var node = locationBar.getNode();
            HBox.setHgrow(node, Priority.ALWAYS);
            // the tool bars have 1px more padding at the bottom for their bottom line, so their buttons are centered
            // 0.5px above the center of the row, and the location bar is centered the same way
            HBox.setMargin(node, new Insets(0, 0, 1, 0));
            locationRow.getChildren().add(1, node);
            updateLocationBarSize(viewModel.getPlacement());
        }

        @Override
        public @Nullable NavigatorTabView getParent() {
            return (NavigatorTabView) super.getParent();
        }

        @Override
        public @Nullable NavigatorTabPort getParentPort() {
            var parent = getParent();
            return parent == null ? null : parent.getViewModel();
        }

        @Override
        public NavigatorAreaPort getAreaPort() {
            return area;
        }

        @Override
        public LocationBarPort getLocationBarPort() {
            return locationBar.getViewModel();
        }

        /**
         * Returns the window container that the dialogs of the controls of this tool bar are added to, such as the
         * navigator tab.
         */
        public WindowContainerView.Composer getDialogContainer() {
            return dialogContainer;
        }

        protected LocationBarView<?> createLocationBar(LocationBarParams params) {
            return StorageComponentFactory.createLocationBar(stylesheetRegistry, controlBuilder, params);
        }

        private void setAreaPort(NavigatorAreaPort area) {
            this.area = area;
        }

        private void setDialogContainer(WindowContainerView.Composer dialogContainer) {
            this.dialogContainer = dialogContainer;
        }
    }

    private final ControlBuilder controlBuilder;

    private final StylesheetRegistry stylesheetRegistry;

    private final VBox box = new VBox();

    private final HBox locationRow = new HBox();

    private final List<Controls<ToolBarView, ToolBar>> controls = new ArrayList<>();

    public ToolBarView(ToolBarViewModel viewModel, ControlBuilder controlBuilder, StylesheetRegistry stylesheetRegistry,
            NavigatorAreaPort areaPort, WindowContainerView.Composer dialogContainer) {
        super(viewModel);
        this.controlBuilder = controlBuilder;
        this.stylesheetRegistry = stylesheetRegistry;
        getComposer().setAreaPort(areaPort);
        getComposer().setDialogContainer(dialogContainer);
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
        box.getStyleClass().add("tool-bar-rows");
        locationRow.getStyleClass().add("location-row");
        locationRow.setAlignment(Pos.CENTER_LEFT);
        // the location bar keeps its own height instead of the height of the tool bars
        locationRow.setFillHeight(false);
        buildToolBars(getViewModel().getPlacement());
    }

    @Override
    protected void unbuild() {
        deinitializeToolBars();
        super.unbuild();
    }

    @Override
    protected void addListeners() {
        super.addListeners();
        getViewModel().placementProperty().addListener((ov, oldV, newV) -> updatePlacement(newV));
    }

    private void buildToolBars(@Nullable Placement placement) {
        // the panels group is left out only in the workspace, as a tab never moves back to a panel
        var inWorkspace = placement == Placement.WORKSPACE;
        var navigation = buildToolBar(ToolBarSlots.NAVIGATION_TOOL_BAR, slot -> true);
        var location = buildToolBar(ToolBarSlots.LOCATION_TOOL_BAR, slot -> true);
        locationRow.getChildren().setAll(navigation, location);
        var locationBar = getComposer().locationBar;
        // at the first build there is no location bar yet: the composer puts it between the tool bars later
        if (locationBar != null) {
            locationRow.getChildren().add(1, locationBar.getNode());
        }
        var main = buildToolBar(ToolBarSlots.MAIN_TOOL_BAR,
                slot -> !inWorkspace || slot != ToolBarSlots.PANELS_GROUP);
        box.getChildren().setAll(locationRow, main);
        if (placement != null && placement.isPanel()) {
            addSizeStyles();
        }
    }

    /**
     * Makes the tool bars small when the tab is added to a panel, and builds them again when the tab is moved to the
     * workspace, as the size of an icon is frozen into it when it is first resolved. Ignores {@code null}.
     */
    private void updatePlacement(@Nullable Placement placement) {
        updateLocationBarSize(placement);
        if (placement == Placement.WORKSPACE) {
            deinitializeToolBars();
            buildToolBars(placement);
        } else if (placement != null) {
            addSizeStyles();
        }
    }

    private void updateLocationBarSize(@Nullable Placement placement) {
        if (placement != null) {
            // the location bar is as tall as the buttons of the tool bars, which are small in a panel
            getComposer().locationBar.setSize(placement.isPanel() ? StyleClasses.SIZE_S : StyleClasses.SIZE_M);
        }
    }

    private void addSizeStyles() {
        controls.forEach(c -> addSizeStyle(c.root(), StyleClasses.SIZE_S));
    }

    private void deinitializeToolBars() {
        controls.forEach(c -> c.deinitializeAll(this));
        controls.clear();
    }

    private ToolBar buildToolBar(ToolBarSlot<ToolBarView> toolBarSlot, Predicate<? super Slot<?>> slotFilter) {
        var built = controlBuilder.buildToolBar(this, toolBarSlot, slotFilter);
        controls.add(built);
        return built.root();
    }
}
