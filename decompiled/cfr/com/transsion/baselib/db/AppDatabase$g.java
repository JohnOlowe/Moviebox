/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$g
extends c {
    AppDatabase$g() {
        super(16, 17);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD multiresolution INTEGER NOT NULL DEFAULT 0");
    }
}

