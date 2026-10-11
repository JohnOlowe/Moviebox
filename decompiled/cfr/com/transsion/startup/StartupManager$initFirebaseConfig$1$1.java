/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import com.google.firebase.remoteconfig.a;
import com.transsion.startup.StartupManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class StartupManager$initFirebaseConfig$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $remoteConfig;
    int label;
    final /* synthetic */ StartupManager this$0;

    StartupManager$initFirebaseConfig$1$1(StartupManager startupManager, a a9, Continuation continuation) {
        this.this$0 = startupManager;
        this.$remoteConfig = a9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        StartupManager startupManager = this.this$0;
        a a9 = this.$remoteConfig;
        object = new StartupManager$initFirebaseConfig$1$1(startupManager, a9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (StartupManager$initFirebaseConfig$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((StartupManager$initFirebaseConfig$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            a a9 = this.$remoteConfig;
            StartupManager.v((StartupManager)object, a9);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

