/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.utils;

import com.tencent.mmkv.MMKV;
import com.transsion.rewardscenter.utils.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class b {
    public static final b a;
    private static final Lazy b;
    public static final int c;

    static {
        Object object = new b();
        a = object;
        object = new a();
        b = LazyKt.b((Function0)object);
        c = 8;
    }

    private b() {
    }

    public static /* synthetic */ MMKV a() {
        return com.transsion.rewardscenter.utils.b.f();
    }

    private final MMKV b() {
        return (MMKV)b.getValue();
    }

    private static final MMKV f() {
        return MMKV.I("RewardsCenterCache");
    }

    public final String c() {
        Object object = this.b();
        String string2 = "phone_cc";
        if ((object = ((MMKV)object).k(string2)) == null) {
            object = "";
        }
        return object;
    }

    public final String d() {
        Object object = this.b();
        String string2 = "phone_iso";
        if ((object = ((MMKV)object).k(string2)) == null) {
            object = "";
        }
        return object;
    }

    public final String e() {
        Object object = this.b();
        String string2 = "phone_number";
        if ((object = ((MMKV)object).k(string2)) == null) {
            object = "";
        }
        return object;
    }

    public final void g(String string2, String string3, String string4) {
        Intrinsics.h(string2, "cc");
        Intrinsics.h(string3, "iso");
        Intrinsics.h(string4, "number");
        this.b().putString("phone_cc", string2);
        this.b().putString("phone_iso", string3);
        this.b().putString("phone_number", string4);
    }
}

