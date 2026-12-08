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

import com.techsenger.annotations.Nullable;
import com.techsenger.shellfx.core.area.AreaPort;
import javafx.beans.property.ObjectProperty;

/**
 * The port of a tool bar of a tab that can be placed both in the workspace and in a panel: the tool bar knows the
 * placement of its tab, as the size of its controls depends on it.
 *
 * @author Pavel Castornii
 */
public interface PanelToolBarPort extends AreaPort {

    @Nullable Placement getPlacement();

    /**
     * Mirrors the owning tab's placement for styling purposes only &mdash; the tab, not this toolbar, is the
     * single source of truth for it.
     *
     * @param placement the tab's current placement, or {@code null} while unattached.
     */
    void setPlacement(@Nullable Placement placement);

    ObjectProperty<@Nullable Placement> placementProperty();
}
