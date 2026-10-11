package com.transsion.rewardscenter.utils;

import com.tencent.mmkv.MMKV;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f60150a = new b();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f60151b = LazyKt.b(new a());

    /* renamed from: c  reason: collision with root package name */
    public static final int f60152c = 8;

    private b() {
    }

    private final MMKV b() {
        return (MMKV) f60151b.getValue();
    }

    /* access modifiers changed from: private */
    public static final MMKV f() {
        return MMKV.I("RewardsCenterCache");
    }

    public final String c() {
        String k11 = b().k("phone_cc");
        if (k11 == null) {
            return "";
        }
        return k11;
    }

    public final String d() {
        String k11 = b().k("phone_iso");
        if (k11 == null) {
            return "";
        }
        return k11;
    }

    public final String e() {
        String k11 = b().k("phone_number");
        if (k11 == null) {
            return "";
        }
        return k11;
    }

    public final void g(String str, String str2, String str3) {
        Intrinsics.h(str, "cc");
        Intrinsics.h(str2, "iso");
        Intrinsics.h(str3, "number");
        b().putString("phone_cc", str);
        b().putString("phone_iso", str2);
        b().putString("phone_number", str3);
    }
}
