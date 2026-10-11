/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.aha;

import android.content.Context;
import com.transsion.commercialization.gameres.aha.AHAGameResLoader;
import com.transsion.commercialization.gameres.aha.AHAGameResLoader$loadGameInfo$1$1;
import com.transsion.commercialization.gameres.aha.AHAGameResLoader$loadGameInfo$1$2;
import com.transsion.commercialization.gameres.aha.AHAGameResLoader$loadGameInfo$1$3;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;

final class AHAGameResLoader$loadGameInfo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $itemId;
    final /* synthetic */ String $pageName;
    int label;
    final /* synthetic */ AHAGameResLoader this$0;

    AHAGameResLoader$loadGameInfo$1(String string2, AHAGameResLoader aHAGameResLoader, Function1 function1, Context context, String string3, Continuation continuation) {
        this.$itemId = string2;
        this.this$0 = aHAGameResLoader;
        this.$callback = function1;
        this.$context = context;
        this.$pageName = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$itemId;
        AHAGameResLoader aHAGameResLoader = this.this$0;
        Function1 function1 = this.$callback;
        Context context = this.$context;
        String string3 = this.$pageName;
        object = new AHAGameResLoader$loadGameInfo$1(string2, aHAGameResLoader, function1, context, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AHAGameResLoader$loadGameInfo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AHAGameResLoader$loadGameInfo$1)object).invokeSuspend(object2);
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
            Object object3 = this.$itemId;
            Object object4 = this.this$0;
            object = new AHAGameResLoader$loadGameInfo$1$1((String)object3, (AHAGameResLoader)object4, null);
            object = d.s((Function2)object);
            object3 = new AHAGameResLoader$loadGameInfo$1$2(null);
            object = d.f((b)object, (Function3)object3);
            Function1 function1 = this.$callback;
            AHAGameResLoader aHAGameResLoader = this.this$0;
            Context context = this.$context;
            String string2 = this.$pageName;
            String string3 = this.$itemId;
            object4 = object3;
            object3 = new AHAGameResLoader$loadGameInfo$1$3(function1, aHAGameResLoader, context, string2, string3);
            this.label = n9;
            object = object.a((c)object3, this);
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

