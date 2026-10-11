/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.commercialization.aha.GameRecommendViewModel$getAllGame$1;
import com.transsion.commercialization.aha.g;
import com.transsion.commercialization.aha.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import zg.c;

public final class GameRecommendViewModel
extends t0 {
    private final b0 a;
    private final Lazy b;
    private int c;

    public GameRecommendViewModel() {
        Object object = new b0();
        this.a = object;
        object = new h();
        this.b = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ g b() {
        return GameRecommendViewModel.l();
    }

    public static final /* synthetic */ b0 c(GameRecommendViewModel gameRecommendViewModel) {
        return gameRecommendViewModel.a;
    }

    public static final /* synthetic */ String d(GameRecommendViewModel gameRecommendViewModel) {
        return gameRecommendViewModel.j();
    }

    public static final /* synthetic */ int e(GameRecommendViewModel gameRecommendViewModel) {
        return gameRecommendViewModel.c;
    }

    public static final /* synthetic */ g f(GameRecommendViewModel gameRecommendViewModel) {
        return gameRecommendViewModel.k();
    }

    public static final /* synthetic */ void g(GameRecommendViewModel gameRecommendViewModel, int n8) {
        gameRecommendViewModel.c = n8;
    }

    private final String j() {
        String string2 = GameRecommendViewModel.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final g k() {
        return (g)this.b.getValue();
    }

    private static final g l() {
        return (g)zg.c.e.a().h(g.class);
    }

    public final b0 h() {
        return this.a;
    }

    public final void i() {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        GameRecommendViewModel$getAllGame$1 gameRecommendViewModel$getAllGame$1 = new GameRecommendViewModel$getAllGame$1(this, null);
        i.d(n02, i02, null, gameRecommendViewModel$getAllGame$1, 2, null);
    }
}

