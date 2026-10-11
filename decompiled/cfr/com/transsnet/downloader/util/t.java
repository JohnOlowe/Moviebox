/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.widget.ImageView;
import com.transsnet.downloader.util.DownloadUtilKt$loadImageWithBuiltIn$1;

public final class t
implements Runnable {
    public final /* synthetic */ ImageView a;

    public /* synthetic */ t(ImageView imageView) {
        this.a = imageView;
    }

    public final void run() {
        DownloadUtilKt$loadImageWithBuiltIn$1.a(this.a);
    }
}

