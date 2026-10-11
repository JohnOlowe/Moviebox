/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.db;

import androidx.room.InvalidationTracker;
import androidx.room.d0;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase_Impl$a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mu.a;
import mu.i;
import z3.b;

public final class SubtitleDownloadDatabase_Impl
extends SubtitleDownloadDatabase {
    private volatile a u;

    static /* synthetic */ void m0(SubtitleDownloadDatabase_Impl subtitleDownloadDatabase_Impl, b b9) {
        subtitleDownloadDatabase_Impl.Q(b9);
    }

    public Set C() {
        HashSet hashSet = new HashSet();
        return hashSet;
    }

    protected Map F() {
        HashMap<Class<a>, List> hashMap = new HashMap<Class<a>, List>();
        List list2 = i.o();
        hashMap.put(a.class, list2);
        return hashMap;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public a l0() {
        a a9 = this.u;
        if (a9 != null) {
            return this.u;
        }
        synchronized (this) {
            try {
                a9 = this.u;
                if (a9 != null) return this.u;
                this.u = a9 = new i(this);
                return this.u;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    protected d0 n0() {
        SubtitleDownloadDatabase_Impl$a subtitleDownloadDatabase_Impl$a = new SubtitleDownloadDatabase_Impl$a(this, 4, "b69203d51150b93b225b86bfd78bf875", "a207c71dcb7f4328cd120ce375a1f942");
        return subtitleDownloadDatabase_Impl$a;
    }

    protected InvalidationTracker q() {
        HashMap hashMap = new HashMap(0);
        HashMap hashMap2 = new HashMap(0);
        String[] stringArray = new String[]{"st_download_table"};
        InvalidationTracker invalidationTracker = new InvalidationTracker(this, hashMap, hashMap2, stringArray);
        return invalidationTracker;
    }

    public List v(Map arrayList) {
        arrayList = new ArrayList();
        return arrayList;
    }
}

