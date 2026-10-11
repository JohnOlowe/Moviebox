/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.shorttv.preload;

import android.net.Uri;
import androidx.media3.common.t;
import androidx.media3.common.t$c;
import androidx.media3.common.util.a1;
import androidx.media3.datasource.cache.a$c;
import androidx.media3.exoplayer.offline.DownloadRequest;
import androidx.media3.exoplayer.offline.o;
import com.transsion.player.shorttv.preload.VideoProgressiveDownloader;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

public final class b
extends androidx.media3.exoplayer.offline.b {
    private final a$c d;
    private final Executor e;

    public b(a$c a$c, Executor executor) {
        Intrinsics.h(a$c, "cacheDataSourceFactory");
        Intrinsics.h(executor, "executor");
        super(a$c, executor);
        this.d = a$c;
        this.e = executor;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public o a(DownloadRequest object) {
        int n8;
        Intrinsics.h(object, "request");
        Object object2 = ((DownloadRequest)object).uri;
        Object object3 = ((DownloadRequest)object).mimeType;
        int n9 = a1.A0((Uri)object2, (String)object3);
        if (n9 != 0 && n9 != (n8 = 1) && n9 != (n8 = 2)) {
            n8 = 4;
            if (n9 == n8) {
                object3 = new t$c();
                Object object4 = ((DownloadRequest)object).uri;
                object3 = ((t$c)object3).i((Uri)object4);
                object = ((DownloadRequest)object).customCacheKey;
                object = ((t$c)object3).b((String)object).a();
                object3 = this.d;
                object4 = this.e;
                return new VideoProgressiveDownloader((t)object, (a$c)object3, (Executor)object4);
            }
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("Unsupported type: ");
            ((StringBuilder)object3).append(n9);
            object2 = ((StringBuilder)object3).toString();
            object = new IllegalArgumentException((String)object2);
            throw object;
        }
        object2 = super.a((DownloadRequest)object);
        object = "createDownloader(...)";
        Intrinsics.g(object2, (String)object);
        return object2;
    }
}

