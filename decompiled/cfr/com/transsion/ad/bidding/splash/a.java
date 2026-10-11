/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.splash;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import ce.b;
import com.blankj.utilcode.util.Utils;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdRequestBody;
import com.hisavana.common.bean.TAdRequestBody$AdRequestBodyBuild;
import com.hisavana.common.interfacz.OnSkipListener;
import com.hisavana.common.interfacz.TAdditionalListener;
import com.hisavana.mediation.ad.TSplashAd;
import com.hisavana.mediation.ad.TSplashView;
import com.transsion.ad.MBAd;
import com.transsion.ad.MBAd$a;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.bidding.splash.BiddingHisavanaSplashActivity;
import com.transsion.ad.bidding.splash.a$a;
import com.transsion.ad.bidding.splash.a$b;
import gi.d;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends AbsBiddingInterceptHiSavanaAdManager {
    public static final a$a n;
    private static final Lazy o;
    private TSplashAd i;
    private String j;
    private Integer k;
    private WeakReference l;
    private WeakReference m;

    static {
        Object object = new a$a(null);
        n = object;
        object = new d();
        o = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void A(a a9, BiddingHisavanaSplashActivity biddingHisavanaSplashActivity, TSplashView tSplashView, View view, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            view = null;
        }
        a9.z(biddingHisavanaSplashActivity, tSplashView, view);
    }

    public static /* synthetic */ HashMap u() {
        return a.x();
    }

    public static final /* synthetic */ Lazy v() {
        return o;
    }

    public static final /* synthetic */ WeakReference w(a a9) {
        return a9.l;
    }

    private static final HashMap x() {
        HashMap hashMap = new HashMap();
        return hashMap;
    }

    /*
     * WARNING - void declaration
     */
    public b e() {
        TSplashAd tSplashAd = this.i;
        if (tSplashAd == null) {
            Object object = Utils.a();
            Object object2 = this.i();
            this.i = tSplashAd = new TSplashAd((Context)object, (String)object2);
            object = new TAdRequestBody$AdRequestBodyBuild();
            object = ((TAdRequestBody$AdRequestBodyBuild)object).setAdditionalListener(this).build();
            tSplashAd.setRequestBody((TAdRequestBody)object);
            tSplashAd = this.i;
            if (tSplashAd != null) {
                int bl = 2;
                tSplashAd.setSplashMode(bl);
            }
            if ((tSplashAd = this.i) != null) {
                object = new a$b(this);
                tSplashAd.setOnSkipListener((OnSkipListener)object);
            }
            if ((tSplashAd = this.i) != null) {
                void var4_7;
                object = MBAd.a;
                object2 = ((MBAd)object).c();
                if (object2 == null || (object2 = ((MBAd$a)object2).f()) == null) {
                    object2 = "";
                }
                if ((object = ((MBAd)object).c()) != null) {
                    boolean bl = ((MBAd$a)object).l();
                } else {
                    boolean bl = false;
                    object = null;
                }
                tSplashAd.setOnlySourceAdx((String)object2, (boolean)var4_7);
            }
        }
        return this.i;
    }

    public int f() {
        return 5;
    }

    public String getLogTag() {
        return "ad_s";
    }

    public void o() {
        TSplashAd tSplashAd = this.i;
        if (tSplashAd != null) {
            tSplashAd.destroy();
        }
        this.i = null;
    }

    public void r(Activity object, String object2, Integer object3, Map object4) {
        int n8;
        Intrinsics.h(object, "topActivity");
        Object object5 = "sceneId";
        Intrinsics.h(object2, (String)object5);
        this.k = object3;
        object3 = new WeakReference(object);
        this.m = object3;
        object3 = com.transsion.ad.strategy.d.a;
        boolean bl = ((com.transsion.ad.strategy.d)object3).d((Map)object4);
        if (bl && (object3 = this.i) != null) {
            n8 = 1;
            ((b)object3).setContainVulgarContent(n8 != 0);
        }
        object3 = Result.Companion;
        object4 = BiddingHisavanaSplashActivity.class;
        object3 = new Intent((Context)object, (Class<?>)object4);
        object4 = "key_scene_id";
        ((Intent)object3).putExtra((String)object4, (String)object2);
        ((Activity)object).startActivity((Intent)object3);
        object = Unit.a;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object5 = oi.a.a;
            object2 = ((Throwable)object).getMessage();
            object3 = new StringBuilder();
            object4 = "\u7a0b\u5e8f\u5316\u5f00\u5c4f show \u5f02\u5e38 --> ";
            ((StringBuilder)object3).append((String)object4);
            ((StringBuilder)object3).append((String)object2);
            String string2 = ((StringBuilder)object3).toString();
            int n9 = 12;
            String string3 = "ad_s";
            oi.a.o((oi.a)object5, string3, string2, 0, false, n9, null);
            object2 = this.h();
            if (object2 != null) {
                object = ((Throwable)object).getMessage();
                object5 = new StringBuilder();
                ((StringBuilder)object5).append((String)object4);
                ((StringBuilder)object5).append((String)object);
                object = ((StringBuilder)object5).toString();
                n8 = -1;
                object3 = new TAdErrorCode(n8, (String)object);
                object = new AdditionalInfo();
                ((TAdditionalListener)object2).onShowError((TAdErrorCode)object3, (AdditionalInfo)object);
            }
        }
    }

    public final void y(String string2) {
        this.j = string2;
    }

    public final void z(BiddingHisavanaSplashActivity object, TSplashView tSplashView, View view) {
        WeakReference<BiddingHisavanaSplashActivity> weakReference;
        Intrinsics.h(object, "activity");
        this.l = weakReference = new WeakReference<BiddingHisavanaSplashActivity>((BiddingHisavanaSplashActivity)object);
        if (tSplashView != null && (object = this.i) != null) {
            ((TSplashAd)object).showAd(tSplashView, view);
        }
    }
}

