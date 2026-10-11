/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event;

import com.transsnet.flow.event.c;
import com.transsnet.flow.event.d$a;
import kotlin.jvm.internal.Intrinsics;

public final class d
implements c {
    public static final d$a a;

    static {
        d$a d$a;
        a = d$a = new d$a(null);
    }

    public void log(String string2) {
        Intrinsics.h(string2, "msg");
    }

    public void log(String string2, String string3) {
        Intrinsics.h(string2, "msg");
        Intrinsics.h(string3, "th");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(",ex:");
        stringBuilder.append(string3);
    }
}

