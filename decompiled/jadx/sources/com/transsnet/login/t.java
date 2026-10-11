package com.transsnet.login;

import com.transsnet.loginapi.ILoginApi;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import lg.a;

/* compiled from: source */
public abstract class t {

    /* renamed from: a  reason: collision with root package name */
    private static final Lazy f72507a = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new s());

    private static final ILoginApi b() {
        return (ILoginApi) f72507a.getValue();
    }

    /* access modifiers changed from: private */
    public static final r c() {
        return new r();
    }

    public static final ILoginApi d() {
        ILoginApi b11 = b();
        a.C0299a aVar = a.f27369a;
        int identityHashCode = System.identityHashCode(b11);
        String name = Thread.currentThread().getName();
        aVar.c("LoginProvider", "provide instance=" + identityHashCode + ", thread=" + name, true);
        return b11;
    }
}
