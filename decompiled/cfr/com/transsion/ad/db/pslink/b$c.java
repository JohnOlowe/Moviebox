/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.pslink;

import androidx.room.e;
import com.transsion.ad.db.pslink.AttributionPoint;
import com.transsion.ad.db.pslink.AttributionPoint$AttributionType;
import com.transsion.ad.db.pslink.AttributionPoint$b;
import com.transsion.ad.db.pslink.b;

class b$c
extends e {
    final /* synthetic */ b a;

    b$c(b b9) {
        this.a = b9;
    }

    protected String b() {
        return "UPDATE OR ABORT `attribution_points` SET `id` = ?,`psId` = ?,`failCount` = ?,`reportUrl` = ?,`type` = ?,`updateTimestamp` = ? WHERE `id` = ?";
    }

    protected void d(z3.e e9, AttributionPoint attributionPoint) {
        int n8 = attributionPoint.getId();
        long l8 = n8;
        int n9 = 1;
        e9.c(n9, l8);
        Object object = attributionPoint.getPsId();
        int n10 = 2;
        if (object == null) {
            e9.g(n10);
        } else {
            object = attributionPoint.getPsId();
            e9.j(n10, (String)object);
        }
        n8 = attributionPoint.getFailCount();
        l8 = n8;
        n9 = 3;
        e9.c(n9, l8);
        object = attributionPoint.getReportUrl();
        n10 = 4;
        if (object == null) {
            e9.g(n10);
        } else {
            object = attributionPoint.getReportUrl();
            e9.j(n10, (String)object);
        }
        object = b.k(this.a);
        AttributionPoint$AttributionType attributionPoint$AttributionType = attributionPoint.getType();
        object = ((AttributionPoint$b)object).a(attributionPoint$AttributionType);
        n10 = 5;
        if (object == null) {
            e9.g(n10);
        } else {
            e9.j(n10, (String)object);
        }
        long l9 = attributionPoint.getUpdateTimestamp();
        e9.c(6, l9);
        l8 = attributionPoint.getId();
        e9.c(7, l8);
    }
}

