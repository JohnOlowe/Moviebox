/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class SubtitleDownloadDatabase$b
extends c {
    SubtitleDownloadDatabase$b() {
        super(2, 3);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE ST_DOWNLOAD_TABLE ADD COLUMN ugcVideoId TEXT");
        d9.E("ALTER TABLE ST_DOWNLOAD_TABLE ADD COLUMN ugcVideoCollectionId TEXT");
    }
}

