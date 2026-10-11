/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.adapter.g;

public final class f
implements View.OnClickListener {
    public final /* synthetic */ g a;
    public final /* synthetic */ AppCompatImageView b;
    public final /* synthetic */ DownloadBean c;

    public /* synthetic */ f(g g9, AppCompatImageView appCompatImageView, DownloadBean downloadBean) {
        this.a = g9;
        this.b = appCompatImageView;
        this.c = downloadBean;
    }

    public final void onClick(View view) {
        g g9 = this.a;
        AppCompatImageView appCompatImageView = this.b;
        DownloadBean downloadBean = this.c;
        g.B1(g9, appCompatImageView, downloadBean, view);
    }
}

