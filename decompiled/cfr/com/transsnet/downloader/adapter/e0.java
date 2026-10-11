/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.view.View;
import com.transsnet.downloader.adapter.DownloadedHolder;
import n6.a;

public final class e0
implements View.OnLongClickListener {
    public final /* synthetic */ DownloadedHolder a;
    public final /* synthetic */ int b;
    public final /* synthetic */ a c;

    public /* synthetic */ e0(DownloadedHolder downloadedHolder, int n8, a a9) {
        this.a = downloadedHolder;
        this.b = n8;
        this.c = a9;
    }

    public final boolean onLongClick(View view) {
        DownloadedHolder downloadedHolder = this.a;
        int n8 = this.b;
        a a9 = this.c;
        return DownloadedHolder.p(downloadedHolder, n8, a9, view);
    }
}

