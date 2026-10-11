/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.create.adapter;

import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$requestConnectionInfo$1$1$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class P2PWifiAdapter$requestConnectionInfo$1$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ P2PWifiAdapter this$0;

    P2PWifiAdapter$requestConnectionInfo$1$1$1(P2PWifiAdapter p2PWifiAdapter, Continuation continuation) {
        this.this$0 = p2PWifiAdapter;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        P2PWifiAdapter p2PWifiAdapter = this.this$0;
        object = new P2PWifiAdapter$requestConnectionInfo$1$1$1(p2PWifiAdapter, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (P2PWifiAdapter$requestConnectionInfo$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((P2PWifiAdapter$requestConnectionInfo$1$1$1)object).invokeSuspend(object2);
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
            object = y0.c();
            P2PWifiAdapter p2PWifiAdapter = this.this$0;
            P2PWifiAdapter$requestConnectionInfo$1$1$1$1 p2PWifiAdapter$requestConnectionInfo$1$1$1$1 = new P2PWifiAdapter$requestConnectionInfo$1$1$1$1(p2PWifiAdapter, null);
            this.label = n9;
            object = i.g((CoroutineContext)object, p2PWifiAdapter$requestConnectionInfo$1$1$1$1, this);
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

