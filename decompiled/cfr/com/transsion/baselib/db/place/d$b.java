/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.place;

import androidx.room.e;
import com.transsion.baselib.db.place.PlaceDBBean;
import com.transsion.baselib.db.place.d;

class d$b
extends e {
    final /* synthetic */ d a;

    d$b(d d9) {
        this.a = d9;
    }

    protected String b() {
        return "DELETE FROM `place_list` WHERE `latitude` = ? AND `longitude` = ?";
    }

    protected void d(z3.e e9, PlaceDBBean placeDBBean) {
        double d9 = placeDBBean.getLatitude();
        e9.a(1, d9);
        double d10 = placeDBBean.getLongitude();
        e9.a(2, d10);
    }
}

