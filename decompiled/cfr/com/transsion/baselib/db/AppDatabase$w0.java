/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$w0
extends c {
    AppDatabase$w0() {
        super(54, 55);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD ugcVideoIsVertical INTEGER NOT NULL DEFAULT 0");
        d9.E("ALTER TABLE ugc_video_detail_play ADD COLUMN uid TEXT");
        d9.E("ALTER TABLE ugc_video_detail_play ADD COLUMN userName TEXT");
        d9.E("ALTER TABLE ugc_video_detail_play ADD COLUMN userAvatar TEXT");
        d9.E("ALTER TABLE ugc_video_detail_play ADD COLUMN description TEXT");
        d9.E("ALTER TABLE ugc_video_detail_play ADD COLUMN videoStyle TEXT");
    }
}

