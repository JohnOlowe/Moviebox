/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.ps;

import android.content.Context;
import com.transsion.commercialization.gameres.ps.PSGameResLoader;
import com.transsion.commercialization.gameres.ps.PSGameResLoader$loadGameInfo$1$5$1;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;

final class PSGameResLoader$loadGameInfo$1$5
implements c {
    final /* synthetic */ Function1 a;
    final /* synthetic */ PSGameResLoader b;
    final /* synthetic */ Context c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;

    PSGameResLoader$loadGameInfo$1$5(Function1 function1, PSGameResLoader pSGameResLoader, Context context, String string2, String string3) {
        this.a = function1;
        this.b = pSGameResLoader;
        this.c = context;
        this.d = string2;
        this.e = string3;
    }

    public final Object a(List object, Continuation object2) {
        String string2;
        String string3;
        Context context;
        PSGameResLoader pSGameResLoader;
        Function1 function1;
        PSGameResLoader$loadGameInfo$1$5$1 pSGameResLoader$loadGameInfo$1$5$1;
        a2 a22 = y0.c();
        object = i.g(a22, pSGameResLoader$loadGameInfo$1$5$1 = new PSGameResLoader$loadGameInfo$1$5$1((List)object, function1 = this.a, pSGameResLoader = this.b, context = this.c, string3 = this.d, string2 = this.e, null), (Continuation)object2);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }
}

