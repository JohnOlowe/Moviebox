/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import com.tencent.mmkv.MMKV;
import com.transsion.push.utils.s;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class t {
    public static final t a;
    private static final Lazy b;

    static {
        Object object = new t();
        a = object;
        object = new s();
        b = LazyKt.b((Function0)object);
    }

    private t() {
    }

    public static /* synthetic */ MMKV a() {
        return t.c();
    }

    private static final MMKV c() {
        MMKV mMKV = MMKV.I("notification");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    public final MMKV b() {
        return (MMKV)b.getValue();
    }
}

