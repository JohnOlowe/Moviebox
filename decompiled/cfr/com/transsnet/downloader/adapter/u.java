/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.view.View;
import com.transsnet.downloader.adapter.DownloadShortTvEpListAdapter;
import my.c;

public final class u
implements View.OnClickListener {
    public final /* synthetic */ DownloadShortTvEpListAdapter a;
    public final /* synthetic */ c b;

    public /* synthetic */ u(DownloadShortTvEpListAdapter downloadShortTvEpListAdapter, c c9) {
        this.a = downloadShortTvEpListAdapter;
        this.b = c9;
    }

    public final void onClick(View view) {
        DownloadShortTvEpListAdapter downloadShortTvEpListAdapter = this.a;
        c c9 = this.b;
        DownloadShortTvEpListAdapter.g(downloadShortTvEpListAdapter, c9, view);
    }
}

