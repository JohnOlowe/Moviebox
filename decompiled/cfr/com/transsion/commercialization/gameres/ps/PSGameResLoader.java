/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.ps;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.bean.GameInfoType;
import com.transsion.commercialization.gameres.GameResView;
import com.transsion.commercialization.gameres.ps.PSGameResLoader$loadGameInfo$1;
import com.transsion.commercialization.gameres.ps.PSGameResView;
import com.transsion.commercialization.gameres.ps.a;
import com.transsion.commercialization.gameres.ps.b;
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
import zg.c;

public final class PSGameResLoader
implements com.transsion.commercialization.gameres.a {
    private final Lazy b;

    public PSGameResLoader() {
        Object object = new b();
        this.b = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ a b() {
        return PSGameResLoader.h();
    }

    public static final /* synthetic */ a c(PSGameResLoader pSGameResLoader) {
        return pSGameResLoader.g();
    }

    private final a g() {
        return (a)this.b.getValue();
    }

    private static final a h() {
        return (a)c.e.a().h(a.class);
    }

    public void a(Context context, String string2, String string3, Function1 function1) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(string3, "itemId");
        Intrinsics.h(function1, "callback");
        n0 n02 = o0.a(y0.b());
        PSGameResLoader$loadGameInfo$1 pSGameResLoader$loadGameInfo$1 = new PSGameResLoader$loadGameInfo$1(string3, this, function1, context, string2, null);
        i.d(n02, null, null, pSGameResLoader$loadGameInfo$1, 3, null);
    }

    public mk.a d(String string2, String string3, RecommendInfo recommendInfo) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(string3, "itemId");
        Intrinsics.h(recommendInfo, "info");
        GameInfoType gameInfoType = GameInfoType.PS;
        mk.a a9 = new mk.a(gameInfoType, recommendInfo, null);
        a9.l(string2);
        a9.k(string3);
        return a9;
    }

    public GameResView e(Context context, mk.a a9) {
        Intrinsics.h(context, "context");
        Intrinsics.h(a9, "info");
        PSGameResView pSGameResView = new PSGameResView(context);
        pSGameResView.setContent(a9);
        return pSGameResView;
    }

    public String f() {
        String string2;
        Object object = pg.a.a;
        boolean bl = ((a$a)object).d();
        object = bl ? "https://test-empower-api.palmplaystore.com" : ((bl = Intrinsics.c(object = ((Context)Utils.a()).getPackageName(), string2 = "com.community.mbox.in")) ? "https://ind-empower-api.palmplaystore.com" : "https://empower-api.palmplaystore.com");
        return object;
    }
}

