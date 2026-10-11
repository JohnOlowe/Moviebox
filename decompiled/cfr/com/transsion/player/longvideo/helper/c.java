/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import com.blankj.utilcode.util.a0;
import com.transsion.player.longvideo.ui.LongVodUiType;
import ho.j;
import kotlin.jvm.internal.Intrinsics;

public final class c {
    private final j a;
    private final long b;
    private final int c;
    private final int d;
    private final int e;
    private float f;
    private boolean g;
    private boolean h;
    private LongVodUiType i;

    public c(j object) {
        int n8;
        Intrinsics.h(object, "viewBinding");
        this.a = object;
        this.b = 200L;
        this.c = n8 = a0.a(24.0f);
        this.d = n8 = a0.a(16.0f);
        this.e = n8 = a0.a(20.0f);
        this.f = 1.0f;
        this.h = true;
        object = LongVodUiType.MIDDLE;
        this.i = object;
    }

    public final void a() {
    }

    public final boolean b() {
        return this.g;
    }

    public final void c(LongVodUiType longVodUiType) {
        Intrinsics.h((Object)longVodUiType, "uiType");
    }

    public final void d() {
    }

    public final void e(long l8, long l9) {
    }

    public final void f() {
    }
}

