/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.tencent.mmkv.MMKV;
import com.transsnet.downloader.util.e0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class f0 {
    public static final f0 a;
    private static final Lazy b;

    static {
        Object object = new f0();
        a = object;
        object = new e0();
        b = LazyKt.b((Function0)object);
    }

    private f0() {
    }

    public static /* synthetic */ MMKV a() {
        return f0.d();
    }

    private final MMKV b() {
        return (MMKV)b.getValue();
    }

    private static final MMKV d() {
        MMKV mMKV = MMKV.I("transfer_tips");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    public final boolean c() {
        return this.b().getBoolean("key_transfer_tips_dialog_show", false);
    }

    public final void e(boolean bl) {
        this.b().putBoolean("key_transfer_tips_dialog_show", bl);
    }
}

