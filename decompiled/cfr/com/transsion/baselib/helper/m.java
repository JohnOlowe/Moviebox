/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.helper;

import com.transsion.baselib.helper.l;
import com.transsion.baselib.helper.m$a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class m {
    public static final m$a b;
    private static final Lazy c;
    private String a = "";

    static {
        Object object = new m$a(null);
        b = object;
        object = new l();
        c = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ m a() {
        return m.c();
    }

    public static final /* synthetic */ Lazy b() {
        return c;
    }

    private static final m c() {
        m m8 = new m();
        return m8;
    }

    public final void d(String string2) {
        Intrinsics.h(string2, "userPrefer");
        this.a = string2;
    }
}

