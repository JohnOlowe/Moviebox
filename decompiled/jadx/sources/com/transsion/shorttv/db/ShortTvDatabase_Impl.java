package com.transsion.shorttv.db;

import androidx.room.InvalidationTracker;
import androidx.room.d0;
import androidx.room.util.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import z3.b;

/* compiled from: source */
public final class ShortTvDatabase_Impl extends ShortTvDatabase {

    /* renamed from: s  reason: collision with root package name */
    private volatile ShortTvFavoriteDao f65217s;

    /* renamed from: t  reason: collision with root package name */
    private volatile ShortTvAdUnlockDao f65218t;

    public Set C() {
        return new HashSet();
    }

    /* access modifiers changed from: protected */
    public Map F() {
        HashMap hashMap = new HashMap();
        hashMap.put(ShortTvFavoriteDao.class, i.h());
        hashMap.put(ShortTvAdUnlockDao.class, d.h());
        return hashMap;
    }

    public ShortTvAdUnlockDao j0() {
        ShortTvAdUnlockDao shortTvAdUnlockDao;
        if (this.f65218t != null) {
            return this.f65218t;
        }
        synchronized (this) {
            try {
                if (this.f65218t == null) {
                    this.f65218t = new d(this);
                }
                shortTvAdUnlockDao = this.f65218t;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return shortTvAdUnlockDao;
    }

    public ShortTvFavoriteDao k0() {
        ShortTvFavoriteDao shortTvFavoriteDao;
        if (this.f65217s != null) {
            return this.f65217s;
        }
        synchronized (this) {
            try {
                if (this.f65217s == null) {
                    this.f65217s = new i(this);
                }
                shortTvFavoriteDao = this.f65217s;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return shortTvFavoriteDao;
    }

    /* access modifiers changed from: protected */
    /* renamed from: m0 */
    public d0 r() {
        return new a(2, "7d0cc9a2b371c1f7329d0d00d8bd31c1", "8d7f57b404f63d2b99b6f547f57644e9");
    }

    /* access modifiers changed from: protected */
    public InvalidationTracker q() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "short_tv_favorite_state", "short_tv_ad_unlock_state");
    }

    public List v(Map map) {
        return new ArrayList();
    }

    /* compiled from: source */
    class a extends d0 {
        a(int i11, String str, String str2) {
            super(i11, str, str2);
        }

        public void a(b bVar) {
            z3.a.a(bVar, "CREATE TABLE IF NOT EXISTS `short_tv_favorite_state` (`subjectId` TEXT NOT NULL, `favoriteNum` TEXT, `hasFavorite` INTEGER NOT NULL, `favoriteTime` TEXT, PRIMARY KEY(`subjectId`))");
            z3.a.a(bVar, "CREATE TABLE IF NOT EXISTS `short_tv_ad_unlock_state` (`subjectId` TEXT NOT NULL, `unlockedEps` TEXT NOT NULL, PRIMARY KEY(`subjectId`))");
            z3.a.a(bVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            z3.a.a(bVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d0cc9a2b371c1f7329d0d00d8bd31c1')");
        }

        public void b(b bVar) {
            z3.a.a(bVar, "DROP TABLE IF EXISTS `short_tv_favorite_state`");
            z3.a.a(bVar, "DROP TABLE IF EXISTS `short_tv_ad_unlock_state`");
        }

        public void g(b bVar) {
            ShortTvDatabase_Impl.this.Q(bVar);
        }

        public void i(b bVar) {
            androidx.room.util.b.b(bVar);
        }

        public d0.a j(b bVar) {
            b bVar2 = bVar;
            HashMap hashMap = new HashMap(4);
            hashMap.put("subjectId", new o.a("subjectId", "TEXT", true, 1, (String) null, 1));
            hashMap.put("favoriteNum", new o.a("favoriteNum", "TEXT", false, 0, (String) null, 1));
            hashMap.put("hasFavorite", new o.a("hasFavorite", "INTEGER", true, 0, (String) null, 1));
            hashMap.put("favoriteTime", new o.a("favoriteTime", "TEXT", false, 0, (String) null, 1));
            o oVar = new o("short_tv_favorite_state", hashMap, new HashSet(0), new HashSet(0));
            o b11 = o.b(bVar2, "short_tv_favorite_state");
            if (!oVar.equals(b11)) {
                return new d0.a(false, "short_tv_favorite_state(com.transsion.shorttv.db.ShortTvFavoriteStateBean).\n Expected:\n" + oVar + "\n Found:\n" + b11);
            }
            HashMap hashMap2 = new HashMap(2);
            hashMap2.put("subjectId", new o.a("subjectId", "TEXT", true, 1, (String) null, 1));
            hashMap2.put("unlockedEps", new o.a("unlockedEps", "TEXT", true, 0, (String) null, 1));
            o oVar2 = new o("short_tv_ad_unlock_state", hashMap2, new HashSet(0), new HashSet(0));
            o b12 = o.b(bVar2, "short_tv_ad_unlock_state");
            if (oVar2.equals(b12)) {
                return new d0.a(true, (String) null);
            }
            return new d0.a(false, "short_tv_ad_unlock_state(com.transsion.shorttv.db.ShortTvAdUnlockStateBean).\n Expected:\n" + oVar2 + "\n Found:\n" + b12);
        }

        public void f(b bVar) {
        }

        public void h(b bVar) {
        }
    }
}
