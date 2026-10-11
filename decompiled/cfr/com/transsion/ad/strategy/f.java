/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import com.tencent.mmkv.MMKV;
import com.transsion.ad.strategy.e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class f {
    public static final f a;
    private static final Lazy b;

    static {
        Object object = new f();
        a = object;
        object = new e();
        b = LazyKt.b((Function0)object);
    }

    private f() {
    }

    public static /* synthetic */ MMKV a() {
        return f.d();
    }

    private static final MMKV d() {
        MMKV mMKV = MMKV.I("one_room_advertising");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    public final MMKV b() {
        return this.c();
    }

    public final MMKV c() {
        return (MMKV)b.getValue();
    }
}

