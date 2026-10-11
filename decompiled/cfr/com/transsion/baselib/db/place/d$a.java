/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.place;

import androidx.room.g;
import com.transsion.baselib.db.place.PlaceDBBean;
import com.transsion.baselib.db.place.d;
import z3.e;

class d$a
extends g {
    final /* synthetic */ d a;

    d$a(d d9) {
        this.a = d9;
    }

    protected String b() {
        return "INSERT OR REPLACE INTO `place_list` (`latitude`,`longitude`,`name`,`address`,`distance`) VALUES (?,?,?,?,?)";
    }

    protected void f(e e9, PlaceDBBean object) {
        double d9 = ((PlaceDBBean)object).getLatitude();
        int n8 = 1;
        e9.a(n8, d9);
        int n9 = 2;
        double d10 = ((PlaceDBBean)object).getLongitude();
        e9.a(n9, d10);
        String string2 = ((PlaceDBBean)object).getName();
        int n10 = 3;
        if (string2 == null) {
            e9.g(n10);
        } else {
            string2 = ((PlaceDBBean)object).getName();
            e9.j(n10, string2);
        }
        string2 = ((PlaceDBBean)object).getAddress();
        n10 = 4;
        if (string2 == null) {
            e9.g(n10);
        } else {
            string2 = ((PlaceDBBean)object).getAddress();
            e9.j(n10, string2);
        }
        string2 = ((PlaceDBBean)object).getDistance();
        n10 = 5;
        if (string2 == null) {
            e9.g(n10);
        } else {
            object = ((PlaceDBBean)object).getDistance();
            e9.j(n10, (String)object);
        }
    }
}

