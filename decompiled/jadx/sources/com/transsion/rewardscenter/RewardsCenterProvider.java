package com.transsion.rewardscenter;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import com.transsion.rewardscenter.task.ad.g0;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.RewardsCenterData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import lg.a;
import up.a;
import zg.c;

/* compiled from: source */
public final class RewardsCenterProvider implements IRewardsCenterApi {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f59803a = LazyKt.b(new a());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public volatile RewardsCenterData f59804b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final b0 f59805c = new b0(0);

    /* access modifiers changed from: private */
    public static final a j() {
        return (a) c.f2522e.a().h(a.class);
    }

    /* access modifiers changed from: private */
    public final a k() {
        return (a) this.f59803a.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit l(g0 g0Var) {
        g0Var.r();
        return Unit.f74408a;
    }

    public RewardsCenterData a() {
        return this.f59804b;
    }

    public void b() {
        t1 unused = k.d(v.a(androidx.lifecycle.g0.f10961i.a()), (CoroutineContext) null, (CoroutineStart) null, new RewardsCenterProvider$fetchRewardsCenterData$1(this, (Continuation<? super RewardsCenterProvider$fetchRewardsCenterData$1>) null), 3, (Object) null);
    }

    public void c(Context context, n0 n0Var) {
        Intrinsics.h(context, "context");
        a.C0299a.f(lg.a.f27369a, "RewardsCenter", "preloadTaskAd", false, 4, (Object) null);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.g(applicationContext, "getApplicationContext(...)");
        g0 g0Var = new g0(applicationContext, n0Var);
        g0Var.f(new b(g0Var));
    }

    public LiveData d() {
        t1 unused = k.d(v.a(androidx.lifecycle.g0.f10961i.a()), (CoroutineContext) null, (CoroutineStart) null, new RewardsCenterProvider$fetchUnclaimRewardCount$1(this, (Continuation<? super RewardsCenterProvider$fetchUnclaimRewardCount$1>) null), 3, (Object) null);
        return this.f59805c;
    }
}
