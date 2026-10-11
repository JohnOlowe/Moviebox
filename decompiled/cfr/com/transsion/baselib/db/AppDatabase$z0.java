/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$z0
extends c {
    AppDatabase$z0() {
        super(57, 58);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "db");
        d9.E("ALTER TABLE download_table ADD COLUMN kidId TEXT");
        d9.E("ALTER TABLE ugc_video_detail_play ADD COLUMN kidId TEXT");
    }
}

