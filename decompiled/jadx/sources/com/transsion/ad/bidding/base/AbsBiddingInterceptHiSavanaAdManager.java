package com.transsion.ad.bidding.base;

import android.app.Activity;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.hi.HiSavanaAdManager;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.scene.d;
import di.a;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import oi.b;

/* compiled from: source */
public abstract class AbsBiddingInterceptHiSavanaAdManager extends x implements b {

    /* renamed from: d  reason: collision with root package name */
    private a f51210d;

    /* renamed from: e  reason: collision with root package name */
    private String f51211e;

    /* renamed from: f  reason: collision with root package name */
    private Map f51212f;

    /* renamed from: g  reason: collision with root package name */
    private AtomicBoolean f51213g = new AtomicBoolean(false);

    /* renamed from: h  reason: collision with root package name */
    private AdditionalInfo f51214h;

    /* access modifiers changed from: private */
    public final boolean k(List list) {
        Iterable<AdPlans> iterable = list;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        for (AdPlans e11 : iterable) {
            if (AdPlanSourceManager.f51524a.e(e11)) {
                return true;
            }
        }
        return false;
    }

    private final boolean n(String str) {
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

    private final Integer t() {
        int f11 = f();
        if (f11 == 3) {
            return 5;
        }
        if (f11 != 4) {
            return null;
        }
        return 3;
    }

    public final void b() {
        ce.b e11 = e();
        if (e11 == null || !e11.hasAd()) {
            l();
        }
    }

    public final void c(a aVar) {
        a aVar2 = this.f51210d;
        if (aVar2 != null && Intrinsics.c(aVar2, aVar)) {
            p((a) null);
            b.a.c(this, 3, "destroy() --> 移除监听", (String) null, false, 4, (Object) null);
        }
    }

    public final void d(String str) {
        Intrinsics.h(str, "sceneId");
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new AbsBiddingInterceptHiSavanaAdManager$enterScene$1(this, str, (Continuation<? super AbsBiddingInterceptHiSavanaAdManager$enterScene$1>) null), 3, (Object) null);
    }

    public abstract ce.b e();

    public abstract int f();

    public final AdditionalInfo g() {
        ce.b e11 = e();
        Double d11 = null;
        if (e11 != null && !e11.hasAd() && f() != 5) {
            return null;
        }
        Integer t11 = t();
        if (t11 != null) {
            int intValue = t11.intValue();
            AdditionalInfo additionalInfo = this.f51214h;
            if (additionalInfo != null) {
                ce.b e12 = e();
                if (e12 != null) {
                    d11 = Double.valueOf(e12.getTopPrice(intValue));
                }
                additionalInfo.setEcpm(d11);
            }
        }
        return this.f51214h;
    }

    public String getClassTag() {
        return b.a.a(this);
    }

    public String getSceneId() {
        return "";
    }

    public final a h() {
        return this.f51210d;
    }

    public final String i() {
        return this.f51211e;
    }

    public final Boolean j() {
        ce.b e11 = e();
        if (e11 != null) {
            return Boolean.valueOf(e11.hasAd());
        }
        return null;
    }

    public final void l() {
        if (!HiSavanaAdManager.f51475a.i() && f() != 5) {
            a aVar = this.f51210d;
            if (aVar != null) {
                aVar.onLoadFailure(new TAdErrorCode(103, "广告SDK没有初始化"), new AdditionalInfo());
            }
        } else if (this.f51213g.get()) {
            a aVar2 = this.f51210d;
            if (aVar2 != null) {
                aVar2.onLoadFailure(new TAdErrorCode(103, "当前正在展示Hi广告"), new AdditionalInfo());
            }
        } else if (e() == null) {
            a aVar3 = this.f51210d;
            if (aVar3 != null) {
                aVar3.onLoadFailure(new TAdErrorCode(103, "getAdInstance() == null"), new AdditionalInfo());
            }
        } else {
            ce.b e11 = e();
            if (e11 != null) {
                e11.loadAd();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: java.util.Map} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m(java.lang.String r9, java.util.Map r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager$preLoadAd$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager$preLoadAd$1 r0 = (com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager$preLoadAd$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager$preLoadAd$1 r0 = new com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager$preLoadAd$1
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
            boolean r11 = r8.n(r9)
            if (r11 != 0) goto L_0x006c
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
            java.lang.String r10 = r8.getLogTag()
            r11 = 3
            r8.onLog(r11, r9, r10, r3)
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
            ce.b r11 = r8.e()
            if (r11 == 0) goto L_0x00b3
            boolean r11 = r11.hasAd()
            if (r11 != r4) goto L_0x00b3
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        L_0x00b3:
            kotlinx.coroutines.i0 r11 = kotlinx.coroutines.y0.b()
            kotlinx.coroutines.n0 r2 = kotlinx.coroutines.o0.a(r11)
            com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager$preLoadAd$2 r5 = new com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager$preLoadAd$2
            r5.<init>(r9, r10, r8, r1)
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r2, r3, r4, r5, r6, r7)
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager.m(java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract void o();

    public void onClick(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onClick(tAdNativeInfo, additionalInfo);
        a aVar = this.f51210d;
        if (aVar != null) {
            aVar.onClick(tAdNativeInfo, additionalInfo);
        }
    }

    public void onClosed(int i11) {
        super.onClosed(i11);
        this.f51213g.set(false);
        a aVar = this.f51210d;
        if (aVar != null) {
            aVar.onClosed(i11);
        }
        this.f51210d = null;
        o();
        if (f() != 5) {
            l();
        }
    }

    public void onLoadFailure(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadFailure(tAdErrorCode, additionalInfo);
        this.f51213g.set(false);
        a aVar = this.f51210d;
        if (aVar != null) {
            aVar.onLoadFailure(tAdErrorCode, additionalInfo);
        }
    }

    public void onLoadSuccess(AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadSuccess(additionalInfo);
        this.f51214h = additionalInfo;
        a aVar = this.f51210d;
        if (aVar != null) {
            aVar.onLoadSuccess(additionalInfo);
        }
    }

    public void onLog(int i11, String str, String str2, boolean z10) {
        b.a.b(this, i11, str, str2, z10);
    }

    public void onRewarded() {
        super.onRewarded();
        a aVar = this.f51210d;
        if (aVar != null) {
            aVar.onRewarded();
        }
    }

    public void onShow(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShow(tAdNativeInfo, additionalInfo);
        this.f51213g.set(true);
        a aVar = this.f51210d;
        if (aVar != null) {
            aVar.onShow(tAdNativeInfo, additionalInfo);
        }
        this.f51214h = null;
    }

    public void onShowError(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShowError(tAdErrorCode, additionalInfo);
        this.f51213g.set(false);
        a aVar = this.f51210d;
        if (aVar != null) {
            aVar.onShowError(tAdErrorCode, additionalInfo);
        }
    }

    public final AbsBiddingInterceptHiSavanaAdManager p(a aVar) {
        this.f51210d = aVar;
        return this;
    }

    public final void q(String str) {
        this.f51211e = str;
    }

    public abstract void r(Activity activity, String str, Integer num, Map map);

    public final void s(Activity activity, Integer num, String str) {
        Intrinsics.h(str, "sceneId");
        if (activity == null) {
            a aVar = this.f51210d;
            if (aVar != null) {
                aVar.onShowError(new TAdErrorCode(103, "activity is null"), new AdditionalInfo());
            }
        } else if (this.f51213g.get()) {
            a aVar2 = this.f51210d;
            if (aVar2 != null) {
                aVar2.onShowError(new TAdErrorCode(103, "当前正在展示Hi广告"), new AdditionalInfo());
            }
        } else if (f() == 5) {
            r(activity, str, num, this.f51212f);
        } else {
            ce.b e11 = e();
            if (e11 == null || !e11.hasAd()) {
                a aVar3 = this.f51210d;
                if (aVar3 != null) {
                    aVar3.onShowError(new TAdErrorCode(103, "当前还没有广告"), new AdditionalInfo());
                }
                p((a) null);
                l();
                return;
            }
            r(activity, str, num, this.f51212f);
        }
    }
}
