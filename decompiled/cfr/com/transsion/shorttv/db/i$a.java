/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.db;

import androidx.room.g;
import com.transsion.shorttv.db.ShortTvFavoriteStateBean;
import com.transsion.shorttv.db.i;
import z3.e;

class i$a
extends g {
    final /* synthetic */ i a;

    i$a(i i8) {
        this.a = i8;
    }

    protected String b() {
        return "INSERT OR REPLACE INTO `short_tv_favorite_state` (`subjectId`,`favoriteNum`,`hasFavorite`,`favoriteTime`) VALUES (?,?,?,?)";
    }

    protected void f(e e9, ShortTvFavoriteStateBean object) {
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
            object = ((ShortTvFavoriteStateBean)object).getFavoriteTime();
            e9.j(n8, (String)object);
        }
    }
}

