/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

public final class v {
    public static final v a;
    private static boolean b;

    static {
        v v8;
        a = v8 = new v();
    }

    private v() {
    }

    public final boolean a(int n8) {
        int n9 = 3;
        n8 = n8 != n9 && n8 != (n9 = 4) && n8 != (n9 = 5) ? 0 : 1;
        return n8 != 0;
    }

    public final boolean b() {
        return b;
    }

    public final void c() {
        b = false;
    }

    public final void d() {
        b = true;
    }
}

