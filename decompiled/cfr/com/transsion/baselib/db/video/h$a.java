/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.g;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.baselib.db.video.h;
import z3.e;

class h$a
extends g {
    final /* synthetic */ h a;

    h$a(h h9) {
        this.a = h9;
    }

    protected String b() {
        return "INSERT OR REPLACE INTO `playback_record_table` (`subjectId`,`se`,`ep`,`lastAdStartTimeStamp`,`lastAdEndTimeStamp`,`rewardUnlock`) VALUES (?,?,?,?,?,?)";
    }

    protected void f(e e9, PlaybackRecordTable playbackRecordTable) {
        String string2 = playbackRecordTable.getSubjectId();
        int n8 = 1;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = playbackRecordTable.getSubjectId();
            e9.j(n8, string2);
        }
        long l8 = playbackRecordTable.getSe();
        e9.c(2, l8);
        l8 = playbackRecordTable.getEp();
        e9.c(3, l8);
        long l9 = playbackRecordTable.getLastAdStartTimeStamp();
        e9.c(4, l9);
        l9 = playbackRecordTable.getLastAdEndTimeStamp();
        e9.c(5, l9);
        l9 = (long)playbackRecordTable.getRewardUnlock();
        e9.c(6, l9);
    }
}

