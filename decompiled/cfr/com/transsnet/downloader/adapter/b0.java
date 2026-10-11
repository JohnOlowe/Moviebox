/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import com.transsnet.downloader.adapter.DownloadedHolder;
import kotlin.jvm.functions.Function0;
import n6.a;

public final class b0
implements Function0 {
    public final /* synthetic */ DownloadedHolder a;
    public final /* synthetic */ a b;
    public final /* synthetic */ String c;

    public /* synthetic */ b0(DownloadedHolder downloadedHolder, a a9, String string2) {
        this.a = downloadedHolder;
        this.b = a9;
        this.c = string2;
    }

    public final Object invoke() {
        DownloadedHolder downloadedHolder = this.a;
        a a9 = this.b;
        String string2 = this.c;
        return DownloadedHolder.q(downloadedHolder, a9, string2);
    }
}

