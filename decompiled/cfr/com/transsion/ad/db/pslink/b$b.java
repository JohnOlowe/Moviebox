/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.pslink;

import androidx.room.e;
import com.transsion.ad.db.pslink.AttributionPoint;
import com.transsion.ad.db.pslink.b;

class b$b
extends e {
    final /* synthetic */ b a;

    b$b(b b9) {
        this.a = b9;
    }

    protected String b() {
        return "DELETE FROM `attribution_points` WHERE `id` = ?";
    }

    protected void d(z3.e e9, AttributionPoint attributionPoint) {
        long l8 = attributionPoint.getId();
        e9.c(1, l8);
    }
}

