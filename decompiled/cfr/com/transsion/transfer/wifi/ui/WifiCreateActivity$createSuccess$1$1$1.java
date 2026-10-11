/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.ui;

import com.transsion.transfer.wifi.ui.WifiCreateActivity;
import gv.d;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class WifiCreateActivity$createSuccess$1$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ WifiCreateActivity this$0;

    WifiCreateActivity$createSuccess$1$1$1(WifiCreateActivity wifiCreateActivity, Continuation continuation) {
        this.this$0 = wifiCreateActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        WifiCreateActivity wifiCreateActivity = this.this$0;
        object = new WifiCreateActivity$createSuccess$1$1$1(wifiCreateActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WifiCreateActivity$createSuccess$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WifiCreateActivity$createSuccess$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            ((d)this.this$0.getMViewBinding()).h.setVisibility(8);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

