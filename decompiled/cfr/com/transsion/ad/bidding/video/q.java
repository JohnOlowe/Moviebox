/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.video;

import android.app.Activity;
import android.app.Application;
import android.text.TextUtils;
import ce.b;
import com.blankj.utilcode.util.Utils;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdRequestBody;
import com.hisavana.common.bean.TAdRequestBody$AdRequestBodyBuild;
import com.hisavana.common.interfacz.TAdditionalListener;
import com.hisavana.mediation.ad.TRewardedAd;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.bidding.video.p;
import com.transsion.ad.bidding.video.q$a;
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

public final class q
extends AbsBiddingInterceptHiSavanaAdManager {
    public static final q$a j;
    private static final Lazy k;
    private TRewardedAd i;

    static {
        Object object = new q$a(null);
        j = object;
        object = new p();
        k = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ HashMap u() {
        return q.w();
    }

    public static final /* synthetic */ Lazy v() {
        return k;
    }

    private static final HashMap w() {
        HashMap hashMap = new HashMap();
        return hashMap;
    }

    public b e() {
        Object object = this.i();
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            return null;
        }
        TRewardedAd tRewardedAd = this.i;
        if (tRewardedAd == null) {
            Application application = Utils.a();
            this.i = tRewardedAd = new TRewardedAd(application, (String)object);
            object = new TAdRequestBody$AdRequestBodyBuild();
            object = ((TAdRequestBody$AdRequestBodyBuild)object).setAdditionalListener(this).build();
            tRewardedAd.setRequestBody((TAdRequestBody)object);
        }
        return this.i;
    }

    public int f() {
        return 3;
    }

    public String getLogTag() {
        return "ad_v";
    }

    public void o() {
        TRewardedAd tRewardedAd = this.i;
        if (tRewardedAd != null) {
            tRewardedAd.destroy();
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
                            ((TRewardedAd)object3).show((Activity)object);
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

