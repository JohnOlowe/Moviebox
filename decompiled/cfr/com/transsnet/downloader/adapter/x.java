/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.content.Context;
import android.view.View;
import com.transsnet.downloader.adapter.DownloadedHolder;

public final class x
implements View.OnClickListener {
    public final /* synthetic */ DownloadedHolder a;
    public final /* synthetic */ Context b;

    public /* synthetic */ x(DownloadedHolder downloadedHolder, Context context) {
        this.a = downloadedHolder;
        this.b = context;
    }

    public final void onClick(View view) {
        DownloadedHolder downloadedHolder = this.a;
        Context context = this.b;
        DownloadedHolder.f(downloadedHolder, context, view);
    }
}

