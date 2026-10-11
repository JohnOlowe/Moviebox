/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.transsnet.downloader.core.DownloadTaskImpl2;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class DownloadTaskImpl2$startFirstDownload$1
extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadTaskImpl2 this$0;

    DownloadTaskImpl2$startFirstDownload$1(DownloadTaskImpl2 downloadTaskImpl2, Continuation continuation) {
        this.this$0 = downloadTaskImpl2;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return DownloadTaskImpl2.q(this.this$0, this);
    }
}

