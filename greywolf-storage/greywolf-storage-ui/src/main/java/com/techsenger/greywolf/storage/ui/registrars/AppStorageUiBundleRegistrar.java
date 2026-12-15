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

package com.techsenger.greywolf.storage.ui.registrars;

import com.techsenger.greywolf.storage.ui.i18n.AppStorageUiBundle;
import com.techsenger.shellfx.base.registrar.AbstractRegistrar;
import com.techsenger.shellfx.base.registries.BundleRegistry;
import java.util.ResourceBundle;

/**
 * Registers the bundle with the texts of the module.
 *
 * @author Pavel Castornii
 */
public class AppStorageUiBundleRegistrar extends AbstractRegistrar<BundleRegistry> {

    public AppStorageUiBundleRegistrar(BundleRegistry registry) {
        super(registry);
    }

    @Override
    public void register() {
        var bundle = ResourceBundle.getBundle(AppStorageUiBundle.class.getPackageName() + ".storage-ui");
        addRegistration(getRegistry().register(AppStorageUiBundle.class, bundle));
    }
}
