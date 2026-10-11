/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class UGCHistoricalPlayRecordOpenHelper$handleNavigation$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UGCHistoricalPlayRecordOpenHelper this$0;

    UGCHistoricalPlayRecordOpenHelper$handleNavigation$1(UGCHistoricalPlayRecordOpenHelper uGCHistoricalPlayRecordOpenHelper, Continuation continuation) {
        this.this$0 = uGCHistoricalPlayRecordOpenHelper;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return UGCHistoricalPlayRecordOpenHelper.a(this.this$0, null, null, null, null, null, null, null, null, null, this);
    }
}

