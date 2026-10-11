/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.aha;

import android.content.Context;
import com.transsion.commercialization.gameres.aha.AHAGameResLoader;
import com.transsion.commercialization.gameres.aha.c;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;
import mk.a;

final class AHAGameResLoader$loadGameInfo$1$3$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $itemId;
    final /* synthetic */ String $pageName;
    final /* synthetic */ c $response;
    int label;
    final /* synthetic */ AHAGameResLoader this$0;

    AHAGameResLoader$loadGameInfo$1$3$1(c c9, Function1 function1, AHAGameResLoader aHAGameResLoader, Context context, String string2, String string3, Continuation continuation) {
        this.$response = c9;
        this.$callback = function1;
        this.this$0 = aHAGameResLoader;
        this.$context = context;
        this.$pageName = string2;
        this.$itemId = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        c c9 = this.$response;
        Function1 function1 = this.$callback;
        AHAGameResLoader aHAGameResLoader = this.this$0;
        Context context = this.$context;
        String string2 = this.$pageName;
        String string3 = this.$itemId;
        object = new AHAGameResLoader$loadGameInfo$1$3$1(c9, function1, aHAGameResLoader, context, string2, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AHAGameResLoader$loadGameInfo$1$3$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AHAGameResLoader$loadGameInfo$1$3$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$response;
            if (object == null) {
                object = this.$callback;
                n8 = 0;
                Object var3_3 = null;
                object.invoke(null);
            } else {
                Object object2 = lg.a.a;
                Object object3 = new StringBuilder();
                ((StringBuilder)object3).append("AHAGameRes getGameInfo, success:");
                ((StringBuilder)object3).append(object);
                String string2 = ((StringBuilder)object3).toString();
                int n9 = 4;
                a$a.f((a$a)object2, "GameResLoader", string2, false, n9, null);
                object = this.$callback;
                object3 = this.this$0;
                object2 = this.$context;
                Object object4 = this.$pageName;
                string2 = this.$itemId;
                c c9 = this.$response;
                object4 = ((AHAGameResLoader)object3).d((String)object4, string2, c9);
                object3 = ((AHAGameResLoader)object3).e((Context)object2, (a)object4);
                object.invoke(object3);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

