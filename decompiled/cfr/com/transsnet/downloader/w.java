/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import android.net.Uri;
import android.provider.MediaStore;

public abstract class w {
    public static /* bridge */ /* synthetic */ Uri a(String string2) {
        return MediaStore.Downloads.getContentUri(string2);
    }
}

