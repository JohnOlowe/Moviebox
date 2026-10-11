/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.transsnet.downloader.core.DownloadTaskImpl2;
import com.transsnet.downloader.core.task.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

public final class DownloadTaskImpl2$b
implements a {
    final /* synthetic */ DownloadTaskImpl2 a;

    DownloadTaskImpl2$b(DownloadTaskImpl2 downloadTaskImpl2) {
        this.a = downloadTaskImpl2;
    }

    public Object a(boolean bl, long l8, Continuation continuation) {
        Object object;
        Object object2 = DownloadTaskImpl2.q(this.a, continuation);
        if (object2 == (object = IntrinsicsKt.f())) {
            return object2;
        }
        return Unit.a;
    }
}

