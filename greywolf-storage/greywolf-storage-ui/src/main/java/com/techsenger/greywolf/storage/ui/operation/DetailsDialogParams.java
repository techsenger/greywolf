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
 * Base params of a dialog with a collapsible details section; the config is required, since the section's
 * expanded state is always remembered.
 *
 * @author Pavel Castornii
 */
public class DetailsDialogParams extends DialogParams {

    public DetailsDialogParams(DetailsDialogConfig config, ShellContextAccess contextAccess, WindowType windowType) {
        super(config, contextAccess, windowType);
    }

    @Override
    public DetailsDialogConfig getConfig() {
        return (DetailsDialogConfig) super.getConfig();
    }

    @Override
    public void validate() {
        super.validate();
        Objects.requireNonNull(getConfig());
    }
}
