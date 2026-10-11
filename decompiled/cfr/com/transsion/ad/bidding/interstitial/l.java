/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.interstitial;

import android.app.Activity;
import android.content.Context;
import ce.b;
import com.blankj.utilcode.util.Utils;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdRequestBody;
import com.hisavana.common.bean.TAdRequestBody$AdRequestBodyBuild;
import com.hisavana.common.interfacz.TAdditionalListener;
import com.hisavana.mediation.ad.TInterstitialAd;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.bidding.interstitial.k;
import com.transsion.ad.bidding.interstitial.l$a;
import com.transsion.ad.strategy.d;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class l
extends AbsBiddingInterceptHiSavanaAdManager {
    public static final l$a j;
    private static final Lazy k;
    private TInterstitialAd i;

    static {
        Object object = new l$a(null);
        j = object;
        object = new k();
        k = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ HashMap u() {
        return l.w();
    }

    public static final /* synthetic */ Lazy v() {
        return k;
    }

    private static final HashMap w() {
        HashMap hashMap = new HashMap();
        return hashMap;
    }

    public b e() {
        TInterstitialAd tInterstitialAd = this.i;
        if (tInterstitialAd == null) {
            Object object = Utils.a();
            String string2 = this.i();
            this.i = tInterstitialAd = new TInterstitialAd((Context)object, string2);
            object = new TAdRequestBody$AdRequestBodyBuild();
            object = ((TAdRequestBody$AdRequestBodyBuild)object).setAdditionalListener(this).build();
            tInterstitialAd.setRequestBody((TAdRequestBody)object);
        }
        return this.i;
    }

    public int f() {
        return 4;
    }

    public String getLogTag() {
        return "ad_int";
    }

    public void o() {
        TInterstitialAd tInterstitialAd = this.i;
        if (tInterstitialAd != null) {
            tInterstitialAd.destroy();
        }
        this.i = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void r(Activity object, String object2, Integer object3, Map object4) {
        int n8;
        block9: {
            Throwable throwable2;
            block8: {
                block7: {
                    block6: {
                        Intrinsics.h(object, "topActivity");
                        object3 = "sceneId";
                        Intrinsics.h(object2, (String)object3);
                        object2 = d.a;
                        n8 = ((d)object2).d((Map)object4);
                        if (n8 != 0 && (object2 = this.i) != null) {
                            boolean bl = true;
                            ((b)object2).setContainVulgarContent(bl);
                        }
                        n8 = -1;
                        try {
                            object3 = Result.Companion;
                            object3 = this.i;
                            if (object3 == null) break block6;
                            ((TInterstitialAd)object3).show((Activity)object);
                            object = Unit.a;
                            break block7;
                        }
                        catch (Throwable throwable2) {
                            break block8;
                        }
                    }
                    object = this.h();
                    if (object != null) {
                        object4 = "tInterstitialAd == null";
                        object3 = new TAdErrorCode(n8, (String)object4);
                        object4 = new AdditionalInfo();
                        ((TAdditionalListener)object).onShowError((TAdErrorCode)object3, (AdditionalInfo)object4);
                        object = Unit.a;
                    } else {
                        object = null;
                    }
                }
                object = Result.constructor-impl(object);
                break block9;
            }
            object3 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return;
        }
        object3 = this.h();
        if (object3 == null) return;
        object = ((Throwable)object).getMessage();
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "\u7a0b\u5e8f\u5316 show \u5f02\u5e38 it = ";
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        object4 = new TAdErrorCode(n8, (String)object);
        object = new AdditionalInfo();
        ((TAdditionalListener)object3).onShowError((TAdErrorCode)object4, (AdditionalInfo)object);
    }
}

