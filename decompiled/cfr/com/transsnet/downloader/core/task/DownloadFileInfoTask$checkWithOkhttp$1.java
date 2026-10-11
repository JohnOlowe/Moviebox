/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core.task;

import com.transsnet.downloader.core.task.DownloadFileInfoTask;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class DownloadFileInfoTask$checkWithOkhttp$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadFileInfoTask this$0;

    DownloadFileInfoTask$checkWithOkhttp$1(DownloadFileInfoTask downloadFileInfoTask, Continuation continuation) {
        this.this$0 = downloadFileInfoTask;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return DownloadFileInfoTask.a(this.this$0, null, null, this);
    }
}

