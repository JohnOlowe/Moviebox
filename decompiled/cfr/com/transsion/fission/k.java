/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission;

import com.therouter.TheRouter;
import com.transsion.fission.FissionConfig;
import com.transsion.fission.g;
import com.transsion.fission.h;
import com.transsion.fission.l;
import com.transsnet.loginapi.ILoginApi;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import xk.a;
import zg.c;

public final class k {
    public static final k a;
    private static final String b;
    private static FissionConfig c;
    private static final n0 d;
    private static final Lazy e;
    private static final Lazy f;

    static {
        Object object = new k();
        a = object;
        b = "FissionManager";
        d = o0.a(y0.b());
        object = new g();
        e = LazyKt.b((Function0)object);
        object = new h();
        f = LazyKt.b((Function0)object);
    }

    private k() {
    }

    public static /* synthetic */ ILoginApi a() {
        return k.e();
    }

    public static /* synthetic */ a b() {
        return k.f();
    }

    private static final ILoginApi e() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final a f() {
        return (a)zg.c.e.a().h(a.class);
    }

    public final String c() {
        return l.a.b();
    }

    public final FissionConfig d() {
        return c;
    }
}

