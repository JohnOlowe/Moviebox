/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.e;
import com.transsion.baselib.db.video.ShortTVPlayBean;
import com.transsion.baselib.db.video.q;

class q$c
extends e {
    final /* synthetic */ q a;

    q$c(q q8) {
        this.a = q8;
    }

    protected String b() {
        return "UPDATE OR ABORT `short_tv_play` SET `subjectId` = ?,`id` = ?,`ep` = ?,`se` = ?,`totalEp` = ?,`progress` = ?,`title` = ?,`description` = ?,`coverUrl` = ?,`thumbnail` = ?,`videoId` = ?,`videoUrl` = ?,`timeStamp` = ?,`subtitleSelectId` = ? WHERE `subjectId` = ?";
    }

    protected void d(z3.e e9, ShortTVPlayBean object) {
        String string2 = ((ShortTVPlayBean)object).getSubjectId();
        int n8 = 1;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((ShortTVPlayBean)object).getSubjectId();
            e9.j(n8, string2);
        }
        string2 = ((ShortTVPlayBean)object).getId();
        n8 = 2;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((ShortTVPlayBean)object).getId();
            e9.j(n8, string2);
        }
        long l8 = ((ShortTVPlayBean)object).getEp();
        e9.c(3, l8);
        l8 = ((ShortTVPlayBean)object).getSe();
        e9.c(4, l8);
        l8 = ((ShortTVPlayBean)object).getTotalEp();
        int n9 = 5;
        e9.c(n9, l8);
        int n10 = 6;
        long l9 = ((ShortTVPlayBean)object).getProgress();
        e9.c(n10, l9);
        string2 = ((ShortTVPlayBean)object).getTitle();
        n8 = 7;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((ShortTVPlayBean)object).getTitle();
            e9.j(n8, string2);
        }
        string2 = ((ShortTVPlayBean)object).getDescription();
        n8 = 8;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((ShortTVPlayBean)object).getDescription();
            e9.j(n8, string2);
        }
        string2 = ((ShortTVPlayBean)object).getCoverUrl();
        n8 = 9;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((ShortTVPlayBean)object).getCoverUrl();
            e9.j(n8, string2);
        }
        string2 = ((ShortTVPlayBean)object).getThumbnail();
        n8 = 10;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((ShortTVPlayBean)object).getThumbnail();
            e9.j(n8, string2);
        }
        string2 = ((ShortTVPlayBean)object).getVideoId();
        n8 = 11;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((ShortTVPlayBean)object).getVideoId();
            e9.j(n8, string2);
        }
        string2 = ((ShortTVPlayBean)object).getVideoUrl();
        n8 = 12;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((ShortTVPlayBean)object).getVideoUrl();
            e9.j(n8, string2);
        }
        n10 = 13;
        l9 = ((ShortTVPlayBean)object).getTimeStamp();
        e9.c(n10, l9);
        string2 = ((ShortTVPlayBean)object).getSubtitleSelectId();
        n8 = 14;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((ShortTVPlayBean)object).getSubtitleSelectId();
            e9.j(n8, string2);
        }
        string2 = ((ShortTVPlayBean)object).getSubjectId();
        n8 = 15;
        if (string2 == null) {
            e9.g(n8);
        } else {
            object = ((ShortTVPlayBean)object).getSubjectId();
            e9.j(n8, (String)object);
        }
    }
}

