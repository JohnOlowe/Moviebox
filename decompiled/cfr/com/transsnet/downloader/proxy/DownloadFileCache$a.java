/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.proxy;

import com.danikula.videocache.m;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.proxy.DownloadFileCache;
import kotlin.jvm.internal.Intrinsics;
import ny.d;

public final class DownloadFileCache$a
extends d {
    final /* synthetic */ DownloadFileCache a;

    DownloadFileCache$a(DownloadFileCache downloadFileCache) {
        this.a = downloadFileCache;
    }

    public void h(DownloadBean object, int n8) {
        int n9;
        String string2 = "bean";
        Intrinsics.h(object, string2);
        object = DownloadFileCache.c(this.a);
        if (object == null) {
            return;
        }
        object = DownloadFileCache.d(this.a);
        if (object != null && (n9 = ((m)object).b()) == (n8 = 1)) {
            object = this.a;
            long l8 = DownloadFileCache.b((DownloadFileCache)object);
            int n10 = 8192;
            long l9 = n10;
            l8 += l9;
            DownloadRange downloadRange = DownloadFileCache.c(this.a);
            Intrinsics.e(downloadRange);
            l9 = downloadRange.totalProgress();
            n9 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
            if (n9 <= 0 && (object = DownloadFileCache.d(this.a)) != null) {
                ((m)object).c();
            }
        }
    }
}

