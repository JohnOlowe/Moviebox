/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.g;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.d1;
import ij.b;
import java.util.ArrayList;
import z3.e;

class d1$a
extends g {
    final /* synthetic */ d1 a;

    d1$a(d1 d12) {
        this.a = d12;
    }

    protected String b() {
        return "INSERT OR REPLACE INTO `video_detail_play` (`subjectId`,`id`,`ep`,`se`,`progress`,`title`,`coverUrl`,`thumbnail`,`videoUrl`,`timeStamp`,`subtitleSelectId`,`totalDuration`,`subjectDurationSeconds`,`averageHueLight`,`subjectType`,`hasDelete`,`playMode`,`downloadUrl`,`downloadFilePath`,`downloadSize`,`dubs`,`lastAdStartTimeStamp`,`lastAdEndTimeStamp`,`rewardPlayed`,`rewardUnlock`,`rewardFree`,`ops`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    }

    protected void f(e e9, VideoDetailPlayBean object) {
        long l8;
        Object object2 = ((VideoDetailPlayBean)object).getSubjectId();
        int n8 = 1;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getSubjectId();
            e9.j(n8, (String)object2);
        }
        object2 = ((VideoDetailPlayBean)object).getId();
        n8 = 2;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getId();
            e9.j(n8, (String)object2);
        }
        long l9 = ((VideoDetailPlayBean)object).getEp();
        e9.c(3, l9);
        l9 = ((VideoDetailPlayBean)object).getSe();
        int n9 = 4;
        e9.c(n9, l9);
        int n10 = 5;
        long l10 = ((VideoDetailPlayBean)object).getProgress();
        e9.c(n10, l10);
        object2 = ((VideoDetailPlayBean)object).getTitle();
        n8 = 6;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getTitle();
            e9.j(n8, (String)object2);
        }
        object2 = ((VideoDetailPlayBean)object).getCoverUrl();
        n8 = 7;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getCoverUrl();
            e9.j(n8, (String)object2);
        }
        object2 = ((VideoDetailPlayBean)object).getThumbnail();
        n8 = 8;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getThumbnail();
            e9.j(n8, (String)object2);
        }
        object2 = ((VideoDetailPlayBean)object).getVideoUrl();
        n8 = 9;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getVideoUrl();
            e9.j(n8, (String)object2);
        }
        n10 = 10;
        l10 = ((VideoDetailPlayBean)object).getTimeStamp();
        e9.c(n10, l10);
        object2 = ((VideoDetailPlayBean)object).getSubtitleSelectId();
        n8 = 11;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getSubtitleSelectId();
            e9.j(n8, (String)object2);
        }
        object2 = ((VideoDetailPlayBean)object).getTotalDuration();
        n8 = 12;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getTotalDuration();
            l8 = (Long)object2;
            e9.c(n8, l8);
        }
        object2 = ((VideoDetailPlayBean)object).getSubjectDurationSeconds();
        n8 = 13;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getSubjectDurationSeconds();
            l8 = (Long)object2;
            e9.c(n8, l8);
        }
        object2 = ((VideoDetailPlayBean)object).getAverageHueLight();
        n8 = 14;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getAverageHueLight();
            e9.j(n8, (String)object2);
        }
        object2 = ((VideoDetailPlayBean)object).getSubjectType();
        n8 = 15;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getSubjectType();
            n10 = (Integer)object2;
            l8 = n10;
            e9.c(n8, l8);
        }
        n10 = ((VideoDetailPlayBean)object).getHasDelete() ? 1 : 0;
        l8 = n10;
        e9.c(16, l8);
        object2 = ((VideoDetailPlayBean)object).getPlayMode();
        n8 = 17;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getPlayMode();
            e9.j(n8, (String)object2);
        }
        object2 = ((VideoDetailPlayBean)object).getDownloadUrl();
        n8 = 18;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getDownloadUrl();
            e9.j(n8, (String)object2);
        }
        object2 = ((VideoDetailPlayBean)object).getDownloadFilePath();
        n8 = 19;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getDownloadFilePath();
            e9.j(n8, (String)object2);
        }
        n10 = 20;
        l10 = ((VideoDetailPlayBean)object).getDownloadSize();
        e9.c(n10, l10);
        object2 = d1.D(this.a);
        ArrayList arrayList = ((VideoDetailPlayBean)object).getDubs();
        object2 = ((b)object2).a(arrayList);
        n8 = 21;
        if (object2 == null) {
            e9.g(n8);
        } else {
            e9.j(n8, (String)object2);
        }
        object2 = ((VideoDetailPlayBean)object).getLastAdStartTimeStamp();
        n8 = 22;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getLastAdStartTimeStamp();
            l8 = (Long)object2;
            e9.c(n8, l8);
        }
        object2 = ((VideoDetailPlayBean)object).getLastAdEndTimeStamp();
        n8 = 23;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((VideoDetailPlayBean)object).getLastAdEndTimeStamp();
            l8 = (Long)object2;
            e9.c(n8, l8);
        }
        l8 = (long)((VideoDetailPlayBean)object).getRewardPlayed();
        e9.c(24, l8);
        l8 = (long)((VideoDetailPlayBean)object).getRewardUnlock();
        e9.c(25, l8);
        n10 = ((VideoDetailPlayBean)object).getRewardFree() ? 1 : 0;
        l8 = n10;
        e9.c(26, l8);
        object2 = ((VideoDetailPlayBean)object).getOps();
        n8 = 27;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object = ((VideoDetailPlayBean)object).getOps();
            e9.j(n8, (String)object);
        }
    }
}

