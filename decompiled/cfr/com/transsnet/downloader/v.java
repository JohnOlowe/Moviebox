/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import android.content.Context;
import android.provider.MediaStore;
import java.util.Set;

public abstract class v {
    public static /* bridge */ /* synthetic */ Set a(Context context) {
        return MediaStore.getExternalVolumeNames(context);
    }
}

