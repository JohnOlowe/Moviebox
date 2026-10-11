/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core.thread;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.c;
import com.transsnet.downloader.core.thread.b;
import com.transsnet.downloader.core.thread.d;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadRunnable
extends b
implements Runnable {
    public DownloadRunnable(DownloadRange downloadRange, com.transsnet.downloader.proxy.b b9, int n8, c c9, oy.c c10, DownloadBean downloadBean, d d9) {
        Intrinsics.h(downloadRange, "downloadRange");
        Intrinsics.h(b9, "proxyHelper");
        Intrinsics.h(c9, "downloadResponse");
        Intrinsics.h(c10, "config");
        Intrinsics.h(downloadBean, "downloadInfo");
        Intrinsics.h(d9, "downloadProgressListener");
        super(downloadRange, b9, n8, c9, c10, downloadBean, d9);
    }

    public void run() {
        this.startDownload();
    }
}

