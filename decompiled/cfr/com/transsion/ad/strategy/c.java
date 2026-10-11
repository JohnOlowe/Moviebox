/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import android.os.SystemClock;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.scene.b;
import com.transsion.ad.strategy.f;

public final class c {
    public static final c a;

    static {
        c c9;
        a = c9 = new c();
    }

    private c() {
    }

    public final boolean a() {
        long l8;
        String string2;
        b b9 = b.a;
        int n8 = b9.a();
        boolean bl = true;
        if (n8 <= 0) {
            return bl;
        }
        MMKV mMKV = f.a.c();
        long l9 = mMKV.getLong(string2 = "ad_config_last_request_time", -1);
        long l10 = l9 - (l8 = 0L);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 <= 0) {
            return bl;
        }
        l8 = SystemClock.elapsedRealtime() - l9;
        l9 = n8;
        long l12 = 1000L;
        long l13 = l8 - (l9 *= l12);
        n8 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (n8 < 0) {
            bl = false;
        }
        return bl;
    }

    public final void b() {
        MMKV mMKV = f.a.c();
        long l8 = SystemClock.elapsedRealtime();
        mMKV.putLong("ad_config_last_request_time", l8);
    }
}

