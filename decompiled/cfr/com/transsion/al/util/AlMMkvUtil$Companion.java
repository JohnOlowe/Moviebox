/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.al.util;

import com.tencent.mmkv.MMKV;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AlMMkvUtil$Companion {
    private AlMMkvUtil$Companion() {
    }

    public /* synthetic */ AlMMkvUtil$Companion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final boolean getBoolean(String string2, boolean bl) {
        Intrinsics.h(string2, "key");
        MMKV mMKV = MMKV.J("kv_alive_table", 2);
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV.getBoolean(string2, bl);
    }

    public final int getInt(String string2, int n8) {
        Intrinsics.h(string2, "key");
        MMKV mMKV = MMKV.J("kv_alive_table", 2);
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV.getInt(string2, n8);
    }

    public final long getLong(String string2, long l8) {
        Intrinsics.h(string2, "key");
        MMKV mMKV = MMKV.J("kv_alive_table", 2);
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV.getLong(string2, l8);
    }

    public final void putBoolean(String string2, boolean bl) {
        Intrinsics.h(string2, "key");
        MMKV mMKV = MMKV.J("kv_alive_table", 2);
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        mMKV.putBoolean(string2, bl);
    }

    public final void putInt(String string2, int n8) {
        Intrinsics.h(string2, "key");
        MMKV mMKV = MMKV.J("kv_alive_table", 2);
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        mMKV.putInt(string2, n8);
    }

    public final void putLong(String string2, long l8) {
        Intrinsics.h(string2, "key");
        MMKV mMKV = MMKV.J("kv_alive_table", 2);
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        mMKV.putLong(string2, l8);
    }
}

