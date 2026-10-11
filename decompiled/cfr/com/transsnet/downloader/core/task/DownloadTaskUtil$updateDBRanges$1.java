/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core.task;

import com.transsnet.downloader.core.task.DownloadTaskUtil;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class DownloadTaskUtil$updateDBRanges$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadTaskUtil this$0;

    DownloadTaskUtil$updateDBRanges$1(DownloadTaskUtil downloadTaskUtil, Continuation continuation) {
        this.this$0 = downloadTaskUtil;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.n(null, this);
    }
}

