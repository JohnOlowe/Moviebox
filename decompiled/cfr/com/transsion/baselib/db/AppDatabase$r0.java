/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$r0
extends c {
    AppDatabase$r0() {
        super(4, 5);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE AUDIO ADD COLUMN resourceId TEXT");
        d9.E("ALTER TABLE AUDIO ADD COLUMN postId TEXT");
        d9.E("ALTER TABLE AUDIO ADD COLUMN subjectId TEXT");
        d9.E("ALTER TABLE AUDIO ADD COLUMN groupId TEXT");
    }
}

