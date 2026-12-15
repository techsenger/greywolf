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

package com.techsenger.greywolf.system.navigator.location;

import com.techsenger.annotations.Nullable;
import com.techsenger.greywolf.core.AppShellContextAccess;
import com.techsenger.greywolf.shared.directory.DirectoryTreeParams;
import com.techsenger.greywolf.storage.ui.view.DirectoryListenerPort;
import com.techsenger.greywolf.system.navigator.i18n.AppNavigatorBundle;
import com.techsenger.shellfx.base.i18n.I18nUtils;
import com.techsenger.shellfx.base.registries.BundleRegistry;
import com.techsenger.shellfx.core.close.CloseCheckResult;
import com.techsenger.shellfx.core.close.ClosePreparationResult;
import com.techsenger.shellfx.core.tab.AbstractTabViewModel;
import com.techsenger.shellfx.storage.base.StorageFile;
import com.techsenger.shellfx.storage.ui.place.PlacesAreaParams;
import java.util.function.Consumer;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

/**
 *
 * @author Pavel Castornii
 */
public final class LocationTabViewModel extends AbstractTabViewModel<LocationTabComposer>
        implements LocationTabPort, DirectoryListenerPort {

    private final ObjectProperty<LocationMode> mode = new SimpleObjectProperty<>();

    private final ObjectProperty<@Nullable StorageFile> directory = new SimpleObjectProperty<>();

    public LocationTabViewModel(LocationTabParams params) {
        super(params);
    }

    @Override
    public CloseCheckResult isReadyToClose() {
        return CloseCheckResult.READY;
    }

    @Override
    public void prepareToClose(Consumer<ClosePreparationResult> resultCallback) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public LocationMode getMode() {
        return mode.get();
    }

    @Override
    public void setMode(LocationMode mode) {
        this.mode.set(mode);
    }

    @Override
    public ObjectProperty<LocationMode> modeProperty() {
        return mode;
    }

    @Override
    public @Nullable StorageFile getDirectory() {
        return directory.get();
    }

    @Override
    public void setDirectory(StorageFile directory) {
        this.directory.set(directory);
    }

    @Override
    public ObjectProperty<@Nullable StorageFile> directoryProperty() {
        return directory;
    }

    @Override
    public void onDirectoryContentChanged(StorageFile directory) {
        getComposer().getAreaPort().onContentChanged(directory);
    }

    @Override
    protected LocationTabParams getParams() {
        return (LocationTabParams) super.getParams();
    }

    @Override
    protected AppShellContextAccess getContextAccess() {
        return getParams().getContextAccess();
    }

    @Override
    protected void postInitialize() {
        super.postInitialize();
        directory.addListener((ov, oldV, newV) -> pushDirectoryToChildren());
        mode.addListener((ov, oldV, newV) -> {
            setTitle(titleFor(newV));
            getComposer().updateMode(newV, createDirectoryTreeParams(newV), createPlacesAreaParams(newV));
            pushDirectoryToChildren();
        });
        setMode(getParams().getMode());
    }

    BundleRegistry getBundleRegistry() {
        return getContextAccess().getBundleRegistry();
    }

    private @Nullable DirectoryTreeParams createDirectoryTreeParams(LocationMode mode) {
        if (mode == LocationMode.PLACES) {
            return null;
        }
        return new DirectoryTreeParams(getContextAccess());
    }

    private @Nullable PlacesAreaParams createPlacesAreaParams(LocationMode mode) {
        if (mode == LocationMode.TREE) {
            return null;
        }
        return new PlacesAreaParams(getContextAccess());
    }

    private void pushDirectoryToChildren() {
        var dir = directory.get();
        if (dir == null) {
            return;
        }
        var directoryTree = getComposer().getDirectoryTreePort();
        if (directoryTree != null) {
            directoryTree.setDirectory(dir);
        }
        var placesArea = getComposer().getPlacesAreaPort();
        if (placesArea != null) {
            placesArea.setDirectory(dir);
        }
    }

    private String titleFor(LocationMode mode) {
        var registry = getBundleRegistry();
        return switch (mode) {
            case TREE -> I18nUtils.getText(registry, AppNavigatorBundle.Location.TREE);
            case PLACES -> I18nUtils.getText(registry, AppNavigatorBundle.Location.PLACES);
            case TREE_AND_PLACES -> I18nUtils.getText(registry, AppNavigatorBundle.Location.TREE_AND_PLACES);
        };
    }
}
