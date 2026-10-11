/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.tencent.mmkv.MMKV;
import com.transsion.member.b0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

public final class c0 {
    public static final c0 a;
    private static final Lazy b;
    public static final int c;

    static {
        Object object = new c0();
        a = object;
        object = new b0();
        b = LazyKt.b((Function0)object);
        c = 8;
    }

    private c0() {
    }

    public static /* synthetic */ MMKV a() {
        return c0.c();
    }

    private static final MMKV c() {
        return MMKV.I("member_kv");
    }

    public final MMKV b() {
        return (MMKV)b.getValue();
    }
}

