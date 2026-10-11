/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.transsnet.downloader.util.DownloadUtilKt$loadImageWithBuiltIn$1;

public final class s
implements Runnable {
    public final /* synthetic */ ImageView a;
    public final /* synthetic */ Bitmap b;

    public /* synthetic */ s(ImageView imageView, Bitmap bitmap2) {
        this.a = imageView;
        this.b = bitmap2;
    }

    public final void run() {
        ImageView imageView = this.a;
        Bitmap bitmap2 = this.b;
        DownloadUtilKt$loadImageWithBuiltIn$1.d(imageView, bitmap2);
    }
}

