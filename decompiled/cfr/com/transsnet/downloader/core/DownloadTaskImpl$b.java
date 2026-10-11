/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.transsnet.downloader.core.DownloadTaskImpl;
import com.transsnet.downloader.core.task.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

public final class DownloadTaskImpl$b
implements a {
    final /* synthetic */ DownloadTaskImpl a;

    DownloadTaskImpl$b(DownloadTaskImpl downloadTaskImpl) {
        this.a = downloadTaskImpl;
    }

    public Object a(boolean bl, long l8, Continuation continuation) {
        DownloadTaskImpl.p(this.a);
        return Unit.a;
    }
}

