/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.ps;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class PSGameResLoader$loadGameInfo$1$4
extends SuspendLambda
implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    PSGameResLoader$loadGameInfo$1$4(Continuation continuation) {
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable throwable, Continuation continuation) {
        PSGameResLoader$loadGameInfo$1$4 pSGameResLoader$loadGameInfo$1$4 = new PSGameResLoader$loadGameInfo$1$4(continuation);
        pSGameResLoader$loadGameInfo$1$4.L$0 = object;
        pSGameResLoader$loadGameInfo$1$4.L$1 = throwable;
        object = Unit.a;
        return pSGameResLoader$loadGameInfo$1$4.invokeSuspend(object);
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
            object = (c)this.L$0;
            Object object3 = (Throwable)this.L$1;
            a$a a$a = a.a;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "PSGameRes error:";
            stringBuilder.append(string2);
            stringBuilder.append(object3);
            object3 = stringBuilder.toString();
            String string3 = "GameResLoader";
            a$a.c(string3, (String)object3, n9 != 0);
            n8 = 0;
            object3 = null;
            this.L$0 = null;
            this.label = n9;
            object = object.emit(null, this);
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

