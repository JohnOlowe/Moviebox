package com.transsion.usercenter.profile;

import com.tencent.mmkv.MMKV;
import kotlin.Lazy;
import kotlin.LazyKt;

/* compiled from: source */
public final class e0 {

    /* renamed from: a  reason: collision with root package name */
    public static final e0 f69239a = new e0();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f69240b = LazyKt.b(new d0());

    private e0() {
    }

    /* access modifiers changed from: private */
    public static final MMKV c() {
        return MMKV.I("profile_kv");
    }

    public final MMKV b() {
        return (MMKV) f69240b.getValue();
    }
}
