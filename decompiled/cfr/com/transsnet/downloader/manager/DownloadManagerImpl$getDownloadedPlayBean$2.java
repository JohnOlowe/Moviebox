/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsnet.downloader.manager.DownloadManagerImpl;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class DownloadManagerImpl$getDownloadedPlayBean$2
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadManagerImpl this$0;

    DownloadManagerImpl$getDownloadedPlayBean$2(DownloadManagerImpl downloadManagerImpl, Continuation continuation) {
        this.this$0 = downloadManagerImpl;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.j(null, this);
    }
}

