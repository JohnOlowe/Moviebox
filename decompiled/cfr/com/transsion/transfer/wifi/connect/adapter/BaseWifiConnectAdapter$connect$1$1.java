/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import com.transsion.transfer.wifi.connect.adapter.BaseWifiConnectAdapter;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BaseWifiConnectAdapter$connect$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ BaseWifiConnectAdapter this$0;

    BaseWifiConnectAdapter$connect$1$1(BaseWifiConnectAdapter baseWifiConnectAdapter, Continuation continuation) {
        this.this$0 = baseWifiConnectAdapter;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BaseWifiConnectAdapter baseWifiConnectAdapter = this.this$0;
        object = new BaseWifiConnectAdapter$connect$1$1(baseWifiConnectAdapter, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BaseWifiConnectAdapter$connect$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BaseWifiConnectAdapter$connect$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            Object object2 = Result.Companion;
            ((BaseWifiConnectAdapter)object).d();
            object = Unit.a;
            try {
                object = Result.constructor-impl(object);
            }
            catch (Throwable throwable) {
                object2 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable));
            }
            object2 = this.this$0;
            object = Result.exceptionOrNull-impl(object);
            if (object != null && (object = ((BaseWifiConnectAdapter)object2).h()) != null) {
                n8 = 2003;
                object.b(n8);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

