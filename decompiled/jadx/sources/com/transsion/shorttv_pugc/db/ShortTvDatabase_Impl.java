package com.transsion.shorttv_pugc.db;

import androidx.room.InvalidationTracker;
import androidx.room.d0;
import androidx.room.util.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import pt.b;

/* compiled from: source */
public final class ShortTvDatabase_Impl extends ShortTvDatabase {
    public Set C() {
        return new HashSet();
    }

    /* access modifiers changed from: protected */
    public Map F() {
        HashMap hashMap = new HashMap();
        hashMap.put(pt.a.class, b.a());
        return hashMap;
    }

    /* access modifiers changed from: protected */
    /* renamed from: h0 */
    public d0 r() {
        return new a(1, "e90a38f8313cd010419e55bde1e55126", "0c797eb7adf7787e513fa3e6ff4af75e");
    }

    /* access modifiers changed from: protected */
    public InvalidationTracker q() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "short_tv_favorite_state");
    }

    public List v(Map map) {
        return new ArrayList();
    }

    /* compiled from: source */
    class a extends d0 {
        a(int i11, String str, String str2) {
            super(i11, str, str2);
        }

        public void a(z3.b bVar) {
            z3.a.a(bVar, "CREATE TABLE IF NOT EXISTS `short_tv_favorite_state` (`subjectId` TEXT NOT NULL, `favoriteNum` TEXT, `hasFavorite` INTEGER NOT NULL, `favoriteTime` TEXT, PRIMARY KEY(`subjectId`))");
            z3.a.a(bVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            z3.a.a(bVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e90a38f8313cd010419e55bde1e55126')");
        }

        public void b(z3.b bVar) {
            z3.a.a(bVar, "DROP TABLE IF EXISTS `short_tv_favorite_state`");
        }

        public void g(z3.b bVar) {
            ShortTvDatabase_Impl.this.Q(bVar);
        }

        public void i(z3.b bVar) {
            androidx.room.util.b.b(bVar);
        }

        public d0.a j(z3.b bVar) {
            HashMap hashMap = new HashMap(4);
            hashMap.put("subjectId", new o.a("subjectId", "TEXT", true, 1, (String) null, 1));
            hashMap.put("favoriteNum", new o.a("favoriteNum", "TEXT", false, 0, (String) null, 1));
            hashMap.put("hasFavorite", new o.a("hasFavorite", "INTEGER", true, 0, (String) null, 1));
            hashMap.put("favoriteTime", new o.a("favoriteTime", "TEXT", false, 0, (String) null, 1));
            o oVar = new o("short_tv_favorite_state", hashMap, new HashSet(0), new HashSet(0));
            o b11 = o.b(bVar, "short_tv_favorite_state");
            if (oVar.equals(b11)) {
                return new d0.a(true, (String) null);
            }
            return new d0.a(false, "short_tv_favorite_state(com.transsion.shorttv_pugc.db.ShortTvFavoriteStateBean).\n Expected:\n" + oVar + "\n Found:\n" + b11);
        }

        public void f(z3.b bVar) {
        }

        public void h(z3.b bVar) {
        }
    }
}
