package com.transsion.ad.ps.distribute;

import android.os.SystemClock;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.scene.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import oi.a;

/* compiled from: source */
public final class PsAdPlanRetryManager {

    /* renamed from: a  reason: collision with root package name */
    public static final PsAdPlanRetryManager f51545a = new PsAdPlanRetryManager();

    /* renamed from: b  reason: collision with root package name */
    private static long f51546b;

    private PsAdPlanRetryManager() {
    }

    private final String a() {
        String simpleName = PsAdPlanRetryManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void b(AdPlans adPlans) {
        if (SystemClock.elapsedRealtime() - f51546b >= ((long) b.f51560a.f())) {
            f51546b = SystemClock.elapsedRealtime();
            a aVar = a.f62864a;
            String a11 = a();
            a.k(aVar, a11 + " --> retry() --> PS 直投的虚拟计划 --> 无商单重试 --> 请求PS商单接口", 5, false, 4, (Object) null);
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PsAdPlanRetryManager$retry$1(adPlans, (Continuation<? super PsAdPlanRetryManager$retry$1>) null), 3, (Object) null);
        }
    }
}
