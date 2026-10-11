package com.transsion.ad.bidding.nativead;

import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.Utils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.common.bean.TAdRequestBody;
import com.hisavana.mediation.ad.TNativeAd;
import com.transsion.ad.bidding.base.x;
import com.transsion.ad.hi.HiSavanaAdManager;
import com.transsion.ad.scene.d;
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
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class BiddingHiSavanaNativeProvider extends x {

    /* renamed from: j  reason: collision with root package name */
    public static final a f51341j = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static final Lazy f51342k = LazyKt.b(new b());

    /* renamed from: d  reason: collision with root package name */
    private final ConcurrentLinkedDeque f51343d = new ConcurrentLinkedDeque();

    /* renamed from: e  reason: collision with root package name */
    private final ConcurrentSkipListSet f51344e = new ConcurrentSkipListSet(new a());

    /* renamed from: f  reason: collision with root package name */
    private String f51345f;

    /* renamed from: g  reason: collision with root package name */
    private String f51346g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public TNativeAd f51347h;

    /* renamed from: i  reason: collision with root package name */
    private AtomicBoolean f51348i = new AtomicBoolean(false);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Map a() {
            return (Map) BiddingHiSavanaNativeProvider.f51342k.getValue();
        }

        public final BiddingHiSavanaNativeProvider b(String str) {
            String h11 = com.transsion.ad.scene.a.f51559a.h(str);
            if (h11 == null || h11.length() == 0) {
                return null;
            }
            BiddingHiSavanaNativeProvider biddingHiSavanaNativeProvider = (BiddingHiSavanaNativeProvider) a().get(h11);
            if (biddingHiSavanaNativeProvider != null) {
                return biddingHiSavanaNativeProvider;
            }
            BiddingHiSavanaNativeProvider biddingHiSavanaNativeProvider2 = new BiddingHiSavanaNativeProvider();
            biddingHiSavanaNativeProvider2.y(h11);
            biddingHiSavanaNativeProvider2.z(str);
            a().put(h11, biddingHiSavanaNativeProvider2);
            return biddingHiSavanaNativeProvider2;
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public final String getClassTag() {
        String simpleName = BiddingHiSavanaNativeProvider.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final void h() {
        if (this.f51347h == null) {
            TNativeAd tNativeAd = new TNativeAd(Utils.a(), n());
            this.f51347h = tNativeAd;
            tNativeAd.setRequestBody(new TAdRequestBody.AdRequestBodyBuild().setAdditionalListener(this).build());
            oi.a aVar = oi.a.f62864a;
            String classTag = getClassTag();
            String n11 = n();
            aVar.n("ad_n", "============= " + classTag + " --> loadAd() --> mPlacementId = " + n11 + " --> create TNativeAd() =================== ", 5, false);
        }
    }

    private final TAdNativeInfo m() {
        if (this.f51344e.isEmpty()) {
            return null;
        }
        TAdNativeInfo tAdNativeInfo = (TAdNativeInfo) this.f51344e.pollFirst();
        if (tAdNativeInfo == null || !tAdNativeInfo.isExpired()) {
            return tAdNativeInfo;
        }
        tAdNativeInfo.release();
        return m();
    }

    /* access modifiers changed from: private */
    public final String n() {
        String str = this.f51346g;
        if (str == null) {
            return "";
        }
        return str;
    }

    private final boolean p() {
        boolean z10;
        int m11 = com.transsion.ad.scene.a.f51559a.m(this.f51345f);
        if (this.f51344e.size() >= m11) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            oi.a.f62864a.n("ad_n", getClassTag() + " --> isUpperLimit() --- 达到阈值了 --> nativeInfoList.size = " + this.f51344e.size() + " -- cacheUpperLimit = " + m11, 5, false);
        }
        return z10;
    }

    public static /* synthetic */ void r(BiddingHiSavanaNativeProvider biddingHiSavanaNativeProvider, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "";
        }
        biddingHiSavanaNativeProvider.q(str);
    }

    /* access modifiers changed from: private */
    public static final Map s() {
        return new LinkedHashMap();
    }

    /* access modifiers changed from: private */
    public static final int t(TAdNativeInfo tAdNativeInfo, TAdNativeInfo tAdNativeInfo2) {
        int compare = Double.compare(tAdNativeInfo2.getEcpmPrice(), tAdNativeInfo.getEcpmPrice());
        if (compare != 0) {
            return compare;
        }
        String adId = tAdNativeInfo.getAdId();
        String adId2 = tAdNativeInfo2.getAdId();
        Intrinsics.g(adId2, "getAdId(...)");
        return adId.compareTo(adId2);
    }

    public static /* synthetic */ Object v(BiddingHiSavanaNativeProvider biddingHiSavanaNativeProvider, String str, Map map, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            map = null;
        }
        return biddingHiSavanaNativeProvider.u(str, map, continuation);
    }

    private final boolean w(String str) {
        Object obj;
        boolean z10;
        JsonElement jsonElement;
        try {
            Result.Companion companion = Result.Companion;
            JsonObject b11 = d.f51562a.b(str);
            if (b11 == null || (jsonElement = b11.get("preload")) == null) {
                z10 = false;
            } else {
                z10 = jsonElement.getAsBoolean();
            }
            obj = Result.m1constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final void g(di.a aVar) {
        this.f51343d.add(aVar);
    }

    public final void i(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        h();
        TNativeAd tNativeAd = this.f51347h;
        if (tNativeAd == null || !tNativeAd.hasAd()) {
            q(str);
        }
    }

    public final void j(String str) {
        Intrinsics.h(str, "sceneId");
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new BiddingHiSavanaNativeProvider$enterScene$1(this, str, (Continuation<? super BiddingHiSavanaNativeProvider$enterScene$1>) null), 3, (Object) null);
    }

    public final TAdNativeInfo k() {
        List<TAdNativeInfo> nativeAdInfo;
        TNativeAd tNativeAd = this.f51347h;
        if (!(tNativeAd == null || (nativeAdInfo = tNativeAd.getNativeAdInfo()) == null)) {
            this.f51344e.addAll(nativeAdInfo);
        }
        TAdNativeInfo m11 = m();
        if (!p()) {
            q("同步获取广告，继续装填缓存池");
        }
        return m11;
    }

    public final TNativeAd l() {
        return this.f51347h;
    }

    public final boolean o() {
        return !this.f51344e.isEmpty();
    }

    public void onClick(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onClick(tAdNativeInfo, additionalInfo);
        for (di.a onClick : this.f51343d) {
            onClick.onClick(tAdNativeInfo, additionalInfo);
        }
    }

    public void onLoadFailure(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        String str;
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadFailure(tAdErrorCode, additionalInfo);
        this.f51348i.set(false);
        oi.a aVar = oi.a.f62864a;
        String classTag = getClassTag();
        String n11 = n();
        if (tAdErrorCode != null) {
            str = tAdErrorCode.getErrorMessage();
        } else {
            str = null;
        }
        oi.a.o(aVar, "ad_n", classTag + " --> onLoadFailure() --> placementId = " + n11 + " --> errorMessage = " + str, 6, false, 8, (Object) null);
        for (di.a onLoadFailure : this.f51343d) {
            onLoadFailure.onLoadFailure(tAdErrorCode, additionalInfo);
        }
    }

    public void onLoadSuccess(AdditionalInfo additionalInfo) {
        List<TAdNativeInfo> nativeAdInfo;
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadSuccess(additionalInfo);
        TNativeAd tNativeAd = this.f51347h;
        if (!(tNativeAd == null || (nativeAdInfo = tNativeAd.getNativeAdInfo()) == null)) {
            this.f51344e.addAll(nativeAdInfo);
        }
        if (!p()) {
            q("缓存池没有达到阈值，继续请求");
        }
        this.f51348i.set(false);
        for (di.a onLoadSuccess : this.f51343d) {
            onLoadSuccess.onLoadSuccess(additionalInfo);
        }
    }

    public void onShow(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShow(tAdNativeInfo, additionalInfo);
        for (di.a onShow : this.f51343d) {
            onShow.onShow(tAdNativeInfo, additionalInfo);
        }
    }

    public final void q(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        if (!HiSavanaAdManager.f51475a.i()) {
            oi.a aVar = oi.a.f62864a;
            String classTag = getClassTag();
            aVar.n("ad_n", classTag + " --> loadAd(" + str + ") --> 广告SDK没有初始化", 6, false);
        } else if (!this.f51348i.get()) {
            this.f51348i.set(true);
            h();
            TNativeAd tNativeAd = this.f51347h;
            if (tNativeAd != null) {
                tNativeAd.loadAd();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: java.util.Map} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object u(java.lang.String r9, java.util.Map r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$preLoadAd$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$preLoadAd$1 r0 = (com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$preLoadAd$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$preLoadAd$1 r0 = new com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$preLoadAd$1
            r0.<init>(r8, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003b
            if (r2 != r4) goto L_0x0033
            java.lang.Object r9 = r0.L$1
            r10 = r9
            java.util.Map r10 = (java.util.Map) r10
            java.lang.Object r9 = r0.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.b(r11)
            goto L_0x0086
        L_0x0033:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x003b:
            kotlin.ResultKt.b(r11)
            boolean r11 = r8.w(r9)
            if (r11 != 0) goto L_0x006c
            oi.a r10 = oi.a.f62864a
            java.lang.String r11 = r8.getClassTag()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r11)
            java.lang.String r11 = " --> sceneId = "
            r0.append(r11)
            r0.append(r9)
            java.lang.String r9 = " --> 预请求开关关闭"
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r11 = 3
            java.lang.String r0 = "ad_n"
            r10.n(r0, r9, r11, r3)
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        L_0x006c:
            com.transsion.ad.hi.HiSavanaAdManager r11 = com.transsion.ad.hi.HiSavanaAdManager.f51475a
            boolean r11 = r11.i()
            if (r11 != 0) goto L_0x0077
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        L_0x0077:
            com.transsion.ad.scene.SceneInterceptManager r11 = com.transsion.ad.scene.SceneInterceptManager.f51558a
            r0.L$0 = r9
            r0.L$1 = r10
            r0.label = r4
            java.lang.Object r11 = r11.a(r9, r0)
            if (r11 != r1) goto L_0x0086
            return r1
        L_0x0086:
            kotlin.Pair r11 = (kotlin.Pair) r11
            java.lang.Object r11 = r11.getFirst()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x0097
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        L_0x0097:
            com.transsion.ad.scene.c r11 = com.transsion.ad.scene.c.f51561a
            r0 = 2
            r1 = 0
            boolean r11 = com.transsion.ad.scene.c.b(r11, r9, r3, r0, r1)
            if (r11 == 0) goto L_0x00a4
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        L_0x00a4:
            boolean r11 = r8.o()
            if (r11 == 0) goto L_0x00ad
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        L_0x00ad:
            kotlinx.coroutines.i0 r11 = kotlinx.coroutines.y0.b()
            kotlinx.coroutines.n0 r2 = kotlinx.coroutines.o0.a(r11)
            com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$preLoadAd$2 r5 = new com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$preLoadAd$2
            r5.<init>(r9, r8, r10, r1)
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r2, r3, r4, r5, r6, r7)
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider.u(java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void x(di.a aVar) {
        this.f51343d.remove(aVar);
    }

    public final void y(String str) {
        this.f51346g = str;
    }

    public final void z(String str) {
        this.f51345f = str;
    }
}
