/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$k
extends c {
    AppDatabase$k() {
        super(1, 2);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN postId TEXT");
        d9.E("ALTER TABLE AUDIO ADD COLUMN ops TEXT");
    }
}

