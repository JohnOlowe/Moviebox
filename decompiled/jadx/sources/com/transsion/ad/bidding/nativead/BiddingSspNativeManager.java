package com.transsion.ad.bidding.nativead;

import android.view.View;
import com.cloud.hisavana.sdk.api.listener.d;
import com.cloud.hisavana.sdk.api.view.TNativeView;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.cloud.hisavana.sdk.data.bean.response.AdsDTO;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.bidding.banner.BiddingHiSavanaBannerProvider;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import com.transsion.ad.ps.model.RecommendInfo;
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
import ri.c;

/* compiled from: source */
public final class BiddingSspNativeManager extends AbsAdBidding {
    public static final Companion A = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public List f51378v = new ArrayList();

    /* renamed from: w  reason: collision with root package name */
    private Set f51379w = new LinkedHashSet();

    /* renamed from: x  reason: collision with root package name */
    private Set f51380x = new LinkedHashSet();

    /* renamed from: y  reason: collision with root package name */
    private boolean f51381y;

    /* renamed from: z  reason: collision with root package name */
    private final a f51382z = new a(this);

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
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new BiddingSspNativeManager$Companion$preload$1(str, map, (Continuation<? super BiddingSspNativeManager$Companion$preload$1>) null), 3, (Object) null);
        }

        private Companion() {
        }
    }

    /* compiled from: source */
    public static final class a extends d {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BiddingSspNativeManager f51383b;

        a(BiddingSspNativeManager biddingSspNativeManager) {
            this.f51383b = biddingSspNativeManager;
        }

        public void onNativeAdClick(TaNativeInfo taNativeInfo) {
            String str;
            Object obj;
            String str2;
            String str3;
            AdsDTO adItem;
            String str4;
            String str5;
            super.onNativeAdClick(taNativeInfo);
            Iterator it = this.f51383b.f51378v.iterator();
            while (true) {
                str = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                TaNativeInfo sspNativeInfo = ((BiddingIntermediateMaterialBean) obj).getSspNativeInfo();
                if (sspNativeInfo != null) {
                    str4 = sspNativeInfo.getUuid();
                } else {
                    str4 = null;
                }
                if (taNativeInfo != null) {
                    str5 = taNativeInfo.getUuid();
                } else {
                    str5 = null;
                }
                if (Intrinsics.c(str4, str5)) {
                    break;
                }
            }
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = (BiddingIntermediateMaterialBean) obj;
            if (biddingIntermediateMaterialBean != null) {
                c cVar = c.f63032a;
                String U0 = this.f51383b.p0();
                String sceneId = this.f51383b.getSceneId();
                AdPlans plans = biddingIntermediateMaterialBean.getPlans();
                if (plans != null) {
                    str2 = plans.getId();
                } else {
                    str2 = null;
                }
                if (taNativeInfo == null || (adItem = taNativeInfo.getAdItem()) == null) {
                    str3 = null;
                } else {
                    str3 = adItem.getCodeSeatId();
                }
                int a02 = this.f51383b.a0();
                RecommendInfo c11 = AdPlanUtil.f51525a.c(biddingIntermediateMaterialBean.getPlans());
                Double ecpm = biddingIntermediateMaterialBean.getEcpm();
                String T0 = this.f51383b.o0();
                AdPlans plans2 = biddingIntermediateMaterialBean.getPlans();
                if (plans2 != null) {
                    str = plans2.getAdSource();
                }
                c.b(cVar, U0, sceneId, str2, 0, str3, a02, false, (Map) null, c11, ecpm, (Long) null, T0, str, 128, (Object) null);
                this.f51383b.l(biddingIntermediateMaterialBean);
            }
        }

        public void onNativeAdShow(TaNativeInfo taNativeInfo) {
            String str;
            Object obj;
            String str2;
            String str3;
            AdsDTO adItem;
            String str4;
            String str5;
            super.onNativeAdShow(taNativeInfo);
            Iterator it = this.f51383b.f51378v.iterator();
            while (true) {
                str = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                TaNativeInfo sspNativeInfo = ((BiddingIntermediateMaterialBean) obj).getSspNativeInfo();
                if (sspNativeInfo != null) {
                    str4 = sspNativeInfo.getUuid();
                } else {
                    str4 = null;
                }
                if (taNativeInfo != null) {
                    str5 = taNativeInfo.getUuid();
                } else {
                    str5 = null;
                }
                if (Intrinsics.c(str4, str5)) {
                    break;
                }
            }
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = (BiddingIntermediateMaterialBean) obj;
            if (biddingIntermediateMaterialBean != null) {
                c cVar = c.f63032a;
                String U0 = this.f51383b.p0();
                String sceneId = this.f51383b.getSceneId();
                AdPlans plans = biddingIntermediateMaterialBean.getPlans();
                if (plans != null) {
                    str2 = plans.getId();
                } else {
                    str2 = null;
                }
                if (taNativeInfo == null || (adItem = taNativeInfo.getAdItem()) == null) {
                    str3 = null;
                } else {
                    str3 = adItem.getCodeSeatId();
                }
                int a02 = this.f51383b.a0();
                RecommendInfo c11 = AdPlanUtil.f51525a.c(biddingIntermediateMaterialBean.getPlans());
                Double ecpm = biddingIntermediateMaterialBean.getEcpm();
                String T0 = this.f51383b.o0();
                AdPlans plans2 = biddingIntermediateMaterialBean.getPlans();
                if (plans2 != null) {
                    str = plans2.getAdSource();
                }
                c.h(cVar, U0, sceneId, str2, 0, str3, a02, false, (Map) null, c11, ecpm, (Long) null, T0, str, 128, (Object) null);
                this.f51383b.n(biddingIntermediateMaterialBean);
            }
        }
    }

    public void S(List list, AdPlans adPlans, int i11) {
        List list2;
        BiddingHiSspNativeProvider b11;
        List list3 = list;
        AdPlans adPlans2 = adPlans;
        Intrinsics.h(list3, "biddingPlan");
        Intrinsics.h(adPlans2, "adPlans");
        BiddingHiSspNativeProvider b12 = BiddingHiSspNativeProvider.f51349h.b(getSceneId());
        int g11 = com.transsion.ad.scene.a.f51559a.g(getSceneId());
        if (b12 != null) {
            list2 = b12.i(g11, this.f51381y);
        } else {
            list2 = null;
        }
        List<TaNativeInfo> list4 = list2;
        if (list4 != null) {
            for (TaNativeInfo taNativeInfo : list4) {
                if (u0(adPlans2)) {
                    adPlans2.setBidEcpmCent(Double.valueOf(taNativeInfo.getBidPrice()));
                }
                if (!com.transsion.ad.strategy.d.f51589a.d(g0()) || !taNativeInfo.isMatchVulgarBrand()) {
                    AdPlans adPlans3 = adPlans;
                    BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = r2;
                    BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = new BiddingIntermediateMaterialBean(adPlans.getBidEcpmCent(), adPlans3, (TAdNativeInfo) null, taNativeInfo, (BiddingHiSavanaBannerProvider) null, (View) null, (AbsBiddingInterceptHiSavanaAdManager) null, Boolean.FALSE, getSceneId(), (String) null, (String) null, 103, 1652, (DefaultConstructorMarker) null);
                    list3.add(biddingIntermediateMaterialBean);
                }
                adPlans2 = adPlans;
            }
        }
        this.f51378v.clear();
        this.f51378v.addAll(list3);
        if (list4 != null && (!list4.isEmpty()) && (b11 = BiddingHiSspNativeProvider.f51349h.b(getSceneId())) != null) {
            b11.h(this.f51382z);
        }
    }

    public void V() {
        super.V();
        BiddingHiSspNativeProvider b11 = BiddingHiSspNativeProvider.f51349h.b(getSceneId());
        if (b11 != null) {
            b11.r(this.f51382z);
        }
        for (TNativeView tNativeView : this.f51379w) {
            if (tNativeView != null) {
                tNativeView.destroy();
            }
        }
        this.f51379w.clear();
        for (BiddingBuyOutNativeView biddingBuyOutNativeView : this.f51380x) {
            if (biddingBuyOutNativeView != null) {
                biddingBuyOutNativeView.destroy();
            }
        }
        this.f51380x.clear();
        for (BiddingIntermediateMaterialBean sspNativeInfo : this.f51378v) {
            TaNativeInfo sspNativeInfo2 = sspNativeInfo.getSspNativeInfo();
            if (sspNativeInfo2 != null) {
                sspNativeInfo2.destroy();
            }
        }
    }

    public final void V0(BiddingBuyOutNativeView biddingBuyOutNativeView) {
        this.f51380x.add(biddingBuyOutNativeView);
    }

    public final void W0(TNativeView tNativeView) {
        this.f51379w.add(tNativeView);
    }

    public final void X0(boolean z10) {
        this.f51381y = z10;
    }

    public int a0() {
        return 2;
    }

    public Object b0(Continuation continuation) {
        return AdPlansStorageManager.f51511a.h(getSceneId(), g0(), getLogTag(), new AdPlanSourceManager.AdPlanEnum[0], continuation);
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

    public void x0(String str) {
        BiddingHiSspNativeProvider b11 = BiddingHiSspNativeProvider.f51349h.b(getSceneId());
        if (b11 != null) {
            b11.n();
        }
    }
}
