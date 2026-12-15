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

package com.techsenger.greywolf.storage.ui.operation;

import com.techsenger.shellfx.core.ShellContextAccess;
import com.techsenger.shellfx.core.dialog.DialogParams;
import com.techsenger.shellfx.core.window.WindowType;
import java.util.Objects;

/**
 * Always opened nested within the panel manager tab running the transfer that failed, so a plain
 * {@link WindowType#NESTED} window is enough - it never floats independently. The config keeps the size the user
 * gave the dialog across runs.
 *
 * @author Pavel Castornii
 */
public class OperationErrorDialogParams extends DialogParams {

    public OperationErrorDialogParams(OperationErrorDialogConfig config, ShellContextAccess contextAccess) {
        super(config, contextAccess, WindowType.NESTED);
    }

    @Override
    public OperationErrorDialogConfig getConfig() {
        return (OperationErrorDialogConfig) super.getConfig();
    }

    @Override
    public void validate() {
        super.validate();
        Objects.requireNonNull(getConfig());
    }
}
