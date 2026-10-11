/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.video;

import com.hisavana.common.bean.AdditionalInfo;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini;
import com.transsion.ad.bidding.video.BiddingVideoManager$Companion;
import com.transsion.ad.bidding.video.q;
import com.transsion.ad.bidding.video.q$a;
import com.transsion.ad.monopoly.model.AdPlans;
import ei.c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import oi.b$a;

public final class BiddingVideoManager
extends AbsAdBidding {
    public static final BiddingVideoManager$Companion w;
    private final c v;

    static {
        BiddingVideoManager$Companion biddingVideoManager$Companion;
        w = biddingVideoManager$Companion = new BiddingVideoManager$Companion(null);
    }

    public BiddingVideoManager() {
        c c9;
        this.v = c9 = new c();
    }

    public void S(List list2, AdPlans adPlans2, int n8) {
        List list3 = list2;
        AdPlans adPlans3 = adPlans2;
        Intrinsics.h(list2, "biddingPlan");
        Intrinsics.h(adPlans2, "adPlans");
        Object object = q.j;
        Object object2 = this.getSceneId();
        q q8 = ((q$a)object).b((String)object2);
        if (q8 != null) {
            object = this.getSceneId();
            q8.d((String)object);
        }
        if ((object = q8 != null ? q8.g() : null) != null) {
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
            biddingIntermediateMaterialBean = new BiddingIntermediateMaterialBean((Double)object2, adPlans2, null, null, null, null, q8, bl2, string2, null, null, n10, n9, null);
            list3.add(biddingIntermediateMaterialBean);
        } else {
            int n12 = 4;
            int n13 = 6;
            String string3 = "addHiSavanaProvider() --> \u6fc0\u52b1\u89c6\u9891\u5e7f\u544a\u540c\u6b65\u83b7\u53d6\u5931\u8d25 --> additionalInfo == null";
            boolean bl = false;
            BiddingVideoManager biddingVideoManager = this;
            b$a.c(this, n13, string3, null, false, n12, null);
        }
    }

    public int a0() {
        return 3;
    }

    public String getLogTag() {
        return "ad_v";
    }

    public AbsBiddingBuyOutGemini h0() {
        return this.v;
    }

    public boolean r0() {
        boolean bl;
        Object object = q.j;
        String string2 = this.getSceneId();
        if ((object = ((q$a)object).b(string2)) != null && (object = ((AbsBiddingInterceptHiSavanaAdManager)object).j()) != null) {
            bl = (Boolean)object;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public void x0(String object) {
        object = q.j;
        String string2 = this.getSceneId();
        if ((object = ((q$a)object).b(string2)) != null) {
            ((AbsBiddingInterceptHiSavanaAdManager)object).p(this);
        }
        if (object != null) {
            ((AbsBiddingInterceptHiSavanaAdManager)object).b();
        }
    }
}

