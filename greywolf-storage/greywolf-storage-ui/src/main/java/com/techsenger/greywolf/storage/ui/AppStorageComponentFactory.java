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

package com.techsenger.greywolf.storage.ui;

import com.techsenger.greywolf.storage.ui.delete.DeletingDialogParams;
import com.techsenger.greywolf.storage.ui.delete.DeletingDialogView;
import com.techsenger.greywolf.storage.ui.delete.DeletingDialogViewModel;
import com.techsenger.greywolf.storage.ui.name.NameDialogParams;
import com.techsenger.greywolf.storage.ui.name.NameDialogView;
import com.techsenger.greywolf.storage.ui.name.NameDialogViewModel;
import com.techsenger.greywolf.storage.ui.operation.OperationErrorDialogParams;
import com.techsenger.greywolf.storage.ui.operation.OperationErrorDialogView;
import com.techsenger.greywolf.storage.ui.operation.OperationErrorDialogViewModel;
import com.techsenger.greywolf.storage.ui.properties.FilePropertiesDialogParams;
import com.techsenger.greywolf.storage.ui.properties.FilePropertiesDialogView;
import com.techsenger.greywolf.storage.ui.properties.FilePropertiesDialogViewModel;
import com.techsenger.greywolf.storage.ui.transfer.ConflictDialogParams;
import com.techsenger.greywolf.storage.ui.transfer.ConflictDialogView;
import com.techsenger.greywolf.storage.ui.transfer.ConflictDialogViewModel;
import com.techsenger.greywolf.storage.ui.transfer.SourceDialogParams;
import com.techsenger.greywolf.storage.ui.transfer.SourceDialogView;
import com.techsenger.greywolf.storage.ui.transfer.SourceDialogViewModel;
import com.techsenger.greywolf.storage.ui.transfer.TargetDialogParams;
import com.techsenger.greywolf.storage.ui.transfer.TargetDialogView;
import com.techsenger.greywolf.storage.ui.transfer.TargetDialogViewModel;
import com.techsenger.greywolf.storage.ui.transfer.TransferringDialogParams;
import com.techsenger.greywolf.storage.ui.transfer.TransferringDialogView;
import com.techsenger.greywolf.storage.ui.transfer.TransferringDialogViewModel;
import com.techsenger.shellfx.core.registries.StylesheetRegistry;

/**
 * Creates the components of this module with their default view models and views, already initialized, so that the
 * caller doesn't need to know how every view is built. A composer may use it in its {@code create*} methods.
 *
 * @author Pavel Castornii
 */
public final class AppStorageComponentFactory {

    /**
     * Creates the dialog that asks the user how to resolve a conflict of a transfer, when a file already exists in the
     * target directory.
     *
     * @param stylesheetRegistry the registry of the stylesheets
     * @param params the params of the dialog
     * @return the initialized view
     */
    public static ConflictDialogView createConflictDialog(StylesheetRegistry stylesheetRegistry,
            ConflictDialogParams params) {
        var viewModel = new ConflictDialogViewModel<>(params);
        var view = new ConflictDialogView(viewModel, stylesheetRegistry);
        view.initialize();
        return view;
    }

    /**
     * Creates the dialog that shows the progress of a deletion. It neither starts nor owns the deletion, so closing it
     * doesn't stop the run.
     *
     * @param stylesheetRegistry the registry of the stylesheets
     * @param params the params of the dialog
     * @return the initialized view
     */
    public static DeletingDialogView createDeletingDialog(StylesheetRegistry stylesheetRegistry,
            DeletingDialogParams params) {
        var viewModel = new DeletingDialogViewModel<>(params);
        var view = new DeletingDialogView(viewModel, stylesheetRegistry);
        view.initialize();
        return view;
    }

    /**
     * Creates the dialog that shows the properties of a file of a storage.
     *
     * @param stylesheetRegistry the registry of the stylesheets
     * @param params the params of the dialog
     * @return the initialized view
     */
    public static FilePropertiesDialogView createFilePropertiesDialog(StylesheetRegistry stylesheetRegistry,
            FilePropertiesDialogParams params) {
        var viewModel = new FilePropertiesDialogViewModel<>(params);
        var view = new FilePropertiesDialogView(viewModel, stylesheetRegistry);
        view.initialize();
        return view;
    }

    /**
     * Creates the dialog that collects the name of a file or a folder to create or rename; the storage I/O is done by
     * whoever opens it.
     *
     * @param stylesheetRegistry the registry of the stylesheets
     * @param params the params of the dialog
     * @return the initialized view
     */
    public static NameDialogView createNameDialog(StylesheetRegistry stylesheetRegistry, NameDialogParams params) {
        var viewModel = new NameDialogViewModel<>(params);
        var view = new NameDialogView(viewModel, stylesheetRegistry);
        view.initialize();
        return view;
    }

    /**
     * Creates the dialog that reports an error of a file operation and asks the user how the operation should go on.
     *
     * @param stylesheetRegistry the registry of the stylesheets
     * @param params the params of the dialog
     * @return the initialized view
     */
    public static OperationErrorDialogView createOperationErrorDialog(StylesheetRegistry stylesheetRegistry,
            OperationErrorDialogParams params) {
        var viewModel = new OperationErrorDialogViewModel<>(params);
        var view = new OperationErrorDialogView(viewModel, stylesheetRegistry);
        view.initialize();
        return view;
    }

    /**
     * Creates the dialog of a transfer started from the source side, in which the user types the target that is
     * resolved against the storages.
     *
     * @param stylesheetRegistry the registry of the stylesheets
     * @param params the params of the dialog
     * @return the initialized view
     */
    public static SourceDialogView createSourceDialog(StylesheetRegistry stylesheetRegistry,
            SourceDialogParams params) {
        var viewModel = new SourceDialogViewModel<>(params);
        var view = new SourceDialogView(viewModel, stylesheetRegistry);
        view.initialize();
        return view;
    }

    /**
     * Creates the dialog of a transfer started from the target side, whose target is the directory given in the params.
     *
     * @param stylesheetRegistry the registry of the stylesheets
     * @param params the params of the dialog
     * @return the initialized view
     */
    public static TargetDialogView createTargetDialog(StylesheetRegistry stylesheetRegistry,
            TargetDialogParams params) {
        var viewModel = new TargetDialogViewModel<>(params);
        var view = new TargetDialogView(viewModel, stylesheetRegistry);
        view.initialize();
        return view;
    }

    /**
     * Creates the dialog that shows the progress of a transfer. It neither starts nor owns the transfer, so closing it
     * doesn't stop the run.
     *
     * @param stylesheetRegistry the registry of the stylesheets
     * @param params the params of the dialog
     * @return the initialized view
     */
    public static TransferringDialogView createTransferringDialog(StylesheetRegistry stylesheetRegistry,
            TransferringDialogParams params) {
        var viewModel = new TransferringDialogViewModel<>(params);
        var view = new TransferringDialogView(viewModel, stylesheetRegistry);
        view.initialize();
        return view;
    }

    private AppStorageComponentFactory() {
        // empty
    }
}
