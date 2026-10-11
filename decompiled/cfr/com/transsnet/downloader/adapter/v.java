/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import com.transsnet.downloader.adapter.DownloadedHolder;
import kotlin.jvm.functions.Function0;

public final class v
implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ DownloadedHolder d;

    public /* synthetic */ v(int n8, long l8, int n9, DownloadedHolder downloadedHolder) {
        this.a = n8;
        this.b = l8;
        this.c = n9;
        this.d = downloadedHolder;
    }

    public final Object invoke() {
        int n8 = this.a;
        long l8 = this.b;
        int n9 = this.c;
        DownloadedHolder downloadedHolder = this.d;
        return DownloadedHolder.r(n8, l8, n9, downloadedHolder);
    }
}

