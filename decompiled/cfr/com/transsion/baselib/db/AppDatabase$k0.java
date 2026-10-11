/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$k0
extends c {
    AppDatabase$k0() {
        super(43, 44);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("CREATE TABLE IF NOT EXISTS MUSIC_LIKED (`subjectId` TEXT NOT NULL, `title` TEXT, `coverUrl` TEXT, `countryName` TEXT, `genre` TEXT, `releaseDate` TEXT, `durationSeconds` INTEGER NOT NULL DEFAULT 0, `singerName` TEXT, `singerAvatar` TEXT, `path` TEXT, `timeStamp` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`subjectId`))");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD ops TEXT");
    }
}

