/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import android.media.MediaScannerConnection;
import android.net.Uri;
import com.transsnet.downloader.y;

public final class x
implements MediaScannerConnection.OnScanCompletedListener {
    public final void onScanCompleted(String string2, Uri uri) {
        y.a(string2, uri);
    }
}

