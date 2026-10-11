/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.create.adapter;

import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lv.a;

final class P2PWifiAdapter$requestConnectionInfo$1$1$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ P2PWifiAdapter this$0;

    P2PWifiAdapter$requestConnectionInfo$1$1$1$1(P2PWifiAdapter p2PWifiAdapter, Continuation continuation) {
        this.this$0 = p2PWifiAdapter;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        P2PWifiAdapter p2PWifiAdapter = this.this$0;
        object = new P2PWifiAdapter$requestConnectionInfo$1$1$1$1(p2PWifiAdapter, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (P2PWifiAdapter$requestConnectionInfo$1$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((P2PWifiAdapter$requestConnectionInfo$1$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0.d();
            if (object != null) {
                a a9 = this.this$0.e();
                long l8 = 0L;
                object.a(a9, l8);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

