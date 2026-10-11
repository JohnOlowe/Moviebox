/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.distribute;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import com.transsion.ad.db.pslink.PsLinkAdPlan;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import com.transsion.ad.ps.distribute.PsDbManager$onBiddingBuyOutClick$1;
import com.transsion.ad.ps.distribute.PsDbManager$onBiddingBuyOutDisplay$1;
import com.transsion.ad.ps.distribute.b;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import mi.l;

public final class PsDbManager {
    public static final PsDbManager a;
    private static final Lazy b;

    static {
        Object object = new PsDbManager();
        a = object;
        object = new b();
        b = LazyKt.b((Function0)object);
    }

    private PsDbManager() {
    }

    public static /* synthetic */ l a() {
        return PsDbManager.m();
    }

    public static final /* synthetic */ String b(PsDbManager psDbManager) {
        return psDbManager.e();
    }

    private final String e() {
        String string2 = PsDbManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final l i() {
        return (l)b.getValue();
    }

    private static final l m() {
        MbAdDatabase$n mbAdDatabase$n = MbAdDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return mbAdDatabase$n.b(application).A0();
    }

    public final Object c(String object, List object2, Continuation continuation) {
        l l8 = this.i();
        object = l8.d((String)object, (List)object2, continuation);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    public final Object d(Continuation continuation) {
        return this.i().a(continuation);
    }

    public final Object f(String string2, Continuation continuation) {
        l l8 = this.i();
        string2 = String.valueOf(string2);
        return l8.c(string2, continuation);
    }

    public final Object g(int n8, Continuation continuation) {
        return this.i().f(n8, continuation);
    }

    public final Object h(String string2, Continuation continuation) {
        return this.i().g(string2, continuation);
    }

    public final Object j(PsLinkAdPlan object, Continuation object2) {
        l l8 = this.i();
        object = l8.b((PsLinkAdPlan)object, (Continuation)object2);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    public final void k(AdPlans parcelable) {
        boolean bl;
        Object object = AdPlanSourceManager.a;
        boolean bl2 = ((AdPlanSourceManager)object).j((AdPlans)parcelable);
        if ((bl2 || (bl = ((AdPlanSourceManager)object).l((AdPlans)parcelable))) && (parcelable = ((AdPlanUtil)(object = AdPlanUtil.a)).a((AdPlans)parcelable)) != null && (parcelable = ((AdMaterialList)parcelable).getPsLinkAdPlan()) != null) {
            n0 n02 = o0.a(y0.b());
            bl = false;
            object = null;
            PsDbManager$onBiddingBuyOutClick$1 psDbManager$onBiddingBuyOutClick$1 = new PsDbManager$onBiddingBuyOutClick$1((PsLinkAdPlan)parcelable, null);
            int n8 = 3;
            i.d(n02, null, null, psDbManager$onBiddingBuyOutClick$1, n8, null);
        }
    }

    public final void l(AdPlans parcelable) {
        boolean bl;
        Object object = AdPlanSourceManager.a;
        boolean bl2 = ((AdPlanSourceManager)object).j((AdPlans)parcelable);
        if ((bl2 || (bl = ((AdPlanSourceManager)object).l((AdPlans)parcelable))) && (parcelable = ((AdPlanUtil)(object = AdPlanUtil.a)).a((AdPlans)parcelable)) != null && (parcelable = ((AdMaterialList)parcelable).getPsLinkAdPlan()) != null) {
            n0 n02 = o0.a(y0.b());
            bl = false;
            object = null;
            PsDbManager$onBiddingBuyOutDisplay$1 psDbManager$onBiddingBuyOutDisplay$1 = new PsDbManager$onBiddingBuyOutDisplay$1((PsLinkAdPlan)parcelable, null);
            int n8 = 3;
            i.d(n02, null, null, psDbManager$onBiddingBuyOutDisplay$1, n8, null);
        }
    }

    public final Object n(PsLinkAdPlan object, Continuation object2) {
        l l8;
        if (object != null && (object = (l8 = a.i()).e((PsLinkAdPlan)object, (Continuation)object2)) == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }
}

