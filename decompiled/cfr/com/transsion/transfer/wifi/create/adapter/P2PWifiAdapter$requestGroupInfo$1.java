/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.create.adapter;

import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class P2PWifiAdapter$requestGroupInfo$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ P2PWifiAdapter this$0;

    P2PWifiAdapter$requestGroupInfo$1(P2PWifiAdapter p2PWifiAdapter, Continuation continuation) {
        this.this$0 = p2PWifiAdapter;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return P2PWifiAdapter.o(this.this$0, this);
    }
}

