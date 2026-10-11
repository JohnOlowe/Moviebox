package com.transsion.ad.ps.distribute;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.pslink.PsLinkAdPlan;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import mi.l;

/* compiled from: source */
public final class PsDbManager {

    /* renamed from: a  reason: collision with root package name */
    public static final PsDbManager f51547a = new PsDbManager();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f51548b = LazyKt.b(new b());

    private PsDbManager() {
    }

    /* access modifiers changed from: private */
    public final String e() {
        String simpleName = PsDbManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final l i() {
        return (l) f51548b.getValue();
    }

    /* access modifiers changed from: private */
    public static final l m() {
        MbAdDatabase.n nVar = MbAdDatabase.f51428p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return nVar.b(a11).A0();
    }

    public final Object c(String str, List list, Continuation continuation) {
        Object d11 = i().d(str, list, continuation);
        if (d11 == IntrinsicsKt.f()) {
            return d11;
        }
        return Unit.f74408a;
    }

    public final Object d(Continuation continuation) {
        return i().a(continuation);
    }

    public final Object f(String str, Continuation continuation) {
        return i().c(String.valueOf(str), continuation);
    }

    public final Object g(int i11, Continuation continuation) {
        return i().f(i11, continuation);
    }

    public final Object h(String str, Continuation continuation) {
        return i().g(str, continuation);
    }

    public final Object j(PsLinkAdPlan psLinkAdPlan, Continuation continuation) {
        Object b11 = i().b(psLinkAdPlan, continuation);
        if (b11 == IntrinsicsKt.f()) {
            return b11;
        }
        return Unit.f74408a;
    }

    public final void k(AdPlans adPlans) {
        AdMaterialList a11;
        PsLinkAdPlan psLinkAdPlan;
        AdPlanSourceManager adPlanSourceManager = AdPlanSourceManager.f51524a;
        if ((adPlanSourceManager.j(adPlans) || adPlanSourceManager.l(adPlans)) && (a11 = AdPlanUtil.f51525a.a(adPlans)) != null && (psLinkAdPlan = a11.getPsLinkAdPlan()) != null) {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PsDbManager$onBiddingBuyOutClick$1(psLinkAdPlan, (Continuation<? super PsDbManager$onBiddingBuyOutClick$1>) null), 3, (Object) null);
        }
    }

    public final void l(AdPlans adPlans) {
        AdMaterialList a11;
        PsLinkAdPlan psLinkAdPlan;
        AdPlanSourceManager adPlanSourceManager = AdPlanSourceManager.f51524a;
        if ((adPlanSourceManager.j(adPlans) || adPlanSourceManager.l(adPlans)) && (a11 = AdPlanUtil.f51525a.a(adPlans)) != null && (psLinkAdPlan = a11.getPsLinkAdPlan()) != null) {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PsDbManager$onBiddingBuyOutDisplay$1(psLinkAdPlan, (Continuation<? super PsDbManager$onBiddingBuyOutDisplay$1>) null), 3, (Object) null);
        }
    }

    public final Object n(PsLinkAdPlan psLinkAdPlan, Continuation continuation) {
        Object e11;
        if (psLinkAdPlan == null || (e11 = f51547a.i().e(psLinkAdPlan, continuation)) != IntrinsicsKt.f()) {
            return Unit.f74408a;
        }
        return e11;
    }
}
