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

package com.techsenger.greywolf.storage.ui.i18n;

import com.techsenger.shellfx.base.i18n.TextBundle;
import com.techsenger.shellfx.base.i18n.TextKey;

/**
 * The bundle of the texts of the module: the keys of its texts. The texts of a package are grouped in the
 * class named after it, the texts of no single package are the constants of this class.
 *
 * @author Pavel Castornii
 */
public final class AppStorageUiBundle implements TextBundle {

    /**
     * The texts of the {@code delete} package.
     */
    public static final class Delete {

        public static final TextKey TITLE = new TextKey(AppStorageUiBundle.class, "delete.title");

        public static final TextKey SCAN_FAILED = new TextKey(AppStorageUiBundle.class, "delete.scanFailed");

        public static final TextKey SUMMARY = new TextKey(AppStorageUiBundle.class, "delete.summary");

        public static final TextKey ABORTED = new TextKey(AppStorageUiBundle.class, "delete.aborted");

        public static final TextKey CANCEL_QUESTION = new TextKey(AppStorageUiBundle.class, "delete.cancelQuestion");

        public static final TextKey CONFIRM_ONE = new TextKey(AppStorageUiBundle.class, "delete.confirmOne");

        public static final TextKey CONFIRM_FOLDER = new TextKey(AppStorageUiBundle.class, "delete.confirmFolder");

        public static final TextKey CONFIRM_MANY = new TextKey(AppStorageUiBundle.class, "delete.confirmMany");

        public static final TextKey CONFIRM_MANY_FOLDERS =
                new TextKey(AppStorageUiBundle.class, "delete.confirmManyFolders");

        public static final TextKey CURRENT = new TextKey(AppStorageUiBundle.class, "delete.current");

        public static final TextKey TOTAL_ITEMS = new TextKey(AppStorageUiBundle.class, "delete.totalItems");

        public static final TextKey ETA = new TextKey(AppStorageUiBundle.class, "delete.eta");

        public static final TextKey SPEED = new TextKey(AppStorageUiBundle.class, "delete.speed");

        public static final TextKey ITEMS_PER_SECOND = new TextKey(AppStorageUiBundle.class, "delete.itemsPerSecond");

        private Delete() {
            // empty
        }
    }

    /**
     * The texts of the {@code name} package.
     */
    public static final class Name {

        public static final TextKey FILE_NAME = new TextKey(AppStorageUiBundle.class, "name.fileName");

        public static final TextKey FOLDER_NAME = new TextKey(AppStorageUiBundle.class, "name.folderName");

        public static final TextKey NEW_NAME = new TextKey(AppStorageUiBundle.class, "name.newName");

        public static final TextKey CREATE_FILE = new TextKey(AppStorageUiBundle.class, "name.createFile");

        public static final TextKey CREATE_FOLDER = new TextKey(AppStorageUiBundle.class, "name.createFolder");

        public static final TextKey RENAME = new TextKey(AppStorageUiBundle.class, "name.rename");

        private Name() {
            // empty
        }
    }

    /**
     * The texts of the {@code operation} package.
     */
    public static final class Operation {

        public static final TextKey ERROR_TITLE = new TextKey(AppStorageUiBundle.class, "operation.errorTitle");

        public static final TextKey SKIP_ALL = new TextKey(AppStorageUiBundle.class, "operation.skipAll");

        public static final TextKey RETRY = new TextKey(AppStorageUiBundle.class, "operation.retry");

        public static final TextKey ABORT = new TextKey(AppStorageUiBundle.class, "operation.abort");

        private Operation() {
            // empty
        }
    }

    /**
     * The texts of the {@code properties} package.
     */
    public static final class Properties {

        public static final TextKey TITLE = new TextKey(AppStorageUiBundle.class, "properties.title");

        public static final TextKey NAME = new TextKey(AppStorageUiBundle.class, "properties.name");

        public static final TextKey URI = new TextKey(AppStorageUiBundle.class, "properties.uri");

        public static final TextKey PATH = new TextKey(AppStorageUiBundle.class, "properties.path");

        public static final TextKey TYPE = new TextKey(AppStorageUiBundle.class, "properties.type");

        public static final TextKey SIZE = new TextKey(AppStorageUiBundle.class, "properties.size");

        public static final TextKey CREATED = new TextKey(AppStorageUiBundle.class, "properties.created");

        public static final TextKey MODIFIED = new TextKey(AppStorageUiBundle.class, "properties.modified");

        public static final TextKey CLOSE = new TextKey(AppStorageUiBundle.class, "properties.close");

        private Properties() {
            // empty
        }
    }

    /**
     * The texts of the {@code transfer} package.
     */
    public static final class Transfer {

        public static final TextKey COPY_TITLE = new TextKey(AppStorageUiBundle.class, "transfer.copyTitle");

        public static final TextKey MOVE_TITLE = new TextKey(AppStorageUiBundle.class, "transfer.moveTitle");

        public static final TextKey COPY_ONE = new TextKey(AppStorageUiBundle.class, "transfer.copyOne");

        public static final TextKey COPY_MANY = new TextKey(AppStorageUiBundle.class, "transfer.copyMany");

        public static final TextKey MOVE_ONE = new TextKey(AppStorageUiBundle.class, "transfer.moveOne");

        public static final TextKey MOVE_MANY = new TextKey(AppStorageUiBundle.class, "transfer.moveMany");

        public static final TextKey MASK = new TextKey(AppStorageUiBundle.class, "transfer.mask");

        public static final TextKey OPTIONS = new TextKey(AppStorageUiBundle.class, "transfer.options");

        public static final TextKey FOLLOW_LINKS = new TextKey(AppStorageUiBundle.class, "transfer.followLinks");

        public static final TextKey STABLE_SYMLINKS = new TextKey(AppStorageUiBundle.class, "transfer.stableSymlinks");

        public static final TextKey PRESERVE_ATTRIBUTES =
                new TextKey(AppStorageUiBundle.class, "transfer.preserveAttributes");

        public static final TextKey CHECK_DATA_INTEGRITY =
                new TextKey(AppStorageUiBundle.class, "transfer.checkDataIntegrity");

        public static final TextKey OK = new TextKey(AppStorageUiBundle.class, "transfer.ok");

        public static final TextKey TARGET = new TextKey(AppStorageUiBundle.class, "transfer.target");

        public static final TextKey SOURCE = new TextKey(AppStorageUiBundle.class, "transfer.source");

        public static final TextKey TARGET_UNRESOLVED =
                new TextKey(AppStorageUiBundle.class, "transfer.targetUnresolved");

        public static final TextKey TARGET_MISSING = new TextKey(AppStorageUiBundle.class, "transfer.targetMissing");

        public static final TextKey TARGET_NOT_FOLDER =
                new TextKey(AppStorageUiBundle.class, "transfer.targetNotFolder");

        public static final TextKey TARGET_SINGLE_ONLY =
                new TextKey(AppStorageUiBundle.class, "transfer.targetSingleOnly");

        public static final TextKey TARGET_PARENT_MISSING =
                new TextKey(AppStorageUiBundle.class, "transfer.targetParentMissing");

        public static final TextKey TARGET_PARENT_NOT_FOLDER =
                new TextKey(AppStorageUiBundle.class, "transfer.targetParentNotFolder");

        public static final TextKey CONFLICT_TITLE = new TextKey(AppStorageUiBundle.class, "transfer.conflictTitle");

        public static final TextKey CONFLICT_MESSAGE =
                new TextKey(AppStorageUiBundle.class, "transfer.conflictMessage");

        public static final TextKey APPLY_TO_ALL = new TextKey(AppStorageUiBundle.class, "transfer.applyToAll");

        public static final TextKey RENAME = new TextKey(AppStorageUiBundle.class, "transfer.rename");

        public static final TextKey OVERWRITE = new TextKey(AppStorageUiBundle.class, "transfer.overwrite");

        public static final TextKey COPYING_TITLE = new TextKey(AppStorageUiBundle.class, "transfer.copyingTitle");

        public static final TextKey MOVING_TITLE = new TextKey(AppStorageUiBundle.class, "transfer.movingTitle");

        public static final TextKey SCAN_FAILED = new TextKey(AppStorageUiBundle.class, "transfer.scanFailed");

        public static final TextKey SELF_TRANSFER = new TextKey(AppStorageUiBundle.class, "transfer.selfTransfer");

        public static final TextKey COPY_SUMMARY = new TextKey(AppStorageUiBundle.class, "transfer.copySummary");

        public static final TextKey MOVE_SUMMARY = new TextKey(AppStorageUiBundle.class, "transfer.moveSummary");

        public static final TextKey COPY_ABORTED = new TextKey(AppStorageUiBundle.class, "transfer.copyAborted");

        public static final TextKey MOVE_ABORTED = new TextKey(AppStorageUiBundle.class, "transfer.moveAborted");

        public static final TextKey COPY_CANCEL_QUESTION =
                new TextKey(AppStorageUiBundle.class, "transfer.copyCancelQuestion");

        public static final TextKey MOVE_CANCEL_QUESTION =
                new TextKey(AppStorageUiBundle.class, "transfer.moveCancelQuestion");

        public static final TextKey OPEN_FOLDER_FAILED =
                new TextKey(AppStorageUiBundle.class, "transfer.openFolderFailed");

        public static final TextKey FROM = new TextKey(AppStorageUiBundle.class, "transfer.from");

        public static final TextKey TO = new TextKey(AppStorageUiBundle.class, "transfer.to");

        public static final TextKey CURRENT_FILE = new TextKey(AppStorageUiBundle.class, "transfer.currentFile");

        public static final TextKey FILE_SIZE = new TextKey(AppStorageUiBundle.class, "transfer.fileSize");

        public static final TextKey FILE_ETA = new TextKey(AppStorageUiBundle.class, "transfer.fileEta");

        public static final TextKey TOTAL_FILES = new TextKey(AppStorageUiBundle.class, "transfer.totalFiles");

        public static final TextKey TOTAL_ETA = new TextKey(AppStorageUiBundle.class, "transfer.totalEta");

        public static final TextKey CURRENT_SPEED = new TextKey(AppStorageUiBundle.class, "transfer.currentSpeed");

        public static final TextKey AVERAGE_SPEED = new TextKey(AppStorageUiBundle.class, "transfer.averageSpeed");

        public static final TextKey PER_SECOND = new TextKey(AppStorageUiBundle.class, "transfer.perSecond");

        private Transfer() {
            // empty
        }
    }

    public static final TextKey CANCEL = new TextKey(AppStorageUiBundle.class, "cancel");

    public static final TextKey SKIP = new TextKey(AppStorageUiBundle.class, "skip");

    public static final TextKey SCANNING = new TextKey(AppStorageUiBundle.class, "scanning");

    public static final TextKey SCAN_PROGRESS = new TextKey(AppStorageUiBundle.class, "scanProgress");

    public static final TextKey DETAILS = new TextKey(AppStorageUiBundle.class, "details");

    public static final TextKey TOTAL_SIZE = new TextKey(AppStorageUiBundle.class, "totalSize");

    public static final TextKey ELAPSED = new TextKey(AppStorageUiBundle.class, "elapsed");

    private AppStorageUiBundle() {
        // empty
    }
}
