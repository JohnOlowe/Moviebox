package com.transsion.transfer.wifi.create.adapter;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter", f = "P2PWifiAdapter.kt", l = {350}, m = "requestGroupInfo")
/* compiled from: source */
final class P2PWifiAdapter$requestGroupInfo$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ P2PWifiAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    P2PWifiAdapter$requestGroupInfo$1(P2PWifiAdapter p2PWifiAdapter, Continuation<? super P2PWifiAdapter$requestGroupInfo$1> continuation) {
        super(continuation);
        this.this$0 = p2PWifiAdapter;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.B(this);
    }
}
