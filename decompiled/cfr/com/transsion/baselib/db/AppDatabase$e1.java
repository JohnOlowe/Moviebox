/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$e1
extends c {
    AppDatabase$e1() {
        super(8, 9);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE MSG ADD `has_screen_on` INTEGER NOT NULL DEFAULT 0");
    }
}

