/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.e;
import com.transsion.baselib.db.video.ShortTVPlayBean;
import com.transsion.baselib.db.video.q;

class q$b
extends e {
    final /* synthetic */ q a;

    q$b(q q8) {
        this.a = q8;
    }

    protected String b() {
        return "DELETE FROM `short_tv_play` WHERE `subjectId` = ?";
    }

    protected void d(z3.e e9, ShortTVPlayBean object) {
        String string2 = ((ShortTVPlayBean)object).getSubjectId();
        int n8 = 1;
        if (string2 == null) {
            e9.g(n8);
        } else {
            object = ((ShortTVPlayBean)object).getSubjectId();
            e9.j(n8, (String)object);
        }
    }
}

