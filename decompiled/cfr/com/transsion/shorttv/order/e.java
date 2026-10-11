/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import kotlin.jvm.internal.Intrinsics;

public final class e {
    public static final e a;

    static {
        e e9;
        a = e9 = new e();
    }

    private e() {
    }

    public final String a(Boolean object) {
        Boolean bl = Boolean.TRUE;
        boolean bl2 = Intrinsics.c(object, bl);
        object = bl2 ? "https://test-open-api.hakunaymatata.com" : "https://open-api.hakunaymatata.com";
        return object;
    }
}

