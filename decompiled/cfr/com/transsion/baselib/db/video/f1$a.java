/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.g;
import com.transsion.baselib.db.video.VideoLandAdBean;
import com.transsion.baselib.db.video.f1;
import z3.e;

class f1$a
extends g {
    final /* synthetic */ f1 a;

    f1$a(f1 f12) {
        this.a = f12;
    }

    protected String b() {
        return "INSERT OR REPLACE INTO `video_land_ad` (`resourceId`,`startAdDayKey`,`endAdDayKey`) VALUES (?,?,?)";
    }

    protected void f(e e9, VideoLandAdBean videoLandAdBean) {
        String string2 = videoLandAdBean.getResourceId();
        int n8 = 1;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = videoLandAdBean.getResourceId();
            e9.j(n8, string2);
        }
        long l8 = videoLandAdBean.getStartAdDayKey();
        e9.c(2, l8);
        l8 = videoLandAdBean.getEndAdDayKey();
        e9.c(3, l8);
    }
}

