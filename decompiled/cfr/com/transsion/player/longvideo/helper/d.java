/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import fo.a$b;
import ho.j;
import kotlin.jvm.internal.Intrinsics;

public abstract class d {
    private j a;
    private String b;
    private a$b c;

    protected final a$b a() {
        return this.c;
    }

    protected final j b() {
        return this.a;
    }

    public void c(String string2, j j8) {
        Intrinsics.h(j8, "viewBinding");
        this.b = string2;
        this.a = j8;
    }

    public final void d(a$b a$b) {
        this.c = a$b;
    }
}

