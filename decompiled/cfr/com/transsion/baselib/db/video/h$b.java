/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.e;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.baselib.db.video.h;

class h$b
extends e {
    final /* synthetic */ h a;

    h$b(h h9) {
        this.a = h9;
    }

    protected String b() {
        return "DELETE FROM `playback_record_table` WHERE `subjectId` = ? AND `ep` = ? AND `se` = ?";
    }

    protected void d(z3.e e9, PlaybackRecordTable playbackRecordTable) {
        String string2 = playbackRecordTable.getSubjectId();
        int n8 = 1;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = playbackRecordTable.getSubjectId();
            e9.j(n8, string2);
        }
        long l8 = playbackRecordTable.getEp();
        e9.c(2, l8);
        l8 = playbackRecordTable.getSe();
        e9.c(3, l8);
    }
}

