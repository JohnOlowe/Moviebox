/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ HistoricalPlayRecordViewModel this$0;

    HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$1(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, Continuation continuation) {
        this.this$0 = historicalPlayRecordViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HistoricalPlayRecordViewModel historicalPlayRecordViewModel = this.this$0;
        object = new HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$1(historicalPlayRecordViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            this.label = n9;
            n8 = 0;
            object = HistoricalPlayRecordViewModel.u((HistoricalPlayRecordViewModel)object, null, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

