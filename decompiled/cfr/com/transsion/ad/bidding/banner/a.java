/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.banner;

import android.content.Context;
import android.view.View;
import com.hisavana.common.bean.AdditionalInfo;
import com.transsion.ad.bidding.banner.BiddingBuyOutBannerView;
import com.transsion.ad.bidding.banner.BiddingHiSavanaBannerProvider;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini;
import com.transsion.ad.monopoly.model.AdPlans;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import oi.b$a;

public final class a
extends AbsAdBidding {
    private BiddingHiSavanaBannerProvider v;
    private BiddingBuyOutBannerView w;
    private AdditionalInfo x;

    public void S(List list2, AdPlans adPlans2, int n8) {
        a a9 = this;
        List list3 = list2;
        AdPlans adPlans3 = adPlans2;
        Intrinsics.h(list2, "biddingPlan");
        Intrinsics.h(adPlans2, "adPlans");
        Object object = this.x;
        if (object != null) {
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
            boolean bl = this.u0(adPlans2);
            if (bl) {
                object = this.x;
                if (object != null) {
                    object = ((AdditionalInfo)object).getEcpm();
                } else {
                    bl = false;
                    object = null;
                }
                adPlans3.setBidEcpmCent((Double)object);
            }
            Double d9 = adPlans2.getBidEcpmCent();
            BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider = a9.v;
            String string2 = this.getSceneId();
            Boolean bl2 = Boolean.FALSE;
            int n9 = 103;
            object = biddingIntermediateMaterialBean;
            adPlans3 = adPlans2;
            int n10 = 1644;
            biddingIntermediateMaterialBean = new BiddingIntermediateMaterialBean(d9, adPlans2, null, null, biddingHiSavanaBannerProvider, null, null, bl2, string2, null, null, n9, n10, null);
            list3.add(biddingIntermediateMaterialBean);
        }
    }

    public final void S0() {
        BiddingBuyOutBannerView biddingBuyOutBannerView = this.w;
        if (biddingBuyOutBannerView != null) {
            biddingBuyOutBannerView.showAd();
        }
    }

    public boolean U() {
        return true;
    }

    public void V() {
        super.V();
        BiddingBuyOutBannerView biddingBuyOutBannerView = this.w;
        if (biddingBuyOutBannerView != null) {
            biddingBuyOutBannerView.destroy();
        }
        biddingBuyOutBannerView = null;
        this.w = null;
        BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider = this.v;
        if (biddingHiSavanaBannerProvider != null) {
            biddingHiSavanaBannerProvider.b();
        }
        this.v = null;
        this.x = null;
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

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        block11: {
            Object object;
            Object object2;
            block8: {
                block10: {
                    block9: {
                        object2 = null;
                        object = biddingIntermediateMaterialBean != null ? biddingIntermediateMaterialBean.getHiSavanaBannerProvider() : null;
                        if (object != null) break block8;
                        object = this.f0();
                        if (object == null) break block9;
                        int n8 = 2;
                        Object object3 = new BiddingBuyOutBannerView((Context)object, null, n8, null);
                        this.w = object3;
                        ((AbsBiddingBuyOutView)object3).setEcpmObject(biddingIntermediateMaterialBean);
                        object = this.w;
                        if (object != null) {
                            object3 = this.getSceneId();
                            ((AbsBiddingBuyOutView)object).setSceneId((String)object3);
                        }
                        if ((object = this.w) != null) {
                            ((AbsBiddingBuyOutView)object).setListener(this);
                            object2 = Unit.a;
                        }
                        if (object2 != null) break block10;
                    }
                    int n9 = 12;
                    int n10 = 6;
                    String string2 = "getContext() is null";
                    object = this;
                    b$a.c(this, n10, string2, null, false, n9, null);
                }
                if (biddingIntermediateMaterialBean != null) {
                    object2 = this.w;
                    biddingIntermediateMaterialBean.setBannerView((View)object2);
                }
                break block11;
            }
            object = this.v;
            if (object != null) {
                object2 = ((BiddingHiSavanaBannerProvider)object).d();
            }
            biddingIntermediateMaterialBean.setBannerView((View)object2);
        }
        super.j(biddingIntermediateMaterialBean);
    }

    public void onLoadSuccess(AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadSuccess(additionalInfo);
        this.x = additionalInfo;
    }

    public boolean r0() {
        return false;
    }

    public void x0(String object) {
        Object object2;
        object = this.v;
        if (object == null) {
            this.v = object = new BiddingHiSavanaBannerProvider();
            object2 = this.getSceneId();
            ((BiddingHiSavanaBannerProvider)object).m((String)object2);
            object = this.v;
            if (object != null) {
                object2 = this.g0();
                ((BiddingHiSavanaBannerProvider)object).k((Map)object2);
            }
            if ((object = this.v) != null) {
                object2 = this.f0();
                ((BiddingHiSavanaBannerProvider)object).j((Context)object2);
            }
            if ((object = this.v) != null) {
                ((BiddingHiSavanaBannerProvider)object).l(this);
            }
        }
        if ((object = this.v) != null) {
            ((BiddingHiSavanaBannerProvider)object).h();
        }
        if ((object = this.v) != null) {
            object2 = this.getSceneId();
            ((BiddingHiSavanaBannerProvider)object).c((String)object2);
        }
    }
}

