/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.db;

import androidx.room.InvalidationTracker;
import androidx.room.d0;
import com.transsion.shorttv.db.ShortTvAdUnlockDao;
import com.transsion.shorttv.db.ShortTvDatabase;
import com.transsion.shorttv.db.ShortTvDatabase_Impl$a;
import com.transsion.shorttv.db.ShortTvFavoriteDao;
import com.transsion.shorttv.db.d;
import com.transsion.shorttv.db.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import z3.b;

public final class ShortTvDatabase_Impl
extends ShortTvDatabase {
    private volatile ShortTvFavoriteDao s;
    private volatile ShortTvAdUnlockDao t;

    static /* synthetic */ void l0(ShortTvDatabase_Impl shortTvDatabase_Impl, b b9) {
        shortTvDatabase_Impl.Q(b9);
    }

    public Set C() {
        HashSet hashSet = new HashSet();
        return hashSet;
    }

    protected Map F() {
        HashMap<Class, List> hashMap = new HashMap<Class, List>();
        List list2 = i.h();
        hashMap.put(ShortTvFavoriteDao.class, list2);
        list2 = d.h();
        hashMap.put(ShortTvAdUnlockDao.class, list2);
        return hashMap;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ShortTvAdUnlockDao j0() {
        ShortTvAdUnlockDao shortTvAdUnlockDao = this.t;
        if (shortTvAdUnlockDao != null) {
            return this.t;
        }
        synchronized (this) {
            try {
                shortTvAdUnlockDao = this.t;
                if (shortTvAdUnlockDao != null) return this.t;
                this.t = shortTvAdUnlockDao = new d(this);
                return this.t;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ShortTvFavoriteDao k0() {
        ShortTvFavoriteDao shortTvFavoriteDao = this.s;
        if (shortTvFavoriteDao != null) {
            return this.s;
        }
        synchronized (this) {
            try {
                shortTvFavoriteDao = this.s;
                if (shortTvFavoriteDao != null) return this.s;
                this.s = shortTvFavoriteDao = new i(this);
                return this.s;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    protected d0 m0() {
        ShortTvDatabase_Impl$a shortTvDatabase_Impl$a = new ShortTvDatabase_Impl$a(this, 2, "7d0cc9a2b371c1f7329d0d00d8bd31c1", "8d7f57b404f63d2b99b6f547f57644e9");
        return shortTvDatabase_Impl$a;
    }

    protected InvalidationTracker q() {
        HashMap hashMap = new HashMap(0);
        HashMap hashMap2 = new HashMap(0);
        String[] stringArray = new String[]{"short_tv_favorite_state", "short_tv_ad_unlock_state"};
        InvalidationTracker invalidationTracker = new InvalidationTracker(this, hashMap, hashMap2, stringArray);
        return invalidationTracker;
    }

    public List v(Map arrayList) {
        arrayList = new ArrayList();
        return arrayList;
    }
}

