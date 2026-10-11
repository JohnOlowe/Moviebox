/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.view.View;
import com.transsnet.downloader.adapter.DownloadedHolder;
import n6.a;

public final class f0
implements View.OnClickListener {
    public final /* synthetic */ a a;
    public final /* synthetic */ DownloadedHolder b;
    public final /* synthetic */ int c;

    public /* synthetic */ f0(a a9, DownloadedHolder downloadedHolder, int n8) {
        this.a = a9;
        this.b = downloadedHolder;
        this.c = n8;
    }

    public final void onClick(View view) {
        a a9 = this.a;
        DownloadedHolder downloadedHolder = this.b;
        int n8 = this.c;
        DownloadedHolder.j(a9, downloadedHolder, n8, view);
    }
}

