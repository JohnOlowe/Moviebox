package com.transsion.player.shorttv.preload;

import androidx.media3.common.t;
import androidx.media3.common.util.a1;
import androidx.media3.datasource.cache.a;
import androidx.media3.exoplayer.offline.DownloadRequest;
import androidx.media3.exoplayer.offline.o;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b extends androidx.media3.exoplayer.offline.b {

    /* renamed from: d  reason: collision with root package name */
    private final a.c f57405d;

    /* renamed from: e  reason: collision with root package name */
    private final Executor f57406e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(a.c cVar, Executor executor) {
        super(cVar, executor);
        Intrinsics.h(cVar, "cacheDataSourceFactory");
        Intrinsics.h(executor, "executor");
        this.f57405d = cVar;
        this.f57406e = executor;
    }

    public o a(DownloadRequest downloadRequest) {
        Intrinsics.h(downloadRequest, "request");
        int A0 = a1.A0(downloadRequest.uri, downloadRequest.mimeType);
        if (A0 == 0 || A0 == 1 || A0 == 2) {
            o a11 = super.a(downloadRequest);
            Intrinsics.g(a11, "createDownloader(...)");
            return a11;
        } else if (A0 == 4) {
            return new VideoProgressiveDownloader(new t.c().i(downloadRequest.uri).b(downloadRequest.customCacheKey).a(), this.f57405d, this.f57406e);
        } else {
            throw new IllegalArgumentException("Unsupported type: " + A0);
        }
    }
}
