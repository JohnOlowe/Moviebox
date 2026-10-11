/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$m0
extends c {
    AppDatabase$m0() {
        super(45, 46);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("CREATE TABLE IF NOT EXISTS `place_list` (`latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `name` TEXT, `address` TEXT, `distance` TEXT, PRIMARY KEY(`latitude`, `longitude`))");
    }
}

