/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsnet.downloader.util.DownloadUtil;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class DownloadUtil$transferFileSuccessNext$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadUtil this$0;

    DownloadUtil$transferFileSuccessNext$1(DownloadUtil downloadUtil, Continuation continuation) {
        this.this$0 = downloadUtil;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return DownloadUtil.h(this.this$0, null, null, null, 0, null, 0, null, false, this);
    }
}

