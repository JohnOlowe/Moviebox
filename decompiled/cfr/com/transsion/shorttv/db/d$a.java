/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.db;

import androidx.room.g;
import com.transsion.shorttv.db.d;
import com.transsion.shorttv.db.e;

class d$a
extends g {
    final /* synthetic */ d a;

    d$a(d d9) {
        this.a = d9;
    }

    protected String b() {
        return "INSERT OR REPLACE INTO `short_tv_ad_unlock_state` (`subjectId`,`unlockedEps`) VALUES (?,?)";
    }

    protected void f(z3.e e9, e object) {
        String string2 = ((e)object).a();
        int n8 = 1;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((e)object).a();
            e9.j(n8, string2);
        }
        string2 = ((e)object).b();
        n8 = 2;
        if (string2 == null) {
            e9.g(n8);
        } else {
            object = ((e)object).b();
            e9.j(n8, (String)object);
        }
    }
}

