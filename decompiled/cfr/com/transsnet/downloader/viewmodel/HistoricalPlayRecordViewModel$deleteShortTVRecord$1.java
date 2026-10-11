/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class HistoricalPlayRecordViewModel$deleteShortTVRecord$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HistoricalPlayRecordViewModel this$0;

    HistoricalPlayRecordViewModel$deleteShortTVRecord$1(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, Continuation continuation) {
        this.this$0 = historicalPlayRecordViewModel;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return HistoricalPlayRecordViewModel.o(this.this$0, null, this);
    }
}

