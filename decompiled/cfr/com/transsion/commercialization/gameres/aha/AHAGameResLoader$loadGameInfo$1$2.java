/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.aha;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class AHAGameResLoader$loadGameInfo$1$2
extends SuspendLambda
implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    AHAGameResLoader$loadGameInfo$1$2(Continuation continuation) {
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable throwable, Continuation continuation) {
        AHAGameResLoader$loadGameInfo$1$2 aHAGameResLoader$loadGameInfo$1$2 = new AHAGameResLoader$loadGameInfo$1$2(continuation);
        aHAGameResLoader$loadGameInfo$1$2.L$0 = object;
        aHAGameResLoader$loadGameInfo$1$2.L$1 = throwable;
        object = Unit.a;
        return aHAGameResLoader$loadGameInfo$1$2.invokeSuspend(object);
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
            object3 = ((Throwable)object3).getMessage();
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "AHAGameRes getGameInfo error:";
            stringBuilder.append(string2);
            stringBuilder.append((String)object3);
            object3 = stringBuilder.toString();
            String string3 = "GameResLoader";
            a$a.i(string3, (String)object3, n9 != 0);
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

