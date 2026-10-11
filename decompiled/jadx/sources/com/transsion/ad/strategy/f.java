package com.transsion.ad.strategy;

import com.tencent.mmkv.MMKV;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final f f51590a = new f();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f51591b = LazyKt.b(new e());

    private f() {
    }

    /* access modifiers changed from: private */
    public static final MMKV d() {
        MMKV I = MMKV.I("one_room_advertising");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    public final MMKV b() {
        return c();
    }

    public final MMKV c() {
        return (MMKV) f51591b.getValue();
    }
}
