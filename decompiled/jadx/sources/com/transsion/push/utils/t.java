package com.transsion.push.utils;

import com.tencent.mmkv.MMKV;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    public static final t f2027a = new t();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f2028b = LazyKt.b(new s());

    private t() {
    }

    /* access modifiers changed from: private */
    public static final MMKV c() {
        MMKV I = MMKV.I("notification");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    public final MMKV b() {
        return (MMKV) f2028b.getValue();
    }
}
