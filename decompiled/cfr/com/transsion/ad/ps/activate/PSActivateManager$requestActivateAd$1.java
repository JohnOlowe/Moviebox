/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.activate;

import com.transsion.ad.ps.activate.PSActivateRequest;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PSActivateManager$requestActivateAd$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $skipIntervalCheck;
    int label;

    PSActivateManager$requestActivateAd$1(boolean bl, Continuation continuation) {
        this.$skipIntervalCheck = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$skipIntervalCheck;
        object = new PSActivateManager$requestActivateAd$1(bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PSActivateManager$requestActivateAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PSActivateManager$requestActivateAd$1)object).invokeSuspend(object2);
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
            object = PSActivateRequest.a;
            boolean bl = this.$skipIntervalCheck;
            this.label = n9;
            object = ((PSActivateRequest)object).h(bl, this);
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

