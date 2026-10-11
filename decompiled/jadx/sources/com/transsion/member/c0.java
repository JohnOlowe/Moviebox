package com.transsion.member;

import com.tencent.mmkv.MMKV;
import kotlin.Lazy;
import kotlin.LazyKt;

/* compiled from: source */
public final class c0 {

    /* renamed from: a  reason: collision with root package name */
    public static final c0 f1968a = new c0();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f1969b = LazyKt.b(new b0());

    /* renamed from: c  reason: collision with root package name */
    public static final int f1970c = 8;

    private c0() {
    }

    /* access modifiers changed from: private */
    public static final MMKV c() {
        return MMKV.I("member_kv");
    }

    public final MMKV b() {
        return (MMKV) f1969b.getValue();
    }
}
