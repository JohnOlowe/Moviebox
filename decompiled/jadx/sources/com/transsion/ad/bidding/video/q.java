package com.transsion.ad.bidding.video;

import android.app.Activity;
import android.text.TextUtils;
import ce.b;
import com.blankj.utilcode.util.Utils;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdRequestBody;
import com.hisavana.mediation.ad.TRewardedAd;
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
public final class q extends AbsBiddingInterceptHiSavanaAdManager {

    /* renamed from: j  reason: collision with root package name */
    public static final a f51425j = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static final Lazy f51426k = LazyKt.b(new p());

    /* renamed from: i  reason: collision with root package name */
    private TRewardedAd f51427i;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final HashMap a() {
            return (HashMap) q.f51426k.getValue();
        }

        public final q b(String str) {
            String h11;
            if (TextUtils.isEmpty(str) || (h11 = com.transsion.ad.scene.a.f51559a.h(str)) == null) {
                return null;
            }
            q qVar = (q) a().get(h11);
            if (qVar != null) {
                return qVar;
            }
            q qVar2 = new q();
            qVar2.q(h11);
            a().put(h11, qVar2);
            return qVar2;
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final HashMap w() {
        return new HashMap();
    }

    public b e() {
        String i11 = i();
        if (TextUtils.isEmpty(i11)) {
            return null;
        }
        if (this.f51427i == null) {
            TRewardedAd tRewardedAd = new TRewardedAd(Utils.a(), i11);
            this.f51427i = tRewardedAd;
            tRewardedAd.setRequestBody(new TAdRequestBody.AdRequestBodyBuild().setAdditionalListener(this).build());
        }
        return this.f51427i;
    }

    public int f() {
        return 3;
    }

    public String getLogTag() {
        return "ad_v";
    }

    public void o() {
        TRewardedAd tRewardedAd = this.f51427i;
        if (tRewardedAd != null) {
            tRewardedAd.destroy();
        }
        this.f51427i = null;
    }

    public void r(Activity activity, String str, Integer num, Map map) {
        Object obj;
        di.a h11;
        Unit unit;
        TRewardedAd tRewardedAd;
        Intrinsics.h(activity, "topActivity");
        Intrinsics.h(str, "sceneId");
        if (d.f51589a.d(map) && (tRewardedAd = this.f51427i) != null) {
            tRewardedAd.setContainVulgarContent(true);
        }
        try {
            Result.Companion companion = Result.Companion;
            TRewardedAd tRewardedAd2 = this.f51427i;
            if (tRewardedAd2 != null) {
                tRewardedAd2.show(activity);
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
