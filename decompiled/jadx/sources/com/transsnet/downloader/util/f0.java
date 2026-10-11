package com.transsnet.downloader.util;

import com.tencent.mmkv.MMKV;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    public static final f0 f71907a = new f0();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f71908b = LazyKt.b(new e0());

    private f0() {
    }

    private final MMKV b() {
        return (MMKV) f71908b.getValue();
    }

    /* access modifiers changed from: private */
    public static final MMKV d() {
        MMKV I = MMKV.I("transfer_tips");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    public final boolean c() {
        return b().getBoolean("key_transfer_tips_dialog_show", false);
    }

    public final void e(boolean z10) {
        b().putBoolean("key_transfer_tips_dialog_show", z10);
    }
}
