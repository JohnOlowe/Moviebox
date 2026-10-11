/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.DownloadManagerApi;

public final class e
implements Runnable {
    public final /* synthetic */ DownloadBean a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FragmentActivity d;

    public /* synthetic */ e(DownloadBean downloadBean, String string2, int n8, FragmentActivity fragmentActivity) {
        this.a = downloadBean;
        this.b = string2;
        this.c = n8;
        this.d = fragmentActivity;
    }

    public final void run() {
        DownloadBean downloadBean = this.a;
        String string2 = this.b;
        int n8 = this.c;
        FragmentActivity fragmentActivity = this.d;
        DownloadManagerApi.j(downloadBean, string2, n8, fragmentActivity);
    }
}

