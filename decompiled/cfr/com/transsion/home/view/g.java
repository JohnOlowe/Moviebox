/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view;

import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import hj.i;
import java.util.HashMap;

public final class g {
    public static final g a;
    private static boolean b;
    public static final int c;

    static {
        g g9;
        a = g9 = new g();
        c = 8;
    }

    private g() {
    }

    private final void c() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("click", "search");
        i.a.p("guide", hashMap);
    }

    public final boolean a() {
        return b;
    }

    public final void b(boolean bl) {
        MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
        String string2 = "search_guide";
        boolean bl2 = true;
        mMKV.putBoolean(string2, bl2);
        if (bl) {
            this.c();
        }
    }

    public final void d() {
        b = false;
    }

    public final void e(boolean bl) {
        b = bl;
    }
}

