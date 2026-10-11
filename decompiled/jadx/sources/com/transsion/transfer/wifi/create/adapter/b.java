package com.transsion.transfer.wifi.create.adapter;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lv.a;

/* compiled from: source */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    private a f68029a;

    /* renamed from: b  reason: collision with root package name */
    private com.transsion.transfer.wifi.create.a f68030b;

    /* renamed from: c  reason: collision with root package name */
    private n0 f68031c;

    public abstract Object a(Continuation continuation);

    public final String b() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final n0 c() {
        return this.f68031c;
    }

    public final com.transsion.transfer.wifi.create.a d() {
        return this.f68030b;
    }

    public final a e() {
        return this.f68029a;
    }

    public abstract void f();

    public final void g(n0 n0Var) {
        this.f68031c = n0Var;
    }

    public final void h(com.transsion.transfer.wifi.create.a aVar) {
        this.f68030b = aVar;
    }

    public final Object i(a aVar, com.transsion.transfer.wifi.create.a aVar2, n0 n0Var, Continuation continuation) {
        this.f68029a = aVar;
        this.f68030b = aVar2;
        this.f68031c = n0Var;
        Object a11 = a(continuation);
        if (a11 == IntrinsicsKt.f()) {
            return a11;
        }
        return Unit.f74408a;
    }
}
