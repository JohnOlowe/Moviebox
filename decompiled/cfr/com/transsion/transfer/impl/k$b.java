/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.impl.g;
import com.transsion.transfer.impl.k;
import kotlin.jvm.internal.Intrinsics;

public final class k$b
implements g {
    final /* synthetic */ k a;

    k$b(k k8) {
        this.a = k8;
    }

    public void a(String string2, String string3) {
        Intrinsics.h(string2, "clientIp");
        Intrinsics.h(string3, "clientDeviceName");
        k.c(this.a).n(string3);
        g g9 = k.g(this.a);
        if (g9 != null) {
            g9.a(string2, string3);
        }
    }

    public String b() {
        return k.f(this.a);
    }
}

