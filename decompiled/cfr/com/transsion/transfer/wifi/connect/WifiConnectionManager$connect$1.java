/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect;

import com.transsion.transfer.wifi.connect.WifiConnectionManager$connect$1$1;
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

final class WifiConnectionManager$connect$1
extends SuspendLambda
implements Function2 {
    int label;

    WifiConnectionManager$connect$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new WifiConnectionManager$connect$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WifiConnectionManager$connect$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WifiConnectionManager$connect$1)object).invokeSuspend(object2);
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
            WifiConnectionManager$connect$1$1 wifiConnectionManager$connect$1$1 = new WifiConnectionManager$connect$1$1(null);
            this.label = n9;
            object = i.g((CoroutineContext)object, wifiConnectionManager$connect$1$1, this);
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

