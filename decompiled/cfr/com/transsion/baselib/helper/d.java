/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.helper;

import com.tencent.mmkv.MMKV;
import com.transsion.baselib.helper.c;
import com.transsion.player.enum.ScaleMode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class d {
    public static final d a;
    private static final Lazy b;

    static {
        Object object = new d();
        a = object;
        object = new c();
        b = LazyKt.b((Function0)object);
    }

    private d() {
    }

    public static /* synthetic */ MMKV a() {
        return d.e();
    }

    private final MMKV b() {
        return (MMKV)b.getValue();
    }

    private static final MMKV e() {
        MMKV mMKV = MMKV.I("LocalVideoPlayerConfig");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    public final ScaleMode c() {
        MMKV mMKV = this.b();
        int n8 = mMKV.getInt("ScaleMode", 0);
        ScaleMode scaleMode = ScaleMode.SCALE_ASPECT_FIT;
        int n9 = scaleMode.getValue();
        if (n9 != n8 && (n9 = (scaleMode = ScaleMode.SCALE_ASPECT_FILL).getValue()) != n8) {
            scaleMode = ScaleMode.SCALE_TO_FILL;
        }
        return scaleMode;
    }

    public final float d() {
        return this.b().getFloat("speed", 1.0f);
    }

    public final void f(ScaleMode scaleMode) {
        Intrinsics.h((Object)scaleMode, "mode");
        MMKV mMKV = this.b();
        int n8 = scaleMode.getValue();
        mMKV.putInt("ScaleMode", n8);
    }

    public final void g(float f9) {
        this.b().putFloat("speed", f9);
    }
}

