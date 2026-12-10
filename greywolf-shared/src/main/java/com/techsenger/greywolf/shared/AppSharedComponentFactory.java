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

package com.techsenger.greywolf.shared;

import com.techsenger.greywolf.shared.directory.DirectoryTreeParams;
import com.techsenger.greywolf.shared.directory.DirectoryTreeView;
import com.techsenger.greywolf.shared.directory.DirectoryTreeViewModel;
import com.techsenger.shellfx.core.registries.ControlBuilder;

/**
 * Creates the components of this module with their default view models and views, already initialized, so that the
 * caller doesn't need to know how every view is built. A composer may use it in its {@code create*} methods.
 *
 * @author Pavel Castornii
 */
public final class AppSharedComponentFactory {

    /**
     * Creates the tree of the directories of a storage, whose nodes have the context menu registered for their slot.
     *
     * @param controlBuilder builds the context menu of a node from what is registered for its slot
     * @param params the params of the tree
     * @return the initialized view
     */
    public static DirectoryTreeView<?> createDirectoryTree(ControlBuilder controlBuilder, DirectoryTreeParams params) {
        var viewModel = new DirectoryTreeViewModel<>(params);
        var view = new DirectoryTreeView<>(viewModel, controlBuilder);
        view.initialize();
        return view;
    }

    private AppSharedComponentFactory() {
        // empty
    }
}
