/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.db;

import androidx.room.d0;
import androidx.room.d0$a;
import androidx.room.util.o;
import androidx.room.util.o$a;
import com.transsion.shorttv_pugc.db.ShortTvDatabase_Impl;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import z3.a;
import z3.b;

class ShortTvDatabase_Impl$a
extends d0 {
    final /* synthetic */ ShortTvDatabase_Impl d;

    ShortTvDatabase_Impl$a(ShortTvDatabase_Impl shortTvDatabase_Impl, int n8, String string2, String string3) {
        this.d = shortTvDatabase_Impl;
        super(n8, string2, string3);
    }

    public void a(b b9) {
        a.a(b9, "CREATE TABLE IF NOT EXISTS `short_tv_favorite_state` (`subjectId` TEXT NOT NULL, `favoriteNum` TEXT, `hasFavorite` INTEGER NOT NULL, `favoriteTime` TEXT, PRIMARY KEY(`subjectId`))");
        a.a(b9, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        a.a(b9, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e90a38f8313cd010419e55bde1e55126')");
    }

    public void b(b b9) {
        a.a(b9, "DROP TABLE IF EXISTS `short_tv_favorite_state`");
    }

    public void f(b b9) {
    }

    public void g(b b9) {
        ShortTvDatabase_Impl.g0(this.d, b9);
    }

    public void h(b b9) {
    }

    public void i(b b9) {
        androidx.room.util.b.b(b9);
    }

    public d0$a j(b object) {
        int n8 = 4;
        Object object2 = new HashMap(n8);
        boolean bl = true;
        Serializable serializable = new o$a("subjectId", "TEXT", bl, 1, null, 1);
        object2.put("subjectId", serializable);
        int n9 = 1;
        HashSet hashSet = serializable;
        serializable = new o$a("favoriteNum", "TEXT", false, 0, null, n9);
        object2.put("favoriteNum", serializable);
        hashSet = serializable;
        serializable = new o$a("hasFavorite", "INTEGER", true, 0, null, n9);
        object2.put("hasFavorite", serializable);
        hashSet = serializable;
        serializable = new o$a("favoriteTime", "TEXT", false, 0, null, n9);
        object2.put("favoriteTime", serializable);
        serializable = new HashSet(0);
        hashSet = new HashSet(0);
        String string2 = "short_tv_favorite_state";
        o o8 = new o(string2, (Map)object2, (Set)((Object)serializable), hashSet);
        object = o.b((b)object, string2);
        boolean bl2 = o8.equals(object);
        if (!bl2) {
            serializable = new StringBuilder();
            ((StringBuilder)serializable).append("short_tv_favorite_state(com.transsion.shorttv_pugc.db.ShortTvFavoriteStateBean).\n Expected:\n");
            ((StringBuilder)serializable).append(o8);
            ((StringBuilder)serializable).append("\n Found:\n");
            ((StringBuilder)serializable).append(object);
            object = ((StringBuilder)serializable).toString();
            object2 = new d0$a(false, (String)object);
            return object2;
        }
        object = new d0$a(true, null);
        return object;
    }
}

