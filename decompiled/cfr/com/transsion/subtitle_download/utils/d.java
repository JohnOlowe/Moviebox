/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.utils;

import com.tencent.mmkv.MMKV;
import com.transsion.subtitle_download.utils.c;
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
        MMKV mMKV = MMKV.I("kv_subtitle");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    public final MMKV b() {
        return (MMKV)b.getValue();
    }
}

