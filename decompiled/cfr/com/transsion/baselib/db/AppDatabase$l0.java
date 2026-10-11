/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$l0
extends c {
    AppDatabase$l0() {
        super(44, 45);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN restrictLevel TEXT");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN releaseDate TEXT");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN countryName TEXT");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN subtitles TEXT");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN imdbRate TEXT");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN seNum INTEGER");
    }
}

