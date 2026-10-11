/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import com.transsnet.downloader.adapter.DownloadedHolder;
import kotlin.jvm.functions.Function0;

public final class z
implements Function0 {
    public final /* synthetic */ DownloadedHolder a;

    public /* synthetic */ z(DownloadedHolder downloadedHolder) {
        this.a = downloadedHolder;
    }

    public final Object invoke() {
        return DownloadedHolder.o(this.a);
    }
}

