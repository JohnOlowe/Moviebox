package com.transsnet.downloader.core.thread;

import com.cloud.config.utils.XLogUtil;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.c;
import com.transsnet.downloader.proxy.b;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class e extends b {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(DownloadRange downloadRange, b bVar, int i11, c cVar, oy.c cVar2, DownloadBean downloadBean, d dVar) {
        super(downloadRange, bVar, i11, cVar, cVar2, downloadBean, dVar);
        Intrinsics.h(downloadRange, "downloadRange");
        Intrinsics.h(bVar, "proxyHelper");
        Intrinsics.h(cVar, "downloadResponse");
        Intrinsics.h(cVar2, XLogUtil.TAG);
        Intrinsics.h(downloadBean, "downloadInfo");
        Intrinsics.h(dVar, "downloadProgressListener");
    }
}
