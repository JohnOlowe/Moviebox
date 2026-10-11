/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.anr;

import com.transsion.baselib.report.launch.b;

public final class a {
    public static final a a;

    static {
        a a9;
        a = a9 = new a();
    }

    private a() {
    }

    public final void a(long l8) {
        b.a.b().putLong("watch_dog_timeout", l8);
    }
}

