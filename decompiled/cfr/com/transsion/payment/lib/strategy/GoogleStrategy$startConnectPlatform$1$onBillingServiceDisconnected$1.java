/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import com.transsion.payment.lib.strategy.GoogleStrategy;
import com.transsion.payment.lib.strategy.GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ long $delay;
    final /* synthetic */ Function0 $function;
    int label;
    final /* synthetic */ GoogleStrategy this$0;

    GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1(GoogleStrategy googleStrategy, long l8, Function0 function0, Continuation continuation) {
        this.this$0 = googleStrategy;
        this.$delay = l8;
        this.$function = function0;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        GoogleStrategy googleStrategy = this.this$0;
        long l8 = this.$delay;
        Function0 function0 = this.$function;
        object = new GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1(googleStrategy, l8, function0, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1)object).invokeSuspend(object2);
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
            object = this.this$0;
            long l8 = this.$delay;
            Function0 function0 = this.$function;
            GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1$1 googleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1$1 = new GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1$1((GoogleStrategy)object, function0, null);
            this.label = n9;
            object = GoogleStrategy.r((GoogleStrategy)object, l8, googleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1$1, this);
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

