/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import com.tencent.mmkv.MMKV;
import com.transsion.ad.strategy.f;

public final class t {
    public static final t a;
    private static Boolean b;

    static {
        t t8;
        a = t8 = new t();
    }

    private t() {
    }

    public final boolean a() {
        Object object = b;
        boolean bl = false;
        if (object == null) {
            object = f.a.c();
            String string2 = "mmkv_key_teen_mode";
            boolean bl2 = ((MMKV)object).getBoolean(string2, false);
            b = object = Boolean.valueOf(bl2);
        }
        if ((object = b) != null) {
            bl = (Boolean)object;
        }
        return bl;
    }

    public final void b(boolean bl) {
        f.a.c().putBoolean("mmkv_key_teen_mode", bl);
        b = bl;
    }
}

