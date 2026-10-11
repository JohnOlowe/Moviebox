/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.cloud.hisavana.sdk.api.listener.d;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.cloud.hisavana.sdk.data.bean.response.AdsDTO;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import com.transsion.ad.ps.model.RecommendInfo;
import kotlin.jvm.internal.Intrinsics;
import ri.c;

public final class BiddingSspNativeManager$a
extends d {
    final /* synthetic */ BiddingSspNativeManager b;

    BiddingSspNativeManager$a(BiddingSspNativeManager biddingSspNativeManager) {
        this.b = biddingSspNativeManager;
    }

    public void onNativeAdClick(TaNativeInfo taNativeInfo) {
        Object object;
        String string2;
        String string3;
        Object object2;
        Object object3;
        BiddingSspNativeManager$a biddingSspNativeManager$a;
        block5: {
            boolean bl;
            block4: {
                boolean bl2;
                biddingSspNativeManager$a = this;
                super.onNativeAdClick(taNativeInfo);
                object3 = ((Iterable)BiddingSspNativeManager.S0(this.b)).iterator();
                do {
                    bl = object3.hasNext();
                    string2 = null;
                    if (!bl) break block4;
                    object2 = object = object3.next();
                    object2 = ((BiddingIntermediateMaterialBean)object).getSspNativeInfo();
                    if (object2 != null) {
                        object2 = ((TaNativeInfo)object2).getUuid();
                        continue;
                    }
                    bl2 = false;
                    object2 = null;
                } while (!(bl2 = Intrinsics.c(object2, string3 = taNativeInfo != null ? taNativeInfo.getUuid() : null)));
                break block5;
            }
            bl = false;
            object = null;
        }
        object = (BiddingIntermediateMaterialBean)object;
        if (object != null) {
            object2 = c.a;
            string3 = BiddingSspNativeManager.U0(biddingSspNativeManager$a.b);
            String string4 = biddingSspNativeManager$a.b.getSceneId();
            object3 = ((BiddingIntermediateMaterialBean)object).getPlans();
            Object object4 = object3 != null ? (object3 = ((AdPlans)object3).getId()) : null;
            object3 = null;
            Integer n8 = 0;
            Object object5 = taNativeInfo != null && (object3 = taNativeInfo.getAdItem()) != null ? (object3 = ((AdsDTO)object3).getCodeSeatId()) : null;
            int n9 = biddingSspNativeManager$a.b.a0();
            object3 = AdPlanUtil.a;
            AdPlans adPlans2 = ((BiddingIntermediateMaterialBean)object).getPlans();
            RecommendInfo recommendInfo = ((AdPlanUtil)object3).c(adPlans2);
            Double d9 = ((BiddingIntermediateMaterialBean)object).getEcpm();
            String string5 = BiddingSspNativeManager.T0(biddingSspNativeManager$a.b);
            object3 = ((BiddingIntermediateMaterialBean)object).getPlans();
            if (object3 != null) {
                string2 = ((AdPlans)object3).getAdSource();
            }
            int n10 = 128;
            adPlans2 = null;
            c.b((c)object2, string3, string4, (String)object4, n8, (String)object5, n9, false, null, recommendInfo, d9, null, string5, string2, n10, null);
            object3 = biddingSspNativeManager$a.b;
            ((AbsAdBidding)object3).l((BiddingIntermediateMaterialBean)object);
        }
    }

    public void onNativeAdShow(TaNativeInfo taNativeInfo) {
        Object object;
        String string2;
        String string3;
        Object object2;
        Object object3;
        BiddingSspNativeManager$a biddingSspNativeManager$a;
        block5: {
            boolean bl;
            block4: {
                boolean bl2;
                biddingSspNativeManager$a = this;
                super.onNativeAdShow(taNativeInfo);
                object3 = ((Iterable)BiddingSspNativeManager.S0(this.b)).iterator();
                do {
                    bl = object3.hasNext();
                    string2 = null;
                    if (!bl) break block4;
                    object2 = object = object3.next();
                    object2 = ((BiddingIntermediateMaterialBean)object).getSspNativeInfo();
                    if (object2 != null) {
                        object2 = ((TaNativeInfo)object2).getUuid();
                        continue;
                    }
                    bl2 = false;
                    object2 = null;
                } while (!(bl2 = Intrinsics.c(object2, string3 = taNativeInfo != null ? taNativeInfo.getUuid() : null)));
                break block5;
            }
            bl = false;
            object = null;
        }
        object = (BiddingIntermediateMaterialBean)object;
        if (object != null) {
            object2 = c.a;
            string3 = BiddingSspNativeManager.U0(biddingSspNativeManager$a.b);
            String string4 = biddingSspNativeManager$a.b.getSceneId();
            object3 = ((BiddingIntermediateMaterialBean)object).getPlans();
            Object object4 = object3 != null ? (object3 = ((AdPlans)object3).getId()) : null;
            object3 = null;
            Integer n8 = 0;
            Object object5 = taNativeInfo != null && (object3 = taNativeInfo.getAdItem()) != null ? (object3 = ((AdsDTO)object3).getCodeSeatId()) : null;
            int n9 = biddingSspNativeManager$a.b.a0();
            object3 = AdPlanUtil.a;
            AdPlans adPlans2 = ((BiddingIntermediateMaterialBean)object).getPlans();
            RecommendInfo recommendInfo = ((AdPlanUtil)object3).c(adPlans2);
            Double d9 = ((BiddingIntermediateMaterialBean)object).getEcpm();
            String string5 = BiddingSspNativeManager.T0(biddingSspNativeManager$a.b);
            object3 = ((BiddingIntermediateMaterialBean)object).getPlans();
            if (object3 != null) {
                string2 = ((AdPlans)object3).getAdSource();
            }
            int n10 = 128;
            adPlans2 = null;
            c.h((c)object2, string3, string4, (String)object4, n8, (String)object5, n9, false, null, recommendInfo, d9, null, string5, string2, n10, null);
            object3 = biddingSspNativeManager$a.b;
            ((AbsAdBidding)object3).n((BiddingIntermediateMaterialBean)object);
        }
    }
}

