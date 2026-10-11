/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.e;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.baselib.db.video.h;

class h$c
extends e {
    final /* synthetic */ h a;

    h$c(h h9) {
        this.a = h9;
    }

    protected String b() {
        return "UPDATE OR ABORT `playback_record_table` SET `subjectId` = ?,`se` = ?,`ep` = ?,`lastAdStartTimeStamp` = ?,`lastAdEndTimeStamp` = ?,`rewardUnlock` = ? WHERE `subjectId` = ? AND `ep` = ? AND `se` = ?";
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
        long l8 = playbackRecordTable.getSe();
        e9.c(2, l8);
        l8 = playbackRecordTable.getEp();
        int n9 = 3;
        e9.c(n9, l8);
        long l9 = playbackRecordTable.getLastAdStartTimeStamp();
        e9.c(4, l9);
        l9 = playbackRecordTable.getLastAdEndTimeStamp();
        e9.c(5, l9);
        int n10 = playbackRecordTable.getRewardUnlock();
        long l10 = n10;
        e9.c(6, l10);
        string2 = playbackRecordTable.getSubjectId();
        n8 = 7;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = playbackRecordTable.getSubjectId();
            e9.j(n8, string2);
        }
        l8 = playbackRecordTable.getEp();
        e9.c(8, l8);
        l8 = playbackRecordTable.getSe();
        e9.c(9, l8);
    }
}

