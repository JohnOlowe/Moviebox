/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.db;

import androidx.room.e;
import com.transsion.shorttv.db.ShortTvFavoriteStateBean;
import com.transsion.shorttv.db.i;

class i$b
extends e {
    final /* synthetic */ i a;

    i$b(i i8) {
        this.a = i8;
    }

    protected String b() {
        return "UPDATE OR ABORT `short_tv_favorite_state` SET `subjectId` = ?,`favoriteNum` = ?,`hasFavorite` = ?,`favoriteTime` = ? WHERE `subjectId` = ?";
    }

    protected void d(z3.e e9, ShortTvFavoriteStateBean object) {
        String string2 = ((ShortTvFavoriteStateBean)object).getSubjectId();
        int n8 = 1;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((ShortTvFavoriteStateBean)object).getSubjectId();
            e9.j(n8, string2);
        }
        string2 = ((ShortTvFavoriteStateBean)object).getFavoriteNum();
        n8 = 2;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((ShortTvFavoriteStateBean)object).getFavoriteNum();
            e9.j(n8, string2);
        }
        int n9 = ((ShortTvFavoriteStateBean)object).getHasFavorite();
        long l8 = n9;
        e9.c(3, l8);
        string2 = ((ShortTvFavoriteStateBean)object).getFavoriteTime();
        n8 = 4;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((ShortTvFavoriteStateBean)object).getFavoriteTime();
            e9.j(n8, string2);
        }
        string2 = ((ShortTvFavoriteStateBean)object).getSubjectId();
        n8 = 5;
        if (string2 == null) {
            e9.g(n8);
        } else {
            object = ((ShortTvFavoriteStateBean)object).getSubjectId();
            e9.j(n8, (String)object);
        }
    }
}

