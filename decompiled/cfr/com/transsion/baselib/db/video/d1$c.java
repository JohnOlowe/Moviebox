/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.e;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.d1;
import ij.b;
import java.util.ArrayList;

class d1$c
extends e {
    final /* synthetic */ d1 a;

    d1$c(d1 d12) {
        this.a = d12;
    }

    protected String b() {
        return "UPDATE OR ABORT `video_detail_play` SET `subjectId` = ?,`id` = ?,`ep` = ?,`se` = ?,`progress` = ?,`title` = ?,`coverUrl` = ?,`thumbnail` = ?,`videoUrl` = ?,`timeStamp` = ?,`subtitleSelectId` = ?,`totalDuration` = ?,`subjectDurationSeconds` = ?,`averageHueLight` = ?,`subjectType` = ?,`hasDelete` = ?,`playMode` = ?,`downloadUrl` = ?,`downloadFilePath` = ?,`downloadSize` = ?,`dubs` = ?,`lastAdStartTimeStamp` = ?,`lastAdEndTimeStamp` = ?,`rewardPlayed` = ?,`rewardUnlock` = ?,`rewardFree` = ?,`ops` = ? WHERE `subjectId` = ? AND `ep` = ? AND `se` = ?";
    }

    protected void d(z3.e e9, VideoDetailPlayBean videoDetailPlayBean) {
        long l8;
        Object object = videoDetailPlayBean.getSubjectId();
        int n8 = 1;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getSubjectId();
            e9.j(n8, (String)object);
        }
        object = videoDetailPlayBean.getId();
        n8 = 2;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getId();
            e9.j(n8, (String)object);
        }
        long l9 = videoDetailPlayBean.getEp();
        e9.c(3, l9);
        l9 = videoDetailPlayBean.getSe();
        int n9 = 4;
        e9.c(n9, l9);
        int n10 = 5;
        long l10 = videoDetailPlayBean.getProgress();
        e9.c(n10, l10);
        object = videoDetailPlayBean.getTitle();
        n8 = 6;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getTitle();
            e9.j(n8, (String)object);
        }
        object = videoDetailPlayBean.getCoverUrl();
        n8 = 7;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getCoverUrl();
            e9.j(n8, (String)object);
        }
        object = videoDetailPlayBean.getThumbnail();
        n8 = 8;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getThumbnail();
            e9.j(n8, (String)object);
        }
        object = videoDetailPlayBean.getVideoUrl();
        n8 = 9;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getVideoUrl();
            e9.j(n8, (String)object);
        }
        n10 = 10;
        l10 = videoDetailPlayBean.getTimeStamp();
        e9.c(n10, l10);
        object = videoDetailPlayBean.getSubtitleSelectId();
        n8 = 11;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getSubtitleSelectId();
            e9.j(n8, (String)object);
        }
        object = videoDetailPlayBean.getTotalDuration();
        n8 = 12;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getTotalDuration();
            l8 = (Long)object;
            e9.c(n8, l8);
        }
        object = videoDetailPlayBean.getSubjectDurationSeconds();
        n8 = 13;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getSubjectDurationSeconds();
            l8 = (Long)object;
            e9.c(n8, l8);
        }
        object = videoDetailPlayBean.getAverageHueLight();
        n8 = 14;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getAverageHueLight();
            e9.j(n8, (String)object);
        }
        object = videoDetailPlayBean.getSubjectType();
        n8 = 15;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getSubjectType();
            n10 = (Integer)object;
            l8 = n10;
            e9.c(n8, l8);
        }
        n10 = videoDetailPlayBean.getHasDelete() ? 1 : 0;
        l8 = n10;
        e9.c(16, l8);
        object = videoDetailPlayBean.getPlayMode();
        n8 = 17;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getPlayMode();
            e9.j(n8, (String)object);
        }
        object = videoDetailPlayBean.getDownloadUrl();
        n8 = 18;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getDownloadUrl();
            e9.j(n8, (String)object);
        }
        object = videoDetailPlayBean.getDownloadFilePath();
        n8 = 19;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getDownloadFilePath();
            e9.j(n8, (String)object);
        }
        n10 = 20;
        l10 = videoDetailPlayBean.getDownloadSize();
        e9.c(n10, l10);
        object = d1.D(this.a);
        ArrayList arrayList = videoDetailPlayBean.getDubs();
        object = ((b)object).a(arrayList);
        n8 = 21;
        if (object == null) {
            e9.g(n8);
        } else {
            e9.j(n8, (String)object);
        }
        object = videoDetailPlayBean.getLastAdStartTimeStamp();
        n8 = 22;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getLastAdStartTimeStamp();
            l8 = (Long)object;
            e9.c(n8, l8);
        }
        object = videoDetailPlayBean.getLastAdEndTimeStamp();
        n8 = 23;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getLastAdEndTimeStamp();
            l8 = (Long)object;
            e9.c(n8, l8);
        }
        l8 = (long)videoDetailPlayBean.getRewardPlayed();
        e9.c(24, l8);
        l8 = (long)videoDetailPlayBean.getRewardUnlock();
        e9.c(25, l8);
        n10 = videoDetailPlayBean.getRewardFree() ? 1 : 0;
        l8 = n10;
        e9.c(26, l8);
        object = videoDetailPlayBean.getOps();
        n8 = 27;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getOps();
            e9.j(n8, (String)object);
        }
        object = videoDetailPlayBean.getSubjectId();
        n8 = 28;
        if (object == null) {
            e9.g(n8);
        } else {
            object = videoDetailPlayBean.getSubjectId();
            e9.j(n8, (String)object);
        }
        l9 = videoDetailPlayBean.getEp();
        e9.c(29, l9);
        l9 = videoDetailPlayBean.getSe();
        e9.c(30, l9);
    }
}

