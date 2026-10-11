/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.interstitial;

import com.hisavana.common.bean.AdditionalInfo;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager$Companion;
import com.transsion.ad.bidding.interstitial.l;
import com.transsion.ad.bidding.interstitial.l$a;
import com.transsion.ad.monopoly.model.AdPlans;
import ei.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import oi.b$a;

public final class BiddingInterstitialManager
extends AbsAdBidding {
    public static final BiddingInterstitialManager$Companion w;
    private final a v;

    static {
        BiddingInterstitialManager$Companion biddingInterstitialManager$Companion;
        w = biddingInterstitialManager$Companion = new BiddingInterstitialManager$Companion(null);
    }

    public BiddingInterstitialManager() {
        a a9;
        this.v = a9 = new a();
    }

    public void S(List list2, AdPlans adPlans2, int n8) {
        List list3 = list2;
        AdPlans adPlans3 = adPlans2;
        Intrinsics.h(list2, "biddingPlan");
        Intrinsics.h(adPlans2, "adPlans");
        Object object = l.j;
        Object object2 = this.getSceneId();
        l l8 = ((l$a)object).b((String)object2);
        if (l8 != null) {
            object = this.getSceneId();
            l8.d((String)object);
        }
        if ((object = l8 != null ? l8.g() : null) != null) {
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
            boolean bl = this.u0(adPlans3);
            if (bl) {
                object = ((AdditionalInfo)object).getEcpm();
                adPlans3.setBidEcpmCent((Double)object);
            }
            object2 = adPlans2.getBidEcpmCent();
            String string2 = this.getSceneId();
            Boolean bl2 = Boolean.FALSE;
            int n9 = 1592;
            Object var14_15 = null;
            int n10 = 103;
            object = biddingIntermediateMaterialBean;
            adPlans3 = adPlans2;
            int n11 = n9;
            biddingIntermediateMaterialBean = new BiddingIntermediateMaterialBean((Double)object2, adPlans2, null, null, null, null, l8, bl2, string2, null, null, n10, n9, null);
            list3.add(biddingIntermediateMaterialBean);
        } else {
            int n12 = 4;
            int n13 = 6;
            String string3 = "addHiSavanaProvider() --> \u63d2\u5c4f\u5e7f\u544a\u540c\u6b65\u83b7\u53d6\u5931\u8d25 --> additionalInfo == null";
            boolean bl = false;
            BiddingInterstitialManager biddingInterstitialManager = this;
            b$a.c(this, n13, string3, null, false, n12, null);
        }
    }

    public int a0() {
        return 4;
    }

    public String getLogTag() {
        return "ad_int";
    }

    public AbsBiddingBuyOutGemini h0() {
        return this.v;
    }

    public boolean r0() {
        boolean bl;
        Object object = l.j;
        String string2 = this.getSceneId();
        if ((object = ((l$a)object).b(string2)) != null && (object = ((AbsBiddingInterceptHiSavanaAdManager)object).j()) != null) {
            bl = (Boolean)object;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public void x0(String object) {
        object = l.j;
        String string2 = this.getSceneId();
        if ((object = ((l$a)object).b(string2)) != null) {
            ((AbsBiddingInterceptHiSavanaAdManager)object).p(this);
        }
        if (object != null) {
            ((AbsBiddingInterceptHiSavanaAdManager)object).b();
        }
    }
}

