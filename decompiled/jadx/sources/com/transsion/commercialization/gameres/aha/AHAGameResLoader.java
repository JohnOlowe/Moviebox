package com.transsion.commercialization.gameres.aha;

import android.content.Context;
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
public final class AHAGameResLoader implements a {

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f52969b = LazyKt.b(new d());

    /* access modifiers changed from: private */
    public final a g() {
        return (a) this.f52969b.getValue();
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
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new AHAGameResLoader$loadGameInfo$1(str2, this, function1, context, str, (Continuation<? super AHAGameResLoader$loadGameInfo$1>) null), 3, (Object) null);
    }

    public mk.a d(String str, String str2, c cVar) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str2, "itemId");
        Intrinsics.h(cVar, "info");
        mk.a aVar = new mk.a(GameInfoType.AHA, (RecommendInfo) null, cVar);
        aVar.l(str);
        aVar.k(str2);
        return aVar;
    }

    public GameResView e(Context context, mk.a aVar) {
        Intrinsics.h(context, "context");
        Intrinsics.h(aVar, "info");
        AHAGameResView aHAGameResView = new AHAGameResView(context);
        aHAGameResView.setContent(aVar);
        return aHAGameResView;
    }

    public String f() {
        if (pg.a.f27450a.d()) {
            return "https://tapi.ahagamecenter.com";
        }
        return "https://api.ahagamecenter.com";
    }
}
