/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class MbAdDatabase$l
extends c {
    MbAdDatabase$l() {
        super(8, 9);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "db");
        d9.E("ALTER TABLE mb_ad_db_plans ADD COLUMN h5LinkPreload INTEGER NOT NULL DEFAULT 0");
    }
}

