/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import com.transsion.payment.lib.strategy.GoogleStrategy;
import com.transsion.payment.lib.strategy.g$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

final class GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1$1
extends SuspendLambda
implements Function1 {
    final /* synthetic */ Function0 $function;
    int label;
    final /* synthetic */ GoogleStrategy this$0;

    GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1$1(GoogleStrategy googleStrategy, Function0 function0, Continuation continuation) {
        this.this$0 = googleStrategy;
        this.$function = function0;
        super(1, continuation);
    }

    public final Continuation create(Continuation continuation) {
        GoogleStrategy googleStrategy = this.this$0;
        Function0 function0 = this.$function;
        GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1$1 googleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1$1 = new GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1$1(googleStrategy, function0, continuation);
        return googleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1$1;
    }

    public final Object invoke(Continuation continuation) {
        continuation = (GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1$1)this.create(continuation);
        Unit unit = Unit.a;
        return ((GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1$1)continuation).invokeSuspend(unit);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            GoogleStrategy googleStrategy = this.this$0;
            Function0 function0 = this.$function;
            g$a.b(googleStrategy, null, null, function0, 3, null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

