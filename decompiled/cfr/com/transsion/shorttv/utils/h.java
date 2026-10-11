/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.utils;

import androidx.lifecycle.b0;
import com.tencent.mmkv.MMKV;
import com.transsion.shorttv.utils.f;
import com.transsion.shorttv.utils.g;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class h {
    public static final h a;
    private static final Lazy b;
    private static final Lazy c;
    private static final int d;
    private static final int e;
    private static CopyOnWriteArrayList f;
    private static final b0 g;

    static {
        Object object = new h();
        a = object;
        object = new f();
        b = LazyKt.b((Function0)object);
        object = new g();
        c = LazyKt.b((Function0)object);
        d = 20;
        e = 3;
        object = new CopyOnWriteArrayList();
        f = object;
        g = object = new b0();
    }

    private h() {
    }

    public static /* synthetic */ MMKV a() {
        return h.g();
    }

    public static /* synthetic */ MMKV b() {
        return h.h();
    }

    private static final MMKV g() {
        MMKV mMKV = MMKV.I("short_tv");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    private static final MMKV h() {
        MMKV mMKV = MMKV.I("kv_app");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    public final boolean c() {
        MMKV mMKV = this.d();
        String string2 = "k_download_guide_bubble_last_show_time";
        long l8 = mMKV.getLong(string2, 0L);
        long l9 = System.currentTimeMillis() - l8;
        long l10 = l9 - (l8 = 259200000L);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 >= 0) {
            l11 = 1;
        } else {
            l11 = 0;
            mMKV = null;
        }
        return (boolean)l11;
    }

    public final MMKV d() {
        return (MMKV)b.getValue();
    }

    public final MMKV e() {
        return (MMKV)c.getValue();
    }

    public final void f() {
        MMKV mMKV = this.d();
        long l8 = System.currentTimeMillis();
        mMKV.putLong("k_download_guide_bubble_last_show_time", l8);
    }
}

