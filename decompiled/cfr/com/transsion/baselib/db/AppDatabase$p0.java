/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$p0
extends c {
    AppDatabase$p0() {
        super(48, 49);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE SHORT_TV_PLAY ADD subtitleSelectId TEXT");
    }
}

