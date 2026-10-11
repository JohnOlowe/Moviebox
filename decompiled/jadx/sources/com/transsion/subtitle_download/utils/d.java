package com.transsion.subtitle_download.utils;

import com.tencent.mmkv.MMKV;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f67180a = new d();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f67181b = LazyKt.b(new c());

    private d() {
    }

    /* access modifiers changed from: private */
    public static final MMKV c() {
        MMKV I = MMKV.I("kv_subtitle");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    public final MMKV b() {
        return (MMKV) f67181b.getValue();
    }
}
