/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.cloud.hisavana.sdk.api.view.TNativeView;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini;
import com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider;
import com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider$a;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager$Companion;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager$a;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum;
import com.transsion.ad.scene.a;
import com.transsion.ad.strategy.d;
import com.transsion.ad.view.native_ad.BiddingBuyOutNativeView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

public final class BiddingSspNativeManager
extends AbsAdBidding {
    public static final BiddingSspNativeManager$Companion A;
    private List v;
    private Set w;
    private Set x;
    private boolean y;
    private final BiddingSspNativeManager$a z;

    static {
        BiddingSspNativeManager$Companion biddingSspNativeManager$Companion;
        A = biddingSspNativeManager$Companion = new BiddingSspNativeManager$Companion(null);
    }

    public BiddingSspNativeManager() {
        Object object = new ArrayList();
        this.v = object;
        this.w = object;
        super();
        this.x = object;
        this.z = object = new BiddingSspNativeManager$a(this);
    }

    public static final /* synthetic */ List S0(BiddingSspNativeManager biddingSspNativeManager) {
        return biddingSspNativeManager.v;
    }

    public static final /* synthetic */ String T0(BiddingSspNativeManager biddingSspNativeManager) {
        return biddingSspNativeManager.o0();
    }

    public static final /* synthetic */ String U0(BiddingSspNativeManager biddingSspNativeManager) {
        return biddingSspNativeManager.p0();
    }

    /*
     * Enabled aggressive block sorting
     */
    public void S(List list2, AdPlans adPlans2, int n8) {
        boolean bl;
        BiddingSspNativeManager biddingSspNativeManager = this;
        Object object = list2;
        AdPlans adPlans3 = adPlans2;
        Intrinsics.h(list2, "biddingPlan");
        Intrinsics.h(adPlans2, "adPlans");
        Object object2 = BiddingHiSspNativeProvider.h;
        Object object3 = this.getSceneId();
        object2 = ((BiddingHiSspNativeProvider$a)object2).b((String)object3);
        object3 = a.a;
        Object object4 = this.getSceneId();
        int n9 = ((a)object3).g((String)object4);
        if (object2 != null) {
            boolean bl2 = this.y;
            object2 = ((BiddingHiSspNativeProvider)object2).i(n9, bl2);
        } else {
            bl = false;
            object2 = null;
        }
        Object object5 = object2;
        if (object2 != null) {
            object2 = (Iterable)object2;
            Iterator iterator = object2.iterator();
            while (bl = iterator.hasNext()) {
                Object object6 = object2 = iterator.next();
                object6 = (TaNativeInfo)object2;
                bl = biddingSspNativeManager.u0(adPlans3);
                if (bl) {
                    double d9 = ((TaNativeInfo)object6).getBidPrice();
                    object2 = d9;
                    adPlans3.setBidEcpmCent((Double)object2);
                }
                if (!(bl = ((d)(object2 = d.a)).d((Map)(object3 = this.g0()))) || !(bl = ((TaNativeInfo)object6).isMatchVulgarBrand())) {
                    BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
                    object3 = adPlans2.getBidEcpmCent();
                    String string2 = this.getSceneId();
                    Boolean bl3 = Boolean.FALSE;
                    int n10 = 103;
                    object2 = biddingIntermediateMaterialBean;
                    object4 = adPlans2;
                    int n11 = 1652;
                    biddingIntermediateMaterialBean = new BiddingIntermediateMaterialBean((Double)object3, adPlans2, null, (TaNativeInfo)object6, null, null, null, bl3, string2, null, null, n10, n11, null);
                    object.add(biddingIntermediateMaterialBean);
                }
                adPlans3 = adPlans2;
            }
        }
        biddingSspNativeManager.v.clear();
        object2 = biddingSspNativeManager.v;
        object = (Collection)object;
        object2.addAll(object);
        if (object5 != null) {
            object5 = (Collection)object5;
            boolean bl4 = object5.isEmpty();
            bl = true;
            if ((bl4 ^= bl) == bl) {
                object = BiddingHiSspNativeProvider.h;
                object2 = this.getSceneId();
                if ((object = ((BiddingHiSspNativeProvider$a)object).b((String)object2)) != null) {
                    object2 = biddingSspNativeManager.z;
                    ((BiddingHiSspNativeProvider)object).h((com.cloud.hisavana.sdk.api.listener.d)object2);
                }
            }
        }
    }

    public void V() {
        boolean bl;
        super.V();
        Iterator iterator = BiddingHiSspNativeProvider.h;
        Object object = this.getSceneId();
        iterator = ((BiddingHiSspNativeProvider$a)((Object)iterator)).b((String)object);
        if (iterator != null) {
            object = this.z;
            ((BiddingHiSspNativeProvider)((Object)iterator)).r((com.cloud.hisavana.sdk.api.listener.d)object);
        }
        iterator = ((Iterable)this.w).iterator();
        while (bl = iterator.hasNext()) {
            object = (TNativeView)iterator.next();
            if (object == null) continue;
            ((TNativeView)object).destroy();
        }
        this.w.clear();
        iterator = ((Iterable)this.x).iterator();
        while (bl = iterator.hasNext()) {
            object = (BiddingBuyOutNativeView)iterator.next();
            if (object == null) continue;
            ((AbsBiddingBuyOutView)object).destroy();
        }
        this.x.clear();
        iterator = ((Iterable)this.v).iterator();
        while (bl = iterator.hasNext()) {
            object = ((BiddingIntermediateMaterialBean)iterator.next()).getSspNativeInfo();
            if (object == null) continue;
            ((TaNativeInfo)object).destroy();
        }
    }

    public final void V0(BiddingBuyOutNativeView biddingBuyOutNativeView) {
        this.x.add(biddingBuyOutNativeView);
    }

    public final void W0(TNativeView tNativeView) {
        this.w.add(tNativeView);
    }

    public final void X0(boolean bl) {
        this.y = bl;
    }

    public int a0() {
        return 2;
    }

    public Object b0(Continuation continuation) {
        AdPlansStorageManager adPlansStorageManager = AdPlansStorageManager.a;
        String string2 = this.getSceneId();
        Map map2 = this.g0();
        String string3 = this.getLogTag();
        AdPlanSourceManager$AdPlanEnum[] adPlanSourceManager$AdPlanEnumArray = new AdPlanSourceManager$AdPlanEnum[]{};
        return adPlansStorageManager.h(string2, map2, string3, adPlanSourceManager$AdPlanEnumArray, continuation);
    }

    public String getLogTag() {
        return "ad_n";
    }

    public AbsBiddingBuyOutGemini h0() {
        return null;
    }

    public boolean r0() {
        return false;
    }

    public void x0(String object) {
        object = BiddingHiSspNativeProvider.h;
        String string2 = this.getSceneId();
        if ((object = ((BiddingHiSspNativeProvider$a)object).b(string2)) != null) {
            ((BiddingHiSspNativeProvider)object).n();
        }
    }
}

