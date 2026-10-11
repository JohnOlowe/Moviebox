/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import com.transsion.transfer.wifi.connect.adapter.WifiNetworkSpecifierAdapter;
import com.transsion.transfer.wifi.connect.adapter.WifiNetworkSpecifierAdapter$b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class WifiNetworkSpecifierAdapter$doConnect$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ WifiNetworkSpecifierAdapter this$0;

    WifiNetworkSpecifierAdapter$doConnect$1$1(WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter, Continuation continuation) {
        this.this$0 = wifiNetworkSpecifierAdapter;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter = this.this$0;
        object = new WifiNetworkSpecifierAdapter$doConnect$1$1(wifiNetworkSpecifierAdapter, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WifiNetworkSpecifierAdapter$doConnect$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WifiNetworkSpecifierAdapter$doConnect$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0.f();
            if (object != null && (object = ((ComponentActivity)object).getLifecycle()) != null) {
                WifiNetworkSpecifierAdapter$b wifiNetworkSpecifierAdapter$b = WifiNetworkSpecifierAdapter.n(this.this$0);
                ((Lifecycle)object).a(wifiNetworkSpecifierAdapter$b);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

