/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import kotlin.jvm.internal.Intrinsics;

public final class l {
    public static final l a;
    private static String b;

    static {
        l l8;
        a = l8 = new l();
        b = "";
    }

    private l() {
    }

    public final String a() {
        return b;
    }

    public final void b(String string2) {
        Intrinsics.h(string2, "<set-?>");
        b = string2;
    }
}

