/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownload;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadResource;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel$loadResolutions$1;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel$loadUGCListData$1;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel$loadUGCSingleVideoData$1;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel$loadUGCSingleVideoDataForDownloadImmediately$1;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import oh.b;
import sy.a;
import zg.c;

public final class UGCDownloadViewModel
extends t0 {
    private final Lazy a;
    private final int b;
    private final int c;
    private final b0 d;
    private final b0 e;
    private int f;
    private final b0 g;
    private final LiveData h;
    private final b0 i;
    private final LiveData j;
    private final b0 k;
    private final Map l;
    private final b0 m;
    private final LiveData n;
    private final b0 o;
    private final LiveData p;
    private final b0 q;
    private final b0 r;
    private final b0 s;
    private Map t;

    public UGCDownloadViewModel() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap = LazyKt.b((Function0)((Object)linkedHashMap));
        this.a = linkedHashMap;
        this.b = 480;
        this.c = 50;
        linkedHashMap = new LinkedHashMap();
        this.d = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.e = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.g = linkedHashMap;
        this.h = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.i = linkedHashMap;
        this.j = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.k = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.l = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.m = linkedHashMap;
        this.n = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.o = linkedHashMap;
        this.p = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.q = linkedHashMap;
        List list2 = CollectionsKt.l();
        linkedHashMap = new LinkedHashMap(list2);
        this.r = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.s = linkedHashMap;
        this.t = linkedHashMap = new LinkedHashMap();
    }

    private final void J() {
        boolean bl;
        long l8;
        Object object = (Set)this.g.f();
        if (object == null) {
            object = SetsKt.f();
        }
        object = ((Iterable)object).iterator();
        long l9 = l8 = 0L;
        while (bl = object.hasNext()) {
            Object object2 = ((UGCVideoDownload)object.next()).getResource();
            long l10 = object2 != null && (object2 = ((UGCVideoDownloadResource)object2).getSize()) != null ? (Long)object2 : l8;
            l9 += l10;
        }
        long l11 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (l11 > 0) {
            object = this.o;
            int n8 = 1;
            String string2 = oh.b.a(l9, n8);
            ((b0)object).q(string2);
        } else {
            object = this.o;
            boolean bl2 = false;
            Object var12_11 = null;
            ((b0)object).q(null);
        }
    }

    public static /* synthetic */ a b() {
        return UGCDownloadViewModel.m();
    }

    public static final /* synthetic */ void c(UGCDownloadViewModel uGCDownloadViewModel, int n8, int n9) {
        uGCDownloadViewModel.k(n8, n9);
    }

    public static final /* synthetic */ int d(UGCDownloadViewModel uGCDownloadViewModel, String string2, String string3, int n8) {
        return uGCDownloadViewModel.l(string2, string3, n8);
    }

    public static final /* synthetic */ a e(UGCDownloadViewModel uGCDownloadViewModel) {
        return uGCDownloadViewModel.r();
    }

    public static final /* synthetic */ b0 f(UGCDownloadViewModel uGCDownloadViewModel, int n8) {
        return uGCDownloadViewModel.v(n8);
    }

    public static final /* synthetic */ int g(UGCDownloadViewModel uGCDownloadViewModel) {
        return uGCDownloadViewModel.c;
    }

    public static final /* synthetic */ Map h(UGCDownloadViewModel uGCDownloadViewModel) {
        return uGCDownloadViewModel.t;
    }

    public static final /* synthetic */ b0 i(UGCDownloadViewModel uGCDownloadViewModel) {
        return uGCDownloadViewModel.m;
    }

    public static final /* synthetic */ b0 j(UGCDownloadViewModel uGCDownloadViewModel) {
        return uGCDownloadViewModel.i;
    }

    private final void k(int n8, int n9) {
        Object object;
        int n10 = 2;
        int n11 = 1;
        int n12 = this.c;
        if (n9 <= n12) {
            LinkedHashMap linkedHashMap = (LinkedHashMap)this.q.f();
            if (linkedHashMap == null || (linkedHashMap = MapsKt.w(linkedHashMap)) == null) {
                linkedHashMap = new LinkedHashMap();
            }
            Object object2 = n8;
            linkedHashMap.remove(object2);
            object2 = this.q;
            ((b0)object2).q(linkedHashMap);
            linkedHashMap = (Integer)this.e.f();
            if (linkedHashMap == null || (n9 = ((Integer)((Object)linkedHashMap)).intValue()) == n8) {
                b0 b02 = this.r;
                linkedHashMap = CollectionsKt.l();
                b02.q(linkedHashMap);
            }
            return;
        }
        int n13 = (n9 + n12 - n11) / n12;
        Object[] objectArray = RangesKt.t(0, n13);
        int n14 = CollectionsKt.v((Iterable)objectArray, 10);
        ArrayList<Object[]> arrayList = new ArrayList<Object[]>(n14);
        objectArray = objectArray.iterator();
        while ((n14 = (int)(objectArray.hasNext() ? 1 : 0)) != 0) {
            Object object3 = objectArray;
            n14 = ((IntIterator)objectArray).a();
            int n15 = this.c;
            int n16 = n14 * n15 + n11;
            n14 = Math.min((n14 + n11) * n15, n9);
            Object object4 = StringCompanionObject.a;
            object4 = Locale.US;
            Object object5 = n16;
            object3 = n14;
            Object[] objectArray2 = new Object[n10];
            objectArray2[0] = object5;
            objectArray2[n11] = object3;
            object3 = Arrays.copyOf(objectArray2, n10);
            object5 = "%d-%d";
            object3 = String.format((Locale)object4, (String)object5, object3);
            object4 = "format(...)";
            Intrinsics.g(object3, (String)object4);
            arrayList.add((Object[])object3);
        }
        Serializable serializable = (LinkedHashMap)this.q.f();
        if (serializable == null || (serializable = MapsKt.w((Map)((Object)serializable))) == null) {
            serializable = new LinkedHashMap();
        }
        Object object6 = n8;
        serializable.put(object6, arrayList);
        object6 = this.q;
        ((b0)object6).q(serializable);
        serializable = (Integer)this.e.f();
        if ((serializable == null || (n9 = ((Integer)serializable).intValue()) == n8) && (n8 = (int)(Intrinsics.c(arrayList, object = (List)this.r.f()) ? 1 : 0)) == 0) {
            object = this.r;
            ((b0)object).q(arrayList);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final int l(String object, String object2, int n8) {
        int n9;
        Object object3;
        int n10;
        int n11;
        Object object4 = null;
        if (object != null && (object = StringsKt.v((String)object)) != null) {
            n11 = ((Number)object).intValue();
            if (n11 <= 0) {
                n10 = 0;
                object = null;
            }
            if (object != null) {
                return ((Number)object).intValue();
            }
        }
        n10 = 1;
        if (object2 != null) {
            object3 = new Regex("^(\\d+)-\\d+$");
            int n12 = 0;
            int n13 = 2;
            if ((object3 = Regex.find$default((Regex)object3, (CharSequence)object2, 0, n13, null)) != null && (object3 = object3.a()) != null && (object3 = (String)object3.get(n10)) != null && (object3 = StringsKt.v((String)object3)) != null) {
                n12 = ((Number)object3).intValue();
                if (n12 <= 0) {
                    n11 = 0;
                    object3 = null;
                }
                if (object3 != null) {
                    n9 = ((Number)object3).intValue() - n10;
                    n8 = this.c;
                    n9 /= n8;
                    return n9 + n10;
                }
            }
        }
        if ((object3 = (Map)this.q.f()) == null) return n10;
        Object object5 = n8;
        if ((object5 = (List)object3.get(object5)) == null) return n10;
        n9 = CollectionsKt.n0((List)object5, object2);
        n8 = ((Number)(object2 = Integer.valueOf(n9))).intValue();
        if (n8 >= 0) {
            object4 = object2;
        }
        if (object4 == null) return n10;
        n9 = ((Number)object4).intValue();
        return n9 + n10;
    }

    private static final a m() {
        return (a)zg.c.e.a().h(a.class);
    }

    private final a r() {
        return (a)this.a.getValue();
    }

    private final b0 v(int n8) {
        Object object = this.l;
        Object object2 = n8;
        if ((object = (b0)object.get(object2)) == null) {
            object = new b0();
            Integer n9 = n8;
            object2 = this.l;
            object2.put(n9, object);
        }
        return object;
    }

    public final int A() {
        return this.f;
    }

    public final LiveData B() {
        return this.p;
    }

    public final b0 C() {
        return this.d;
    }

    public final boolean D() {
        boolean bl;
        boolean bl2;
        int n8;
        Object object = (List)this.k.f();
        int n9 = 0;
        if (object == null) {
            return false;
        }
        int n10 = object.size();
        if (n10 <= (n8 = 1)) {
            return false;
        }
        object = (Iterable)object;
        Collection<String> collection = new Collection<String>();
        Object object2 = object.iterator();
        while (bl2 = object2.hasNext()) {
            String string2 = ((UGCVideoDownload)object2.next()).getUgcVideoId();
            if (string2 == null) continue;
            collection.add(string2);
        }
        n10 = (collection = CollectionsKt.W0(collection)).size();
        if (n10 > n8) {
            return false;
        }
        collection = new Collection<String>();
        object = object.iterator();
        while (bl = object.hasNext()) {
            object2 = ((UGCVideoDownload)object.next()).getResource();
            if (object2 != null) {
                object2 = ((UGCVideoDownloadResource)object2).getId();
            } else {
                bl = false;
                object2 = null;
            }
            if (object2 == null) continue;
            collection.add((String)object2);
        }
        object = CollectionsKt.W0(collection);
        int n11 = object.size();
        if (n11 > n8) {
            n9 = n8;
        }
        return n9 != 0;
    }

    public final void E(String string2) {
        Intrinsics.h(string2, "collectionId");
        n0 n02 = u0.a(this);
        UGCDownloadViewModel$loadResolutions$1 uGCDownloadViewModel$loadResolutions$1 = new UGCDownloadViewModel$loadResolutions$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, uGCDownloadViewModel$loadResolutions$1, 3, null);
    }

    public final void F(String string2, String string3, String string4, Integer n8) {
        UGCDownloadViewModel$loadUGCListData$1 uGCDownloadViewModel$loadUGCListData$1;
        Object object = "collectionId";
        Intrinsics.h(string2, (String)object);
        int n9 = n8 != null ? n8 : ((object = (Integer)this.e.f()) != null ? (Integer)object : this.b);
        b0 b02 = this.v(n9);
        n0 n02 = u0.a(this);
        object = uGCDownloadViewModel$loadUGCListData$1;
        uGCDownloadViewModel$loadUGCListData$1 = new UGCDownloadViewModel$loadUGCListData$1(this, string2, string4, n9, string3, b02, null);
        kotlinx.coroutines.i.d(n02, null, null, uGCDownloadViewModel$loadUGCListData$1, 3, null);
    }

    public final void G(String string2) {
        Intrinsics.h(string2, "ugcVideoId");
        n0 n02 = u0.a(this);
        UGCDownloadViewModel$loadUGCSingleVideoData$1 uGCDownloadViewModel$loadUGCSingleVideoData$1 = new UGCDownloadViewModel$loadUGCSingleVideoData$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, uGCDownloadViewModel$loadUGCSingleVideoData$1, 3, null);
    }

    public final void H(String string2) {
        Intrinsics.h(string2, "ugcVideoId");
        n0 n02 = u0.a(this);
        UGCDownloadViewModel$loadUGCSingleVideoDataForDownloadImmediately$1 uGCDownloadViewModel$loadUGCSingleVideoDataForDownloadImmediately$1 = new UGCDownloadViewModel$loadUGCSingleVideoDataForDownloadImmediately$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, uGCDownloadViewModel$loadUGCSingleVideoDataForDownloadImmediately$1, 3, null);
    }

    public final void I(String object, String object2, String string2) {
        Intrinsics.h(object, "collectionId");
        Intrinsics.h(object2, "tabName");
        Integer n8 = (Integer)this.e.f();
        if (n8 != null) {
            boolean bl;
            Object object3 = (b0)this.l.get(n8);
            object3 = object3 != null && (object3 = (Map)((LiveData)object3).f()) != null ? (List)object3.get(object2) : null;
            Object object4 = object3;
            object4 = (Collection)object3;
            if (object4 != null && !(bl = object4.isEmpty())) {
                object = this.k;
                Intrinsics.e(object3);
                ((b0)object).q(object3);
                object = this.d.f();
                object2 = Boolean.TRUE;
                boolean bl2 = Intrinsics.c(object, object2);
                if (bl2) {
                    bl2 = true;
                    this.K(bl2);
                }
            } else {
                this.F((String)object, (String)object2, string2, n8);
            }
        }
    }

    public final void K(boolean bl) {
        Collection collection;
        if (bl) {
            collection = (List)this.k.f();
            if (collection == null) {
                collection = CollectionsKt.l();
            }
            collection = CollectionsKt.V0(collection);
        } else {
            collection = new Collection();
        }
        this.g.q(collection);
        this.J();
    }

    public final void L(Set set) {
        Intrinsics.h(set, "items");
        b0 b02 = this.g;
        set = CollectionsKt.V0(set);
        b02.q(set);
        this.J();
    }

    public final void M(int n8) {
        this.f = n8;
    }

    public final void N() {
        boolean bl;
        Object object = this.y();
        boolean bl2 = object.isEmpty();
        if (bl2) {
            object = this.g;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ((b0)object).q(linkedHashSet);
            this.J();
            return;
        }
        Object object2 = (List)this.k.f();
        if (object2 == null) {
            object2 = CollectionsKt.l();
        }
        LinkedHashSet<UGCVideoDownload> linkedHashSet = new LinkedHashSet<UGCVideoDownload>();
        object2 = ((Iterable)object2).iterator();
        while (bl = object2.hasNext()) {
            boolean bl3;
            UGCVideoDownload uGCVideoDownload = (UGCVideoDownload)object2.next();
            String string2 = this.t(uGCVideoDownload);
            if (string2 == null || !(bl3 = object.contains(string2))) continue;
            linkedHashSet.add(uGCVideoDownload);
        }
        this.g.q(linkedHashSet);
        this.J();
    }

    public final void O(UGCVideoDownload object) {
        int n8;
        Intrinsics.h(object, "item");
        Collection collection = ((UGCVideo)object).getUgcVideoId();
        if (collection != null && (n8 = collection.length()) != 0) {
            boolean bl;
            LinkedHashSet<UGCVideoDownload> linkedHashSet;
            block8: {
                boolean bl2;
                collection = (Set)this.g.f();
                if (collection == null) {
                    collection = new Collection();
                }
                collection = collection;
                linkedHashSet = new LinkedHashSet<UGCVideoDownload>(collection);
                n8 = this.D() ? 1 : 0;
                Iterator iterator = ((AbstractCollection)linkedHashSet).iterator();
                Object object2 = "iterator(...)";
                Intrinsics.g(iterator, (String)object2);
                do {
                    boolean bl3 = iterator.hasNext();
                    bl = false;
                    String string2 = null;
                    if (!bl3) break block8;
                    object2 = (UGCVideoDownload)iterator.next();
                    bl2 = true;
                    if (n8 != 0) {
                        int n9;
                        object2 = ((UGCVideoDownload)object2).getResource();
                        String string3 = null;
                        if (object2 != null) {
                            object2 = ((UGCVideoDownloadResource)object2).getId();
                        } else {
                            bl3 = false;
                            object2 = null;
                        }
                        UGCVideoDownloadResource uGCVideoDownloadResource = ((UGCVideoDownload)object).getResource();
                        if (uGCVideoDownloadResource != null) {
                            string3 = uGCVideoDownloadResource.getId();
                        }
                        if (object2 == null || (n9 = object2.length()) == 0 || string3 == null || (n9 = string3.length()) == 0 || !(bl3 = Intrinsics.c(object2, string3))) continue;
                        bl = bl2;
                        continue;
                    }
                    object2 = ((UGCVideo)object2).getUgcVideoId();
                    string2 = ((UGCVideo)object).getUgcVideoId();
                    bl = Intrinsics.c(object2, string2);
                } while (!bl);
                iterator.remove();
                bl = bl2;
            }
            if (!bl) {
                ((AbstractCollection)linkedHashSet).add((UGCVideoDownload)object);
            }
            object = this.g;
            ((b0)object).q(linkedHashSet);
            this.J();
        }
    }

    public final b0 n() {
        return this.s;
    }

    public final b0 o() {
        return this.r;
    }

    public final b0 p() {
        return this.k;
    }

    public final b0 q() {
        return this.e;
    }

    public final b0 s() {
        return this.q;
    }

    public final String t(UGCVideoDownload object) {
        String string2 = "item";
        Intrinsics.h(object, string2);
        boolean bl = this.D();
        object = bl ? ((object = ((UGCVideoDownload)object).getResource()) != null ? ((UGCVideoDownloadResource)object).getId() : null) : ((UGCVideo)object).getUgcVideoId();
        return object;
    }

    public final Map u() {
        return this.l;
    }

    public final LiveData w() {
        return this.n;
    }

    public final LiveData x() {
        return this.h;
    }

    public final Set y() {
        boolean bl;
        Object object = (Set)this.g.f();
        if (object == null) {
            return SetsKt.f();
        }
        object = (Iterable)object;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        object = object.iterator();
        while (bl = object.hasNext()) {
            Object object2 = (UGCVideoDownload)object.next();
            if ((object2 = this.t((UGCVideoDownload)object2)) == null) continue;
            arrayList.add(object2);
        }
        return CollectionsKt.W0(arrayList);
    }

    public final LiveData z() {
        return this.j;
    }
}

