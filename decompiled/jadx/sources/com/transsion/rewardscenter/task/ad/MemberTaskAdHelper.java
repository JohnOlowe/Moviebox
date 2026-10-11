package com.transsion.rewardscenter.task.ad;

import android.content.Context;
import android.util.AttributeSet;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.base.u;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.rewardscenter.task.ad.v;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class MemberTaskAdHelper extends BaseStageTaskAdHelper {

    /* renamed from: r  reason: collision with root package name */
    public static final a f59892r = new a((DefaultConstructorMarker) null);

    /* renamed from: s  reason: collision with root package name */
    public static final int f59893s = 8;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final Lazy f59894t = LazyKt.b(new e());
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public static final Lazy f59895u = LazyKt.b(new f());
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final Context f59896g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final n0 f59897h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public BiddingSspNativeManager f59898i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public Function1 f59899j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public BiddingSspNativeManager f59900k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public Function1 f59901l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public BiddingVideoManager f59902m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public Function1 f59903n;

    /* renamed from: o  reason: collision with root package name */
    private final c f59904o = new c(this);

    /* renamed from: p  reason: collision with root package name */
    private final b f59905p = new b(this);
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public final MemberTaskAdHelper$rewardAdListener$1 f59906q = new MemberTaskAdHelper$rewardAdListener$1(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return ((Number) MemberTaskAdHelper.f59895u.getValue()).intValue();
        }

        public final int b() {
            return ((Number) MemberTaskAdHelper.f59894t.getValue()).intValue();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MemberTaskAdHelper f59907d;

        b(MemberTaskAdHelper memberTaskAdHelper) {
            this.f59907d = memberTaskAdHelper;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            Function1 I = this.f59907d.f59901l;
            if (I != null) {
                I.invoke(CollectionsKt.l());
            }
        }

        public void k(List list) {
            boolean z10;
            Function1 I;
            super.k(list);
            if (list != null) {
                MemberTaskAdHelper memberTaskAdHelper = this.f59907d;
                Iterable<BiddingIntermediateMaterialBean> D = memberTaskAdHelper.W("MemberTaskRegularNativeScene", list, Boolean.FALSE);
                ArrayList arrayList = new ArrayList(CollectionsKt.v(D, 10));
                for (BiddingIntermediateMaterialBean x10 : D) {
                    arrayList.add(x(x10));
                }
                boolean z11 = false;
                if (memberTaskAdHelper.u() <= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (memberTaskAdHelper.t() <= 0) {
                    z11 = true;
                }
                if (z10) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object next : arrayList) {
                        if (!((v.a) next).k()) {
                            arrayList2.add(next);
                        }
                    }
                    arrayList = arrayList2;
                }
                if (z11) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object next2 : arrayList) {
                        if (((v.a) next2).k()) {
                            arrayList3.add(next2);
                        }
                    }
                    arrayList = arrayList3;
                }
                if (!arrayList.isEmpty() && (I = memberTaskAdHelper.f59901l) != null) {
                    I.invoke(arrayList);
                }
            }
        }

        public final v.a x(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            Intrinsics.h(biddingIntermediateMaterialBean, "bean");
            return new v.a(biddingIntermediateMaterialBean, (NativeWrapperAdView) null, (r) null, (u) null, (AdTaskState) null, this.f59907d.g(biddingIntermediateMaterialBean), this.f59907d.i(biddingIntermediateMaterialBean), false, 0, TTAdConstant.VIDEO_URL_CODE, (DefaultConstructorMarker) null);
        }
    }

    /* compiled from: source */
    public static final class c extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MemberTaskAdHelper f59908d;

        c(MemberTaskAdHelper memberTaskAdHelper) {
            this.f59908d = memberTaskAdHelper;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            Function1 N = this.f59908d.f59899j;
            if (N != null) {
                N.invoke(CollectionsKt.l());
            }
        }

        public void k(List list) {
            super.k(list);
            if (list != null) {
                MemberTaskAdHelper memberTaskAdHelper = this.f59908d;
                List D = memberTaskAdHelper.W("MemberTaskStageNativeScene", list, Boolean.TRUE);
                Function1 N = memberTaskAdHelper.f59899j;
                if (N != null) {
                    Iterable<BiddingIntermediateMaterialBean> iterable = D;
                    ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
                    for (BiddingIntermediateMaterialBean x10 : iterable) {
                        arrayList.add(x(x10));
                    }
                    N.invoke(arrayList);
                }
            }
        }

        public final v.c x(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = biddingIntermediateMaterialBean;
            Intrinsics.h(biddingIntermediateMaterialBean2, "bean");
            return new v.c(biddingIntermediateMaterialBean2, (NativeWrapperAdView) null, (r) null, (u) null, (AdTaskState) null, this.f59908d.g(biddingIntermediateMaterialBean2), false, 0, 0, 478, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MemberTaskAdHelper(Context context, n0 n0Var) {
        super(context, n0Var);
        Intrinsics.h(context, "context");
        this.f59896g = context;
        this.f59897h = n0Var;
    }

    private final void T() {
        BiddingSspNativeManager biddingSspNativeManager = this.f59900k;
        if (biddingSspNativeManager != null) {
            biddingSspNativeManager.N0((di.a) null);
        }
        BiddingSspNativeManager biddingSspNativeManager2 = this.f59900k;
        if (biddingSspNativeManager2 != null) {
            biddingSspNativeManager2.V();
        }
        this.f59900k = null;
    }

    private final void U() {
        BiddingVideoManager biddingVideoManager = this.f59902m;
        if (biddingVideoManager != null) {
            biddingVideoManager.N0((di.a) null);
        }
        BiddingVideoManager biddingVideoManager2 = this.f59902m;
        if (biddingVideoManager2 != null) {
            biddingVideoManager2.V();
        }
        this.f59902m = null;
    }

    private final void V() {
        BiddingSspNativeManager biddingSspNativeManager = this.f59898i;
        if (biddingSspNativeManager != null) {
            biddingSspNativeManager.N0((di.a) null);
        }
        BiddingSspNativeManager biddingSspNativeManager2 = this.f59898i;
        if (biddingSspNativeManager2 != null) {
            biddingSspNativeManager2.V();
        }
        this.f59898i = null;
    }

    /* access modifiers changed from: private */
    public final List W(String str, List list, Boolean bool) {
        String str2;
        String str3;
        Iterator it = list.iterator();
        while (true) {
            str2 = "Regular";
            if (!it.hasNext()) {
                break;
            }
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = (BiddingIntermediateMaterialBean) it.next();
            a.C0299a aVar = lg.a.f27369a;
            if (Intrinsics.c(bool, Boolean.TRUE)) {
                str2 = "Stage";
            }
            String g11 = g(biddingIntermediateMaterialBean);
            a.C0299a.f(aVar, "StageTaskAd", "MemberTaskAdHelper ----> " + str2 + " loaded item, packageName: " + g11, false, 4, (Object) null);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object next : CollectionsKt.I0(list, new MemberTaskAdHelper$filterAds$$inlined$sortedByDescending$1())) {
            if (hashSet.add(g((BiddingIntermediateMaterialBean) next))) {
                arrayList.add(next);
            }
        }
        ArrayList<BiddingIntermediateMaterialBean> arrayList2 = new ArrayList<>();
        for (Object next2 : arrayList) {
            if (!u.f59977a.m(str, g((BiddingIntermediateMaterialBean) next2))) {
                arrayList2.add(next2);
            }
        }
        for (BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 : arrayList2) {
            a.C0299a aVar2 = lg.a.f27369a;
            if (Intrinsics.c(bool, Boolean.TRUE)) {
                str3 = "Stage";
            } else {
                str3 = str2;
            }
            String g12 = g(biddingIntermediateMaterialBean2);
            a.C0299a.f(aVar2, "StageTaskAd", "MemberTaskAdHelper ----> " + str3 + " filtered item, packageName: " + g12, false, 4, (Object) null);
        }
        return arrayList2;
    }

    /* access modifiers changed from: private */
    public static final int a0() {
        return com.transsion.ad.scene.a.f51559a.g("MemberTaskRegularNativeScene");
    }

    /* access modifiers changed from: private */
    public static final int b0() {
        return com.transsion.ad.scene.a.f51559a.g("MemberTaskStageNativeScene");
    }

    public final void Q(v.a aVar) {
        Intrinsics.h(aVar, "data");
        if (!aVar.f()) {
            aVar.n(true);
            a.C0299a.f(lg.a.f27369a, "StageTaskAd", "MemberTaskAdHelper ----> bindRegularNativeAd", false, 4, (Object) null);
            if (this.f59900k == null) {
                R();
            }
            aVar.p(new NativeWrapperAdView(this.f59896g, (AttributeSet) null, 2, (DefaultConstructorMarker) null));
            aVar.l(new d0(this.f59896g));
            aVar.q(new w(this.f59896g));
            NativeWrapperAdView h11 = aVar.h();
            if (h11 != null) {
                h11.bindSspNativeView(this.f59900k, aVar.d(), aVar.j(), aVar.c());
            }
        }
    }

    public final void R() {
        BiddingSspNativeManager biddingSspNativeManager = new BiddingSspNativeManager();
        this.f59900k = biddingSspNativeManager;
        biddingSspNativeManager.O0("MemberTaskRegularNativeScene");
        biddingSspNativeManager.N0(this.f59905p);
    }

    public final void S() {
        BiddingSspNativeManager biddingSspNativeManager = new BiddingSspNativeManager();
        this.f59898i = biddingSspNativeManager;
        biddingSspNativeManager.O0("MemberTaskStageNativeScene");
        biddingSspNativeManager.N0(this.f59904o);
    }

    public final void X(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.f59901l = function1;
        if (u() > 0 || t() > 0) {
            T();
            R();
            n0 n0Var = this.f59897h;
            if (n0Var != null) {
                t1 unused = k.d(n0Var, y0.b(), (CoroutineStart) null, new MemberTaskAdHelper$loadRegularAd$1(this, (Continuation<? super MemberTaskAdHelper$loadRegularAd$1>) null), 2, (Object) null);
            }
        }
    }

    public final void Y(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.f59903n = function1;
        U();
        n0 n0Var = this.f59897h;
        if (n0Var != null) {
            t1 unused = k.d(n0Var, y0.b(), (CoroutineStart) null, new MemberTaskAdHelper$loadRewardAd$1(this, (Continuation<? super MemberTaskAdHelper$loadRewardAd$1>) null), 2, (Object) null);
        }
    }

    public final void Z(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.f59899j = function1;
        if (v() > 0) {
            V();
            n0 n0Var = this.f59897h;
            if (n0Var != null) {
                t1 unused = k.d(n0Var, y0.b(), (CoroutineStart) null, new MemberTaskAdHelper$loadStageAd$1(this, (Continuation<? super MemberTaskAdHelper$loadStageAd$1>) null), 2, (Object) null);
            }
        }
    }

    public void c(v.c cVar) {
        Intrinsics.h(cVar, "data");
        if (!cVar.f()) {
            cVar.n(true);
            if (this.f59898i == null) {
                S();
            }
            cVar.p(new NativeWrapperAdView(this.f59896g, (AttributeSet) null, 2, (DefaultConstructorMarker) null));
            cVar.l(new d0(this.f59896g));
            cVar.r(new w(this.f59896g));
            NativeWrapperAdView h11 = cVar.h();
            if (h11 != null) {
                h11.bindSspNativeView(this.f59898i, cVar.d(), cVar.k(), cVar.c());
            }
        }
    }

    public void d() {
        super.d();
        BiddingSspNativeManager biddingSspNativeManager = this.f59898i;
        if (biddingSspNativeManager != null) {
            biddingSspNativeManager.N0((di.a) null);
        }
        this.f59898i = null;
        BiddingSspNativeManager biddingSspNativeManager2 = this.f59900k;
        if (biddingSspNativeManager2 != null) {
            biddingSspNativeManager2.N0((di.a) null);
        }
        this.f59900k = null;
        U();
        this.f59899j = null;
        this.f59901l = null;
        this.f59903n = null;
    }
}
