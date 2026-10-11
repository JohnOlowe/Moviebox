/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update;

import com.tencent.mmkv.MMKV;
import com.transsion.version.update.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class d {
    public static final d a;
    private static final Lazy b;

    static {
        Object object = new d();
        a = object;
        object = new c();
        b = LazyKt.b((Function0)object);
    }

    private d() {
    }

    public static /* synthetic */ MMKV a() {
        return d.c();
    }

    private static final MMKV c() {
        MMKV mMKV = MMKV.I("update_lib_mmkv");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    public final MMKV b() {
        return (MMKV)b.getValue();
    }
}

