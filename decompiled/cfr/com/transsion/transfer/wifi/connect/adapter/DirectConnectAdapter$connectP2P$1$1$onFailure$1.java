/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import com.transsion.transfer.wifi.connect.adapter.DirectConnectAdapter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class DirectConnectAdapter$connectP2P$1$1$onFailure$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DirectConnectAdapter this$0;

    DirectConnectAdapter$connectP2P$1$1$onFailure$1(DirectConnectAdapter directConnectAdapter, Continuation continuation) {
        this.this$0 = directConnectAdapter;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DirectConnectAdapter directConnectAdapter = this.this$0;
        object = new DirectConnectAdapter$connectP2P$1$1$onFailure$1(directConnectAdapter, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DirectConnectAdapter$connectP2P$1$1$onFailure$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DirectConnectAdapter$connectP2P$1$1$onFailure$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            this.label = n9;
            long l8 = 1000L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        DirectConnectAdapter.u(this.this$0);
        return Unit.a;
    }
}

