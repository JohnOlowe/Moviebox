/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.aha;

import android.content.Context;
import com.transsion.commercialization.gameres.aha.AHAGameResLoader;
import com.transsion.commercialization.gameres.aha.AHAGameResLoader$loadGameInfo$1$3$1;
import com.transsion.commercialization.gameres.aha.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;

final class AHAGameResLoader$loadGameInfo$1$3
implements kotlinx.coroutines.flow.c {
    final /* synthetic */ Function1 a;
    final /* synthetic */ AHAGameResLoader b;
    final /* synthetic */ Context c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;

    AHAGameResLoader$loadGameInfo$1$3(Function1 function1, AHAGameResLoader aHAGameResLoader, Context context, String string2, String string3) {
        this.a = function1;
        this.b = aHAGameResLoader;
        this.c = context;
        this.d = string2;
        this.e = string3;
    }

    public final Object a(c object, Continuation object2) {
        String string2;
        String string3;
        Context context;
        AHAGameResLoader aHAGameResLoader;
        Function1 function1;
        AHAGameResLoader$loadGameInfo$1$3$1 aHAGameResLoader$loadGameInfo$1$3$1;
        a2 a22 = y0.c();
        object = i.g(a22, aHAGameResLoader$loadGameInfo$1$3$1 = new AHAGameResLoader$loadGameInfo$1$3$1((c)object, function1 = this.a, aHAGameResLoader = this.b, context = this.c, string3 = this.d, string2 = this.e, null), (Continuation)object2);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }
}

