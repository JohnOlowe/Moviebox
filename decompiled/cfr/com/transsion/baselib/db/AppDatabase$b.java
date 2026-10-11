/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$b
extends c {
    AppDatabase$b() {
        super(11, 12);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE AUDIO ADD subjectTitle TEXT");
        d9.E("ALTER TABLE AUDIO ADD se INTEGER NOT NULL DEFAULT 0");
        d9.E("ALTER TABLE AUDIO ADD ep INTEGER NOT NULL DEFAULT 0");
    }
}

