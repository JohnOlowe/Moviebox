/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import androidx.lifecycle.t0;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsnet.downloader.ugc.viewmodel.b$a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class b
extends t0 {
    private final String a;
    private final Map b;

    public b() {
        LinkedHashMap linkedHashMap;
        this.a = "UGCForYouCacheViewModel";
        this.b = linkedHashMap = new LinkedHashMap();
    }

    public final String b(String object) {
        Intrinsics.h(object, "cacheKey");
        Map map2 = this.b;
        object = (b$a)map2.get(object);
        object = object != null ? ((b$a)object).b() : null;
        return object;
    }

    public final List c(String object) {
        Intrinsics.h(object, "cacheKey");
        Map map2 = this.b;
        object = (b$a)map2.get(object);
        if (object == null || (object = ((b$a)object).c()) == null || (object = CollectionsKt.R0((Iterable)object)) == null) {
            object = CollectionsKt.l();
        }
        return object;
    }

    public final boolean d(String object) {
        Intrinsics.h(object, "cacheKey");
        object = (b$a)this.b.get(object);
        boolean bl = false;
        if (object != null && (object = ((b$a)object).c()) != null) {
            object = (Collection)object;
            boolean bl2 = object.isEmpty();
            boolean bl3 = true;
            if ((bl2 ^= bl3) == bl3) {
                bl = bl3;
            }
        }
        return bl;
    }

    public final boolean e(String object) {
        Intrinsics.h(object, "cacheKey");
        Map map2 = this.b;
        object = (b$a)map2.get(object);
        boolean bl = object != null ? ((b$a)object).a() : true;
        return bl;
    }

    public final void f(String string2, List object, String string3, boolean bl) {
        ArrayList<String> arrayList;
        Object object2;
        int n8;
        Object object3;
        boolean bl2;
        Object object4;
        boolean bl3;
        Intrinsics.h(string2, "cacheKey");
        Intrinsics.h(object, "videos");
        Object object5 = this.b;
        Object object6 = object5.get(string2);
        if (object6 == null) {
            int n9 = 7;
            bl3 = false;
            object4 = null;
            bl2 = false;
            object3 = null;
            n8 = 0;
            object2 = null;
            arrayList = object6;
            object6 = new b$a(null, null, false, n9, null);
            object5.put(string2, object6);
        }
        object6 = (b$a)object6;
        object5 = ((b$a)object6).c();
        arrayList = new ArrayList<String>();
        object5 = object5.iterator();
        while (bl3 = object5.hasNext()) {
            object4 = ((UGCVideo)object5.next()).getUgcVideoId();
            if (object4 == null) continue;
            arrayList.add((String)object4);
        }
        object5 = CollectionsKt.W0(arrayList);
        object = (Iterable)object;
        arrayList = new ArrayList<String>();
        object = object.iterator();
        while (bl3 = object.hasNext()) {
            object3 = object4 = object.next();
            object3 = (UGCVideo)object4;
            object2 = ((UGCVideo)object3).getUgcVideoId();
            if (object2 == null || (n8 = object2.length()) == 0) continue;
            object2 = object5;
            object2 = (Iterable)object5;
            bl2 = CollectionsKt.b0((Iterable)object2, object3 = ((UGCVideo)object3).getUgcVideoId());
            if (bl2) continue;
            arrayList.add((String)object4);
        }
        ((b$a)object6).c().addAll(arrayList);
        ((b$a)object6).e(string3);
        ((b$a)object6).d(bl);
        object4 = lg.a.a;
        object3 = this.a;
        int n10 = arrayList.size();
        int n11 = ((b$a)object6).c().size();
        object5 = new StringBuilder();
        ((StringBuilder)object5).append("saveCacheAppend: cacheKey=");
        ((StringBuilder)object5).append(string2);
        ((StringBuilder)object5).append(", newSize=");
        ((StringBuilder)object5).append(n10);
        ((StringBuilder)object5).append(", totalSize=");
        ((StringBuilder)object5).append(n11);
        ((StringBuilder)object5).append(", hasMore=");
        ((StringBuilder)object5).append(bl);
        object2 = ((StringBuilder)object5).toString();
        a$a.f((a$a)object4, (String)object3, (String)object2, false, 4, null);
    }

    public final void g(String string2, List list2, String charSequence, boolean bl) {
        Object object;
        String string3;
        String string4;
        a$a a$a;
        Intrinsics.h(string2, "cacheKey");
        Intrinsics.h(list2, "videos");
        Object object2 = this.b;
        Object object3 = object2.get(string2);
        if (object3 == null) {
            int n8 = 7;
            a$a = null;
            string4 = null;
            string3 = null;
            object = object3;
            object3 = new b$a(null, null, false, n8, null);
            object2.put(string2, object3);
        }
        object3 = (b$a)object3;
        ((b$a)object3).c().clear();
        object2 = ((b$a)object3).c();
        object = list2;
        object = list2;
        object2.addAll(object);
        ((b$a)object3).e((String)charSequence);
        ((b$a)object3).d(bl);
        a$a = lg.a.a;
        string4 = this.a;
        int n9 = list2.size();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("saveCacheRefresh: cacheKey=");
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(", size=");
        ((StringBuilder)charSequence).append(n9);
        ((StringBuilder)charSequence).append(", hasMore=");
        ((StringBuilder)charSequence).append(bl);
        string3 = ((StringBuilder)charSequence).toString();
        a$a.f(a$a, string4, string3, false, 4, null);
    }
}

