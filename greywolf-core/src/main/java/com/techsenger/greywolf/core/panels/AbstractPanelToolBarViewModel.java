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
import com.techsenger.patternfx.mvvm.ChildComposer;
import com.techsenger.shellfx.core.area.AbstractAreaViewModel;
import com.techsenger.shellfx.core.area.AreaParams;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

/**
 * The base view model of a tool bar of a tab that can be placed both in the workspace and in a panel. It keeps the
 * placement of the tab, which its view follows.
 *
 * @param <C> the type of the composer
 * @author Pavel Castornii
 */
public abstract class AbstractPanelToolBarViewModel<C extends ChildComposer> extends AbstractAreaViewModel<C>
        implements PanelToolBarPort {

    private final ObjectProperty<@Nullable Placement> placement = new SimpleObjectProperty<>();

    public AbstractPanelToolBarViewModel(AreaParams params) {
        super(params);
    }

    @Override
    public @Nullable Placement getPlacement() {
        return placement.get();
    }

    @Override
    public void setPlacement(@Nullable Placement placement) {
        this.placement.set(placement);
    }

    @Override
    public ObjectProperty<@Nullable Placement> placementProperty() {
        return placement;
    }
}
