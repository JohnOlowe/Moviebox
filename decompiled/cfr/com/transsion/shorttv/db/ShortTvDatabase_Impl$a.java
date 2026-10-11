/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.db;

import androidx.room.d0;
import androidx.room.d0$a;
import androidx.room.util.o;
import androidx.room.util.o$a;
import com.transsion.shorttv.db.ShortTvDatabase_Impl;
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
        a.a(b9, "CREATE TABLE IF NOT EXISTS `short_tv_ad_unlock_state` (`subjectId` TEXT NOT NULL, `unlockedEps` TEXT NOT NULL, PRIMARY KEY(`subjectId`))");
        a.a(b9, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        a.a(b9, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d0cc9a2b371c1f7329d0d00d8bd31c1')");
    }

    public void b(b b9) {
        a.a(b9, "DROP TABLE IF EXISTS `short_tv_favorite_state`");
        a.a(b9, "DROP TABLE IF EXISTS `short_tv_ad_unlock_state`");
    }

    public void f(b b9) {
    }

    public void g(b b9) {
        ShortTvDatabase_Impl.l0(this.d, b9);
    }

    public void h(b b9) {
    }

    public void i(b b9) {
        androidx.room.util.b.b(b9);
    }

    public d0$a j(b b9) {
        Serializable serializable;
        Object object = b9;
        Object object2 = new HashMap(4);
        boolean bl = true;
        HashSet hashSet = serializable;
        serializable = new o$a("subjectId", "TEXT", bl, 1, null, 1);
        hashSet = "subjectId";
        object2.put(hashSet, serializable);
        serializable = new o$a("favoriteNum", "TEXT", false, 0, null, 1);
        object2.put("favoriteNum", serializable);
        int n8 = 0;
        int n9 = 1;
        boolean bl2 = false;
        Object object3 = serializable;
        serializable = new o$a("hasFavorite", "INTEGER", true, 0, null, n9);
        object2.put("hasFavorite", serializable);
        String string2 = null;
        object3 = serializable;
        serializable = new o$a("favoriteTime", "TEXT", false, 0, null, n9);
        object2.put("favoriteTime", serializable);
        serializable = new HashSet(0);
        object3 = new HashSet(0);
        String string3 = "short_tv_favorite_state";
        Object object4 = new o(string3, (Map)object2, (Set)((Object)serializable), (Set)object3);
        object2 = o.b(b9, string3);
        boolean n10 = ((o)object4).equals(object2);
        object3 = "\n Found:\n";
        if (!n10) {
            serializable = new StringBuilder();
            ((StringBuilder)serializable).append("short_tv_favorite_state(com.transsion.shorttv.db.ShortTvFavoriteStateBean).\n Expected:\n");
            ((StringBuilder)serializable).append(object4);
            ((StringBuilder)serializable).append((String)object3);
            ((StringBuilder)serializable).append(object2);
            object2 = ((StringBuilder)serializable).toString();
            object = new d0$a(false, (String)object2);
            return object;
        }
        int n11 = 2;
        object2 = new HashMap(n11);
        n9 = 0;
        int n12 = 1;
        string2 = "TEXT";
        bl2 = true;
        n8 = 1;
        object4 = serializable;
        serializable = new o$a("subjectId", string2, bl2, n8, null, n12);
        object2.put(hashSet, serializable);
        int n13 = 1;
        String string4 = "unlockedEps";
        String string5 = "TEXT";
        boolean bl3 = true;
        serializable = new o$a(string4, string5, bl3, 0, null, n13);
        object2.put("unlockedEps", serializable);
        serializable = new HashSet(0);
        hashSet = new HashSet(0);
        string3 = "short_tv_ad_unlock_state";
        object4 = new o(string3, (Map)object2, (Set)((Object)serializable), hashSet);
        object = o.b(b9, string3);
        boolean bl4 = ((o)object4).equals(object);
        if (!bl4) {
            serializable = new StringBuilder();
            ((StringBuilder)serializable).append("short_tv_ad_unlock_state(com.transsion.shorttv.db.ShortTvAdUnlockStateBean).\n Expected:\n");
            ((StringBuilder)serializable).append(object4);
            ((StringBuilder)serializable).append((String)object3);
            ((StringBuilder)serializable).append(object);
            object = ((StringBuilder)serializable).toString();
            object2 = new d0$a(false, (String)object);
            return object2;
        }
        object = new d0$a(true, null);
        return object;
    }
}

