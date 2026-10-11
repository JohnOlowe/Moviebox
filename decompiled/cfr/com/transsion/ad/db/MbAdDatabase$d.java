/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class MbAdDatabase$d
extends c {
    MbAdDatabase$d() {
        super(13, 14);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "db");
        d9.E("ALTER TABLE ps_link_ad ADD COLUMN isOffer INTEGER NOT NULL DEFAULT 0");
    }
}

