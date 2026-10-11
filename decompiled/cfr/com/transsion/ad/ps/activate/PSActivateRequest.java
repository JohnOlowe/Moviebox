/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.activate;

import android.os.SystemClock;
import com.transsion.ad.MBAd;
import com.transsion.ad.MBAd$a;
import com.transsion.ad.ps.activate.PSActivateRequest$getPsActivateList$3;
import com.transsion.ad.ps.activate.a;
import com.transsion.ad.strategy.t;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import zg.c;

public final class PSActivateRequest {
    public static final PSActivateRequest a;
    private static final Lazy b;
    private static final AtomicBoolean c;
    private static long d;

    static {
        Object object = new PSActivateRequest();
        a = object;
        object = new a();
        b = LazyKt.b((Function0)object);
        c = object = new AtomicBoolean(false);
    }

    private PSActivateRequest() {
    }

    public static /* synthetic */ qi.a a() {
        return PSActivateRequest.j();
    }

    public static final /* synthetic */ String b(PSActivateRequest pSActivateRequest) {
        return pSActivateRequest.f();
    }

    public static final /* synthetic */ qi.a c(PSActivateRequest pSActivateRequest) {
        return pSActivateRequest.i();
    }

    public static final /* synthetic */ AtomicBoolean d() {
        return c;
    }

    public static final /* synthetic */ void e(long l8) {
        d = l8;
    }

    private final String f() {
        String string2 = PSActivateRequest.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final qi.a i() {
        return (qi.a)b.getValue();
    }

    private static final qi.a j() {
        return (qi.a)zg.c.e.a().h(qi.a.class);
    }

    public final Object g(Continuation object) {
        Object object2;
        if ((object = this.h(false, (Continuation)object)) == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    public final Object h(boolean bl, Continuation object) {
        long l8;
        long l9;
        long l10;
        long l11;
        long l12;
        boolean n8;
        Object object2 = MBAd.a;
        Object object3 = ((MBAd)object2).c();
        Boolean bl2 = null;
        if (object3 != null && !(n8 = ((MBAd$a)object3).j())) {
            oi.a a9 = oi.a.a;
            String string2 = this.f();
            object = ((MBAd)object2).c();
            if (object != null) {
                boolean bl3 = ((MBAd$a)object).j();
                bl2 = Boxing.a(bl3);
            }
            object = new StringBuilder();
            ((StringBuilder)object).append(string2);
            ((StringBuilder)object).append(" --> getPsActivateList() --> openPsActivateAd = ");
            ((StringBuilder)object).append(bl2);
            ((StringBuilder)object).append(" --> \u6ca1\u6709\u5f00\u542fPS\u6fc0\u6d3b\u5e7f\u544a\uff0c\u76f4\u63a5\u8fd4\u56de");
            String string3 = ((StringBuilder)object).toString();
            oi.a.m(a9, string3, 0, false, 6, null);
            return Unit.a;
        }
        object2 = t.a;
        boolean bl4 = ((t)object2).a();
        if (bl4) {
            oi.a a10 = oi.a.a;
            String string4 = this.f();
            object = new StringBuilder();
            ((StringBuilder)object).append(string4);
            ((StringBuilder)object).append(" --> getPsActivateList() --> \u9752\u5c11\u5e74\u6a21\u5f0f\u4e0d\u8bf7\u6c42\u6fc0\u6d3b\u5e7f\u544a");
            String string5 = ((StringBuilder)object).toString();
            oi.a.m(a10, string5, 0, false, 6, null);
            return Unit.a;
        }
        object2 = c;
        boolean bl5 = ((AtomicBoolean)object2).get();
        if (bl5) {
            oi.a a11 = oi.a.a;
            String string6 = this.f();
            object = new StringBuilder();
            ((StringBuilder)object).append(string6);
            ((StringBuilder)object).append(" --> getPsActivateList() --> isRequesting = ");
            ((StringBuilder)object).append(object2);
            String string7 = ((StringBuilder)object).toString();
            oi.a.m(a11, string7, 0, false, 6, null);
            return Unit.a;
        }
        boolean bl6 = true;
        ((AtomicBoolean)object2).set(bl6);
        if (!bl && (l12 = (l11 = (l10 = d) - (l9 = 0L)) == 0L ? 0 : (l11 < 0L ? -1 : 1)) > 0) {
            l10 = SystemClock.elapsedRealtime();
            l9 = d;
            long l13 = (l10 -= l9) - (l9 = 0x6DDD00L);
            long l14 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
            if (l14 < 0) {
                oi.a a12 = oi.a.a;
                object = this.f();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object);
                ((StringBuilder)object3).append(" --> getPsActivateList() --> \u4e24\u6b21\u8bf7\u6c42\u5c0f\u4e8e2H\uff0cskipIntervalCheck = ");
                ((StringBuilder)object3).append(bl);
                String string8 = ((StringBuilder)object3).toString();
                oi.a.m(a12, string8, 0, false, 6, null);
                ((AtomicBoolean)object2).set(false);
                return Unit.a;
            }
        }
        d = l8 = SystemClock.elapsedRealtime();
        Object object4 = y0.b();
        object2 = new PSActivateRequest$getPsActivateList$3(null);
        if ((object4 = i.g((CoroutineContext)object4, (Function2)object2, (Continuation)object)) == (object = IntrinsicsKt.f())) {
            return object4;
        }
        return Unit.a;
    }
}

