/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import oo.f;

public final class StartupManager$e
implements f {
    StartupManager$e() {
    }

    public void a(String string2, String stringArray, boolean bl) {
        Intrinsics.h(string2, "tag");
        Intrinsics.h(stringArray, "msg");
        a$a a$a = a.a;
        stringArray = new String[]{stringArray};
        a$a.p(string2, stringArray, bl);
    }

    public void b(String string2, String string3, boolean bl) {
        Intrinsics.h(string2, "tag");
        Intrinsics.h(string3, "msg");
        a.a.c(string2, string3, bl);
    }

    public void c(String string2, String string3, boolean bl) {
        Intrinsics.h(string2, "tag");
        Intrinsics.h(string3, "msg");
        a.a.u(string2, string3, bl);
    }

    public void d(String string2, String string3, boolean bl) {
        Intrinsics.h(string2, "tag");
        Intrinsics.h(string3, "msg");
        a.a.i(string2, string3, bl);
    }
}

