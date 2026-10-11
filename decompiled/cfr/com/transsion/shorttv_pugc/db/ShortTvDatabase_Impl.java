/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.db;

import androidx.room.InvalidationTracker;
import androidx.room.d0;
import com.transsion.shorttv_pugc.db.ShortTvDatabase;
import com.transsion.shorttv_pugc.db.ShortTvDatabase_Impl$a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import pt.a;
import pt.b;

public final class ShortTvDatabase_Impl
extends ShortTvDatabase {
    static /* synthetic */ void g0(ShortTvDatabase_Impl shortTvDatabase_Impl, z3.b b9) {
        shortTvDatabase_Impl.Q(b9);
    }

    public Set C() {
        HashSet hashSet = new HashSet();
        return hashSet;
    }

    protected Map F() {
        HashMap<Class<a>, List> hashMap = new HashMap<Class<a>, List>();
        List list2 = b.a();
        hashMap.put(a.class, list2);
        return hashMap;
    }

    protected d0 h0() {
        ShortTvDatabase_Impl$a shortTvDatabase_Impl$a = new ShortTvDatabase_Impl$a(this, 1, "e90a38f8313cd010419e55bde1e55126", "0c797eb7adf7787e513fa3e6ff4af75e");
        return shortTvDatabase_Impl$a;
    }

    protected InvalidationTracker q() {
        HashMap hashMap = new HashMap(0);
        HashMap hashMap2 = new HashMap(0);
        String[] stringArray = new String[]{"short_tv_favorite_state"};
        InvalidationTracker invalidationTracker = new InvalidationTracker(this, hashMap, hashMap2, stringArray);
        return invalidationTracker;
    }

    public List v(Map arrayList) {
        arrayList = new ArrayList();
        return arrayList;
    }
}

