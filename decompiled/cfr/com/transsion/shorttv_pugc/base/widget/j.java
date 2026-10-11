/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import hj.i;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

public abstract class j {
    public static final void a(String string2) {
        Intrinsics.h(string2, "pageName");
        i i8 = i.a;
        Map map2 = MapsKt.f(TuplesKt.a("module_name", "no_network"));
        i8.D(string2, map2);
    }

    public static final void b(String string2) {
        Intrinsics.h(string2, "pageName");
        i i8 = i.a;
        Map map2 = MapsKt.f(TuplesKt.a("module_name", "retry"));
        i8.p(string2, map2);
    }

    public static final void c(String string2) {
        Intrinsics.h(string2, "pageName");
        i i8 = i.a;
        Map map2 = MapsKt.f(TuplesKt.a("module_name", "setting"));
        i8.p(string2, map2);
    }
}

