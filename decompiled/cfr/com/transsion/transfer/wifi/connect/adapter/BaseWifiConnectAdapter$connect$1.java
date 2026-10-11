/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import com.transsion.transfer.wifi.connect.adapter.BaseWifiConnectAdapter;
import com.transsion.transfer.wifi.connect.adapter.BaseWifiConnectAdapter$connect$1$1;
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

final class BaseWifiConnectAdapter$connect$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ BaseWifiConnectAdapter this$0;

    BaseWifiConnectAdapter$connect$1(BaseWifiConnectAdapter baseWifiConnectAdapter, Continuation continuation) {
        this.this$0 = baseWifiConnectAdapter;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BaseWifiConnectAdapter baseWifiConnectAdapter = this.this$0;
        object = new BaseWifiConnectAdapter$connect$1(baseWifiConnectAdapter, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BaseWifiConnectAdapter$connect$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BaseWifiConnectAdapter$connect$1)object).invokeSuspend(object2);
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
            object = y0.b();
            BaseWifiConnectAdapter baseWifiConnectAdapter = this.this$0;
            BaseWifiConnectAdapter$connect$1$1 baseWifiConnectAdapter$connect$1$1 = new BaseWifiConnectAdapter$connect$1$1(baseWifiConnectAdapter, null);
            this.label = n9;
            object = i.g((CoroutineContext)object, baseWifiConnectAdapter$connect$1$1, this);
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

