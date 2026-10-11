/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import android.os.SystemClock;

public final class c {
    public static final c a;
    private static long b;
    private static int c;
    public static final int d;

    static {
        c c9;
        a = c9 = new c();
        d = 8;
    }

    private c() {
    }

    public final boolean a(int n8, long l8) {
        int n9 = c;
        if (n9 != n8) {
            c = n8;
            b = SystemClock.elapsedRealtime();
            return false;
        }
        long l9 = SystemClock.elapsedRealtime();
        long l10 = b;
        long l11 = (l10 = l9 - l10) - l8;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 <= 0) {
            return true;
        }
        c = n8;
        b = l9;
        return false;
    }
}

