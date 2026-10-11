/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.e;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.d1;

class d1$b
extends e {
    final /* synthetic */ d1 a;

    d1$b(d1 d12) {
        this.a = d12;
    }

    protected String b() {
        return "DELETE FROM `video_detail_play` WHERE `subjectId` = ? AND `ep` = ? AND `se` = ?";
    }

    protected void d(z3.e e9, VideoDetailPlayBean videoDetailPlayBean) {
        String string2 = videoDetailPlayBean.getSubjectId();
        int n8 = 1;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = videoDetailPlayBean.getSubjectId();
            e9.j(n8, string2);
        }
        long l8 = videoDetailPlayBean.getEp();
        e9.c(2, l8);
        l8 = videoDetailPlayBean.getSe();
        e9.c(3, l8);
    }
}

