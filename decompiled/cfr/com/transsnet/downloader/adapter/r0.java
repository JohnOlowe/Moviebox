/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.view.View;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.adapter.DownloadingHolder;
import n6.a;

public final class r0
implements View.OnClickListener {
    public final /* synthetic */ a a;
    public final /* synthetic */ DownloadBean b;
    public final /* synthetic */ DownloadingHolder c;

    public /* synthetic */ r0(a a9, DownloadBean downloadBean, DownloadingHolder downloadingHolder) {
        this.a = a9;
        this.b = downloadBean;
        this.c = downloadingHolder;
    }

    public final void onClick(View view) {
        a a9 = this.a;
        DownloadBean downloadBean = this.b;
        DownloadingHolder downloadingHolder = this.c;
        DownloadingHolder.g(a9, downloadBean, downloadingHolder, view);
    }
}

