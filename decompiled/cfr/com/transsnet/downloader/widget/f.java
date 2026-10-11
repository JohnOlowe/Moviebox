/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsnet.downloader.widget.DownloadGridTabView;
import com.transsnet.downloader.widget.d;

public final class f
implements p6.d {
    public final /* synthetic */ d a;
    public final /* synthetic */ DownloadGridTabView b;

    public /* synthetic */ f(d d9, DownloadGridTabView downloadGridTabView) {
        this.a = d9;
        this.b = downloadGridTabView;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        d d9 = this.a;
        DownloadGridTabView downloadGridTabView = this.b;
        DownloadGridTabView.a(d9, downloadGridTabView, baseQuickAdapter, view, n8);
    }
}

