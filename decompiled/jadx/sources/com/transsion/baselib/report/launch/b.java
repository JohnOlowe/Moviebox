package com.transsion.baselib.report.launch;

import com.tencent.mmkv.MMKV;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f1681a = new b();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f1682b = LazyKt.b(new a());

    private b() {
    }

    /* access modifiers changed from: private */
    public static final MMKV c() {
        MMKV I = MMKV.I("kv_app");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    public final MMKV b() {
        return (MMKV) f1682b.getValue();
    }
}
