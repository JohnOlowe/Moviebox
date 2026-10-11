/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import java.io.File;

public abstract class o {
    public static /* bridge */ /* synthetic */ StorageVolume a(StorageManager storageManager, File file) {
        return storageManager.getStorageVolume(file);
    }
}

