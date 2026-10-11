/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import com.transsion.transfer.wifi.connect.adapter.WifiNetworkSpecifierAdapter;
import com.transsion.transfer.wifi.connect.adapter.WifiNetworkSpecifierAdapter$doConnect$1$1;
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

final class WifiNetworkSpecifierAdapter$doConnect$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ WifiNetworkSpecifierAdapter this$0;

    WifiNetworkSpecifierAdapter$doConnect$1(WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter, Continuation continuation) {
        this.this$0 = wifiNetworkSpecifierAdapter;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter = this.this$0;
        object = new WifiNetworkSpecifierAdapter$doConnect$1(wifiNetworkSpecifierAdapter, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WifiNetworkSpecifierAdapter$doConnect$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WifiNetworkSpecifierAdapter$doConnect$1)object).invokeSuspend(object2);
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
            WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter = this.this$0;
            WifiNetworkSpecifierAdapter$doConnect$1$1 wifiNetworkSpecifierAdapter$doConnect$1$1 = new WifiNetworkSpecifierAdapter$doConnect$1$1(wifiNetworkSpecifierAdapter, null);
            this.label = n9;
            object = i.g((CoroutineContext)object, wifiNetworkSpecifierAdapter$doConnect$1$1, this);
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

