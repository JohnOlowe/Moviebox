/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect;

import com.transsion.transfer.wifi.connect.WifiConnectionManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class WifiConnectionManager$onFail$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $code;
    int label;

    WifiConnectionManager$onFail$1$1(int n8, Continuation continuation) {
        this.$code = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8 = this.$code;
        object = new WifiConnectionManager$onFail$1$1(n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WifiConnectionManager$onFail$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WifiConnectionManager$onFail$1$1)object).invokeSuspend(object2);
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
            WifiConnectionManager.k(WifiConnectionManager.a);
            this.label = n9;
            long l8 = 1000L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        WifiConnectionManager.l(false);
        object = WifiConnectionManager.h();
        if (object != null) {
            int n10 = this.$code;
            object.b(n10);
        }
        WifiConnectionManager.a.s();
        return Unit.a;
    }
}

