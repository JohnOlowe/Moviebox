package com.transsion.ad.bidding.interstitial;

import android.app.Activity;
import android.text.TextUtils;
import ce.b;
import com.blankj.utilcode.util.Utils;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdRequestBody;
import com.hisavana.mediation.ad.TInterstitialAd;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.strategy.d;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class l extends AbsBiddingInterceptHiSavanaAdManager {

    /* renamed from: j  reason: collision with root package name */
    public static final a f51338j = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static final Lazy f51339k = LazyKt.b(new k());

    /* renamed from: i  reason: collision with root package name */
    private TInterstitialAd f51340i;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final HashMap a() {
            return (HashMap) l.f51339k.getValue();
        }

        public final l b(String str) {
            String h11;
            if (TextUtils.isEmpty(str) || (h11 = com.transsion.ad.scene.a.f51559a.h(str)) == null) {
                return null;
            }
            l lVar = (l) a().get(h11);
            if (lVar != null) {
                return lVar;
            }
            l lVar2 = new l();
            lVar2.q(h11);
            a().put(h11, lVar2);
            return lVar2;
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final HashMap w() {
        return new HashMap();
    }

    public b e() {
        if (this.f51340i == null) {
            TInterstitialAd tInterstitialAd = new TInterstitialAd(Utils.a(), i());
            this.f51340i = tInterstitialAd;
            tInterstitialAd.setRequestBody(new TAdRequestBody.AdRequestBodyBuild().setAdditionalListener(this).build());
        }
        return this.f51340i;
    }

    public int f() {
        return 4;
    }

    public String getLogTag() {
        return "ad_int";
    }

    public void o() {
        TInterstitialAd tInterstitialAd = this.f51340i;
        if (tInterstitialAd != null) {
            tInterstitialAd.destroy();
        }
        this.f51340i = null;
    }

    public void r(Activity activity, String str, Integer num, Map map) {
        Object obj;
        di.a h11;
        Unit unit;
        TInterstitialAd tInterstitialAd;
        Intrinsics.h(activity, "topActivity");
        Intrinsics.h(str, "sceneId");
        if (d.f51589a.d(map) && (tInterstitialAd = this.f51340i) != null) {
            tInterstitialAd.setContainVulgarContent(true);
        }
        try {
            Result.Companion companion = Result.Companion;
            TInterstitialAd tInterstitialAd2 = this.f51340i;
            if (tInterstitialAd2 != null) {
                tInterstitialAd2.show(activity);
                unit = Unit.f74408a;
            } else {
                di.a h12 = h();
                if (h12 != null) {
                    h12.onShowError(new TAdErrorCode(-1, "tInterstitialAd == null"), new AdditionalInfo());
                    unit = Unit.f74408a;
                } else {
                    unit = null;
                }
            }
            obj = Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r32 = Result.m4exceptionOrNullimpl(obj);
        if (r32 != null && (h11 = h()) != null) {
            String message = r32.getMessage();
            h11.onShowError(new TAdErrorCode(-1, "程序化 show 异常 it = " + message), new AdditionalInfo());
        }
    }
}
