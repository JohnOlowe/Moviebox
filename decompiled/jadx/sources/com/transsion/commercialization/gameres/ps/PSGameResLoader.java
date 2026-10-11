package com.transsion.commercialization.gameres.ps;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.bean.GameInfoType;
import com.transsion.commercialization.gameres.GameResView;
import com.transsion.commercialization.gameres.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import zg.c;

/* compiled from: source */
public final class PSGameResLoader implements a {

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f52987b = LazyKt.b(new b());

    /* access modifiers changed from: private */
    public final a g() {
        return (a) this.f52987b.getValue();
    }

    /* access modifiers changed from: private */
    public static final a h() {
        return (a) c.f2522e.a().h(a.class);
    }

    public void a(Context context, String str, String str2, Function1 function1) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str2, "itemId");
        Intrinsics.h(function1, "callback");
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PSGameResLoader$loadGameInfo$1(str2, this, function1, context, str, (Continuation<? super PSGameResLoader$loadGameInfo$1>) null), 3, (Object) null);
    }

    public mk.a d(String str, String str2, RecommendInfo recommendInfo) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str2, "itemId");
        Intrinsics.h(recommendInfo, "info");
        mk.a aVar = new mk.a(GameInfoType.PS, recommendInfo, (com.transsion.commercialization.gameres.aha.c) null);
        aVar.l(str);
        aVar.k(str2);
        return aVar;
    }

    public GameResView e(Context context, mk.a aVar) {
        Intrinsics.h(context, "context");
        Intrinsics.h(aVar, "info");
        PSGameResView pSGameResView = new PSGameResView(context);
        pSGameResView.setContent(aVar);
        return pSGameResView;
    }

    public String f() {
        if (pg.a.f27450a.d()) {
            return "https://test-empower-api.palmplaystore.com";
        }
        if (Intrinsics.c(Utils.a().getPackageName(), TmcConstants.PACKAGE_MOVIE_BOX_7)) {
            return "https://ind-empower-api.palmplaystore.com";
        }
        return "https://empower-api.palmplaystore.com";
    }
}
