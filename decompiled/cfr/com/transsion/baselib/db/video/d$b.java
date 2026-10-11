/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.e;
import com.transsion.baselib.db.video.ShortTvFavoriteState;
import com.transsion.baselib.db.video.d;

class d$b
extends e {
    final /* synthetic */ d a;

    d$b(d d9) {
        this.a = d9;
    }

    protected String b() {
        return "UPDATE OR ABORT `ShortTvFavoriteState` SET `subjectId` = ?,`favoriteNum` = ?,`hasFavorite` = ?,`favoriteTime` = ? WHERE `subjectId` = ?";
    }

    protected void d(z3.e e9, ShortTvFavoriteState object) {
        String string2 = ((ShortTvFavoriteState)object).getSubjectId();
        int n8 = 1;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((ShortTvFavoriteState)object).getSubjectId();
            e9.j(n8, string2);
        }
        string2 = ((ShortTvFavoriteState)object).getFavoriteNum();
        n8 = 2;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((ShortTvFavoriteState)object).getFavoriteNum();
            e9.j(n8, string2);
        }
        int n9 = ((ShortTvFavoriteState)object).getHasFavorite();
        long l8 = n9;
        e9.c(3, l8);
        string2 = ((ShortTvFavoriteState)object).getFavoriteTime();
        n8 = 4;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((ShortTvFavoriteState)object).getFavoriteTime();
            e9.j(n8, string2);
        }
        string2 = ((ShortTvFavoriteState)object).getSubjectId();
        n8 = 5;
        if (string2 == null) {
            e9.g(n8);
        } else {
            object = ((ShortTvFavoriteState)object).getSubjectId();
            e9.j(n8, (String)object);
        }
    }
}

