package com.transsion.ad.bidding.interstitial;

import android.view.View;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.bidding.banner.BiddingHiSavanaBannerProvider;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini;
import com.transsion.ad.monopoly.model.AdPlans;
import ei.a;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import oi.b;

/* compiled from: source */
public final class BiddingInterstitialManager extends AbsAdBidding {

    /* renamed from: w  reason: collision with root package name */
    public static final Companion f51323w = new Companion((DefaultConstructorMarker) null);

    /* renamed from: v  reason: collision with root package name */
    private final a f51324v = new a();

    /* compiled from: source */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void b(Companion companion, String str, Map map, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                map = null;
            }
            companion.a(str, map);
        }

        public final void a(String str, Map map) {
            Intrinsics.h(str, "sceneId");
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new BiddingInterstitialManager$Companion$preLoadAd$1(str, map, (Continuation<? super BiddingInterstitialManager$Companion$preLoadAd$1>) null), 3, (Object) null);
        }

        private Companion() {
        }
    }

    public void S(List list, AdPlans adPlans, int i11) {
        AdditionalInfo additionalInfo;
        List list2 = list;
        AdPlans adPlans2 = adPlans;
        Intrinsics.h(list2, "biddingPlan");
        Intrinsics.h(adPlans2, "adPlans");
        l b11 = l.f51338j.b(getSceneId());
        if (b11 != null) {
            b11.d(getSceneId());
        }
        if (b11 != null) {
            additionalInfo = b11.g();
        } else {
            additionalInfo = null;
        }
        if (additionalInfo != null) {
            if (u0(adPlans2)) {
                adPlans2.setBidEcpmCent(additionalInfo.getEcpm());
            }
            AdPlans adPlans3 = adPlans;
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = r1;
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = new BiddingIntermediateMaterialBean(adPlans.getBidEcpmCent(), adPlans3, (TAdNativeInfo) null, (TaNativeInfo) null, (BiddingHiSavanaBannerProvider) null, (View) null, b11, Boolean.FALSE, getSceneId(), (String) null, (String) null, 103, 1592, (DefaultConstructorMarker) null);
            list2.add(biddingIntermediateMaterialBean);
            return;
        }
        b.a.c(this, 6, "addHiSavanaProvider() --> 插屏广告同步获取失败 --> additionalInfo == null", (String) null, false, 4, (Object) null);
    }

    public int a0() {
        return 4;
    }

    public String getLogTag() {
        return "ad_int";
    }

    public AbsBiddingBuyOutGemini h0() {
        return this.f51324v;
    }

    public boolean r0() {
        Boolean j11;
        l b11 = l.f51338j.b(getSceneId());
        if (b11 == null || (j11 = b11.j()) == null) {
            return false;
        }
        return j11.booleanValue();
    }

    public void x0(String str) {
        l b11 = l.f51338j.b(getSceneId());
        if (b11 != null) {
            b11.p(this);
        }
        if (b11 != null) {
            b11.b();
        }
    }
}
