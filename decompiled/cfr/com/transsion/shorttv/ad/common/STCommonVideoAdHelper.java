/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.common;

import android.app.Activity;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.shorttv.ad.AdLoadState;
import com.transsion.shorttv.ad.common.STCommonVideoAdHelper$loadAd$1;
import com.transsion.shorttv.ad.common.STCommonVideoAdHelper$showAd$1;
import com.transsion.shorttv.ad.common.STCommonVideoAdHelper$videoListener$1;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import ur.a;

public final class STCommonVideoAdHelper {
    private final String a;
    private final n0 b;
    private BiddingVideoManager c;
    private BiddingIntermediateMaterialBean d;
    private Function3 e;
    private Function0 f;
    private Function1 g;
    private String h;
    private AdLoadState i;
    private boolean j;
    private final STCommonVideoAdHelper$videoListener$1 k;

    public STCommonVideoAdHelper(String object, n0 n02) {
        Intrinsics.h(object, "sceneId");
        Intrinsics.h(n02, "scope");
        this.a = object;
        this.b = n02;
        this.h = "";
        object = AdLoadState.IDLE;
        this.i = object;
        super(this);
        this.k = object;
    }

    public static final /* synthetic */ Function1 a(STCommonVideoAdHelper sTCommonVideoAdHelper) {
        return sTCommonVideoAdHelper.g;
    }

    public static final /* synthetic */ Function3 b(STCommonVideoAdHelper sTCommonVideoAdHelper) {
        return sTCommonVideoAdHelper.e;
    }

    public static final /* synthetic */ BiddingIntermediateMaterialBean c(STCommonVideoAdHelper sTCommonVideoAdHelper) {
        return sTCommonVideoAdHelper.d;
    }

    public static final /* synthetic */ Function0 d(STCommonVideoAdHelper sTCommonVideoAdHelper) {
        return sTCommonVideoAdHelper.f;
    }

    public static final /* synthetic */ n0 e(STCommonVideoAdHelper sTCommonVideoAdHelper) {
        return sTCommonVideoAdHelper.b;
    }

    public static final /* synthetic */ STCommonVideoAdHelper$videoListener$1 f(STCommonVideoAdHelper sTCommonVideoAdHelper) {
        return sTCommonVideoAdHelper.k;
    }

    public static final /* synthetic */ BiddingVideoManager g(STCommonVideoAdHelper sTCommonVideoAdHelper) {
        return sTCommonVideoAdHelper.c;
    }

    public static final /* synthetic */ boolean h(STCommonVideoAdHelper sTCommonVideoAdHelper) {
        return sTCommonVideoAdHelper.j;
    }

    public static final /* synthetic */ void i(STCommonVideoAdHelper sTCommonVideoAdHelper, Function1 function1) {
        sTCommonVideoAdHelper.g = function1;
    }

    public static final /* synthetic */ void j(STCommonVideoAdHelper sTCommonVideoAdHelper, Function3 function3) {
        sTCommonVideoAdHelper.e = function3;
    }

    public static final /* synthetic */ void k(STCommonVideoAdHelper sTCommonVideoAdHelper, AdLoadState adLoadState) {
        sTCommonVideoAdHelper.i = adLoadState;
    }

    public static final /* synthetic */ void l(STCommonVideoAdHelper sTCommonVideoAdHelper, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        sTCommonVideoAdHelper.d = biddingIntermediateMaterialBean;
    }

    public static final /* synthetic */ void m(STCommonVideoAdHelper sTCommonVideoAdHelper, boolean bl) {
        sTCommonVideoAdHelper.j = bl;
    }

    public static final /* synthetic */ void n(STCommonVideoAdHelper sTCommonVideoAdHelper, Function0 function0) {
        sTCommonVideoAdHelper.f = function0;
    }

    public static final /* synthetic */ void o(STCommonVideoAdHelper sTCommonVideoAdHelper, BiddingVideoManager biddingVideoManager) {
        sTCommonVideoAdHelper.c = biddingVideoManager;
    }

    public static /* synthetic */ void q(STCommonVideoAdHelper sTCommonVideoAdHelper, int n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = 0;
        }
        sTCommonVideoAdHelper.p(n8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void p(int n8) {
        Throwable throwable2;
        Object object;
        block9: {
            Object object2;
            block3: {
                block8: {
                    block4: {
                        block5: {
                            block6: {
                                block7: {
                                    this.i = object = AdLoadState.DESTROYED;
                                    try {
                                        object = Result.Companion;
                                        object = this.c;
                                        if (object == null) break block3;
                                        object = "trigger destroy";
                                        if (n8 == 0) break block4;
                                        int n9 = 1;
                                        if (n8 == n9) break block5;
                                        n9 = 3;
                                        if (n8 == n9) break block6;
                                        n9 = 4;
                                        if (n8 == n9) break block7;
                                        object2 = ur.a.a;
                                        String string2 = this.h;
                                        String string3 = this.a;
                                        ((a)object2).b(string2, (String)object, string3);
                                        break block8;
                                    }
                                    catch (Throwable throwable2) {
                                        break block9;
                                    }
                                }
                                object2 = ur.a.a;
                                object = this.h;
                                String string4 = "trigger destroy when ad closed";
                                String string5 = this.a;
                                ((a)object2).b((String)object, string4, string5);
                                break block8;
                            }
                            object2 = ur.a.a;
                            object = this.h;
                            String string6 = "trigger destroy before load";
                            String string7 = this.a;
                            ((a)object2).b((String)object, string6, string7);
                            break block8;
                        }
                        object2 = ur.a.a;
                        object = this.h;
                        String string8 = "trigger destroy when load error";
                        String string9 = this.a;
                        ((a)object2).b((String)object, string8, string9);
                        break block8;
                    }
                    object2 = ur.a.a;
                    String string10 = this.h;
                    String string11 = this.a;
                    ((a)object2).b(string10, (String)object, string11);
                }
                object2 = this.c;
                if (object2 != null) {
                    ((AbsAdBidding)object2).V();
                }
                this.c = null;
            }
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            object2 = Unit.a;
            Result.constructor-impl(object2);
            return;
        }
        object = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    public final String r() {
        return this.h;
    }

    public final String s() {
        return this.a;
    }

    public final void t(Function3 object) {
        Object object2 = this.a;
        int n8 = object2.length();
        if (n8 == 0) {
            object = ur.a.a;
            object2 = this.h;
            String string2 = this.a;
            ((a)object).d((String)object2, "trigger load ad error, sceneId is null", string2);
            return;
        }
        object2 = this.i;
        AdLoadState adLoadState = AdLoadState.LOADING;
        if (object2 == adLoadState) {
            object = ur.a.a;
            object2 = this.h;
            String string3 = this.a;
            ((a)object).d((String)object2, "trigger load ad error, current ad is loading", string3);
            return;
        }
        adLoadState = AdLoadState.SUCCEED;
        if (object2 == adLoadState) {
            object = ur.a.a;
            object2 = this.h;
            String string4 = this.a;
            ((a)object).d((String)object2, "trigger load ad error, current ad is already loaded succeed", string4);
            return;
        }
        n0 n02 = this.b;
        a2 a22 = y0.c();
        STCommonVideoAdHelper$loadAd$1 sTCommonVideoAdHelper$loadAd$1 = new STCommonVideoAdHelper$loadAd$1(this, (Function3)object, null);
        kotlinx.coroutines.i.d(n02, a22, null, sTCommonVideoAdHelper$loadAd$1, 2, null);
    }

    public final void u(Activity object, Function0 object2, Function1 function1) {
        Intrinsics.h(object, "activity");
        Object object3 = this.c;
        if (object3 != null && (object3 = this.d) != null) {
            n0 n02 = this.b;
            a2 a22 = y0.c();
            object3 = new STCommonVideoAdHelper$showAd$1(this, (Function0)object2, function1, (Activity)object, null);
            kotlinx.coroutines.i.d(n02, a22, null, (Function2)object3, 2, null);
            return;
        }
        object = ur.a.a;
        object2 = this.h;
        object3 = this.a;
        ((a)object).d((String)object2, "trigger show ad error, videoManager or maxEcpmObject is null", (String)object3);
    }
}

