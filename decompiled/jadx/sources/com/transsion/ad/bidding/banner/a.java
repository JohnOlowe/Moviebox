package com.transsion.ad.bidding.banner;

import android.view.View;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini;
import com.transsion.ad.monopoly.model.AdPlans;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a extends AbsAdBidding {

    /* renamed from: v  reason: collision with root package name */
    private BiddingHiSavanaBannerProvider f51148v;

    /* renamed from: w  reason: collision with root package name */
    private BiddingBuyOutBannerView f51149w;

    /* renamed from: x  reason: collision with root package name */
    private AdditionalInfo f51150x;

    public void S(List list, AdPlans adPlans, int i11) {
        Double d11;
        List list2 = list;
        AdPlans adPlans2 = adPlans;
        Intrinsics.h(list2, "biddingPlan");
        Intrinsics.h(adPlans2, "adPlans");
        if (this.f51150x != null) {
            if (u0(adPlans2)) {
                AdditionalInfo additionalInfo = this.f51150x;
                if (additionalInfo != null) {
                    d11 = additionalInfo.getEcpm();
                } else {
                    d11 = null;
                }
                adPlans2.setBidEcpmCent(d11);
            }
            AdPlans adPlans3 = adPlans;
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = r2;
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = new BiddingIntermediateMaterialBean(adPlans.getBidEcpmCent(), adPlans3, (TAdNativeInfo) null, (TaNativeInfo) null, this.f51148v, (View) null, (AbsBiddingInterceptHiSavanaAdManager) null, Boolean.FALSE, getSceneId(), (String) null, (String) null, 103, 1644, (DefaultConstructorMarker) null);
            list2.add(biddingIntermediateMaterialBean);
        }
    }

    public final void S0() {
        BiddingBuyOutBannerView biddingBuyOutBannerView = this.f51149w;
        if (biddingBuyOutBannerView != null) {
            biddingBuyOutBannerView.showAd();
        }
    }

    public boolean U() {
        return true;
    }

    public void V() {
        super.V();
        BiddingBuyOutBannerView biddingBuyOutBannerView = this.f51149w;
        if (biddingBuyOutBannerView != null) {
            biddingBuyOutBannerView.destroy();
        }
        this.f51149w = null;
        BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider = this.f51148v;
        if (biddingHiSavanaBannerProvider != null) {
            biddingHiSavanaBannerProvider.b();
        }
        this.f51148v = null;
        this.f51150x = null;
    }

    public int a0() {
        return 1;
    }

    public String getLogTag() {
        return "ad_b";
    }

    public AbsBiddingBuyOutGemini h0() {
        return null;
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [kotlin.Unit] */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0030, code lost:
        if (r0 == null) goto L_0x0032;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j(com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L_0x0008
            com.transsion.ad.bidding.banner.BiddingHiSavanaBannerProvider r1 = r9.getHiSavanaBannerProvider()
            goto L_0x0009
        L_0x0008:
            r1 = r0
        L_0x0009:
            if (r1 != 0) goto L_0x0046
            android.content.Context r1 = r8.f0()
            if (r1 == 0) goto L_0x0032
            com.transsion.ad.bidding.banner.BiddingBuyOutBannerView r2 = new com.transsion.ad.bidding.banner.BiddingBuyOutBannerView
            r3 = 2
            r2.<init>(r1, r0, r3, r0)
            r8.f51149w = r2
            r2.setEcpmObject(r9)
            com.transsion.ad.bidding.banner.BiddingBuyOutBannerView r1 = r8.f51149w
            if (r1 == 0) goto L_0x0027
            java.lang.String r2 = r8.getSceneId()
            r1.setSceneId(r2)
        L_0x0027:
            com.transsion.ad.bidding.banner.BiddingBuyOutBannerView r1 = r8.f51149w
            if (r1 == 0) goto L_0x0030
            r1.setListener(r8)
            kotlin.Unit r0 = kotlin.Unit.f74408a
        L_0x0030:
            if (r0 != 0) goto L_0x003e
        L_0x0032:
            r6 = 12
            r7 = 0
            r2 = 6
            java.lang.String r3 = "getContext() is null"
            r4 = 0
            r5 = 0
            r1 = r8
            oi.b.a.c(r1, r2, r3, r4, r5, r6, r7)
        L_0x003e:
            if (r9 == 0) goto L_0x0051
            com.transsion.ad.bidding.banner.BiddingBuyOutBannerView r0 = r8.f51149w
            r9.setBannerView(r0)
            goto L_0x0051
        L_0x0046:
            com.transsion.ad.bidding.banner.BiddingHiSavanaBannerProvider r1 = r8.f51148v
            if (r1 == 0) goto L_0x004e
            android.view.View r0 = r1.d()
        L_0x004e:
            r9.setBannerView(r0)
        L_0x0051:
            super.j(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.banner.a.j(com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean):void");
    }

    public void onLoadSuccess(AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadSuccess(additionalInfo);
        this.f51150x = additionalInfo;
    }

    public boolean r0() {
        return false;
    }

    public void x0(String str) {
        if (this.f51148v == null) {
            BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider = new BiddingHiSavanaBannerProvider();
            this.f51148v = biddingHiSavanaBannerProvider;
            biddingHiSavanaBannerProvider.m(getSceneId());
            BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider2 = this.f51148v;
            if (biddingHiSavanaBannerProvider2 != null) {
                biddingHiSavanaBannerProvider2.k(g0());
            }
            BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider3 = this.f51148v;
            if (biddingHiSavanaBannerProvider3 != null) {
                biddingHiSavanaBannerProvider3.j(f0());
            }
            BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider4 = this.f51148v;
            if (biddingHiSavanaBannerProvider4 != null) {
                biddingHiSavanaBannerProvider4.l(this);
            }
        }
        BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider5 = this.f51148v;
        if (biddingHiSavanaBannerProvider5 != null) {
            biddingHiSavanaBannerProvider5.h();
        }
        BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider6 = this.f51148v;
        if (biddingHiSavanaBannerProvider6 != null) {
            biddingHiSavanaBannerProvider6.c(getSceneId());
        }
    }
}
