/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class MbAdDatabase$b
extends c {
    MbAdDatabase$b() {
        super(11, 12);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "db");
        d9.E("CREATE TABLE IF NOT EXISTS app_installed (\n    packageName TEXT PRIMARY KEY NOT NULL,\n    source TEXT,\n    appName TEXT,\n    versionName TEXT,\n    versionCode TEXT,\n    horizontalImageUrl TEXT,\n    eCPM REAL,\n    installTime INTEGER,\n    lastOpenTime INTEGER\n)");
    }
}

