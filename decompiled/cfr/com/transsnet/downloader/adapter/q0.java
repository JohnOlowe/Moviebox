/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.view.View;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.adapter.DownloadingHolder;
import n6.a;

public final class q0
implements View.OnLongClickListener {
    public final /* synthetic */ a a;
    public final /* synthetic */ DownloadBean b;
    public final /* synthetic */ DownloadingHolder c;
    public final /* synthetic */ int d;

    public /* synthetic */ q0(a a9, DownloadBean downloadBean, DownloadingHolder downloadingHolder, int n8) {
        this.a = a9;
        this.b = downloadBean;
        this.c = downloadingHolder;
        this.d = n8;
    }

    public final boolean onLongClick(View view) {
        a a9 = this.a;
        DownloadBean downloadBean = this.b;
        DownloadingHolder downloadingHolder = this.c;
        int n8 = this.d;
        return DownloadingHolder.n(a9, downloadBean, downloadingHolder, n8, view);
    }
}

