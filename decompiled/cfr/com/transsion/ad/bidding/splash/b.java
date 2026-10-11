/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.splash;

import android.os.Handler;
import com.hisavana.common.bean.AdditionalInfo;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini;
import com.transsion.ad.bidding.splash.a;
import com.transsion.ad.bidding.splash.a$a;
import com.transsion.ad.monopoly.model.AdPlans;
import gi.e;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import oi.b$a;

public final class b
extends AbsAdBidding {
    private final ei.b v;

    public b() {
        ei.b b9;
        this.v = b9 = new ei.b();
    }

    public static /* synthetic */ void S0(b b9) {
        b.T0(b9);
    }

    private static final void T0(b b9) {
        b9.V();
    }

    public void S(List list2, AdPlans adPlans2, int n8) {
        List list3 = list2;
        AdPlans adPlans3 = adPlans2;
        Intrinsics.h(list2, "biddingPlan");
        Intrinsics.h(adPlans2, "adPlans");
        Object object = a.n;
        Object object2 = this.getSceneId();
        a a9 = ((a$a)object).a((String)object2);
        if (a9 != null) {
            object = this.getSceneId();
            a9.d((String)object);
        }
        if ((object = a9 != null ? a9.g() : null) != null) {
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
            biddingIntermediateMaterialBean = new BiddingIntermediateMaterialBean((Double)object2, adPlans2, null, null, null, null, a9, bl2, string2, null, null, n10, n9, null);
            list3.add(biddingIntermediateMaterialBean);
        } else {
            int n12 = 4;
            int n13 = 6;
            String string3 = "addHiSavanaProvider() --> \u5f00\u5c4f\u5e7f\u544a\u540c\u6b65\u83b7\u53d6\u5931\u8d25 --> additionalInfo == null";
            boolean bl = false;
            b b9 = this;
            b$a.c(this, n13, string3, null, false, n12, null);
        }
    }

    public int a0() {
        return 5;
    }

    public String getLogTag() {
        return "ad_s";
    }

    public AbsBiddingBuyOutGemini h0() {
        return this.v;
    }

    public void m(BiddingIntermediateMaterialBean object) {
        super.m((BiddingIntermediateMaterialBean)object);
        object = this.k0();
        e e9 = new e(this);
        ((Handler)object).post(e9);
    }

    public boolean r0() {
        return false;
    }

    public void x0(String object) {
        object = a.n;
        String string2 = this.getSceneId();
        if ((object = ((a$a)object).a(string2)) != null) {
            ((AbsBiddingInterceptHiSavanaAdManager)object).p(this);
        }
        if (object != null) {
            ((AbsBiddingInterceptHiSavanaAdManager)object).l();
        }
    }
}

