/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.DownloadTaskImpl2;
import com.transsnet.downloader.core.DownloadTaskImpl2$c;
import com.transsnet.downloader.core.thread.f;
import kotlin.jvm.functions.Function0;

public final class h
implements Function0 {
    public final /* synthetic */ f a;
    public final /* synthetic */ DownloadTaskImpl2 b;
    public final /* synthetic */ DownloadRange c;
    public final /* synthetic */ DownloadRange d;
    public final /* synthetic */ int e;

    public /* synthetic */ h(f f9, DownloadTaskImpl2 downloadTaskImpl2, DownloadRange downloadRange, DownloadRange downloadRange2, int n8) {
        this.a = f9;
        this.b = downloadTaskImpl2;
        this.c = downloadRange;
        this.d = downloadRange2;
        this.e = n8;
    }

    public final Object invoke() {
        f f9 = this.a;
        DownloadTaskImpl2 downloadTaskImpl2 = this.b;
        DownloadRange downloadRange = this.c;
        DownloadRange downloadRange2 = this.d;
        int n8 = this.e;
        return DownloadTaskImpl2$c.b(f9, downloadTaskImpl2, downloadRange, downloadRange2, n8);
    }
}

