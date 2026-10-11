/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core.thread;

import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.thread.d;
import com.transsnet.downloader.core.thread.f;
import kotlin.jvm.internal.Intrinsics;

public abstract class d$a {
    public static void a(d d9, f f9, int n8, DownloadRange downloadRange) {
        Intrinsics.h(f9, "runnable");
        Intrinsics.h(downloadRange, "curRange");
    }
}

