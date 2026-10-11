package com.transsion.ad.ps.activate;

import android.os.SystemClock;
import com.transsion.ad.MBAd;
import com.transsion.ad.strategy.t;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import qi.a;
import zg.c;

/* compiled from: source */
public final class PSActivateRequest {

    /* renamed from: a  reason: collision with root package name */
    public static final PSActivateRequest f51531a = new PSActivateRequest();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f51532b = LazyKt.b(new a());
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicBoolean f51533c = new AtomicBoolean(false);
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static long f51534d;

    private PSActivateRequest() {
    }

    /* access modifiers changed from: private */
    public final String f() {
        String simpleName = PSActivateRequest.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final a i() {
        return (a) f51532b.getValue();
    }

    /* access modifiers changed from: private */
    public static final a j() {
        return (a) c.f2522e.a().h(a.class);
    }

    public final Object g(Continuation continuation) {
        Object h11 = h(false, continuation);
        if (h11 == IntrinsicsKt.f()) {
            return h11;
        }
        return Unit.f74408a;
    }

    public final Object h(boolean z10, Continuation continuation) {
        MBAd mBAd = MBAd.f51109a;
        MBAd.a c11 = mBAd.c();
        Boolean bool = null;
        if (c11 != null && !c11.j()) {
            oi.a aVar = oi.a.f62864a;
            String f11 = f();
            MBAd.a c12 = mBAd.c();
            if (c12 != null) {
                bool = Boxing.a(c12.j());
            }
            oi.a.m(aVar, f11 + " --> getPsActivateList() --> openPsActivateAd = " + bool + " --> 没有开启PS激活广告，直接返回", 0, false, 6, (Object) null);
            return Unit.f74408a;
        } else if (t.f51606a.a()) {
            oi.a aVar2 = oi.a.f62864a;
            String f12 = f();
            oi.a.m(aVar2, f12 + " --> getPsActivateList() --> 青少年模式不请求激活广告", 0, false, 6, (Object) null);
            return Unit.f74408a;
        } else {
            AtomicBoolean atomicBoolean = f51533c;
            if (atomicBoolean.get()) {
                oi.a aVar3 = oi.a.f62864a;
                String f13 = f();
                oi.a.m(aVar3, f13 + " --> getPsActivateList() --> isRequesting = " + atomicBoolean, 0, false, 6, (Object) null);
                return Unit.f74408a;
            }
            atomicBoolean.set(true);
            if (z10 || f51534d <= 0 || SystemClock.elapsedRealtime() - f51534d >= 7200000) {
                f51534d = SystemClock.elapsedRealtime();
                Object g11 = i.g(y0.b(), new PSActivateRequest$getPsActivateList$3((Continuation<? super PSActivateRequest$getPsActivateList$3>) null), continuation);
                if (g11 == IntrinsicsKt.f()) {
                    return g11;
                }
                return Unit.f74408a;
            }
            oi.a aVar4 = oi.a.f62864a;
            String f14 = f();
            oi.a.m(aVar4, f14 + " --> getPsActivateList() --> 两次请求小于2H，skipIntervalCheck = " + z10, 0, false, 6, (Object) null);
            atomicBoolean.set(false);
            return Unit.f74408a;
        }
    }
}
