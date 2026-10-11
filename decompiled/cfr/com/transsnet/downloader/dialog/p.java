/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.content.Intent;
import android.os.storage.StorageVolume;

public abstract class p {
    public static /* bridge */ /* synthetic */ Intent a(StorageVolume storageVolume, String string2) {
        return storageVolume.createAccessIntent(string2);
    }
}

