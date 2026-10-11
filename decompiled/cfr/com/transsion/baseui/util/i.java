/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import oh.b;

public final class i {
    public static final i a;
    private static long b;
    private static long c;
    public static final int d;

    static {
        i i8;
        a = i8 = new i();
        d = 8;
    }

    private i() {
    }

    public final String a(long l8) {
        long l9 = System.currentTimeMillis();
        long l10 = c;
        l9 -= l10;
        int n8 = 1000;
        l10 = n8;
        long l11 = (l9 /= l10) - (l10 = 0L);
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 <= 0) {
            l9 = 1L;
        }
        c = System.currentTimeMillis();
        long l13 = b;
        l13 = (l8 - l13) / l9;
        b = l8;
        long l14 = l13 == l10 ? 0 : (l13 < l10 ? -1 : 1);
        if (l14 <= 0) {
            return "0KB/s";
        }
        String string2 = oh.b.a(l13, 1);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append("/s");
        return stringBuilder.toString();
    }
}

