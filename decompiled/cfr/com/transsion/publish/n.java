/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import com.transsion.publish.m;
import com.transsion.publish.n$a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;

public final class n {
    public static final n$a b;
    private static final Lazy c;
    private List a;

    static {
        Object object;
        b = object = new n$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        m m8 = new m();
        c = LazyKt.a((LazyThreadSafetyMode)((Object)object), m8);
    }

    public n() {
        ArrayList arrayList;
        this.a = arrayList = new ArrayList();
    }

    public static /* synthetic */ n a() {
        return n.b();
    }

    private static final n b() {
        n n8 = new n();
        return n8;
    }

    public static final /* synthetic */ Lazy c() {
        return c;
    }

    public final void d() {
        List list2 = this.a;
        if (list2 != null) {
            list2.clear();
        }
    }

    public final List e() {
        return this.a;
    }

    public final void f(List list2) {
        Intrinsics.h(list2, "list");
        this.a = list2;
    }
}

