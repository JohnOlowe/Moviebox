/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import com.transsion.rewardscenter.RewardsCenterProvider$fetchRewardsCenterData$1;
import com.transsion.rewardscenter.RewardsCenterProvider$fetchUnclaimRewardCount$1;
import com.transsion.rewardscenter.a;
import com.transsion.rewardscenter.b;
import com.transsion.rewardscenter.task.ad.g0;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.RewardsCenterData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a$a;
import zg.c;

public final class RewardsCenterProvider
implements IRewardsCenterApi {
    private final Lazy a;
    private volatile RewardsCenterData b;
    private final b0 c;

    public RewardsCenterProvider() {
        Object object = new a();
        this.a = object = LazyKt.b((Function0)object);
        Integer n8 = 0;
        this.c = object = new b0(n8);
    }

    public static /* synthetic */ up.a e() {
        return RewardsCenterProvider.j();
    }

    public static /* synthetic */ Unit f(g0 g02) {
        return RewardsCenterProvider.l(g02);
    }

    public static final /* synthetic */ up.a g(RewardsCenterProvider rewardsCenterProvider) {
        return rewardsCenterProvider.k();
    }

    public static final /* synthetic */ b0 h(RewardsCenterProvider rewardsCenterProvider) {
        return rewardsCenterProvider.c;
    }

    public static final /* synthetic */ void i(RewardsCenterProvider rewardsCenterProvider, RewardsCenterData rewardsCenterData) {
        rewardsCenterProvider.b = rewardsCenterData;
    }

    private static final up.a j() {
        return (up.a)zg.c.e.a().h(up.a.class);
    }

    private final up.a k() {
        return (up.a)this.a.getValue();
    }

    private static final Unit l(g0 g02) {
        g02.r();
        return Unit.a;
    }

    public RewardsCenterData a() {
        return this.b;
    }

    public void b() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(androidx.lifecycle.g0.i.a());
        RewardsCenterProvider$fetchRewardsCenterData$1 rewardsCenterProvider$fetchRewardsCenterData$1 = new RewardsCenterProvider$fetchRewardsCenterData$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, rewardsCenterProvider$fetchRewardsCenterData$1, 3, null);
    }

    public void c(Context object, n0 n02) {
        Intrinsics.h(object, "context");
        a$a.f(lg.a.a, "RewardsCenter", "preloadTaskAd", false, 4, null);
        object = ((Context)object).getApplicationContext();
        Intrinsics.g(object, "getApplicationContext(...)");
        g0 g02 = new g0((Context)object, n02);
        object = new b(g02);
        g02.f((Function0)object);
    }

    public LiveData d() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(androidx.lifecycle.g0.i.a());
        RewardsCenterProvider$fetchUnclaimRewardCount$1 rewardsCenterProvider$fetchUnclaimRewardCount$1 = new RewardsCenterProvider$fetchUnclaimRewardCount$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, rewardsCenterProvider$fetchUnclaimRewardCount$1, 3, null);
        return this.c;
    }
}

