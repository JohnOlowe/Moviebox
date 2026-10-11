/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.e;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.n0;

class n0$c
extends e {
    final /* synthetic */ n0 a;

    n0$c(n0 n02) {
        this.a = n02;
    }

    protected String b() {
        return "UPDATE OR ABORT `ugc_video_detail_play` SET `collectionId` = ?,`ugcVideoId` = ?,`progress` = ?,`title` = ?,`coverUrl` = ?,`thumbnail` = ?,`position` = ?,`type` = ?,`cateLev1Id` = ?,`cateLev2Id` = ?,`cateLev3Id` = ?,`cateLev4Id` = ?,`timeStamp` = ?,`subtitleSelectId` = ?,`totalDuration` = ?,`subjectDurationSeconds` = ?,`averageHueLight` = ?,`subjectType` = ?,`hasDelete` = ?,`playMode` = ?,`downloadUrl` = ?,`downloadResid` = ?,`downloadFilePath` = ?,`downloadSize` = ?,`lastAdStartTimeStamp` = ?,`lastAdEndTimeStamp` = ?,`rewardPlayed` = ?,`rewardUnlock` = ?,`rewardFree` = ?,`ops` = ?,`uid` = ?,`userName` = ?,`userAvatar` = ?,`description` = ?,`videoStyle` = ?,`kidId` = ? WHERE `collectionId` = ?";
    }

    protected void d(z3.e e9, UGCVideoDetailPlayBean object) {
        String string2;
        long l8;
        Object object2 = ((UGCVideoDetailPlayBean)object).getCollectionId();
        int n8 = 1;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getCollectionId();
            e9.j(n8, (String)object2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getUgcVideoId();
        n8 = 2;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getUgcVideoId();
            e9.j(n8, (String)object2);
        }
        int n9 = 3;
        long l9 = ((UGCVideoDetailPlayBean)object).getProgress();
        e9.c(n9, l9);
        object2 = ((UGCVideoDetailPlayBean)object).getTitle();
        n8 = 4;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getTitle();
            e9.j(n8, (String)object2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getCoverUrl();
        n8 = 5;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getCoverUrl();
            e9.j(n8, (String)object2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getThumbnail();
        n8 = 6;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getThumbnail();
            e9.j(n8, (String)object2);
        }
        n9 = ((UGCVideoDetailPlayBean)object).getPosition();
        long l10 = n9;
        int n10 = 7;
        e9.c(n10, l10);
        object2 = ((UGCVideoDetailPlayBean)object).getType();
        n8 = 8;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getType();
            e9.j(n8, (String)object2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getCateLev1Id();
        n8 = 9;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getCateLev1Id();
            n9 = (Integer)object2;
            l8 = n9;
            e9.c(n8, l8);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getCateLev2Id();
        n8 = 10;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getCateLev2Id();
            n9 = (Integer)object2;
            l8 = n9;
            e9.c(n8, l8);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getCateLev3Id();
        n8 = 11;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getCateLev3Id();
            n9 = (Integer)object2;
            l8 = n9;
            e9.c(n8, l8);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getCateLev4Id();
        n8 = 12;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getCateLev4Id();
            n9 = (Integer)object2;
            l8 = n9;
            e9.c(n8, l8);
        }
        n9 = 13;
        l9 = ((UGCVideoDetailPlayBean)object).getTimeStamp();
        e9.c(n9, l9);
        object2 = ((UGCVideoDetailPlayBean)object).getSubtitleSelectId();
        n8 = 14;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getSubtitleSelectId();
            e9.j(n8, (String)object2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getTotalDuration();
        n8 = 15;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getTotalDuration();
            l8 = (Long)object2;
            e9.c(n8, l8);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getSubjectDurationSeconds();
        n8 = 16;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getSubjectDurationSeconds();
            l8 = (Long)object2;
            e9.c(n8, l8);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getAverageHueLight();
        n8 = 17;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getAverageHueLight();
            e9.j(n8, (String)object2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getSubjectType();
        n8 = 18;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getSubjectType();
            n9 = (Integer)object2;
            l8 = n9;
            e9.c(n8, l8);
        }
        n9 = ((UGCVideoDetailPlayBean)object).getHasDelete() ? 1 : 0;
        l8 = n9;
        e9.c(19, l8);
        object2 = ((UGCVideoDetailPlayBean)object).getPlayMode();
        n8 = 20;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getPlayMode();
            e9.j(n8, (String)object2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getDownloadUrl();
        n8 = 21;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getDownloadUrl();
            e9.j(n8, (String)object2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getDownloadResid();
        n8 = 22;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getDownloadResid();
            e9.j(n8, (String)object2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getDownloadFilePath();
        n8 = 23;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getDownloadFilePath();
            e9.j(n8, (String)object2);
        }
        n9 = 24;
        l9 = ((UGCVideoDetailPlayBean)object).getDownloadSize();
        e9.c(n9, l9);
        object2 = ((UGCVideoDetailPlayBean)object).getLastAdStartTimeStamp();
        n8 = 25;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getLastAdStartTimeStamp();
            l8 = (Long)object2;
            e9.c(n8, l8);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getLastAdEndTimeStamp();
        n8 = 26;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getLastAdEndTimeStamp();
            l8 = (Long)object2;
            e9.c(n8, l8);
        }
        l8 = (long)((UGCVideoDetailPlayBean)object).getRewardPlayed();
        e9.c(27, l8);
        l8 = (long)((UGCVideoDetailPlayBean)object).getRewardUnlock();
        e9.c(28, l8);
        n9 = ((UGCVideoDetailPlayBean)object).getRewardFree() ? 1 : 0;
        l8 = n9;
        e9.c(29, l8);
        object2 = ((UGCVideoDetailPlayBean)object).getOps();
        n8 = 30;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCVideoDetailPlayBean)object).getOps();
            e9.j(n8, (String)object2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getUid();
        if (object2 == null) {
            n9 = 31;
            e9.g(n9);
        } else {
            n9 = 31;
            string2 = ((UGCVideoDetailPlayBean)object).getUid();
            e9.j(n9, string2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getUserName();
        if (object2 == null) {
            n9 = 32;
            e9.g(n9);
        } else {
            n9 = 32;
            string2 = ((UGCVideoDetailPlayBean)object).getUserName();
            e9.j(n9, string2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getUserAvatar();
        if (object2 == null) {
            n9 = 33;
            e9.g(n9);
        } else {
            n9 = 33;
            string2 = ((UGCVideoDetailPlayBean)object).getUserAvatar();
            e9.j(n9, string2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getDescription();
        if (object2 == null) {
            n9 = 34;
            e9.g(n9);
        } else {
            n9 = 34;
            string2 = ((UGCVideoDetailPlayBean)object).getDescription();
            e9.j(n9, string2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getVideoStyle();
        if (object2 == null) {
            n9 = 35;
            e9.g(n9);
        } else {
            n9 = 35;
            string2 = ((UGCVideoDetailPlayBean)object).getVideoStyle();
            e9.j(n9, string2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getKidId();
        if (object2 == null) {
            n9 = 36;
            e9.g(n9);
        } else {
            n9 = 36;
            string2 = ((UGCVideoDetailPlayBean)object).getKidId();
            e9.j(n9, string2);
        }
        object2 = ((UGCVideoDetailPlayBean)object).getCollectionId();
        if (object2 == null) {
            int n11 = 37;
            e9.g(n11);
        } else {
            n9 = 37;
            object = ((UGCVideoDetailPlayBean)object).getCollectionId();
            e9.j(n9, (String)object);
        }
    }
}

