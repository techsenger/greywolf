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

package com.techsenger.greywolf.storage.ui.view;

import com.techsenger.shellfx.core.tab.TabView;
import com.techsenger.shellfx.core.tab.TabViewModel;
import com.techsenger.shellfx.storage.ui.view.ActionFileOwnerView;

/**
 * A tab that holds an action file owner, so the actions of other plugins and modules, such as the items of the main
 * menu, can act on its file without depending on the module of the tab.
 *
 * @param <VM> the type of the view model of the tab
 * @author Pavel Castornii
 */
public interface ActionFileTabView<VM extends TabViewModel<?>> extends TabView<VM> {

    interface Composer extends TabView.Composer {

        /**
         * Returns the component of the tab that owns the file the actions are performed on.
         */
        ActionFileOwnerView<?> getActionFileOwner();
    }

    @Override
    Composer getComposer();
}
