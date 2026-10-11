package com.transsnet.downloader.core.thread;

import com.transsion.baselib.db.download.DownloadRange;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public interface d {

    /* compiled from: source */
    public static final class a {
        public static void a(d dVar, f fVar, int i11, DownloadRange downloadRange) {
            Intrinsics.h(fVar, "runnable");
            Intrinsics.h(downloadRange, "curRange");
        }
    }

    void a(f fVar, int i11, DownloadRange downloadRange);

    void c(f fVar, int i11, DownloadRange downloadRange);

    void d();

    void e();

    void f(f fVar, int i11, DownloadRange downloadRange);
}
