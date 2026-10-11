/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1$4;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class StartDownloadHelper$startDownloadResource$1$4$emit$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StartDownloadHelper$startDownloadResource$1$4 this$0;

    StartDownloadHelper$startDownloadResource$1$4$emit$1(StartDownloadHelper$startDownloadResource$1$4 var1_1, Continuation continuation) {
        this.this$0 = var1_1;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.a(null, this);
    }
}

