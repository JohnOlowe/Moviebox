/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.aha;

import android.content.Context;
import com.transsion.bean.GameInfoType;
import com.transsion.commercialization.gameres.GameResView;
import com.transsion.commercialization.gameres.a;
import com.transsion.commercialization.gameres.aha.AHAGameResLoader$loadGameInfo$1;
import com.transsion.commercialization.gameres.aha.AHAGameResView;
import com.transsion.commercialization.gameres.aha.c;
import com.transsion.commercialization.gameres.aha.d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import pg.a$a;

public final class AHAGameResLoader
implements a {
    private final Lazy b;

    public AHAGameResLoader() {
        Object object = new d();
        this.b = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ com.transsion.commercialization.gameres.aha.a b() {
        return AHAGameResLoader.h();
    }

    public static final /* synthetic */ com.transsion.commercialization.gameres.aha.a c(AHAGameResLoader aHAGameResLoader) {
        return aHAGameResLoader.g();
    }

    private final com.transsion.commercialization.gameres.aha.a g() {
        return (com.transsion.commercialization.gameres.aha.a)this.b.getValue();
    }

    private static final com.transsion.commercialization.gameres.aha.a h() {
        return (com.transsion.commercialization.gameres.aha.a)zg.c.e.a().h(com.transsion.commercialization.gameres.aha.a.class);
    }

    public void a(Context context, String string2, String string3, Function1 function1) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(string3, "itemId");
        Intrinsics.h(function1, "callback");
        n0 n02 = o0.a(y0.b());
        AHAGameResLoader$loadGameInfo$1 aHAGameResLoader$loadGameInfo$1 = new AHAGameResLoader$loadGameInfo$1(string3, this, function1, context, string2, null);
        i.d(n02, null, null, aHAGameResLoader$loadGameInfo$1, 3, null);
    }

    public mk.a d(String string2, String string3, c c9) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(string3, "itemId");
        Intrinsics.h(c9, "info");
        GameInfoType gameInfoType = GameInfoType.AHA;
        mk.a a9 = new mk.a(gameInfoType, null, c9);
        a9.l(string2);
        a9.k(string3);
        return a9;
    }

    public GameResView e(Context context, mk.a a9) {
        Intrinsics.h(context, "context");
        Intrinsics.h(a9, "info");
        AHAGameResView aHAGameResView = new AHAGameResView(context);
        aHAGameResView.setContent(a9);
        return aHAGameResView;
    }

    public String f() {
        Object object = pg.a.a;
        boolean bl = ((a$a)object).d();
        object = bl ? "https://tapi.ahagamecenter.com" : "https://api.ahagamecenter.com";
        return object;
    }
}

