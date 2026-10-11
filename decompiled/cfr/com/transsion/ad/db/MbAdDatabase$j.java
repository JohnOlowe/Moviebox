/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class MbAdDatabase$j
extends c {
    MbAdDatabase$j() {
        super(6, 7);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "db");
        d9.E("ALTER TABLE mb_ad_db_plans ADD COLUMN isValid INTEGER NOT NULL DEFAULT 0");
    }
}

