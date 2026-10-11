package com.transsion.ad.bidding.nativead;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.cloud.hisavana.sdk.api.listener.d;
import com.cloud.hisavana.sdk.common.bean.AdActiveInfo;
import com.cloud.hisavana.sdk.common.bean.AdImage;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.cloud.hisavana.sdk.common.constant.TaErrorCode;
import com.transsion.ad.db.pslink.AppInstalledBean;
import com.transsion.ad.hi.HiSavanaAdManager;
import com.transsion.ad.ps.installed.AppInstallManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class BiddingHiSspNativeProvider extends d {

    /* renamed from: h  reason: collision with root package name */
    public static final a f51349h = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static final Lazy f51350i = LazyKt.b(new d());

    /* renamed from: b  reason: collision with root package name */
    private AtomicBoolean f51351b = new AtomicBoolean(false);

    /* renamed from: c  reason: collision with root package name */
    private z6.d f51352c;

    /* renamed from: d  reason: collision with root package name */
    private String f51353d;

    /* renamed from: e  reason: collision with root package name */
    private final ConcurrentLinkedDeque f51354e = new ConcurrentLinkedDeque();

    /* renamed from: f  reason: collision with root package name */
    private final ConcurrentSkipListSet f51355f = new ConcurrentSkipListSet(new c());
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f51356g = 3;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Map a() {
            return (Map) BiddingHiSspNativeProvider.f51350i.getValue();
        }

        public final BiddingHiSspNativeProvider b(String str) {
            String i11 = com.transsion.ad.scene.a.f51559a.i(str);
            if (i11 == null || i11.length() == 0) {
                return null;
            }
            BiddingHiSspNativeProvider biddingHiSspNativeProvider = (BiddingHiSspNativeProvider) a().get(i11);
            if (biddingHiSspNativeProvider != null) {
                return biddingHiSspNativeProvider;
            }
            BiddingHiSspNativeProvider biddingHiSspNativeProvider2 = new BiddingHiSspNativeProvider();
            biddingHiSspNativeProvider2.s(i11);
            a().put(i11, biddingHiSspNativeProvider2);
            return biddingHiSspNativeProvider2;
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public final String j() {
        String simpleName = BiddingHiSspNativeProvider.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final String l() {
        String str = this.f51353d;
        if (str == null) {
            return "";
        }
        return str;
    }

    private final boolean m() {
        boolean z10;
        if (this.f51355f.size() >= this.f51356g) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            oi.a aVar = oi.a.f62864a;
            String j11 = j();
            int size = this.f51355f.size();
            int i11 = this.f51356g;
            oi.a.o(aVar, "ad_n", j11 + " --> isUpperLimit() --- 达到阈值了 --> nativeInfoList.size = " + size + " -- cacheUpperLimit = " + i11, 0, false, 4, (Object) null);
        }
        return z10;
    }

    /* access modifiers changed from: private */
    public static final Map o() {
        return new LinkedHashMap();
    }

    /* access modifiers changed from: private */
    public static final int p(TaNativeInfo taNativeInfo, TaNativeInfo taNativeInfo2) {
        String str;
        boolean c11 = Intrinsics.c(taNativeInfo.getAdCreateId(), taNativeInfo2.getAdCreateId());
        AdImage image = taNativeInfo.getImage();
        String str2 = null;
        if (image != null) {
            str = image.getImgUrl();
        } else {
            str = null;
        }
        AdImage image2 = taNativeInfo2.getImage();
        if (image2 != null) {
            str2 = image2.getImgUrl();
        }
        boolean c12 = Intrinsics.c(str, str2);
        if (c11 || c12) {
            int compare = Double.compare(taNativeInfo2.getBidPrice(), taNativeInfo.getBidPrice());
            if (compare != 0) {
                return compare;
            }
            return 0;
        }
        int compare2 = Double.compare(taNativeInfo2.getBidPrice(), taNativeInfo.getBidPrice());
        if (compare2 != 0) {
            return compare2;
        }
        String adCreateId = taNativeInfo2.getAdCreateId();
        String adCreateId2 = taNativeInfo.getAdCreateId();
        Intrinsics.g(adCreateId2, "getAdCreateId(...)");
        int compareTo = adCreateId.compareTo(adCreateId2);
        if (compareTo != 0) {
            return compareTo;
        }
        String imgUrl = taNativeInfo2.getImage().getImgUrl();
        String imgUrl2 = taNativeInfo.getImage().getImgUrl();
        Intrinsics.g(imgUrl2, "getImgUrl(...)");
        return imgUrl.compareTo(imgUrl2);
    }

    public final void h(d dVar) {
        this.f51354e.add(dVar);
    }

    public final List i(int i11, boolean z10) {
        Object obj;
        ArrayList arrayList;
        if (i11 > this.f51356g) {
            this.f51356g = i11;
        }
        List list = null;
        try {
            Result.Companion companion = Result.Companion;
            Iterator it = this.f51355f.iterator();
            while (it.hasNext()) {
                TaNativeInfo taNativeInfo = (TaNativeInfo) it.next();
                z6.d dVar = this.f51352c;
                if (dVar != null && !dVar.v(taNativeInfo)) {
                    taNativeInfo.destroy();
                    it.remove();
                }
            }
            if (!z10 || this.f51355f.size() >= i11) {
                arrayList = new ArrayList();
                int min = Math.min(i11, this.f51355f.size());
                for (int i12 = 0; i12 < min; i12++) {
                    TaNativeInfo taNativeInfo2 = (TaNativeInfo) this.f51355f.pollFirst();
                    if (taNativeInfo2 != null) {
                        arrayList.add(taNativeInfo2);
                    }
                }
            } else {
                arrayList = null;
            }
            obj = Result.m1constructorimpl(arrayList);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) == null) {
            list = obj;
        }
        List list2 = list;
        n();
        return list2;
    }

    public final z6.d k() {
        return this.f51352c;
    }

    public final void n() {
        if (!HiSavanaAdManager.f51475a.i()) {
            oi.a aVar = oi.a.f62864a;
            String j11 = j();
            oi.a.o(aVar, "ad_n", j11 + " --> loadAd() --> 广告SDK没有初始化", 0, false, 4, (Object) null);
        } else if (!m() && !this.f51351b.get()) {
            this.f51351b.set(true);
            if (this.f51352c == null) {
                z6.d dVar = new z6.d(l());
                this.f51352c = dVar;
                dVar.p(this);
                z6.d dVar2 = this.f51352c;
                if (dVar2 != null) {
                    dVar2.A(this.f51356g);
                }
                oi.a aVar2 = oi.a.f62864a;
                String j12 = j();
                String l11 = l();
                oi.a.o(aVar2, "ad_n", "============= " + j12 + " --> loadAd() --> mPlacementId = " + l11 + " --> create TNativeAd() ============= ", 0, false, 4, (Object) null);
            }
            z6.d dVar3 = this.f51352c;
            if (dVar3 != null) {
                dVar3.A(this.f51356g);
            }
            z6.d dVar4 = this.f51352c;
            if (dVar4 != null) {
                dVar4.w();
            }
        }
    }

    public void onAdActivate(AdActiveInfo adActiveInfo) {
        String str;
        super.onAdActivate(adActiveInfo);
        AppInstallManager appInstallManager = AppInstallManager.f51554a;
        if (adActiveInfo == null || (str = adActiveInfo.getPackageName()) == null) {
            str = "ew没有传递过来包名";
        }
        AppInstalledBean a11 = appInstallManager.a(str);
        a11.setSource(AppInstalledBean.APP_INSTALLED_BEAN_SOURCE_EW);
        Application a12 = Utils.a();
        Intrinsics.g(a12, "getApp(...)");
        appInstallManager.e(a12, a11);
    }

    public void onAdLoaded(List list) {
        this.f51351b.set(false);
        if (list != null) {
            this.f51355f.addAll(list);
        }
    }

    public void onError(TaErrorCode taErrorCode) {
        String str;
        this.f51351b.set(false);
        oi.a aVar = oi.a.f62864a;
        String j11 = j();
        String l11 = l();
        if (taErrorCode != null) {
            str = taErrorCode.getErrorMessage();
        } else {
            str = null;
        }
        aVar.n("ad_n", j11 + " --> onError() --> placementId = " + l11 + " --> errorMessage = " + str, 6, false);
    }

    public void onNativeAdClick(TaNativeInfo taNativeInfo) {
        for (d onNativeAdClick : this.f51354e) {
            onNativeAdClick.onNativeAdClick(taNativeInfo);
        }
    }

    public void onNativeAdShow(TaNativeInfo taNativeInfo) {
        for (d onNativeAdShow : this.f51354e) {
            onNativeAdShow.onNativeAdShow(taNativeInfo);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object q(java.lang.String r14, int r15, java.util.Map r16, kotlin.coroutines.Continuation r17) {
        /*
            r13 = this;
            r6 = r13
            r0 = r14
            r1 = r17
            boolean r2 = r1 instanceof com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider$preLoadAd$1
            if (r2 == 0) goto L_0x0017
            r2 = r1
            com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider$preLoadAd$1 r2 = (com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider$preLoadAd$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001c
        L_0x0017:
            com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider$preLoadAd$1 r2 = new com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider$preLoadAd$1
            r2.<init>(r13, r1)
        L_0x001c:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L_0x0040
            if (r4 != r5) goto L_0x0038
            int r0 = r2.I$0
            java.lang.Object r3 = r2.L$1
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r2 = r2.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.b(r1)
            r4 = r0
            goto L_0x0065
        L_0x0038:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0040:
            kotlin.ResultKt.b(r1)
            com.transsion.ad.hi.HiSavanaAdManager r1 = com.transsion.ad.hi.HiSavanaAdManager.f51475a
            boolean r1 = r1.i()
            if (r1 != 0) goto L_0x004e
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x004e:
            com.transsion.ad.scene.SceneInterceptManager r1 = com.transsion.ad.scene.SceneInterceptManager.f51558a
            r2.L$0 = r0
            r4 = r16
            r2.L$1 = r4
            r7 = r15
            r2.I$0 = r7
            r2.label = r5
            java.lang.Object r1 = r1.a(r14, r2)
            if (r1 != r3) goto L_0x0062
            return r3
        L_0x0062:
            r2 = r0
            r3 = r4
            r4 = r7
        L_0x0065:
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r0 = r1.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0076
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x0076:
            com.transsion.ad.scene.c r0 = com.transsion.ad.scene.c.f51561a
            r1 = 2
            r5 = 0
            r7 = 0
            boolean r0 = com.transsion.ad.scene.c.b(r0, r2, r7, r1, r5)
            if (r0 == 0) goto L_0x0084
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x0084:
            java.util.concurrent.ConcurrentSkipListSet r0 = r6.f51355f
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x008f
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x008f:
            kotlinx.coroutines.i0 r0 = kotlinx.coroutines.y0.b()
            kotlinx.coroutines.n0 r7 = kotlinx.coroutines.o0.a(r0)
            com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider$preLoadAd$2 r10 = new com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider$preLoadAd$2
            r5 = 0
            r0 = r10
            r1 = r2
            r2 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            r11 = 3
            r12 = 0
            r8 = 0
            r9 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r7, r8, r9, r10, r11, r12)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider.q(java.lang.String, int, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void r(d dVar) {
        this.f51354e.remove(dVar);
    }

    public final void s(String str) {
        this.f51353d = str;
    }
}
