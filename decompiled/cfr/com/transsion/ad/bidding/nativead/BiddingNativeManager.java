/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import android.os.Parcelable;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.mediation.ad.TAdNativeView;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini;
import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider;
import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$a;
import com.transsion.ad.bidding.nativead.BiddingNativeManager$Companion;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.strategy.d;
import com.transsion.ad.view.native_ad.BiddingBuyOutNativeView;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

public final class BiddingNativeManager
extends AbsAdBidding {
    public static final BiddingNativeManager$Companion y;
    private Set v;
    private Set w;
    private List x;

    static {
        BiddingNativeManager$Companion biddingNativeManager$Companion;
        y = biddingNativeManager$Companion = new BiddingNativeManager$Companion(null);
    }

    public BiddingNativeManager() {
        AbstractCollection abstractCollection;
        this.v = abstractCollection = new AbstractCollection();
        this.w = abstractCollection = new AbstractCollection();
        this.x = abstractCollection;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void S(List list2, AdPlans adPlans2, int n8) {
        boolean bl;
        boolean bl2;
        List list3 = list2;
        AdPlans adPlans3 = adPlans2;
        Intrinsics.h(list2, "biddingPlan");
        Intrinsics.h(adPlans2, "adPlans");
        Object object = BiddingHiSavanaNativeProvider.j;
        Object object2 = this.getSceneId();
        object = ((BiddingHiSavanaNativeProvider$a)object).b((String)object2);
        if (object != null) {
            object2 = this.getSceneId();
            ((BiddingHiSavanaNativeProvider)object).j((String)object2);
        }
        if (object != null) {
            object = ((BiddingHiSavanaNativeProvider)object).k();
        } else {
            bl2 = false;
            object = null;
        }
        Object object3 = object;
        object = d.a;
        object2 = this.g0();
        bl2 = ((d)object).d((Map)object2);
        if (bl2 && object3 != null && (bl2 = object3.isMatchVulgarBrand()) == (bl = true)) {
            ((TAdNativeInfo)object3).release();
            return;
        }
        if (object3 != null) {
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
            bl2 = this.u0(adPlans3);
            if (bl2) {
                double d9 = object3.getEcpmPrice();
                object = d9;
                adPlans3.setBidEcpmCent((Double)object);
            }
            object2 = adPlans2.getBidEcpmCent();
            String string2 = this.getSceneId();
            Boolean bl3 = Boolean.FALSE;
            int n9 = 1656;
            int n10 = 103;
            object = biddingIntermediateMaterialBean;
            adPlans3 = adPlans2;
            biddingIntermediateMaterialBean = new BiddingIntermediateMaterialBean((Double)object2, adPlans2, (TAdNativeInfo)object3, null, null, null, null, bl3, string2, null, null, n10, n9, null);
            list3.add(biddingIntermediateMaterialBean);
        }
    }

    public final void S0(BiddingBuyOutNativeView biddingBuyOutNativeView) {
        this.w.add(biddingBuyOutNativeView);
    }

    public final void T0(TAdNativeView tAdNativeView) {
        this.v.add(tAdNativeView);
    }

    public final boolean U0() {
        AdPlanSourceManager adPlanSourceManager = AdPlanSourceManager.a;
        Parcelable parcelable = this.n0();
        parcelable = parcelable != null ? parcelable.getPlans() : null;
        return adPlanSourceManager.e((AdPlans)parcelable);
    }

    public void V() {
        boolean bl;
        Iterator iterator = BiddingHiSavanaNativeProvider.j;
        Object object = this.getSceneId();
        if ((iterator = ((BiddingHiSavanaNativeProvider$a)((Object)iterator)).b((String)object)) != null) {
            ((BiddingHiSavanaNativeProvider)((Object)iterator)).x(this);
        }
        if ((iterator = this.n0()) != null && (iterator = ((BiddingIntermediateMaterialBean)((Object)iterator)).getNativeInfo()) != null) {
            ((TAdNativeInfo)((Object)iterator)).release();
        }
        iterator = ((Iterable)this.x).iterator();
        while (bl = iterator.hasNext()) {
            object = ((BiddingIntermediateMaterialBean)iterator.next()).getNativeInfo();
            if (object == null) continue;
            ((TAdNativeInfo)object).release();
        }
        iterator = ((Iterable)this.w).iterator();
        while (bl = iterator.hasNext()) {
            object = (BiddingBuyOutNativeView)iterator.next();
            if (object == null) continue;
            ((AbsBiddingBuyOutView)object).destroy();
        }
        this.w.clear();
        iterator = ((Iterable)this.v).iterator();
        while (bl = iterator.hasNext()) {
            object = (TAdNativeView)iterator.next();
            if (object == null) continue;
            ((TAdNativeView)object).release();
        }
        this.v.clear();
        super.V();
    }

    public final boolean V0() {
        boolean bl;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.n0();
        if (biddingIntermediateMaterialBean != null) {
            bl = true;
        } else {
            bl = false;
            biddingIntermediateMaterialBean = null;
        }
        return bl;
    }

    public int a0() {
        return 2;
    }

    public String getLogTag() {
        return "ad_n";
    }

    public AbsBiddingBuyOutGemini h0() {
        return null;
    }

    public void k(List object) {
        Object object2;
        boolean bl;
        super.k((List)object);
        Object object3 = ((Iterable)this.x).iterator();
        while (bl = object3.hasNext()) {
            object2 = ((BiddingIntermediateMaterialBean)object3.next()).getNativeInfo();
            if (object2 == null) continue;
            ((TAdNativeInfo)object2).release();
        }
        object3 = this.x;
        object3.clear();
        if (object != null) {
            boolean bl2;
            object = ((Iterable)object).iterator();
            while (bl2 = object.hasNext()) {
                object3 = (BiddingIntermediateMaterialBean)object.next();
                object2 = this.x;
                object2.add(object3);
            }
        }
    }

    public boolean r0() {
        boolean bl;
        Object object = BiddingHiSavanaNativeProvider.j;
        String string2 = this.getSceneId();
        if ((object = ((BiddingHiSavanaNativeProvider$a)object).b(string2)) != null) {
            bl = ((BiddingHiSavanaNativeProvider)object).o();
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public void x0(String object) {
        object = BiddingHiSavanaNativeProvider.j;
        String string2 = this.getSceneId();
        if ((object = ((BiddingHiSavanaNativeProvider$a)object).b(string2)) != null) {
            ((BiddingHiSavanaNativeProvider)object).g(this);
        }
        if (object != null) {
            string2 = "addHiSavanaLoad()";
            ((BiddingHiSavanaNativeProvider)object).i(string2);
        }
    }
}

