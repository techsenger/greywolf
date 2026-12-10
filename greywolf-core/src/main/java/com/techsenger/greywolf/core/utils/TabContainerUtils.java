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

package com.techsenger.greywolf.core.utils;

import com.techsenger.annotations.Nullable;
import com.techsenger.greywolf.core.panels.PanelTabDockView;
import com.techsenger.greywolf.core.workspace.WorkspaceView;
import com.techsenger.patternfx.mvvm.ChildView;
import com.techsenger.patternfx.mvvm.ParentView;
import com.techsenger.shellfx.core.tab.TabContainerView;
import com.techsenger.shellfx.core.window.WindowPort;
import com.techsenger.shellfx.core.window.WindowType;
import com.techsenger.shellfx.core.window.WindowView;

/**
 * Finds the container of the tabs the user works with, which is the dock of a panel or the workspace, for a component
 * that lies somewhere inside a tab.
 *
 * @author Pavel Castornii
 */
public final class TabContainerUtils {

    /**
     * Finds the container the component's tab lies in, by going up from the component. Containers inside a tab, such
     * as the docks of its layout, are skipped.
     *
     * @param view the component, which may lie at any depth of a tab
     * @return the dock of a panel or the workspace, or {@code null} if the component is not inside one, for example
     *     if it is in a window opened above the shell
     */
    public static @Nullable TabContainerView<?> find(ParentView<?> view) {
        ParentView<?> current = view;
        while (current != null) {
            if (current instanceof PanelTabDockView dock) {
                return dock;
            }
            if (current instanceof WorkspaceView workspace) {
                return workspace;
            }
            if (current instanceof WindowView<?> window) {
                WindowPort windowPort = window.getViewModel();
                if (windowPort.getWindowType() == WindowType.TOP_LEVEL) {
                    // the parent of a top-level window is not in the composer tree of the tab, and asking for it throws
                    return null;
                }
            }
            current = current instanceof ChildView<?> child ? child.getComposer().getParent() : null;
        }
        return null;
    }

    private TabContainerUtils() {
        // empty
    }
}
