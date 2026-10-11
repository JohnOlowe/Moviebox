/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class MbAdDatabase$h
extends c {
    MbAdDatabase$h() {
        super(4, 5);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "db");
        d9.E("ALTER TABLE mb_ad_db_plans ADD COLUMN bidEcpmCent REAL");
        d9.E("ALTER TABLE mb_ad_db_plans ADD COLUMN ecpmCent INTEGER");
    }
}

