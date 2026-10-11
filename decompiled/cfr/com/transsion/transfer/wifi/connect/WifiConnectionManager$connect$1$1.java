/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect;

import com.transsion.transfer.wifi.connect.WifiConnectionManager;
import com.transsion.transfer.wifi.util.f;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class WifiConnectionManager$connect$1$1
extends SuspendLambda
implements Function2 {
    int label;

    WifiConnectionManager$connect$1$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new WifiConnectionManager$connect$1$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WifiConnectionManager$connect$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WifiConnectionManager$connect$1$1)object).invokeSuspend(object2);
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
            long l8 = 500L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        WifiConnectionManager.j(WifiConnectionManager.a);
        f.a.a();
        return Unit.a;
    }
}

