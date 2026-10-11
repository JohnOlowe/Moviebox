/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$c1
extends c {
    AppDatabase$c1() {
        super(6, 7);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD pageFrom TEXT");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD lastPageFrom TEXT");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD subjectId TEXT");
    }
}

