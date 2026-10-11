package com.transsion.ad.bidding.icon;

import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.mediation.ad.TNativeAd;
import com.transsion.ad.scene.d;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import oi.b;

/* compiled from: source */
public final class BiddingHisavanaIconProvider implements b {

    /* renamed from: d  reason: collision with root package name */
    public static final a f51290d = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final Lazy f51291e = LazyKt.b(new a());
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f51292a;

    /* renamed from: b  reason: collision with root package name */
    private String f51293b;

    /* renamed from: c  reason: collision with root package name */
    private TNativeAd f51294c;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final HashMap a() {
            return (HashMap) BiddingHisavanaIconProvider.f51291e.getValue();
        }

        public final BiddingHisavanaIconProvider b(String str) {
            String h11;
            if (TextUtils.isEmpty(str) || (h11 = com.transsion.ad.scene.a.f51559a.h(str)) == null) {
                return null;
            }
            BiddingHisavanaIconProvider biddingHisavanaIconProvider = (BiddingHisavanaIconProvider) a().get(h11);
            if (biddingHisavanaIconProvider != null) {
                return biddingHisavanaIconProvider;
            }
            BiddingHisavanaIconProvider biddingHisavanaIconProvider2 = new BiddingHisavanaIconProvider();
            biddingHisavanaIconProvider2.i(h11);
            a().put(h11, biddingHisavanaIconProvider2);
            return biddingHisavanaIconProvider2;
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public final ce.b e() {
        if (this.f51294c == null) {
            this.f51294c = new TNativeAd(Utils.a(), this.f51292a);
            oi.a aVar = oi.a.f62864a;
            String classTag = getClassTag();
            String str = this.f51292a;
            aVar.n("ad_ic", "============= " + classTag + " --> loadIconAd() --> mPlacementId = " + str + " --> create Icon TNativeAd() =================== ", 5, false);
        }
        return this.f51294c;
    }

    /* access modifiers changed from: private */
    public static final HashMap f() {
        return new HashMap();
    }

    private final boolean h(String str) {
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

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: java.util.Map} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.String r9, java.util.Map r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.transsion.ad.bidding.icon.BiddingHisavanaIconProvider$preloadAd$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.transsion.ad.bidding.icon.BiddingHisavanaIconProvider$preloadAd$1 r0 = (com.transsion.ad.bidding.icon.BiddingHisavanaIconProvider$preloadAd$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.bidding.icon.BiddingHisavanaIconProvider$preloadAd$1 r0 = new com.transsion.ad.bidding.icon.BiddingHisavanaIconProvider$preloadAd$1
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
            goto L_0x0084
        L_0x0033:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x003b:
            kotlin.ResultKt.b(r11)
            boolean r11 = r8.h(r9)
            if (r11 != 0) goto L_0x006a
            java.lang.String r10 = r8.getClassTag()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r10)
            java.lang.String r10 = " --> sceneId = "
            r11.append(r10)
            r11.append(r9)
            java.lang.String r9 = " --> 预请求开关关闭"
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            java.lang.String r10 = "ad_ic"
            r11 = 3
            r8.onLog(r11, r9, r10, r3)
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        L_0x006a:
            com.transsion.ad.hi.HiSavanaAdManager r11 = com.transsion.ad.hi.HiSavanaAdManager.f51475a
            boolean r11 = r11.i()
            if (r11 != 0) goto L_0x0075
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        L_0x0075:
            com.transsion.ad.scene.SceneInterceptManager r11 = com.transsion.ad.scene.SceneInterceptManager.f51558a
            r0.L$0 = r9
            r0.L$1 = r10
            r0.label = r4
            java.lang.Object r11 = r11.a(r9, r0)
            if (r11 != r1) goto L_0x0084
            return r1
        L_0x0084:
            kotlin.Pair r11 = (kotlin.Pair) r11
            java.lang.Object r11 = r11.getFirst()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x0095
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        L_0x0095:
            com.transsion.ad.scene.c r11 = com.transsion.ad.scene.c.f51561a
            r0 = 2
            r1 = 0
            boolean r11 = com.transsion.ad.scene.c.b(r11, r9, r3, r0, r1)
            if (r11 == 0) goto L_0x00a2
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        L_0x00a2:
            ce.b r11 = r8.e()
            if (r11 == 0) goto L_0x00b1
            boolean r11 = r11.hasAd()
            if (r11 != r4) goto L_0x00b1
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        L_0x00b1:
            kotlinx.coroutines.i0 r11 = kotlinx.coroutines.y0.b()
            kotlinx.coroutines.n0 r2 = kotlinx.coroutines.o0.a(r11)
            com.transsion.ad.bidding.icon.BiddingHisavanaIconProvider$preloadAd$2 r5 = new com.transsion.ad.bidding.icon.BiddingHisavanaIconProvider$preloadAd$2
            r5.<init>(r9, r8, r10, r1)
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r2, r3, r4, r5, r6, r7)
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.icon.BiddingHisavanaIconProvider.g(java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public String getClassTag() {
        return b.a.a(this);
    }

    public String getLogTag() {
        return "ad_ic";
    }

    public String getSceneId() {
        String str = this.f51293b;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void i(String str) {
        this.f51292a = str;
    }

    public void onLog(int i11, String str, String str2, boolean z10) {
        b.a.b(this, i11, str, str2, z10);
    }
}
