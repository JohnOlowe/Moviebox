/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.create;

import com.transsion.transfer.wifi.create.WifiCreateManager;
import com.transsion.transfer.wifi.create.a;
import com.transsion.transfer.wifi.create.adapter.b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class WifiCreateManager$createWifi$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $listener;
    final /* synthetic */ n0 $scope;
    final /* synthetic */ lv.a $wifiInfoModel;
    int label;

    WifiCreateManager$createWifi$1(a a9, lv.a a10, n0 n02, Continuation continuation) {
        this.$listener = a9;
        this.$wifiInfoModel = a10;
        this.$scope = n02;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$listener;
        lv.a a10 = this.$wifiInfoModel;
        n0 n02 = this.$scope;
        object = new WifiCreateManager$createWifi$1(a9, a10, n02, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WifiCreateManager$createWifi$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WifiCreateManager$createWifi$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = WifiCreateManager.a;
        WifiCreateManager.e(this.$listener);
        object = WifiCreateManager.a;
        ((WifiCreateManager)object).onStart();
        b b9 = WifiCreateManager.c();
        if (b9 == null) {
            b9 = WifiCreateManager.d((WifiCreateManager)object);
            WifiCreateManager.f(b9);
        }
        if ((b9 = WifiCreateManager.c()) == null) return Unit.a;
        lv.a a9 = this.$wifiInfoModel;
        n0 n02 = this.$scope;
        this.label = n9;
        if ((object = b9.i(a9, (a)object, n02, this)) != object2) return Unit.a;
        return object2;
    }
}

