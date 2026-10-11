/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import com.transsion.transfer.wifi.connect.adapter.AddNetWorkConnectAdapter;
import com.transsion.transfer.wifi.connect.adapter.BaseWifiConnectAdapter;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class AddNetWorkConnectAdapter$doConnect$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ AddNetWorkConnectAdapter this$0;

    AddNetWorkConnectAdapter$doConnect$1$1(AddNetWorkConnectAdapter addNetWorkConnectAdapter, Continuation continuation) {
        this.this$0 = addNetWorkConnectAdapter;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AddNetWorkConnectAdapter addNetWorkConnectAdapter = this.this$0;
        object = new AddNetWorkConnectAdapter$doConnect$1$1(addNetWorkConnectAdapter, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AddNetWorkConnectAdapter$doConnect$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AddNetWorkConnectAdapter$doConnect$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block10: {
            block9: {
                object2 = IntrinsicsKt.f();
                int n8 = this.label;
                int n9 = 1;
                if (n8 != 0) {
                    if (n8 != n9) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    try {
                        ResultKt.b(object);
                        break block9;
                    }
                    finally {
                        break block10;
                    }
                }
                ResultKt.b(object);
                object = this.this$0;
                try {
                    // empty try
                }
                catch (Throwable throwable2) {}
                this.label = n9;
                object = AddNetWorkConnectAdapter.l((AddNetWorkConnectAdapter)object, this);
                if (object != object2) break block9;
                return object2;
            }
            object = Unit.a;
            return Result.constructor-impl(object);
        }
        object2 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object2 = this.this$0;
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return Unit.a;
        }
        object = ((BaseWifiConnectAdapter)object2).h();
        if (object == null) return Unit.a;
        int n10 = 2030;
        object.b(n10);
        return Unit.a;
    }
}

