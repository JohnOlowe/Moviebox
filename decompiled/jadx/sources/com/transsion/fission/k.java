package com.transsion.fission;

import com.therouter.TheRouter;
import com.transsnet.loginapi.ILoginApi;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import xk.a;
import zg.c;

/* compiled from: source */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public static final k f1742a = new k();

    /* renamed from: b  reason: collision with root package name */
    private static final String f1743b = "FissionManager";

    /* renamed from: c  reason: collision with root package name */
    private static FissionConfig f1744c;

    /* renamed from: d  reason: collision with root package name */
    private static final n0 f1745d = o0.a(y0.b());

    /* renamed from: e  reason: collision with root package name */
    private static final Lazy f1746e = LazyKt.b(new g());

    /* renamed from: f  reason: collision with root package name */
    private static final Lazy f1747f = LazyKt.b(new h());

    private k() {
    }

    /* access modifiers changed from: private */
    public static final ILoginApi e() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final a f() {
        return (a) c.f2522e.a().h(a.class);
    }

    public final String c() {
        return l.f53297a.b();
    }

    public final FissionConfig d() {
        return f1744c;
    }
}
