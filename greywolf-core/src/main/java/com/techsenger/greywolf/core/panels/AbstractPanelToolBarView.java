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

package com.techsenger.greywolf.core.panels;

import com.techsenger.shellfx.core.area.AbstractAreaView;
import javafx.scene.Node;
import javafx.scene.control.ButtonBase;
import javafx.scene.control.ComboBoxBase;
import javafx.scene.control.ToolBar;

/**
 * The base view of a tool bar of a tab that can be placed both in the workspace and in a panel. In a panel the
 * buttons and combo boxes of the tool bars are small.
 *
 * @param <VM> the type of the view model
 * @author Pavel Castornii
 */
public abstract class AbstractPanelToolBarView<VM extends AbstractPanelToolBarViewModel<?>>
        extends AbstractAreaView<VM> {

    public AbstractPanelToolBarView(VM viewModel) {
        super(viewModel);
    }

    /**
     * Adds a size style class to the buttons and the combo boxes of a tool bar, for example {@code SIZE_S} in a panel.
     * Calling it again with the same size does not change anything.
     *
     * @param toolBar the tool bar, with all its items
     * @param size the size style class to add
     */
    protected void addSizeStyle(ToolBar toolBar, String size) {
        for (var item : toolBar.getItems()) {
            if (isSized(item) && !item.getStyleClass().contains(size)) {
                item.getStyleClass().add(size);
            }
        }
    }

    /**
     * Removes a size style class from the buttons and the combo boxes of a tool bar, for example {@code SIZE_S} when
     * the tab is moved from a panel to the workspace.
     *
     * @param toolBar the tool bar, with all its items
     * @param size the size style class to remove
     */
    protected void removeSizeStyle(ToolBar toolBar, String size) {
        for (var item : toolBar.getItems()) {
            if (isSized(item)) {
                item.getStyleClass().remove(size);
            }
        }
    }

    private boolean isSized(Node item) {
        return item instanceof ButtonBase || item instanceof ComboBoxBase<?>;
    }
}
