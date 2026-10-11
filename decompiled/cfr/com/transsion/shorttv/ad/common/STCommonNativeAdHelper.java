/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.common;

import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.shorttv.ad.AdLoadState;
import com.transsion.shorttv.ad.common.STCommonNativeAdHelper$loadAd$1;
import com.transsion.shorttv.ad.common.STCommonNativeAdHelper$nativeAdListener$1;
import com.transsion.shorttv.ad.common.STCommonNativeAdHelper$showAd$1;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import ur.a;

public final class STCommonNativeAdHelper {
    private final String a;
    private final n0 b;
    private BiddingNativeManager c;
    private BiddingIntermediateMaterialBean d;
    private Function1 e;
    private Function1 f;
    private WeakReference g;
    private String h;
    private AdLoadState i;
    private final STCommonNativeAdHelper$nativeAdListener$1 j;

    public STCommonNativeAdHelper(String object, n0 n02) {
        Intrinsics.h(object, "sceneId");
        Intrinsics.h(n02, "scope");
        this.a = object;
        this.b = n02;
        this.h = "";
        object = AdLoadState.IDLE;
        this.i = object;
        super(this);
        this.j = object;
    }

    public static final /* synthetic */ Function1 a(STCommonNativeAdHelper sTCommonNativeAdHelper) {
        return sTCommonNativeAdHelper.e;
    }

    public static final /* synthetic */ BiddingIntermediateMaterialBean b(STCommonNativeAdHelper sTCommonNativeAdHelper) {
        return sTCommonNativeAdHelper.d;
    }

    public static final /* synthetic */ STCommonNativeAdHelper$nativeAdListener$1 c(STCommonNativeAdHelper sTCommonNativeAdHelper) {
        return sTCommonNativeAdHelper.j;
    }

    public static final /* synthetic */ BiddingNativeManager d(STCommonNativeAdHelper sTCommonNativeAdHelper) {
        return sTCommonNativeAdHelper.c;
    }

    public static final /* synthetic */ n0 e(STCommonNativeAdHelper sTCommonNativeAdHelper) {
        return sTCommonNativeAdHelper.b;
    }

    public static final /* synthetic */ Function1 f(STCommonNativeAdHelper sTCommonNativeAdHelper) {
        return sTCommonNativeAdHelper.f;
    }

    public static final /* synthetic */ void g(STCommonNativeAdHelper sTCommonNativeAdHelper, Function1 function1) {
        sTCommonNativeAdHelper.e = function1;
    }

    public static final /* synthetic */ void h(STCommonNativeAdHelper sTCommonNativeAdHelper, AdLoadState adLoadState) {
        sTCommonNativeAdHelper.i = adLoadState;
    }

    public static final /* synthetic */ void i(STCommonNativeAdHelper sTCommonNativeAdHelper, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        sTCommonNativeAdHelper.d = biddingIntermediateMaterialBean;
    }

    public static final /* synthetic */ void j(STCommonNativeAdHelper sTCommonNativeAdHelper, WeakReference weakReference) {
        sTCommonNativeAdHelper.g = weakReference;
    }

    public static final /* synthetic */ void k(STCommonNativeAdHelper sTCommonNativeAdHelper, BiddingNativeManager biddingNativeManager) {
        sTCommonNativeAdHelper.c = biddingNativeManager;
    }

    public static final /* synthetic */ void l(STCommonNativeAdHelper sTCommonNativeAdHelper, Function1 function1) {
        sTCommonNativeAdHelper.f = function1;
    }

    public static /* synthetic */ void n(STCommonNativeAdHelper sTCommonNativeAdHelper, int n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = 0;
        }
        sTCommonNativeAdHelper.m(n8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void m(int n8) {
        Throwable throwable2;
        Object object;
        block11: {
            Object object2;
            block4: {
                block10: {
                    block5: {
                        block6: {
                            block7: {
                                block8: {
                                    block9: {
                                        this.i = object = AdLoadState.DESTROYED;
                                        try {
                                            object = Result.Companion;
                                            object = this.c;
                                            if (object == null) break block4;
                                            object = "trigger destroy";
                                            if (n8 == 0) break block5;
                                            int n9 = 1;
                                            if (n8 == n9) break block6;
                                            n9 = 2;
                                            if (n8 == n9) break block7;
                                            n9 = 3;
                                            if (n8 == n9) break block8;
                                            n9 = 4;
                                            if (n8 == n9) break block9;
                                            object2 = ur.a.a;
                                            String string2 = this.h;
                                            String string3 = this.a;
                                            ((a)object2).b(string2, (String)object, string3);
                                            break block10;
                                        }
                                        catch (Throwable throwable2) {
                                            break block11;
                                        }
                                    }
                                    object2 = ur.a.a;
                                    object = this.h;
                                    String string4 = "trigger destroy when ad closed";
                                    String string5 = this.a;
                                    ((a)object2).b((String)object, string4, string5);
                                    break block10;
                                }
                                object2 = ur.a.a;
                                object = this.h;
                                String string6 = "trigger destroy before load";
                                String string7 = this.a;
                                ((a)object2).b((String)object, string6, string7);
                                break block10;
                            }
                            object2 = ur.a.a;
                            object = this.h;
                            String string8 = "trigger destroy when show error";
                            String string9 = this.a;
                            ((a)object2).b((String)object, string8, string9);
                            break block10;
                        }
                        object2 = ur.a.a;
                        object = this.h;
                        String string10 = "trigger destroy when load error";
                        String string11 = this.a;
                        ((a)object2).b((String)object, string10, string11);
                        break block10;
                    }
                    object2 = ur.a.a;
                    String string12 = this.h;
                    String string13 = this.a;
                    ((a)object2).b(string12, (String)object, string13);
                }
                object2 = this.c;
                if (object2 != null) {
                    ((BiddingNativeManager)object2).V();
                }
                this.c = null;
            }
            this.d = null;
            this.e = null;
            this.f = null;
            object2 = this.g;
            if (object2 != null) {
                ((Reference)object2).clear();
            }
            this.g = null;
            object2 = Unit.a;
            Result.constructor-impl(object2);
            return;
        }
        object = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    public final String o() {
        return this.h;
    }

    public final String p() {
        return this.a;
    }

    public final void q(Function1 object) {
        Intrinsics.h(object, "callback");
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
        STCommonNativeAdHelper$loadAd$1 sTCommonNativeAdHelper$loadAd$1 = new STCommonNativeAdHelper$loadAd$1(this, (Function1)object, null);
        kotlinx.coroutines.i.d(n02, a22, null, sTCommonNativeAdHelper$loadAd$1, 2, null);
    }

    public final void r(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.h = string2;
    }

    public final void s(r object, NativeWrapperAdView object2, Function1 function1) {
        Intrinsics.h(object, "layoutProvider");
        Intrinsics.h(object2, "nativeAdView");
        Object object3 = this.c;
        if (object3 != null && (object3 = this.d) != null) {
            n0 n02 = this.b;
            a2 a22 = y0.c();
            object3 = new STCommonNativeAdHelper$showAd$1(this, function1, (NativeWrapperAdView)object2, (r)object, null);
            kotlinx.coroutines.i.d(n02, a22, null, (Function2)object3, 2, null);
            return;
        }
        object = ur.a.a;
        object2 = this.h;
        object3 = "trigger show ad error, nativeManager or maxEcpmObject is null";
        String string2 = this.a;
        ((a)object).d((String)object2, (String)object3, string2);
        if (function1 != null) {
            object = Boolean.FALSE;
            function1.invoke(object);
        }
    }
}

