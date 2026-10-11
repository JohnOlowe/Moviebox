/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.tencent.mmkv.MMKV;
import com.transsion.usercenter.profile.d0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

public final class e0 {
    public static final e0 a;
    private static final Lazy b;

    static {
        Object object = new e0();
        a = object;
        object = new d0();
        b = LazyKt.b((Function0)object);
    }

    private e0() {
    }

    public static /* synthetic */ MMKV a() {
        return e0.c();
    }

    private static final MMKV c() {
        return MMKV.I("profile_kv");
    }

    public final MMKV b() {
        return (MMKV)b.getValue();
    }
}

