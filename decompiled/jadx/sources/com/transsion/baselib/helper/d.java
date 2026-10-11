package com.transsion.baselib.helper;

import com.tencent.mmkv.MMKV;
import com.transsion.player.p008enum.ScaleMode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f52517a = new d();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f52518b = LazyKt.b(new c());

    private d() {
    }

    private final MMKV b() {
        return (MMKV) f52518b.getValue();
    }

    /* access modifiers changed from: private */
    public static final MMKV e() {
        MMKV I = MMKV.I("LocalVideoPlayerConfig");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    public final ScaleMode c() {
        int i11 = b().getInt("ScaleMode", 0);
        ScaleMode scaleMode = ScaleMode.SCALE_ASPECT_FIT;
        if (scaleMode.getValue() == i11) {
            return scaleMode;
        }
        ScaleMode scaleMode2 = ScaleMode.SCALE_ASPECT_FILL;
        if (scaleMode2.getValue() == i11) {
            return scaleMode2;
        }
        return ScaleMode.SCALE_TO_FILL;
    }

    public final float d() {
        return b().getFloat("speed", 1.0f);
    }

    public final void f(ScaleMode scaleMode) {
        Intrinsics.h(scaleMode, "mode");
        b().putInt("ScaleMode", scaleMode.getValue());
    }

    public final void g(float f11) {
        b().putFloat("speed", f11);
    }
}
