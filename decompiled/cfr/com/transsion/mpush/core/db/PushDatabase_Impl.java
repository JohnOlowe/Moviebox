/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.db;

import androidx.room.InvalidationTracker;
import androidx.room.d0;
import com.transsion.mpush.core.db.PushDatabase;
import com.transsion.mpush.core.db.PushDatabase_Impl$a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mn.a;
import mn.i;
import mn.j;
import mn.o;
import z3.b;

public final class PushDatabase_Impl
extends PushDatabase {
    private volatile a s;
    private volatile j t;

    static /* synthetic */ void l0(PushDatabase_Impl pushDatabase_Impl, b b9) {
        pushDatabase_Impl.Q(b9);
    }

    public Set C() {
        HashSet hashSet = new HashSet();
        return hashSet;
    }

    protected Map F() {
        HashMap<Class, List> hashMap = new HashMap<Class, List>();
        List list2 = i.o();
        hashMap.put(a.class, list2);
        list2 = mn.o.g();
        hashMap.put(j.class, list2);
        return hashMap;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public a j0() {
        a a9 = this.s;
        if (a9 != null) {
            return this.s;
        }
        synchronized (this) {
            try {
                a9 = this.s;
                if (a9 != null) return this.s;
                this.s = a9 = new i(this);
                return this.s;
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
    public j k0() {
        j j8 = this.t;
        if (j8 != null) {
            return this.t;
        }
        synchronized (this) {
            try {
                j8 = this.t;
                if (j8 != null) return this.t;
                this.t = j8 = new o(this);
                return this.t;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    protected d0 m0() {
        PushDatabase_Impl$a pushDatabase_Impl$a = new PushDatabase_Impl$a(this, 2, "6879119c203ebc050de023191e9ef136", "5b9d663bce9d2f7c2d3d3dbab0ef866e");
        return pushDatabase_Impl$a;
    }

    protected InvalidationTracker q() {
        HashMap hashMap = new HashMap(0);
        HashMap hashMap2 = new HashMap(0);
        String[] stringArray = new String[]{"msg_standard", "permanent_push_message"};
        InvalidationTracker invalidationTracker = new InvalidationTracker(this, hashMap, hashMap2, stringArray);
        return invalidationTracker;
    }

    public List v(Map arrayList) {
        arrayList = new ArrayList();
        return arrayList;
    }
}

