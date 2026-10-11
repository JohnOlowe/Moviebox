package com.transsion.ad.bidding.nativead;

import android.view.View;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.mediation.ad.TAdNativeView;
import com.transsion.ad.bidding.banner.BiddingHiSavanaBannerProvider;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.strategy.d;
import com.transsion.ad.view.native_ad.BiddingBuyOutNativeView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class BiddingNativeManager extends AbsAdBidding {

    /* renamed from: y  reason: collision with root package name */
    public static final Companion f51374y = new Companion((DefaultConstructorMarker) null);

    /* renamed from: v  reason: collision with root package name */
    private Set f51375v = new LinkedHashSet();

    /* renamed from: w  reason: collision with root package name */
    private Set f51376w = new LinkedHashSet();

    /* renamed from: x  reason: collision with root package name */
    private List f51377x = new ArrayList();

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
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new BiddingNativeManager$Companion$preload$1(str, map, (Continuation<? super BiddingNativeManager$Companion$preload$1>) null), 3, (Object) null);
        }

        private Companion() {
        }
    }

    public void S(List list, AdPlans adPlans, int i11) {
        TAdNativeInfo tAdNativeInfo;
        List list2 = list;
        AdPlans adPlans2 = adPlans;
        Intrinsics.h(list2, "biddingPlan");
        Intrinsics.h(adPlans2, "adPlans");
        BiddingHiSavanaNativeProvider b11 = BiddingHiSavanaNativeProvider.f51341j.b(getSceneId());
        if (b11 != null) {
            b11.j(getSceneId());
        }
        if (b11 != null) {
            tAdNativeInfo = b11.k();
        } else {
            tAdNativeInfo = null;
        }
        TAdNativeInfo tAdNativeInfo2 = tAdNativeInfo;
        if (d.f51589a.d(g0()) && tAdNativeInfo2 != null && tAdNativeInfo2.isMatchVulgarBrand()) {
            tAdNativeInfo2.release();
        } else if (tAdNativeInfo2 != null) {
            if (u0(adPlans2)) {
                adPlans2.setBidEcpmCent(Double.valueOf(tAdNativeInfo2.getEcpmPrice()));
            }
            AdPlans adPlans3 = adPlans;
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = r1;
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = new BiddingIntermediateMaterialBean(adPlans.getBidEcpmCent(), adPlans3, tAdNativeInfo2, (TaNativeInfo) null, (BiddingHiSavanaBannerProvider) null, (View) null, (AbsBiddingInterceptHiSavanaAdManager) null, Boolean.FALSE, getSceneId(), (String) null, (String) null, 103, 1656, (DefaultConstructorMarker) null);
            list2.add(biddingIntermediateMaterialBean);
        }
    }

    public final void S0(BiddingBuyOutNativeView biddingBuyOutNativeView) {
        this.f51376w.add(biddingBuyOutNativeView);
    }

    public final void T0(TAdNativeView tAdNativeView) {
        this.f51375v.add(tAdNativeView);
    }

    public final boolean U0() {
        AdPlans adPlans;
        AdPlanSourceManager adPlanSourceManager = AdPlanSourceManager.f51524a;
        BiddingIntermediateMaterialBean n02 = n0();
        if (n02 != null) {
            adPlans = n02.getPlans();
        } else {
            adPlans = null;
        }
        return adPlanSourceManager.e(adPlans);
    }

    public void V() {
        TAdNativeInfo nativeInfo;
        BiddingHiSavanaNativeProvider b11 = BiddingHiSavanaNativeProvider.f51341j.b(getSceneId());
        if (b11 != null) {
            b11.x(this);
        }
        BiddingIntermediateMaterialBean n02 = n0();
        if (!(n02 == null || (nativeInfo = n02.getNativeInfo()) == null)) {
            nativeInfo.release();
        }
        for (BiddingIntermediateMaterialBean nativeInfo2 : this.f51377x) {
            TAdNativeInfo nativeInfo3 = nativeInfo2.getNativeInfo();
            if (nativeInfo3 != null) {
                nativeInfo3.release();
            }
        }
        for (BiddingBuyOutNativeView biddingBuyOutNativeView : this.f51376w) {
            if (biddingBuyOutNativeView != null) {
                biddingBuyOutNativeView.destroy();
            }
        }
        this.f51376w.clear();
        for (TAdNativeView tAdNativeView : this.f51375v) {
            if (tAdNativeView != null) {
                tAdNativeView.release();
            }
        }
        this.f51375v.clear();
        super.V();
    }

    public final boolean V0() {
        if (n0() != null) {
            return true;
        }
        return false;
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

    public void k(List list) {
        super.k(list);
        for (BiddingIntermediateMaterialBean nativeInfo : this.f51377x) {
            TAdNativeInfo nativeInfo2 = nativeInfo.getNativeInfo();
            if (nativeInfo2 != null) {
                nativeInfo2.release();
            }
        }
        this.f51377x.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f51377x.add((BiddingIntermediateMaterialBean) it.next());
            }
        }
    }

    public boolean r0() {
        BiddingHiSavanaNativeProvider b11 = BiddingHiSavanaNativeProvider.f51341j.b(getSceneId());
        if (b11 != null) {
            return b11.o();
        }
        return false;
    }

    public void x0(String str) {
        BiddingHiSavanaNativeProvider b11 = BiddingHiSavanaNativeProvider.f51341j.b(getSceneId());
        if (b11 != null) {
            b11.g(this);
        }
        if (b11 != null) {
            b11.i("addHiSavanaLoad()");
        }
    }
}
