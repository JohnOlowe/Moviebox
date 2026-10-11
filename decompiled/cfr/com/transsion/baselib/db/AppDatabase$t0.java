/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$t0
extends c {
    AppDatabase$t0() {
        super(51, 52);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoTrackId TEXT");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoParentVideoId TEXT");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoParentTrackId TEXT");
    }
}

