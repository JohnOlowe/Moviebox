/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.create.adapter;

import com.transsion.transfer.wifi.create.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

public abstract class b {
    private lv.a a;
    private a b;
    private n0 c;

    public abstract Object a(Continuation var1);

    public final String b() {
        String string2 = this.getClass().getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final n0 c() {
        return this.c;
    }

    public final a d() {
        return this.b;
    }

    public final lv.a e() {
        return this.a;
    }

    public abstract void f();

    public final void g(n0 n02) {
        this.c = n02;
    }

    public final void h(a a9) {
        this.b = a9;
    }

    public final Object i(lv.a object, a object2, n0 n02, Continuation continuation) {
        this.a = object;
        this.b = object2;
        this.c = n02;
        object = this.a(continuation);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }
}

