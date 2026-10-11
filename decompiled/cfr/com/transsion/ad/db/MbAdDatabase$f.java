/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class MbAdDatabase$f
extends c {
    MbAdDatabase$f() {
        super(2, 3);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "db");
        d9.E("CREATE TABLE IF NOT EXISTS LOCAL_MCC (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `Country` TEXT NOT NULL, `Mcc` TEXT NOT NULL, `Iso` TEXT NOT NULL, `CountryCode` TEXT NOT NULL)");
    }
}

