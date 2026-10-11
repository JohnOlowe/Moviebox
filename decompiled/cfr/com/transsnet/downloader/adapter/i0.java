/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.transsnet.downloader.adapter.DownloadedHolderKt$loadImageWithBuiltIn$1;

public final class i0
implements Runnable {
    public final /* synthetic */ ImageView a;
    public final /* synthetic */ Bitmap b;

    public /* synthetic */ i0(ImageView imageView, Bitmap bitmap2) {
        this.a = imageView;
        this.b = bitmap2;
    }

    public final void run() {
        ImageView imageView = this.a;
        Bitmap bitmap2 = this.b;
        DownloadedHolderKt$loadImageWithBuiltIn$1.d(imageView, bitmap2);
    }
}

