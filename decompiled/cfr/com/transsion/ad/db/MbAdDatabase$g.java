/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class MbAdDatabase$g
extends c {
    MbAdDatabase$g() {
        super(3, 4);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "db");
        d9.E("ALTER TABLE MB_AD_DB_PLANS ADD COLUMN adSource TEXT");
        d9.E("ALTER TABLE MB_AD_DB_PLANS ADD COLUMN extAdSlot TEXT");
        d9.E("CREATE TABLE IF NOT EXISTS ps_link_ad (`id` INTEGER NOT NULL,`nonId` TEXT NOT NULL, `adSource` TEXT NOT NULL, `extAdSlot` TEXT NOT NULL, `rank` INTEGER NOT NULL, `psPlanId` TEXT, `psLinkAdInfoStr` TEXT, `psInfoJson` TEXT, PRIMARY KEY(`id`))");
        d9.E("ALTER TABLE MB_AD_DB_PLANS ADD COLUMN extImage TEXT");
    }
}

