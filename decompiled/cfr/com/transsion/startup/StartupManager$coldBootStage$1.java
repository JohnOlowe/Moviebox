/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import com.transsion.startup.StartupManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class StartupManager$coldBootStage$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ StartupManager this$0;

    StartupManager$coldBootStage$1(StartupManager startupManager, Continuation continuation) {
        this.this$0 = startupManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        StartupManager startupManager = this.this$0;
        object = new StartupManager$coldBootStage$1(startupManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (StartupManager$coldBootStage$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((StartupManager$coldBootStage$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            StartupManager.n(this.this$0);
            a$a.f(a.a, "StartupManager", "stage 1 end", false, 4, null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

