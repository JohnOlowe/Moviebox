/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.widget.ImageView;
import com.transsnet.downloader.adapter.DownloadedHolderKt$loadImageWithBuiltIn$1;

public final class j0
implements Runnable {
    public final /* synthetic */ ImageView a;

    public /* synthetic */ j0(ImageView imageView) {
        this.a = imageView;
    }

    public final void run() {
        DownloadedHolderKt$loadImageWithBuiltIn$1.a(this.a);
    }
}

