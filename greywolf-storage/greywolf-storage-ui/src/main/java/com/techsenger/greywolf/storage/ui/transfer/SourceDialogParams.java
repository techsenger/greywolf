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

package com.techsenger.greywolf.storage.ui.transfer;

import com.techsenger.annotations.Nullable;
import com.techsenger.shellfx.storage.base.StorageFile;
import com.techsenger.shellfx.storage.ui.StorageShellContextAccess;
import java.util.List;
import java.util.Objects;

/**
 * Params of the dialog of a transfer started from the source side: the sources are known (marked or selected in the
 * area), and the dialog lets the user edit the target.
 *
 * @author Pavel Castornii
 */
public final class SourceDialogParams extends TransferDialogParams {

    private final StorageFile target;

    private final @Nullable StorageFile currentFile;

    /**
     * Creates params.
     *
     * @param contextAccess the access to the context of the shell, whose registry of the storages tells every
     *     storage the entered target may belong to, each time they are needed; the storage of the target
     *     directory is tried first.
     * @param target the directory currently shown on the target side, the default target of the transfer.
     * @param currentFile the file currently selected on the source side, whose entry type a renamed target gets;
     *     {@code null} when a single source may not be given a new name while it is transferred.
     */
    public SourceDialogParams(SourceDialogConfig config, StorageShellContextAccess contextAccess,
            TransferOperationType operationType, List<StorageFile> sourceFiles, StorageFile target,
            @Nullable StorageFile currentFile) {
        super(config, contextAccess, operationType, sourceFiles);
        this.target = target;
        this.currentFile = currentFile;
    }

    public StorageFile getTarget() {
        return target;
    }

    @Override
    public StorageShellContextAccess getContextAccess() {
        return (StorageShellContextAccess) super.getContextAccess();
    }

    public @Nullable StorageFile getCurrentFile() {
        return currentFile;
    }

    @Override
    public SourceDialogConfig getConfig() {
        return (SourceDialogConfig) super.getConfig();
    }

    @Override
    public void validate() {
        super.validate();
        Objects.requireNonNull(target, "Target can't be null");
    }
}
