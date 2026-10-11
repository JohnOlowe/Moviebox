/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config;

import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import lz.f;

final class InfraInitManager$c
implements f {
    final /* synthetic */ long a;

    InfraInitManager$c(long l8) {
        this.a = l8;
    }

    public final void a(Throwable throwable) {
        Intrinsics.h(throwable, "t");
        long l8 = System.currentTimeMillis();
        long l9 = this.a;
        l8 -= l9;
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "initRx() failed, cost=";
        stringBuilder.append(string2);
        stringBuilder.append(l8);
        stringBuilder.append("ms, msg=");
        String string3 = throwable.getMessage();
        if (string3 == null) {
            string3 = throwable.getClass().getSimpleName();
        }
        stringBuilder.append(string3);
        string2 = stringBuilder.toString();
        a$a.k(a$a, "InfraInitManager", string2, throwable, false, 8, null);
    }
}

