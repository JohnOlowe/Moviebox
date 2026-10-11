/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class MbAdDatabase$k
extends c {
    MbAdDatabase$k() {
        super(7, 8);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "db");
        d9.E("ALTER TABLE ps_link_ad ADD COLUMN showMax INTEGER");
        d9.E("ALTER TABLE ps_link_ad ADD COLUMN clickMax INTEGER");
        d9.E("ALTER TABLE ps_link_ad ADD COLUMN showHours TEXT");
        d9.E("ALTER TABLE ps_link_ad ADD COLUMN showedTimes INTEGER NOT NULL DEFAULT 0");
        d9.E("ALTER TABLE ps_link_ad ADD COLUMN clickedTimes INTEGER NOT NULL DEFAULT 0");
        d9.E("ALTER TABLE ps_link_ad ADD COLUMN showDate TEXT");
    }
}

