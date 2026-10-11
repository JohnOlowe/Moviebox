/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.factory;

import androidx.fragment.app.FragmentActivity;
import com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider;
import com.transsion.shorttv.bean.DownloadItem;

public final class d
implements Runnable {
    public final /* synthetic */ DownloadItem a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FragmentActivity c;

    public /* synthetic */ d(DownloadItem downloadItem, int n8, FragmentActivity fragmentActivity) {
        this.a = downloadItem;
        this.b = n8;
        this.c = fragmentActivity;
    }

    public final void run() {
        DownloadItem downloadItem = this.a;
        int n8 = this.b;
        FragmentActivity fragmentActivity = this.c;
        ShortTvDownloadProvider.n(downloadItem, n8, fragmentActivity);
    }
}

