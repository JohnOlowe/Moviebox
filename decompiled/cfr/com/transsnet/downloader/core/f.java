/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.DownloadTaskImpl;
import com.transsnet.downloader.core.DownloadTaskImpl$a;
import kotlin.jvm.functions.Function0;
import oy.c;

public final class f
implements Function0 {
    public final /* synthetic */ com.transsnet.downloader.core.thread.f a;
    public final /* synthetic */ DownloadTaskImpl b;
    public final /* synthetic */ DownloadRange c;
    public final /* synthetic */ int d;
    public final /* synthetic */ c e;
    public final /* synthetic */ DownloadBean f;
    public final /* synthetic */ DownloadRange g;

    public /* synthetic */ f(com.transsnet.downloader.core.thread.f f9, DownloadTaskImpl downloadTaskImpl, DownloadRange downloadRange, int n8, c c9, DownloadBean downloadBean, DownloadRange downloadRange2) {
        this.a = f9;
        this.b = downloadTaskImpl;
        this.c = downloadRange;
        this.d = n8;
        this.e = c9;
        this.f = downloadBean;
        this.g = downloadRange2;
    }

    public final Object invoke() {
        com.transsnet.downloader.core.thread.f f9 = this.a;
        DownloadTaskImpl downloadTaskImpl = this.b;
        DownloadRange downloadRange = this.c;
        int n8 = this.d;
        c c9 = this.e;
        DownloadBean downloadBean = this.f;
        DownloadRange downloadRange2 = this.g;
        return DownloadTaskImpl$a.b(f9, downloadTaskImpl, downloadRange, n8, c9, downloadBean, downloadRange2);
    }
}

