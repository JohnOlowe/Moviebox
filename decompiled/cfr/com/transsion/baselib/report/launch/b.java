/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.report.launch;

import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class b {
    public static final b a;
    private static final Lazy b;

    static {
        Object object = new b();
        a = object;
        object = new a();
        b = LazyKt.b((Function0)object);
    }

    private b() {
    }

    public static /* synthetic */ MMKV a() {
        return com.transsion.baselib.report.launch.b.c();
    }

    private static final MMKV c() {
        MMKV mMKV = MMKV.I("kv_app");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    public final MMKV b() {
        return (MMKV)b.getValue();
    }
}

