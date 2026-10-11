/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager$Companion;
import com.transsion.ad.strategy.d;
import com.transsion.postdetail.layer.local.LocalBackAdHelper$createListener$1;
import com.transsion.postdetail.layer.local.LocalBackAdHelper$show$1;
import com.transsion.postdetail.layer.local.LocalBackAdHelper$startTimeout$1;
import di.a;
import ii.b;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;

public final class LocalBackAdHelper {
    private final String a;
    private final n0 b;
    private final Function0 c;
    private final Function0 d;
    private final boolean e;
    private BiddingInterstitialManager f;
    private t1 g;
    private boolean h;
    private boolean i;

    public LocalBackAdHelper(String string2, n0 n02, Function0 function0, Function0 function02, boolean bl) {
        Intrinsics.h(string2, "sceneId");
        Intrinsics.h(n02, "scope");
        Intrinsics.h(function0, "getActivity");
        Intrinsics.h(function02, "onFinish");
        this.a = string2;
        this.b = n02;
        this.c = function0;
        this.d = function02;
        this.e = bl;
    }

    public /* synthetic */ LocalBackAdHelper(String string2, n0 n02, Function0 function0, Function0 function02, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 0x10) != 0) {
            bl = false;
        }
        this(string2, n02, function0, function02, bl);
    }

    public static final /* synthetic */ void a(LocalBackAdHelper localBackAdHelper) {
        localBackAdHelper.m();
    }

    public static final /* synthetic */ a b(LocalBackAdHelper localBackAdHelper) {
        return localBackAdHelper.n();
    }

    public static final /* synthetic */ void c(LocalBackAdHelper localBackAdHelper) {
        localBackAdHelper.p();
    }

    public static final /* synthetic */ Function0 d(LocalBackAdHelper localBackAdHelper) {
        return localBackAdHelper.c;
    }

    public static final /* synthetic */ BiddingInterstitialManager e(LocalBackAdHelper localBackAdHelper) {
        return localBackAdHelper.f;
    }

    public static final /* synthetic */ boolean f(LocalBackAdHelper localBackAdHelper) {
        return localBackAdHelper.e;
    }

    public static final /* synthetic */ Function0 g(LocalBackAdHelper localBackAdHelper) {
        return localBackAdHelper.d;
    }

    public static final /* synthetic */ String h(LocalBackAdHelper localBackAdHelper) {
        return localBackAdHelper.a;
    }

    public static final /* synthetic */ n0 i(LocalBackAdHelper localBackAdHelper) {
        return localBackAdHelper.b;
    }

    public static final /* synthetic */ boolean j(LocalBackAdHelper localBackAdHelper) {
        return localBackAdHelper.h;
    }

    public static final /* synthetic */ void k(LocalBackAdHelper localBackAdHelper, BiddingInterstitialManager biddingInterstitialManager) {
        localBackAdHelper.f = biddingInterstitialManager;
    }

    public static final /* synthetic */ void l(LocalBackAdHelper localBackAdHelper, boolean bl) {
        localBackAdHelper.i = bl;
    }

    private final void m() {
        t1 t12 = this.g;
        if (t12 != null) {
            int n8 = 1;
            t1$a.b(t12, null, n8, null);
        }
        this.g = null;
    }

    private final a n() {
        LocalBackAdHelper$createListener$1 localBackAdHelper$createListener$1 = new LocalBackAdHelper$createListener$1(this);
        return localBackAdHelper$createListener$1;
    }

    private final void p() {
        boolean bl = this.h;
        if (bl) {
            return;
        }
        this.h = true;
        bl = false;
        this.i = false;
        Object object = this.f;
        if (object != null) {
            ((AbsAdBidding)object).V();
        }
        this.f = null;
        object = ii.b.a;
        String string2 = this.a;
        ((b)object).e(string2, false);
        this.d.invoke();
    }

    private final void s() {
        Object object = this.b;
        LocalBackAdHelper$startTimeout$1 localBackAdHelper$startTimeout$1 = new LocalBackAdHelper$startTimeout$1(this, null);
        this.g = object = kotlinx.coroutines.i.d((n0)object, null, null, localBackAdHelper$startTimeout$1, 3, null);
    }

    public final void o() {
        this.i = false;
        this.m();
        BiddingInterstitialManager biddingInterstitialManager = this.f;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        this.f = null;
    }

    public final void q(String object) {
        Object object2 = BiddingInterstitialManager.w;
        String string2 = this.a;
        object = com.transsion.ad.strategy.d.a.a((String)object);
        ((BiddingInterstitialManager$Companion)object2).a(string2, (Map)object);
        object = ii.b.a;
        object2 = this.a;
        ((b)object).h((String)object2);
    }

    public final void r(String string2) {
        boolean bl = this.i;
        if (bl) {
            return;
        }
        this.h = false;
        b b9 = ii.b.a;
        Object object = this.a;
        bl = b9.a((String)object);
        if (!bl) {
            this.d.invoke();
            return;
        }
        this.i = true;
        object = this.b;
        LocalBackAdHelper$show$1 localBackAdHelper$show$1 = new LocalBackAdHelper$show$1(this, string2, null);
        kotlinx.coroutines.i.d((n0)object, null, null, localBackAdHelper$show$1, 3, null);
        this.s();
    }
}

