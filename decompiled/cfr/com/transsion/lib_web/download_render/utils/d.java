/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.utils;

import gm.i;
import nh.m;

public final class d {
    public static final d a;
    private static boolean b;

    static {
        d d9;
        a = d9 = new d();
    }

    private d() {
    }

    public final boolean a() {
        return b;
    }

    public final void b() {
        i.a.a("DR_", "net connected");
        b = true;
    }

    public final void c() {
        i.a.a("DR_", "net disConnected");
        b = false;
    }

    public final void d() {
        int n8;
        m m8 = m.a;
        int n9 = m8.b();
        if (n9 == (n8 = 2)) {
            n9 = 1;
        } else {
            n9 = 0;
            m8 = null;
        }
        b = n9;
    }
}

