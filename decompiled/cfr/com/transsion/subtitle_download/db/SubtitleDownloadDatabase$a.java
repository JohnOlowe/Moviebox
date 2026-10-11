/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class SubtitleDownloadDatabase$a
extends c {
    SubtitleDownloadDatabase$a() {
        super(1, 2);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE ST_DOWNLOAD_TABLE ADD COLUMN failCount INTEGER NOT NULL DEFAULT 0");
    }
}

