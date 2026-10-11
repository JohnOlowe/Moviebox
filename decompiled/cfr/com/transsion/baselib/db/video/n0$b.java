/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.e;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.n0;

class n0$b
extends e {
    final /* synthetic */ n0 a;

    n0$b(n0 n02) {
        this.a = n02;
    }

    protected String b() {
        return "DELETE FROM `ugc_video_detail_play` WHERE `collectionId` = ?";
    }

    protected void d(z3.e e9, UGCVideoDetailPlayBean object) {
        String string2 = ((UGCVideoDetailPlayBean)object).getCollectionId();
        int n8 = 1;
        if (string2 == null) {
            e9.g(n8);
        } else {
            object = ((UGCVideoDetailPlayBean)object).getCollectionId();
            e9.j(n8, (String)object);
        }
    }
}

