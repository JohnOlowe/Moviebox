package com.transsion.ad.bidding.splash;

import android.view.View;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.bidding.banner.BiddingHiSavanaBannerProvider;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini;
import com.transsion.ad.monopoly.model.AdPlans;
import gi.e;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi.b;

/* compiled from: source */
public final class b extends AbsAdBidding {

    /* renamed from: v  reason: collision with root package name */
    private final ei.b f51398v = new ei.b();

    /* access modifiers changed from: private */
    public static final void T0(b bVar) {
        bVar.V();
    }

    public void S(List list, AdPlans adPlans, int i11) {
        AdditionalInfo additionalInfo;
        List list2 = list;
        AdPlans adPlans2 = adPlans;
        Intrinsics.h(list2, "biddingPlan");
        Intrinsics.h(adPlans2, "adPlans");
        a a11 = a.f51390n.a(getSceneId());
        if (a11 != null) {
            a11.d(getSceneId());
        }
        if (a11 != null) {
            additionalInfo = a11.g();
        } else {
            additionalInfo = null;
        }
        if (additionalInfo != null) {
            if (u0(adPlans2)) {
                adPlans2.setBidEcpmCent(additionalInfo.getEcpm());
            }
            AdPlans adPlans3 = adPlans;
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = r1;
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = new BiddingIntermediateMaterialBean(adPlans.getBidEcpmCent(), adPlans3, (TAdNativeInfo) null, (TaNativeInfo) null, (BiddingHiSavanaBannerProvider) null, (View) null, a11, Boolean.FALSE, getSceneId(), (String) null, (String) null, 103, 1592, (DefaultConstructorMarker) null);
            list2.add(biddingIntermediateMaterialBean);
            return;
        }
        b.a.c(this, 6, "addHiSavanaProvider() --> 开屏广告同步获取失败 --> additionalInfo == null", (String) null, false, 4, (Object) null);
    }

    public int a0() {
        return 5;
    }

    public String getLogTag() {
        return "ad_s";
    }

    public AbsBiddingBuyOutGemini h0() {
        return this.f51398v;
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.m(biddingIntermediateMaterialBean);
        k0().post(new e(this));
    }

    public boolean r0() {
        return false;
    }

    public void x0(String str) {
        a a11 = a.f51390n.a(getSceneId());
        if (a11 != null) {
            a11.p(this);
        }
        if (a11 != null) {
            a11.l();
        }
    }
}
