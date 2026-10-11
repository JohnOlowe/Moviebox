package com.transsion.ad.bidding.base;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.MBAd;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini;
import com.transsion.ad.bidding.interstitial.l;
import com.transsion.ad.bidding.video.q;
import com.transsion.ad.monopoly.intercept.NonAdShowedTimesManager;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import com.transsion.ad.ps.attribution.AttributionProduceManager;
import com.transsion.ad.ps.distribute.PsDbManager;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.report.BiddingStateEnum;
import com.transsion.ad.scene.AdSceneDisplayLimitManager;
import com.transsion.ad.scene.c;
import com.transsion.ad.strategy.AdOverridePendingTransitionManager;
import com.transsion.ad.strategy.AdUrlParameterManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.i;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import kotlinx.coroutines.z;
import oi.b;
import pi.b;

/* compiled from: source */
public abstract class AbsAdBidding extends di.a implements b {

    /* renamed from: d  reason: collision with root package name */
    private String f51154d;

    /* renamed from: e  reason: collision with root package name */
    private String f51155e;

    /* renamed from: f  reason: collision with root package name */
    private Map f51156f;

    /* renamed from: g  reason: collision with root package name */
    private di.a f51157g;

    /* renamed from: h  reason: collision with root package name */
    private Context f51158h;

    /* renamed from: i  reason: collision with root package name */
    private Integer f51159i;

    /* renamed from: j  reason: collision with root package name */
    private AdOverridePendingTransitionManager.AdOverridePendingTransitionEnum f51160j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f51161k = 1;

    /* renamed from: l  reason: collision with root package name */
    private final AtomicBoolean f51162l = new AtomicBoolean(false);

    /* renamed from: m  reason: collision with root package name */
    private String f51163m = "";
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public final Handler f51164n = new Handler(Looper.getMainLooper());
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public final AtomicBoolean f51165o = new AtomicBoolean(false);
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public List f51166p;

    /* renamed from: q  reason: collision with root package name */
    private BiddingIntermediateMaterialBean f51167q;

    /* renamed from: r  reason: collision with root package name */
    private final Handler f51168r = new Handler(Looper.getMainLooper());

    /* renamed from: s  reason: collision with root package name */
    private final j0 f51169s;

    /* renamed from: t  reason: collision with root package name */
    private final z f51170t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public final n0 f51171u;

    /* compiled from: source */
    public static final class a extends AbstractCoroutineContextElement implements j0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AbsAdBidding f51172a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(j0.a aVar, AbsAdBidding absAdBidding) {
            super(aVar);
            this.f51172a = absAdBidding;
        }

        public void o(CoroutineContext coroutineContext, Throwable th2) {
            AbsAdBidding absAdBidding = this.f51172a;
            b.a.c(absAdBidding, 6, "biddingScope coroutine failed: " + th2, (String) null, false, 12, (Object) null);
        }
    }

    public AbsAdBidding() {
        a aVar = new a(j0.f75208k1, this);
        this.f51169s = aVar;
        z b11 = l2.b((t1) null, 1, (Object) null);
        this.f51170t = b11;
        this.f51171u = o0.a(b11.plus(y0.b()).plus(aVar));
    }

    /* access modifiers changed from: private */
    public static final void A0(AbsAdBidding absAdBidding, TAdErrorCode tAdErrorCode) {
        di.a j02 = absAdBidding.j0();
        if (j02 != null) {
            j02.i(tAdErrorCode);
        }
    }

    /* access modifiers changed from: private */
    public static final void B0(AbsAdBidding absAdBidding, List list) {
        di.a j02 = absAdBidding.j0();
        if (j02 != null) {
            j02.k(list);
        }
    }

    /* access modifiers changed from: private */
    public static final void C0(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        di.a j02 = absAdBidding.j0();
        if (j02 != null) {
            j02.j(biddingIntermediateMaterialBean);
        }
    }

    private final void D0(int i11, List list) {
        String str;
        String str2;
        b.a.c(this, 3, "onBiddingTime() --> isLoading = " + this.f51162l.get(), (String) null, false, 12, (Object) null);
        if (this.f51162l.get()) {
            b.a.c(this, 3, "onBiddingTime() --> before callback size = " + list.size(), (String) null, false, 12, (Object) null);
            if (i11 == 1) {
                BiddingIntermediateMaterialBean l02 = l0(list);
                if (l02 == null) {
                    i(new TAdErrorCode(1102, "竞价失败 --> maxEcpmObject == null --> biddingPlanList?.size = " + list.size()));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    str = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Double ecpm = ((BiddingIntermediateMaterialBean) it.next()).getEcpm();
                    if (ecpm != null) {
                        str = ecpm.toString();
                    }
                    arrayList.add(str);
                }
                Double ecpm2 = l02.getEcpm();
                AdPlans plans = l02.getPlans();
                if (plans != null) {
                    str2 = plans.getId();
                } else {
                    str2 = null;
                }
                AdPlans plans2 = l02.getPlans();
                if (plans2 != null) {
                    str = plans2.getName();
                }
                b.a.c(this, 3, "onBiddingLoad() --> 竞价完成 --> ecpmList = " + arrayList + " --> ecpm = " + ecpm2 + " --> plans?.id = " + str2 + " --> plans?.name = " + str, (String) null, false, 4, (Object) null);
                j(l02);
                return;
            }
            List m02 = m0(i11, list);
            if (m02.isEmpty()) {
                i(new TAdErrorCode(1102, "竞价失败 --> maxEcpmBiddingPlanList == null --> biddingPlanList?.size = " + list.size()));
                return;
            }
            b.a.c(this, 3, "onBiddingLoad() --> 竞价完成 --> fetchCount = " + i11 + " --> maxEcpmObject.size = " + m02.size(), (String) null, false, 4, (Object) null);
            k(m02);
        }
    }

    /* access modifiers changed from: private */
    public static final void E0(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        di.a j02 = absAdBidding.j0();
        if (j02 != null) {
            j02.l(biddingIntermediateMaterialBean);
        }
    }

    /* access modifiers changed from: private */
    public static final void F0(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        di.a j02 = absAdBidding.j0();
        if (j02 != null) {
            j02.m(biddingIntermediateMaterialBean);
        }
    }

    /* access modifiers changed from: private */
    public static final void G0(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        di.a j02 = absAdBidding.j0();
        if (j02 != null) {
            j02.n(biddingIntermediateMaterialBean);
        }
    }

    /* access modifiers changed from: private */
    public static final void H0(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        di.a j02 = absAdBidding.j0();
        if (j02 != null) {
            j02.o(biddingIntermediateMaterialBean);
        }
    }

    /* access modifiers changed from: private */
    public static final void I0(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        di.a j02 = absAdBidding.j0();
        if (j02 != null) {
            j02.p(biddingIntermediateMaterialBean);
        }
    }

    public static /* synthetic */ void R0(AbsAdBidding absAdBidding, Activity activity, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, boolean z10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 4) != 0) {
                z10 = true;
            }
            absAdBidding.Q0(activity, biddingIntermediateMaterialBean, z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAdActivity");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object T(java.util.List r12, int r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.transsion.ad.bidding.base.AbsAdBidding$bidding$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.transsion.ad.bidding.base.AbsAdBidding$bidding$1 r0 = (com.transsion.ad.bidding.base.AbsAdBidding$bidding$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.bidding.base.AbsAdBidding$bidding$1 r0 = new com.transsion.ad.bidding.base.AbsAdBidding$bidding$1
            r0.<init>(r11, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            int r13 = r0.I$0
            kotlin.ResultKt.b(r14)
            goto L_0x004d
        L_0x002b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0033:
            kotlin.ResultKt.b(r14)
            r9 = 12
            r10 = 0
            r5 = 3
            java.lang.String r6 = "bidding() --> 执行竞价环节"
            r7 = 0
            r8 = 0
            r4 = r11
            oi.b.a.c(r4, r5, r6, r7, r8, r9, r10)
            r0.I$0 = r13
            r0.label = r3
            java.lang.Object r14 = r11.d0(r12, r13, r0)
            if (r14 != r1) goto L_0x004d
            return r1
        L_0x004d:
            java.util.List r14 = (java.util.List) r14
            int r12 = r14.size()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "bidding() --> 竞价结果 biddingPlanList size = "
            r0.append(r1)
            r0.append(r12)
            java.lang.String r4 = r0.toString()
            r7 = 12
            r8 = 0
            r3 = 3
            r5 = 0
            r6 = 0
            r2 = r11
            oi.b.a.c(r2, r3, r4, r5, r6, r7, r8)
            r11.D0(r13, r14)
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.base.AbsAdBidding.T(java.util.List, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Y(java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.transsion.ad.bidding.base.AbsAdBidding$generalBidding$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.transsion.ad.bidding.base.AbsAdBidding$generalBidding$1 r0 = (com.transsion.ad.bidding.base.AbsAdBidding$generalBidding$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.bidding.base.AbsAdBidding$generalBidding$1 r0 = new com.transsion.ad.bidding.base.AbsAdBidding$generalBidding$1
            r0.<init>(r12, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.ResultKt.b(r14)
            goto L_0x00c7
        L_0x002a:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0032:
            kotlin.ResultKt.b(r14)
            java.util.concurrent.atomic.AtomicBoolean r14 = r12.f51165o
            r2 = 0
            boolean r14 = r14.compareAndSet(r2, r3)
            if (r14 != 0) goto L_0x005c
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r0 = "generalBidding() --> 已经处理过，忽略本次调用 --> "
            r14.append(r0)
            r14.append(r13)
            java.lang.String r3 = r14.toString()
            r6 = 12
            r7 = 0
            r2 = 3
            r4 = 0
            r5 = 0
            r1 = r12
            oi.b.a.c(r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        L_0x005c:
            java.lang.String r14 = r12.getSceneId()
            boolean r14 = android.text.TextUtils.isEmpty(r14)
            if (r14 == 0) goto L_0x0084
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r0 = "generalBidding() --> 场景已经被回收，不执行竞价逻辑 --> "
            r14.append(r0)
            r14.append(r13)
            java.lang.String r3 = r14.toString()
            r6 = 12
            r7 = 0
            r2 = 6
            r4 = 0
            r5 = 0
            r1 = r12
            oi.b.a.c(r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        L_0x0084:
            java.util.List r14 = r12.f51166p
            if (r14 == 0) goto L_0x00ce
            java.util.Collection r14 = (java.util.Collection) r14
            boolean r14 = r14.isEmpty()
            r14 = r14 ^ r3
            if (r14 != r3) goto L_0x00ce
            android.os.Handler r14 = r12.f51164n
            r2 = 0
            r14.removeCallbacksAndMessages(r2)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r4 = "generalBidding() --> 广告已经准备好，开始竞价 ---> "
            r14.append(r4)
            r14.append(r13)
            java.lang.String r7 = r14.toString()
            r10 = 12
            r11 = 0
            r6 = 3
            r8 = 0
            r9 = 0
            r5 = r12
            oi.b.a.c(r5, r6, r7, r8, r9, r10, r11)
            java.util.List r13 = r12.f51166p
            if (r13 == 0) goto L_0x00bc
            java.util.Collection r13 = (java.util.Collection) r13
            java.util.List r2 = kotlin.collections.CollectionsKt.U0(r13)
        L_0x00bc:
            int r13 = r12.f51161k
            r0.label = r3
            java.lang.Object r13 = r12.T(r2, r13, r0)
            if (r13 != r1) goto L_0x00c7
            return r1
        L_0x00c7:
            java.util.List r13 = r12.f51166p
            if (r13 == 0) goto L_0x00ce
            r13.clear()
        L_0x00ce:
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.base.AbsAdBidding.Y(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final AdOverridePendingTransitionManager.AdOverridePendingTransitionEnum Z() {
        return this.f51160j;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v2, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v4, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v5, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v7, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v8, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v20, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: com.transsion.ad.monopoly.model.AdPlans} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v14, resolved type: java.util.ArrayList} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x01be  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0209  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x02be  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x02cb  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x02fc  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d0(java.util.List r32, int r33, kotlin.coroutines.Continuation r34) {
        /*
            r31 = this;
            r7 = r31
            r0 = r34
            boolean r1 = r0 instanceof com.transsion.ad.bidding.base.AbsAdBidding$getBiddingPlan$1
            if (r1 == 0) goto L_0x0018
            r1 = r0
            com.transsion.ad.bidding.base.AbsAdBidding$getBiddingPlan$1 r1 = (com.transsion.ad.bidding.base.AbsAdBidding$getBiddingPlan$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0018
            int r2 = r2 - r3
            r1.label = r2
        L_0x0016:
            r8 = r1
            goto L_0x001e
        L_0x0018:
            com.transsion.ad.bidding.base.AbsAdBidding$getBiddingPlan$1 r1 = new com.transsion.ad.bidding.base.AbsAdBidding$getBiddingPlan$1
            r1.<init>(r7, r0)
            goto L_0x0016
        L_0x001e:
            java.lang.Object r0 = r8.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r8.label
            r10 = 1
            r11 = 2
            r12 = 0
            if (r1 == 0) goto L_0x006a
            if (r1 == r10) goto L_0x0050
            if (r1 != r11) goto L_0x0048
            int r1 = r8.I$0
            java.lang.Object r2 = r8.L$2
            com.transsion.ad.monopoly.model.AdPlans r2 = (com.transsion.ad.monopoly.model.AdPlans) r2
            java.lang.Object r3 = r8.L$1
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r8.L$0
            java.util.List r4 = (java.util.List) r4
            kotlin.ResultKt.b(r0)
            r14 = r2
            r10 = r3
            r6 = r4
            r27 = r8
            r8 = r1
            goto L_0x01b6
        L_0x0048:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0050:
            int r1 = r8.I$0
            java.lang.Object r2 = r8.L$2
            com.transsion.ad.monopoly.model.AdPlans r2 = (com.transsion.ad.monopoly.model.AdPlans) r2
            java.lang.Object r3 = r8.L$1
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r8.L$0
            java.util.List r4 = (java.util.List) r4
            kotlin.ResultKt.b(r0)
            r15 = r2
            r6 = r4
            r28 = r8
            r12 = r10
            r8 = r1
            r10 = r3
            goto L_0x02c3
        L_0x006a:
            kotlin.ResultKt.b(r0)
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.List r14 = r31.s0(r32)
            int r0 = r14.size()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "getBiddingPlan() --> 过滤结果size = "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r2 = r1.toString()
            r5 = 12
            r6 = 0
            r1 = 3
            r3 = 0
            r4 = 0
            r0 = r31
            oi.b.a.c(r0, r1, r2, r3, r4, r5, r6)
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r0 = r14.iterator()
            r15 = r8
            r14 = r13
            r8 = r33
            r13 = r0
        L_0x00a1:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L_0x0337
            java.lang.Object r0 = r13.next()
            r6 = r0
            com.transsion.ad.monopoly.model.AdPlans r6 = (com.transsion.ad.monopoly.model.AdPlans) r6
            java.lang.String r0 = r6.getAdSource()
            com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum r1 = com.transsion.ad.monopoly.plan.AdPlanSourceManager.AdPlanEnum.AD_PLAN_AD_SOURCE_HI
            java.lang.String r1 = r1.getValue()
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
            r2 = 0
            if (r1 == 0) goto L_0x010c
            com.transsion.ad.scene.c r0 = com.transsion.ad.scene.c.f51561a
            java.lang.String r1 = r31.getSceneId()
            boolean r0 = com.transsion.ad.scene.c.b(r0, r1, r12, r11, r2)
            if (r0 != 0) goto L_0x00ff
            com.transsion.ad.scene.a r0 = com.transsion.ad.scene.a.f51559a
            java.lang.String r1 = r31.getSceneId()
            java.lang.String r1 = r0.h(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L_0x00fb
            java.lang.String r1 = r31.getSceneId()
            java.lang.String r0 = r0.i(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x00ea
            goto L_0x00fb
        L_0x00ea:
            r5 = 4
            r6 = 0
            r1 = 5
            java.lang.String r2 = "hiSavanaPlacementId is empty"
            r3 = 0
            r4 = 0
            r0 = r31
            oi.b.a.c(r0, r1, r2, r3, r4, r5, r6)
        L_0x00f6:
            r29 = r12
            r12 = r10
            goto L_0x0332
        L_0x00fb:
            r7.S(r14, r6, r8)
            goto L_0x00f6
        L_0x00ff:
            r5 = 4
            r6 = 0
            r1 = 5
            java.lang.String r2 = "程序化广告场景关闭"
            r3 = 0
            r4 = 0
            r0 = r31
            oi.b.a.c(r0, r1, r2, r3, r4, r5, r6)
            goto L_0x00f6
        L_0x010c:
            com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum r1 = com.transsion.ad.monopoly.plan.AdPlanSourceManager.AdPlanEnum.AD_PLAN_AD_SOURCE_PS_REFERRAL
            java.lang.String r1 = r1.getValue()
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
            if (r1 != 0) goto L_0x0124
            com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum r1 = com.transsion.ad.monopoly.plan.AdPlanSourceManager.AdPlanEnum.AD_PLAN_AD_SOURCE_PS
            java.lang.String r1 = r1.getValue()
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
            if (r1 == 0) goto L_0x0127
        L_0x0124:
            r10 = r6
            goto L_0x029d
        L_0x0127:
            com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum r1 = com.transsion.ad.monopoly.plan.AdPlanSourceManager.AdPlanEnum.AD_PLAN_AD_SOURCE_H5
            java.lang.String r1 = r1.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
            if (r0 == 0) goto L_0x0251
            com.transsion.ad.scene.c r0 = com.transsion.ad.scene.c.f51561a
            java.lang.String r1 = r31.getSceneId()
            boolean r0 = com.transsion.ad.scene.c.d(r0, r1, r12, r11, r2)
            if (r0 != 0) goto L_0x0231
            java.lang.String r0 = r31.getSceneId()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " H5 场景已打开"
            r1.append(r0)
            java.lang.String r2 = r1.toString()
            r5 = 12
            r16 = 0
            r1 = 3
            r3 = 0
            r4 = 0
            r0 = r31
            r10 = r6
            r6 = r16
            oi.b.a.c(r0, r1, r2, r3, r4, r5, r6)
            com.transsion.ad.monopoly.plan.AdPlanUtil r0 = com.transsion.ad.monopoly.plan.AdPlanUtil.f51525a
            com.transsion.ad.monopoly.model.AdMaterialList r0 = r0.a(r10)
            if (r0 == 0) goto L_0x0174
            java.lang.String r0 = r0.getH5Link()
            if (r0 != 0) goto L_0x0172
            goto L_0x0174
        L_0x0172:
            r6 = r0
            goto L_0x0177
        L_0x0174:
            java.lang.String r0 = ""
            goto L_0x0172
        L_0x0177:
            java.lang.String r0 = r31.getSceneId()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " H5 场景 url = "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r2 = r1.toString()
            r5 = 12
            r16 = 0
            r1 = 3
            r3 = 0
            r4 = 0
            r0 = r31
            r12 = r6
            r6 = r16
            oi.b.a.c(r0, r1, r2, r3, r4, r5, r6)
            com.transsion.lib_web.cache.TWebViewAdCacheManager r0 = com.transsion.lib_web.cache.TWebViewAdCacheManager.f55093a
            r15.L$0 = r14
            r15.L$1 = r13
            r15.L$2 = r10
            r15.I$0 = r8
            r15.label = r11
            java.lang.Object r0 = r0.j(r12, r15)
            if (r0 != r9) goto L_0x01b1
            return r9
        L_0x01b1:
            r6 = r14
            r27 = r15
            r14 = r10
            r10 = r13
        L_0x01b6:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0209
            java.lang.Double r13 = r14.getBidEcpmCent()
            java.lang.String r21 = r31.getSceneId()
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r0 = new com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean
            r1 = 0
            java.lang.Boolean r20 = kotlin.coroutines.jvm.internal.Boxing.a(r1)
            r25 = 1656(0x678, float:2.32E-42)
            r26 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r22 = 0
            r23 = 0
            r24 = 107(0x6b, float:1.5E-43)
            r12 = r0
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r6.add(r0)
            java.lang.String r0 = r31.getSceneId()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " H5广告准备好了"
            r1.append(r0)
            java.lang.String r2 = r1.toString()
            r5 = 4
            r12 = 0
            r1 = 5
            r3 = 0
            r4 = 0
            r0 = r31
            r14 = r6
            r6 = r12
            oi.b.a.c(r0, r1, r2, r3, r4, r5, r6)
            goto L_0x0229
        L_0x0209:
            r14 = r6
            java.lang.String r0 = r31.getSceneId()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " H5广告没准备好"
            r1.append(r0)
            java.lang.String r2 = r1.toString()
            r5 = 4
            r6 = 0
            r1 = 5
            r3 = 0
            r4 = 0
            r0 = r31
            oi.b.a.c(r0, r1, r2, r3, r4, r5, r6)
        L_0x0229:
            r13 = r10
            r15 = r27
        L_0x022c:
            r12 = 1
            r29 = 0
            goto L_0x0332
        L_0x0231:
            java.lang.String r0 = r31.getSceneId()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " H5 广告场景关闭"
            r1.append(r0)
            java.lang.String r2 = r1.toString()
            r5 = 4
            r6 = 0
            r1 = 5
            r3 = 0
            r4 = 0
            r0 = r31
            oi.b.a.c(r0, r1, r2, r3, r4, r5, r6)
            goto L_0x022c
        L_0x0251:
            r10 = r6
            com.transsion.ad.scene.c r0 = com.transsion.ad.scene.c.f51561a
            java.lang.String r1 = r31.getSceneId()
            r3 = 0
            boolean r0 = com.transsion.ad.scene.c.d(r0, r1, r3, r11, r2)
            if (r0 != 0) goto L_0x0290
            java.lang.Double r17 = r10.getBidEcpmCent()
            java.lang.String r25 = r31.getSceneId()
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r0 = new com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean
            java.lang.Boolean r24 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            r29 = 1656(0x678, float:2.32E-42)
            r30 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r26 = 0
            r27 = 0
            r28 = 102(0x66, float:1.43E-43)
            r16 = r0
            r18 = r10
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            boolean r0 = r14.add(r0)
            kotlin.coroutines.jvm.internal.Boxing.a(r0)
            goto L_0x022c
        L_0x0290:
            r5 = 4
            r6 = 0
            r1 = 5
            java.lang.String r2 = "包断广告场景关闭"
            r3 = 0
            r4 = 0
            r0 = r31
            oi.b.a.c(r0, r1, r2, r3, r4, r5, r6)
            goto L_0x022c
        L_0x029d:
            com.transsion.ad.scene.c r0 = com.transsion.ad.scene.c.f51561a
            java.lang.String r1 = r31.getSceneId()
            r3 = 0
            boolean r0 = com.transsion.ad.scene.c.d(r0, r1, r3, r11, r2)
            if (r0 != 0) goto L_0x0323
            com.transsion.ad.ps.distribute.PsOfferProvider r0 = com.transsion.ad.ps.distribute.PsOfferProvider.f51552a
            r15.L$0 = r14
            r15.L$1 = r13
            r15.L$2 = r10
            r15.I$0 = r8
            r12 = 1
            r15.label = r12
            java.lang.Object r0 = r0.e(r10, r15)
            if (r0 != r9) goto L_0x02be
            return r9
        L_0x02be:
            r6 = r14
            r28 = r15
            r15 = r10
            r10 = r13
        L_0x02c3:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x02fc
            java.lang.Double r14 = r15.getBidEcpmCent()
            java.lang.String r22 = r31.getSceneId()
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r0 = new com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean
            r29 = 0
            java.lang.Boolean r21 = kotlin.coroutines.jvm.internal.Boxing.a(r29)
            r26 = 1656(0x678, float:2.32E-42)
            r27 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 0
            r24 = 0
            r25 = 102(0x66, float:1.43E-43)
            r13 = r0
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            boolean r0 = r6.add(r0)
            kotlin.coroutines.jvm.internal.Boxing.a(r0)
            r14 = r6
            goto L_0x031f
        L_0x02fc:
            r29 = 0
            java.lang.String r0 = r15.getName()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "PS Offer 获取失败，name = "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r2 = r1.toString()
            r5 = 4
            r13 = 0
            r1 = 5
            r3 = 0
            r4 = 0
            r0 = r31
            r14 = r6
            r6 = r13
            oi.b.a.c(r0, r1, r2, r3, r4, r5, r6)
        L_0x031f:
            r13 = r10
            r15 = r28
            goto L_0x0332
        L_0x0323:
            r12 = 1
            r29 = 0
            r5 = 4
            r6 = 0
            r1 = 5
            java.lang.String r2 = "包断广告场景关闭"
            r3 = 0
            r4 = 0
            r0 = r31
            oi.b.a.c(r0, r1, r2, r3, r4, r5, r6)
        L_0x0332:
            r10 = r12
            r12 = r29
            goto L_0x00a1
        L_0x0337:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.base.AbsAdBidding.d0(java.util.List, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final long e0() {
        if (c.b(c.f51561a, getSceneId(), false, 2, (Object) null) || r0()) {
            return 0;
        }
        return ((long) com.transsion.ad.scene.a.c(com.transsion.ad.scene.a.f51559a, getSceneId(), 0, 2, (Object) null)) * 1000;
    }

    private final BiddingIntermediateMaterialBean l0(List list) {
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            return (BiddingIntermediateMaterialBean) CollectionsKt.x0(list, new AbsAdBidding$getMaxEcpmBiddingPlan$$inlined$thenBy$1(new AbsAdBidding$getMaxEcpmBiddingPlan$$inlined$compareBy$1()));
        }
        b.a.c(this, 5, "getMaxEcpmBiddingPlan() --> biddingList.isNullOrEmpty() == true", (String) null, false, 4, (Object) null);
        return null;
    }

    private final List m0(int i11, List list) {
        Collection collection = list;
        if (collection == null || collection.isEmpty() || i11 <= 0) {
            return new ArrayList();
        }
        return CollectionsKt.U0(CollectionsKt.K0(CollectionsKt.I0(list, new AbsAdBidding$getMaxEcpmBiddingPlanList$$inlined$thenBy$1(new AbsAdBidding$getMaxEcpmBiddingPlanList$$inlined$compareByDescending$1())), i11));
    }

    /* access modifiers changed from: private */
    public final boolean q0(List list) {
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

    private final List s0(List list) {
        double d11;
        double d12;
        Object obj;
        double d13;
        double d14;
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AdPlans adPlans = (AdPlans) it.next();
            String adSource = adPlans.getAdSource();
            if (Intrinsics.c(adSource, AdPlanSourceManager.AdPlanEnum.AD_PLAN_AD_SOURCE_HI.getValue())) {
                arrayList2.add(adPlans);
            } else if (Intrinsics.c(adSource, AdPlanSourceManager.AdPlanEnum.AD_PLAN_AD_SOURCE_H5.getValue())) {
                arrayList3.add(adPlans);
            } else {
                arrayList.add(adPlans);
            }
        }
        Object obj2 = null;
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            if (!it2.hasNext()) {
                obj = null;
            } else {
                obj = it2.next();
                if (it2.hasNext()) {
                    Double bidEcpmCent = ((AdPlans) obj).getBidEcpmCent();
                    if (bidEcpmCent != null) {
                        d13 = bidEcpmCent.doubleValue();
                    } else {
                        d13 = 0.0d;
                    }
                    do {
                        Object next = it2.next();
                        Double bidEcpmCent2 = ((AdPlans) next).getBidEcpmCent();
                        if (bidEcpmCent2 != null) {
                            d14 = bidEcpmCent2.doubleValue();
                        } else {
                            d14 = 0.0d;
                        }
                        if (Double.compare(d13, d14) < 0) {
                            obj = next;
                            d13 = d14;
                        }
                    } while (it2.hasNext());
                }
            }
            AdPlans adPlans2 = (AdPlans) obj;
            if (adPlans2 != null) {
                arrayList.add(adPlans2);
            }
        }
        if (!arrayList3.isEmpty()) {
            Iterator it3 = arrayList3.iterator();
            if (it3.hasNext()) {
                obj2 = it3.next();
                if (it3.hasNext()) {
                    Double bidEcpmCent3 = ((AdPlans) obj2).getBidEcpmCent();
                    if (bidEcpmCent3 != null) {
                        d11 = bidEcpmCent3.doubleValue();
                    } else {
                        d11 = 0.0d;
                    }
                    do {
                        Object next2 = it3.next();
                        Double bidEcpmCent4 = ((AdPlans) next2).getBidEcpmCent();
                        if (bidEcpmCent4 != null) {
                            d12 = bidEcpmCent4.doubleValue();
                        } else {
                            d12 = 0.0d;
                        }
                        if (Double.compare(d11, d12) < 0) {
                            obj2 = next2;
                            d11 = d12;
                        }
                    } while (it3.hasNext());
                }
            }
            AdPlans adPlans3 = (AdPlans) obj2;
            if (adPlans3 != null) {
                arrayList.add(adPlans3);
            }
        }
        if (arrayList.size() > 1) {
            CollectionsKt.A(arrayList, new AbsAdBidding$hiAdPlanDeduplication$$inlined$sortByDescending$1());
        }
        return arrayList;
    }

    private final Object t0(boolean z10, int i11, Continuation continuation) {
        Object g11 = i.g(y0.b(), new AbsAdBidding$innerLoadAd$2(this, z10, i11, (Continuation<? super AbsAdBidding$innerLoadAd$2>) null), continuation);
        if (g11 == IntrinsicsKt.f()) {
            return g11;
        }
        return Unit.f74408a;
    }

    public static /* synthetic */ Object w0(AbsAdBidding absAdBidding, int i11, boolean z10, Continuation continuation, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 1) != 0) {
                i11 = 1;
            }
            if ((i12 & 2) != 0) {
                z10 = false;
            }
            return absAdBidding.v0(i11, z10, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadAd");
    }

    /* access modifiers changed from: private */
    public static final void y0(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, long j11) {
        di.a j02 = absAdBidding.j0();
        if (j02 != null) {
            j02.d(biddingIntermediateMaterialBean, j11);
        }
    }

    /* access modifiers changed from: private */
    public static final void z0(String str) {
        hi.a e11;
        MBAd.a c11 = MBAd.f51109a.c();
        if (c11 != null && (e11 = c11.e()) != null) {
            e11.b(str);
        }
    }

    public final AbsAdBidding J0(AdOverridePendingTransitionManager.AdOverridePendingTransitionEnum adOverridePendingTransitionEnum) {
        this.f51160j = adOverridePendingTransitionEnum;
        return this;
    }

    public final AbsAdBidding K0(Integer num) {
        this.f51159i = num;
        return this;
    }

    public final AbsAdBidding L0(Context context) {
        Intrinsics.h(context, "context");
        this.f51158h = context;
        return this;
    }

    public final AbsAdBidding M0(Map map) {
        this.f51156f = map;
        return this;
    }

    public final AbsAdBidding N0(di.a aVar) {
        this.f51157g = aVar;
        return this;
    }

    public final AbsAdBidding O0(String str) {
        this.f51154d = str;
        return this;
    }

    public final AbsAdBidding P0(String str) {
        this.f51155e = str;
        return this;
    }

    public final void Q0(Activity activity, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, boolean z10) {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        v vVar = v.f51251a;
        if (vVar.b()) {
            if (biddingIntermediateMaterialBean != null) {
                biddingIntermediateMaterialBean.setErrorMsg("当前已经有Activity在展示广告了，请勿重复展示广告!");
            }
            p(biddingIntermediateMaterialBean);
            return;
        }
        vVar.d();
        if (activity instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity == null || (a11 = v.a(appCompatActivity)) == null || k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new AbsAdBidding$startAdActivity$1(biddingIntermediateMaterialBean, activity, this, z10, (Continuation<? super AbsAdBidding$startAdActivity$1>) null), 3, (Object) null) == null) {
            if (biddingIntermediateMaterialBean != null) {
                biddingIntermediateMaterialBean.setErrorMsg("activity is empty");
            }
            p(biddingIntermediateMaterialBean);
            Unit unit = Unit.f74408a;
        }
    }

    public abstract void S(List list, AdPlans adPlans, int i11);

    public boolean U() {
        return false;
    }

    public void V() {
        t1.a.b(this.f51170t, (CancellationException) null, 1, (Object) null);
        com.transsion.ad.bidding.splash.a a11 = com.transsion.ad.bidding.splash.a.f51390n.a(getSceneId());
        if (a11 != null) {
            a11.c(this);
        }
        l b11 = l.f51338j.b(getSceneId());
        if (b11 != null) {
            b11.c(this);
        }
        q b12 = q.f51425j.b(getSceneId());
        if (b12 != null) {
            b12.c(this);
        }
        AbsBiddingBuyOutGemini h02 = h0();
        if (h02 != null) {
            h02.b();
        }
        N0((di.a) null);
        M0((Map) null);
        this.f51158h = null;
        List list = this.f51166p;
        if (list != null) {
            list.clear();
        }
        this.f51164n.removeCallbacksAndMessages((Object) null);
        this.f51167q = null;
        b.a.c(this, 3, "destroy() --> 资源回收", (String) null, false, 4, (Object) null);
    }

    public final int W(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        if (biddingIntermediateMaterialBean != null && AdPlanSourceManager.f51524a.c(biddingIntermediateMaterialBean.getPlans())) {
            return 107;
        }
        return 102;
    }

    public final Object X(Continuation continuation) {
        return i.g(y0.b(), new AbsAdBidding$fetchH5LinkIfH5Ad$2(this, (Continuation<? super AbsAdBidding$fetchH5LinkIfH5Ad$2>) null), continuation);
    }

    public void a(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        AdPlans adPlans;
        String str2;
        AdPlans adPlans2;
        AdPlans adPlans3;
        Double d11;
        Long l11;
        String str3;
        AdPlans adPlans4;
        AdPlans plans;
        AdPlans plans2;
        AdPlans plans3;
        AdPlans plans4;
        super.a(biddingIntermediateMaterialBean);
        ri.c cVar = ri.c.f63032a;
        String p02 = p0();
        String sceneId = getSceneId();
        AdPlans adPlans5 = null;
        if (biddingIntermediateMaterialBean == null || (plans4 = biddingIntermediateMaterialBean.getPlans()) == null) {
            str = null;
        } else {
            str = plans4.getId();
        }
        Integer valueOf = Integer.valueOf(W(biddingIntermediateMaterialBean));
        AdPlanUtil adPlanUtil = AdPlanUtil.f51525a;
        if (biddingIntermediateMaterialBean != null) {
            adPlans = biddingIntermediateMaterialBean.getPlans();
        } else {
            adPlans = null;
        }
        AdMaterialList a11 = adPlanUtil.a(adPlans);
        if (a11 != null) {
            str2 = a11.getId();
        } else {
            str2 = null;
        }
        int a02 = a0();
        b.a aVar = pi.b.f62948a;
        if (biddingIntermediateMaterialBean != null) {
            adPlans2 = biddingIntermediateMaterialBean.getPlans();
        } else {
            adPlans2 = null;
        }
        boolean a12 = aVar.a(adPlans2);
        if (biddingIntermediateMaterialBean != null) {
            adPlans3 = biddingIntermediateMaterialBean.getPlans();
        } else {
            adPlans3 = null;
        }
        RecommendInfo c11 = adPlanUtil.c(adPlans3);
        if (biddingIntermediateMaterialBean == null || (plans3 = biddingIntermediateMaterialBean.getPlans()) == null) {
            d11 = null;
        } else {
            d11 = plans3.getBidEcpmCent();
        }
        if (biddingIntermediateMaterialBean == null || (plans2 = biddingIntermediateMaterialBean.getPlans()) == null) {
            l11 = null;
        } else {
            l11 = plans2.getEcpmCent();
        }
        String o02 = o0();
        if (biddingIntermediateMaterialBean == null || (plans = biddingIntermediateMaterialBean.getPlans()) == null) {
            str3 = null;
        } else {
            str3 = plans.getAdSource();
        }
        ri.c.b(cVar, p02, sceneId, str, valueOf, str2, a02, a12, (Map) null, c11, d11, l11, o02, str3, 128, (Object) null);
        com.transsion.ad.strategy.b bVar = com.transsion.ad.strategy.b.f51585a;
        if (biddingIntermediateMaterialBean != null) {
            adPlans4 = biddingIntermediateMaterialBean.getPlans();
        } else {
            adPlans4 = null;
        }
        bVar.j(adPlans4, Z(), getLogTag(), getSceneId());
        PsDbManager psDbManager = PsDbManager.f51547a;
        if (biddingIntermediateMaterialBean != null) {
            adPlans5 = biddingIntermediateMaterialBean.getPlans();
        }
        psDbManager.k(adPlans5);
        l(biddingIntermediateMaterialBean);
    }

    public abstract int a0();

    public void b(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.b(biddingIntermediateMaterialBean);
        m(biddingIntermediateMaterialBean);
    }

    public Object b0(Continuation continuation) {
        return AdPlansStorageManager.f51511a.h(getSceneId(), g0(), getLogTag(), new AdPlanSourceManager.AdPlanEnum[0], continuation);
    }

    public void c(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        AdPlans adPlans;
        String str;
        AdPlans adPlans2;
        String str2;
        AdPlans adPlans3;
        AdPlans adPlans4;
        Double d11;
        Long l11;
        String str3;
        AdPlans plans;
        AdPlans plans2;
        AdPlans plans3;
        AdPlans plans4;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = biddingIntermediateMaterialBean;
        super.c(biddingIntermediateMaterialBean);
        if (biddingIntermediateMaterialBean2 != null) {
            biddingIntermediateMaterialBean2.setExpend(Boolean.TRUE);
        }
        AttributionProduceManager attributionProduceManager = AttributionProduceManager.f51538c;
        AdPlans adPlans5 = null;
        if (biddingIntermediateMaterialBean2 != null) {
            adPlans = biddingIntermediateMaterialBean.getPlans();
        } else {
            adPlans = null;
        }
        attributionProduceManager.m(adPlans);
        ri.c cVar = ri.c.f63032a;
        String p02 = p0();
        String sceneId = getSceneId();
        if (biddingIntermediateMaterialBean2 == null || (plans4 = biddingIntermediateMaterialBean.getPlans()) == null) {
            str = null;
        } else {
            str = plans4.getId();
        }
        Integer valueOf = Integer.valueOf(W(biddingIntermediateMaterialBean));
        AdPlanUtil adPlanUtil = AdPlanUtil.f51525a;
        if (biddingIntermediateMaterialBean2 != null) {
            adPlans2 = biddingIntermediateMaterialBean.getPlans();
        } else {
            adPlans2 = null;
        }
        AdMaterialList a11 = adPlanUtil.a(adPlans2);
        if (a11 != null) {
            str2 = a11.getId();
        } else {
            str2 = null;
        }
        int a02 = a0();
        b.a aVar = pi.b.f62948a;
        if (biddingIntermediateMaterialBean2 != null) {
            adPlans3 = biddingIntermediateMaterialBean.getPlans();
        } else {
            adPlans3 = null;
        }
        boolean a12 = aVar.a(adPlans3);
        if (biddingIntermediateMaterialBean2 != null) {
            adPlans4 = biddingIntermediateMaterialBean.getPlans();
        } else {
            adPlans4 = null;
        }
        RecommendInfo c11 = adPlanUtil.c(adPlans4);
        if (biddingIntermediateMaterialBean2 == null || (plans3 = biddingIntermediateMaterialBean.getPlans()) == null) {
            d11 = null;
        } else {
            d11 = plans3.getBidEcpmCent();
        }
        if (biddingIntermediateMaterialBean2 == null || (plans2 = biddingIntermediateMaterialBean.getPlans()) == null) {
            l11 = null;
        } else {
            l11 = plans2.getEcpmCent();
        }
        String o02 = o0();
        if (biddingIntermediateMaterialBean2 == null || (plans = biddingIntermediateMaterialBean.getPlans()) == null) {
            str3 = null;
        } else {
            str3 = plans.getAdSource();
        }
        ri.c.h(cVar, p02, sceneId, str, valueOf, str2, a02, a12, (Map) null, c11, d11, l11, o02, str3, 128, (Object) null);
        PsDbManager psDbManager = PsDbManager.f51547a;
        if (biddingIntermediateMaterialBean2 != null) {
            adPlans5 = biddingIntermediateMaterialBean.getPlans();
        }
        psDbManager.l(adPlans5);
        n(biddingIntermediateMaterialBean);
    }

    public void d(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, long j11) {
        String str;
        String str2;
        AdPlans adPlans;
        String str3;
        AdPlans adPlans2;
        String str4;
        String str5;
        AdPlans plans;
        AdPlans plans2;
        AdPlans plans3;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = biddingIntermediateMaterialBean;
        long j12 = j11;
        super.d(biddingIntermediateMaterialBean, j11);
        if (biddingIntermediateMaterialBean2 == null || (plans3 = biddingIntermediateMaterialBean.getPlans()) == null) {
            str = null;
        } else {
            str = plans3.getName();
        }
        b.a.c(this, 0, "onBiddingBuyOutDisplayTimestamp() --> name = " + str + " --> displayTimestamp = " + j12, (String) null, false, 5, (Object) null);
        ri.c cVar = ri.c.f63032a;
        String p02 = p0();
        String sceneId = getSceneId();
        if (biddingIntermediateMaterialBean2 == null || (plans2 = biddingIntermediateMaterialBean.getPlans()) == null) {
            str2 = null;
        } else {
            str2 = plans2.getId();
        }
        AdPlanUtil adPlanUtil = AdPlanUtil.f51525a;
        if (biddingIntermediateMaterialBean2 != null) {
            adPlans = biddingIntermediateMaterialBean.getPlans();
        } else {
            adPlans = null;
        }
        AdMaterialList a11 = adPlanUtil.a(adPlans);
        if (a11 != null) {
            str3 = a11.getId();
        } else {
            str3 = null;
        }
        int a02 = a0();
        b.a aVar = pi.b.f62948a;
        if (biddingIntermediateMaterialBean2 != null) {
            adPlans2 = biddingIntermediateMaterialBean.getPlans();
        } else {
            adPlans2 = null;
        }
        boolean a12 = aVar.a(adPlans2);
        String o02 = o0();
        if (biddingIntermediateMaterialBean2 != null) {
            str4 = Integer.valueOf(biddingIntermediateMaterialBean.getAdSource()).toString();
        } else {
            str4 = null;
        }
        if (biddingIntermediateMaterialBean2 == null || (plans = biddingIntermediateMaterialBean.getPlans()) == null) {
            str5 = null;
        } else {
            str5 = plans.getAdSource();
        }
        cVar.d(p02, sceneId, str2, j11, str3, a02, a12, o02, str4, str5);
        this.f51168r.post(new h(this, biddingIntermediateMaterialBean2, j12));
    }

    public void f(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        boolean z10;
        AdPlans adPlans;
        AdPlans plans;
        super.f(biddingIntermediateMaterialBean);
        if (biddingIntermediateMaterialBean == null || (plans = biddingIntermediateMaterialBean.getPlans()) == null) {
            z10 = false;
        } else {
            z10 = plans.getH5LinkPreload();
        }
        AdPlanUtil adPlanUtil = AdPlanUtil.f51525a;
        String str = null;
        if (biddingIntermediateMaterialBean != null) {
            adPlans = biddingIntermediateMaterialBean.getPlans();
        } else {
            adPlans = null;
        }
        AdMaterialList a11 = adPlanUtil.a(adPlans);
        if (a11 != null) {
            str = a11.getH5Link();
        }
        if (z10 && !TextUtils.isEmpty(str)) {
            AdUrlParameterManager adUrlParameterManager = AdUrlParameterManager.f51571a;
            if (str == null) {
                str = "";
            }
            this.f51168r.post(new c(adUrlParameterManager.b(str, "on Ad show")));
        }
    }

    public final Context f0() {
        return this.f51158h;
    }

    public void g(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.g(biddingIntermediateMaterialBean);
        o(biddingIntermediateMaterialBean);
    }

    public final Map g0() {
        Map map = this.f51156f;
        if (map == null) {
            return MapsKt.h();
        }
        return map;
    }

    public String getClassTag() {
        return b.a.a(this);
    }

    public String getSceneId() {
        String str = this.f51154d;
        if (str == null) {
            return "";
        }
        return str;
    }

    public void h(TAdErrorCode tAdErrorCode, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.h(tAdErrorCode, biddingIntermediateMaterialBean);
        p(biddingIntermediateMaterialBean);
    }

    public abstract AbsBiddingBuyOutGemini h0();

    public void i(TAdErrorCode tAdErrorCode) {
        String str;
        super.i(tAdErrorCode);
        if (tAdErrorCode != null) {
            str = tAdErrorCode.getErrorMessage();
        } else {
            str = null;
        }
        b.a.c(this, 6, "onBiddingError() --> errorMessage = " + str, (String) null, false, 12, (Object) null);
        this.f51162l.set(false);
        this.f51168r.post(new e(this, tAdErrorCode));
    }

    public final Integer i0() {
        return this.f51159i;
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Integer num;
        Double d11;
        String str;
        String str2;
        Double d12;
        String str3;
        String str4;
        AdPlans plans;
        AdPlans plans2;
        AdPlans plans3;
        AdPlans plans4;
        AdPlans plans5;
        super.j(biddingIntermediateMaterialBean);
        this.f51167q = biddingIntermediateMaterialBean;
        ri.c cVar = ri.c.f63032a;
        String p02 = p0();
        String sceneId = getSceneId();
        String str5 = null;
        if (biddingIntermediateMaterialBean != null) {
            num = Integer.valueOf(biddingIntermediateMaterialBean.getAdSource());
        } else {
            num = null;
        }
        int a02 = a0();
        if (biddingIntermediateMaterialBean != null) {
            d11 = biddingIntermediateMaterialBean.getEcpm();
        } else {
            d11 = null;
        }
        if (biddingIntermediateMaterialBean == null || (plans5 = biddingIntermediateMaterialBean.getPlans()) == null) {
            str = null;
        } else {
            str = plans5.getId();
        }
        if (biddingIntermediateMaterialBean == null || (plans4 = biddingIntermediateMaterialBean.getPlans()) == null) {
            str2 = null;
        } else {
            str2 = plans4.getName();
        }
        String str6 = "竞价成功 --> ecpm = " + d11 + " -- plans?.id = " + str + " -- plans?.name = " + str2;
        BiddingStateEnum biddingStateEnum = BiddingStateEnum.BIDDING_REPORT_BIDDING_SUCCESS;
        if (biddingIntermediateMaterialBean != null) {
            d12 = biddingIntermediateMaterialBean.getEcpm();
        } else {
            d12 = null;
        }
        String valueOf = String.valueOf(d12);
        if (biddingIntermediateMaterialBean == null || (plans3 = biddingIntermediateMaterialBean.getPlans()) == null) {
            str3 = null;
        } else {
            str3 = plans3.getId();
        }
        String valueOf2 = String.valueOf(str3);
        if (biddingIntermediateMaterialBean == null || (plans2 = biddingIntermediateMaterialBean.getPlans()) == null) {
            str4 = null;
        } else {
            str4 = plans2.getName();
        }
        String valueOf3 = String.valueOf(str4);
        String o02 = o0();
        if (!(biddingIntermediateMaterialBean == null || (plans = biddingIntermediateMaterialBean.getPlans()) == null)) {
            str5 = plans.getAdSource();
        }
        cVar.e(p02, sceneId, num, a02, biddingStateEnum, str6, (String) null, valueOf, valueOf2, valueOf3, o02, str5);
        this.f51162l.set(false);
        this.f51168r.post(new b(this, biddingIntermediateMaterialBean));
    }

    public final di.a j0() {
        return this.f51157g;
    }

    public void k(List list) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        List<BiddingIntermediateMaterialBean> list2 = list;
        super.k(list);
        if (list2 != null) {
            for (BiddingIntermediateMaterialBean biddingIntermediateMaterialBean : list2) {
                biddingIntermediateMaterialBean.setSceneSubId(o0());
                biddingIntermediateMaterialBean.setSceneId(getSceneId());
                ri.c cVar = ri.c.f63032a;
                String p02 = p0();
                String sceneId = getSceneId();
                int adSource = biddingIntermediateMaterialBean.getAdSource();
                int a02 = a0();
                Double ecpm = biddingIntermediateMaterialBean.getEcpm();
                AdPlans plans = biddingIntermediateMaterialBean.getPlans();
                if (plans != null) {
                    str = plans.getId();
                } else {
                    str = null;
                }
                AdPlans plans2 = biddingIntermediateMaterialBean.getPlans();
                if (plans2 != null) {
                    str2 = plans2.getName();
                } else {
                    str2 = null;
                }
                String str6 = "竞价成功 --> ecpm = " + ecpm + " -- plans?.id = " + str + " -- plans?.name = " + str2;
                BiddingStateEnum biddingStateEnum = BiddingStateEnum.BIDDING_REPORT_BIDDING_SUCCESS;
                String valueOf = String.valueOf(biddingIntermediateMaterialBean.getEcpm());
                AdPlans plans3 = biddingIntermediateMaterialBean.getPlans();
                if (plans3 != null) {
                    str3 = plans3.getId();
                } else {
                    str3 = null;
                }
                String valueOf2 = String.valueOf(str3);
                AdPlans plans4 = biddingIntermediateMaterialBean.getPlans();
                if (plans4 != null) {
                    str4 = plans4.getName();
                } else {
                    str4 = null;
                }
                String valueOf3 = String.valueOf(str4);
                String o02 = o0();
                AdPlans plans5 = biddingIntermediateMaterialBean.getPlans();
                if (plans5 != null) {
                    str5 = plans5.getAdSource();
                } else {
                    str5 = null;
                }
                cVar.e(p02, sceneId, Integer.valueOf(adSource), a02, biddingStateEnum, str6, (String) null, valueOf, valueOf2, valueOf3, o02, str5);
            }
        }
        this.f51162l.set(false);
        this.f51168r.post(new j(this, list2));
    }

    public final Handler k0() {
        return this.f51168r;
    }

    public void l(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        AdPlans plans;
        if (biddingIntermediateMaterialBean == null || (plans = biddingIntermediateMaterialBean.getPlans()) == null) {
            str = null;
        } else {
            str = plans.getName();
        }
        b.a.c(this, 0, "onBiddingWrapperAdClick() --> name = " + str, (String) null, false, 5, (Object) null);
        this.f51168r.post(new g(this, biddingIntermediateMaterialBean));
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        AdPlans plans;
        if (biddingIntermediateMaterialBean == null || (plans = biddingIntermediateMaterialBean.getPlans()) == null) {
            str = null;
        } else {
            str = plans.getName();
        }
        b.a.c(this, 0, "onBiddingWrapperAdClose() --> name = " + str, (String) null, false, 5, (Object) null);
        v vVar = v.f51251a;
        if (vVar.a(a0())) {
            vVar.c();
        }
        this.f51168r.post(new a(this, biddingIntermediateMaterialBean));
    }

    public void n(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        AdPlans plans;
        AdPlans adPlans = null;
        if (biddingIntermediateMaterialBean == null || (plans = biddingIntermediateMaterialBean.getPlans()) == null) {
            str = null;
        } else {
            str = plans.getName();
        }
        b.a.c(this, 0, "onBiddingWrapperAdDisplay() --> name = " + str, (String) null, false, 5, (Object) null);
        NonAdShowedTimesManager nonAdShowedTimesManager = NonAdShowedTimesManager.f51492a;
        if (biddingIntermediateMaterialBean != null) {
            adPlans = biddingIntermediateMaterialBean.getPlans();
        }
        nonAdShowedTimesManager.c(adPlans);
        AdSceneDisplayLimitManager.f51557a.b(getSceneId());
        this.f51168r.post(new f(this, biddingIntermediateMaterialBean));
    }

    public final BiddingIntermediateMaterialBean n0() {
        return this.f51167q;
    }

    public void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        AdPlans plans;
        if (biddingIntermediateMaterialBean == null || (plans = biddingIntermediateMaterialBean.getPlans()) == null) {
            str = null;
        } else {
            str = plans.getName();
        }
        b.a.c(this, 0, "onBiddingWrapperAdRewarded() --> name = " + str, (String) null, false, 5, (Object) null);
        this.f51168r.post(new d(this, biddingIntermediateMaterialBean));
    }

    /* access modifiers changed from: protected */
    public final String o0() {
        return this.f51155e;
    }

    public void onClick(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        String str;
        Double d11;
        AdPlans plans;
        AdPlans plans2;
        String str2;
        String str3;
        TAdNativeInfo nativeInfo;
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onClick(tAdNativeInfo, additionalInfo);
        String str4 = null;
        if (a0() == 2) {
            BiddingIntermediateMaterialBean n02 = n0();
            if (n02 == null || (nativeInfo = n02.getNativeInfo()) == null) {
                str2 = null;
            } else {
                str2 = nativeInfo.getAdId();
            }
            if (tAdNativeInfo != null) {
                str3 = tAdNativeInfo.getAdId();
            } else {
                str3 = null;
            }
            if (!TextUtils.equals(str2, str3)) {
                return;
            }
        }
        ri.c cVar = ri.c.f63032a;
        String p02 = p0();
        String sceneId = getSceneId();
        BiddingIntermediateMaterialBean n03 = n0();
        if (n03 == null || (plans2 = n03.getPlans()) == null) {
            str = null;
        } else {
            str = plans2.getId();
        }
        Integer source = additionalInfo.getSource();
        String codeSeatId = additionalInfo.getCodeSeatId();
        int a02 = a0();
        BiddingIntermediateMaterialBean n04 = n0();
        if (n04 != null) {
            d11 = n04.getEcpm();
        } else {
            d11 = null;
        }
        String o02 = o0();
        BiddingIntermediateMaterialBean n05 = n0();
        if (!(n05 == null || (plans = n05.getPlans()) == null)) {
            str4 = plans.getAdSource();
        }
        ri.c.b(cVar, p02, sceneId, str, source, codeSeatId, a02, false, (Map) null, (RecommendInfo) null, d11, (Long) null, o02, str4, 128, (Object) null);
        l(n0());
    }

    public void onClosed(int i11) {
        super.onClosed(i11);
        m(n0());
    }

    public void onLoadFailure(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadFailure(tAdErrorCode, additionalInfo);
        t1 unused = k.d(this.f51171u, (CoroutineContext) null, (CoroutineStart) null, new AbsAdBidding$onLoadFailure$1(this, additionalInfo, tAdErrorCode, (Continuation<? super AbsAdBidding$onLoadFailure$1>) null), 3, (Object) null);
    }

    public void onLoadSuccess(AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadSuccess(additionalInfo);
        t1 unused = k.d(this.f51171u, (CoroutineContext) null, (CoroutineStart) null, new AbsAdBidding$onLoadSuccess$1(this, additionalInfo, (Continuation<? super AbsAdBidding$onLoadSuccess$1>) null), 3, (Object) null);
    }

    public void onLog(int i11, String str, String str2, boolean z10) {
        b.a.b(this, i11, str, str2, z10);
    }

    public void onRewarded() {
        super.onRewarded();
        o(n0());
    }

    public void onShow(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        String str;
        Double d11;
        AdPlans plans;
        AdPlans plans2;
        String str2;
        String str3;
        TAdNativeInfo nativeInfo;
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShow(tAdNativeInfo, additionalInfo);
        String str4 = null;
        if (a0() == 2) {
            BiddingIntermediateMaterialBean n02 = n0();
            if (n02 == null || (nativeInfo = n02.getNativeInfo()) == null) {
                str2 = null;
            } else {
                str2 = nativeInfo.getAdId();
            }
            if (tAdNativeInfo != null) {
                str3 = tAdNativeInfo.getAdId();
            } else {
                str3 = null;
            }
            if (!TextUtils.equals(str2, str3)) {
                return;
            }
        }
        ri.c cVar = ri.c.f63032a;
        String p02 = p0();
        String sceneId = getSceneId();
        BiddingIntermediateMaterialBean n03 = n0();
        if (n03 == null || (plans2 = n03.getPlans()) == null) {
            str = null;
        } else {
            str = plans2.getId();
        }
        Integer source = additionalInfo.getSource();
        String codeSeatId = additionalInfo.getCodeSeatId();
        int a02 = a0();
        BiddingIntermediateMaterialBean n04 = n0();
        if (n04 != null) {
            d11 = n04.getEcpm();
        } else {
            d11 = null;
        }
        String o02 = o0();
        BiddingIntermediateMaterialBean n05 = n0();
        if (!(n05 == null || (plans = n05.getPlans()) == null)) {
            str4 = plans.getAdSource();
        }
        ri.c.h(cVar, p02, sceneId, str, source, codeSeatId, a02, false, (Map) null, (RecommendInfo) null, d11, (Long) null, o02, str4, 128, (Object) null);
        n(n0());
    }

    public void onShowError(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        String str;
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShowError(tAdErrorCode, additionalInfo);
        if (tAdErrorCode != null) {
            str = tAdErrorCode.getErrorMessage();
        } else {
            str = null;
        }
        String placementId = additionalInfo.getPlacementId();
        b.a.c(this, 6, "onShowError() --> errorMessage = " + str + " --> placementId = " + placementId, (String) null, false, 12, (Object) null);
        p(n0());
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        AdPlans plans;
        String str2 = null;
        if (biddingIntermediateMaterialBean == null || (plans = biddingIntermediateMaterialBean.getPlans()) == null) {
            str = null;
        } else {
            str = plans.getName();
        }
        if (biddingIntermediateMaterialBean != null) {
            str2 = biddingIntermediateMaterialBean.getErrorMsg();
        }
        b.a.c(this, 0, "onBiddingWrapperAdShowError() --> name = " + str + " --> msg = " + str2, (String) null, false, 13, (Object) null);
        v vVar = v.f51251a;
        if (vVar.a(a0())) {
            vVar.c();
        }
        this.f51168r.post(new i(this, biddingIntermediateMaterialBean));
    }

    /* access modifiers changed from: protected */
    public final String p0() {
        return this.f51163m;
    }

    public abstract boolean r0();

    /* access modifiers changed from: protected */
    public final boolean u0(AdPlans adPlans) {
        Double d11;
        double d12;
        if (adPlans != null) {
            d11 = adPlans.getBidEcpmCent();
        } else {
            d11 = null;
        }
        if (d11 != null) {
            Double bidEcpmCent = adPlans.getBidEcpmCent();
            if (bidEcpmCent != null) {
                d12 = bidEcpmCent.doubleValue();
            } else {
                d12 = 0.0d;
            }
            if (d12 == 0.0d) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object v0(int r18, boolean r19, kotlin.coroutines.Continuation r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r20
            boolean r3 = r2 instanceof com.transsion.ad.bidding.base.AbsAdBidding$loadAd$1
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.transsion.ad.bidding.base.AbsAdBidding$loadAd$1 r3 = (com.transsion.ad.bidding.base.AbsAdBidding$loadAd$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001e
        L_0x0019:
            com.transsion.ad.bidding.base.AbsAdBidding$loadAd$1 r3 = new com.transsion.ad.bidding.base.AbsAdBidding$loadAd$1
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r5 = r3.label
            r6 = 2
            r7 = 1
            r8 = 1101(0x44d, float:1.543E-42)
            if (r5 == 0) goto L_0x0048
            if (r5 == r7) goto L_0x003d
            if (r5 != r6) goto L_0x0035
            kotlin.ResultKt.b(r2)
            goto L_0x0150
        L_0x0035:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x003d:
            boolean r1 = r3.Z$0
            int r5 = r3.I$0
            kotlin.ResultKt.b(r2)
            r9 = r1
            r1 = r5
            goto L_0x00f3
        L_0x0048:
            kotlin.ResultKt.b(r2)
            com.transsion.ad.strategy.t r2 = com.transsion.ad.strategy.t.f51606a
            boolean r2 = r2.a()
            if (r2 == 0) goto L_0x0060
            com.hisavana.common.bean.TAdErrorCode r1 = new com.hisavana.common.bean.TAdErrorCode
            java.lang.String r2 = "青少年模式，不展示广告"
            r1.<init>(r8, r2)
            r0.i(r1)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x0060:
            if (r1 <= r7) goto L_0x0075
            int r2 = r17.a0()
            if (r2 == r6) goto L_0x0075
            com.hisavana.common.bean.TAdErrorCode r1 = new com.hisavana.common.bean.TAdErrorCode
            java.lang.String r2 = "只有Native类型才可以一次加载多个广告"
            r1.<init>(r8, r2)
            r0.i(r1)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x0075:
            if (r1 >= r7) goto L_0x0084
            com.hisavana.common.bean.TAdErrorCode r1 = new com.hisavana.common.bean.TAdErrorCode
            java.lang.String r2 = "fetchCount can not be less than 1"
            r1.<init>(r8, r2)
            r0.i(r1)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x0084:
            java.util.concurrent.atomic.AtomicBoolean r2 = r0.f51162l
            boolean r2 = r2.get()
            if (r2 == 0) goto L_0x0099
            com.hisavana.common.bean.TAdErrorCode r1 = new com.hisavana.common.bean.TAdErrorCode
            java.lang.String r2 = "isLoading -- Try again when it's a little thicker"
            r1.<init>(r8, r2)
            r0.i(r1)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x0099:
            java.util.concurrent.atomic.AtomicBoolean r2 = r0.f51162l
            r2.set(r7)
            com.transsion.ad.bidding.base.v r2 = com.transsion.ad.bidding.base.v.f51251a
            boolean r5 = r2.b()
            if (r5 == 0) goto L_0x00bd
            int r5 = r17.a0()
            boolean r2 = r2.a(r5)
            if (r2 == 0) goto L_0x00bd
            com.hisavana.common.bean.TAdErrorCode r1 = new com.hisavana.common.bean.TAdErrorCode
            java.lang.String r2 = "activity ad is showing"
            r1.<init>(r8, r2)
            r0.i(r1)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x00bd:
            ti.n r2 = ti.n.f63665a
            java.lang.String r2 = r2.b()
            r0.f51163m = r2
            ri.c r9 = ri.c.f63032a
            java.lang.String r10 = r17.p0()
            java.lang.String r11 = r17.getSceneId()
            int r12 = r17.a0()
            java.lang.String r14 = ""
            java.lang.String r15 = r17.o0()
            r13 = 105(0x69, float:1.47E-43)
            r9.l(r10, r11, r12, r13, r14, r15)
            com.transsion.ad.scene.SceneInterceptManager r2 = com.transsion.ad.scene.SceneInterceptManager.f51558a
            java.lang.String r5 = r17.getSceneId()
            r3.I$0 = r1
            r9 = r19
            r3.Z$0 = r9
            r3.label = r7
            java.lang.Object r2 = r2.a(r5, r3)
            if (r2 != r4) goto L_0x00f3
            return r4
        L_0x00f3:
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r5 = r2.getFirst()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x012e
            ri.c r10 = ri.c.f63032a
            java.lang.String r11 = r0.f51163m
            java.lang.String r12 = r17.getSceneId()
            int r13 = r17.a0()
            java.lang.Object r1 = r2.getSecond()
            r15 = r1
            java.lang.String r15 = (java.lang.String) r15
            java.lang.String r16 = r17.o0()
            r14 = 105(0x69, float:1.47E-43)
            r10.k(r11, r12, r13, r14, r15, r16)
            com.hisavana.common.bean.TAdErrorCode r1 = new com.hisavana.common.bean.TAdErrorCode
            java.lang.Object r2 = r2.getSecond()
            java.lang.String r2 = (java.lang.String) r2
            r1.<init>(r8, r2)
            r0.i(r1)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x012e:
            boolean r2 = r17.U()
            if (r2 == 0) goto L_0x0147
            android.content.Context r2 = r17.f0()
            if (r2 != 0) goto L_0x0147
            com.hisavana.common.bean.TAdErrorCode r1 = new com.hisavana.common.bean.TAdErrorCode
            java.lang.String r2 = "context is null"
            r1.<init>(r8, r2)
            r0.i(r1)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x0147:
            r3.label = r6
            java.lang.Object r1 = r0.t0(r9, r1, r3)
            if (r1 != r4) goto L_0x0150
            return r4
        L_0x0150:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.base.AbsAdBidding.v0(int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract void x0(String str);
}
