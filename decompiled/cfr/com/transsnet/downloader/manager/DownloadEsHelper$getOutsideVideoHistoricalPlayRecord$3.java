/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsnet.downloader.manager.DownloadEsHelper;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class DownloadEsHelper$getOutsideVideoHistoricalPlayRecord$3
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadEsHelper this$0;

    DownloadEsHelper$getOutsideVideoHistoricalPlayRecord$3(DownloadEsHelper downloadEsHelper, Continuation continuation) {
        this.this$0 = downloadEsHelper;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.E(null, false, this);
    }
}

