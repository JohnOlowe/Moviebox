/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db;

import androidx.room.InvalidationTracker;
import androidx.room.d0;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase_Impl$a;
import com.transsion.ad.db.pslink.a;
import com.transsion.ad.db.pslink.b;
import com.transsion.ad.db.scene.AdSceneLimitDao;
import com.transsion.ad.db.scene.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import li.m;
import mi.f;
import mi.l;
import mi.t;

public final class MbAdDatabase_Impl
extends MbAdDatabase {
    private volatile li.b E;
    private volatile ki.a F;
    private volatile l G;
    private volatile a H;
    private volatile mi.a I;
    private volatile AdSceneLimitDao J;

    static /* synthetic */ void B0(MbAdDatabase_Impl mbAdDatabase_Impl, z3.b b9) {
        mbAdDatabase_Impl.Q(b9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public l A0() {
        l l8 = this.G;
        if (l8 != null) {
            return this.G;
        }
        synchronized (this) {
            try {
                l8 = this.G;
                if (l8 != null) return this.G;
                this.G = l8 = new t(this);
                return this.G;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public Set C() {
        HashSet hashSet = new HashSet();
        return hashSet;
    }

    protected d0 C0() {
        MbAdDatabase_Impl$a mbAdDatabase_Impl$a = new MbAdDatabase_Impl$a(this, 14, "8bd1fb447b0980bb898227f31dc746b7", "3310799171ae6d06dd3b1d881846e92d");
        return mbAdDatabase_Impl$a;
    }

    protected Map F() {
        HashMap<Class, List> hashMap = new HashMap<Class, List>();
        List list2 = m.v();
        hashMap.put(li.b.class, list2);
        list2 = ki.f.i();
        hashMap.put(ki.a.class, list2);
        list2 = t.o();
        hashMap.put(l.class, list2);
        list2 = b.l();
        hashMap.put(a.class, list2);
        list2 = f.i();
        hashMap.put(mi.a.class, list2);
        list2 = g.m();
        hashMap.put(AdSceneLimitDao.class, list2);
        return hashMap;
    }

    protected InvalidationTracker q() {
        HashMap hashMap = new HashMap(0);
        HashMap hashMap2 = new HashMap(0);
        String[] stringArray = new String[]{"mb_ad_db_plans", "local_mcc", "ps_link_ad", "attribution_points", "app_installed", "ad_scene_limit_table"};
        InvalidationTracker invalidationTracker = new InvalidationTracker(this, hashMap, hashMap2, stringArray);
        return invalidationTracker;
    }

    public List v(Map arrayList) {
        arrayList = new ArrayList();
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public AdSceneLimitDao v0() {
        AdSceneLimitDao adSceneLimitDao = this.J;
        if (adSceneLimitDao != null) {
            return this.J;
        }
        synchronized (this) {
            try {
                adSceneLimitDao = this.J;
                if (adSceneLimitDao != null) return this.J;
                this.J = adSceneLimitDao = new g(this);
                return this.J;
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
    public mi.a w0() {
        mi.a a9 = this.I;
        if (a9 != null) {
            return this.I;
        }
        synchronized (this) {
            try {
                a9 = this.I;
                if (a9 != null) return this.I;
                this.I = a9 = new f(this);
                return this.I;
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
    public a x0() {
        a a9 = this.H;
        if (a9 != null) {
            return this.H;
        }
        synchronized (this) {
            try {
                a9 = this.H;
                if (a9 != null) return this.H;
                this.H = a9 = new b(this);
                return this.H;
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
    public ki.a y0() {
        ki.a a9 = this.F;
        if (a9 != null) {
            return this.F;
        }
        synchronized (this) {
            try {
                a9 = this.F;
                if (a9 != null) return this.F;
                this.F = a9 = new ki.f(this);
                return this.F;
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
    public li.b z0() {
        li.b b9 = this.E;
        if (b9 != null) {
            return this.E;
        }
        synchronized (this) {
            try {
                b9 = this.E;
                if (b9 != null) return this.E;
                this.E = b9 = new m(this);
                return this.E;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }
}

