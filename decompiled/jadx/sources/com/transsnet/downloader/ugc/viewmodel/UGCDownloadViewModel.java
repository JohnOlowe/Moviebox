package com.transsnet.downloader.ugc.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownload;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadResource;
import com.transsion.web.api.WebConstants;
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
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import oh.b;
import sy.a;
import zg.c;

/* compiled from: source */
public final class UGCDownloadViewModel extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f71831a = LazyKt.b(new a());

    /* renamed from: b  reason: collision with root package name */
    private final int f71832b = 480;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final int f71833c = 50;

    /* renamed from: d  reason: collision with root package name */
    private final b0 f71834d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private final b0 f71835e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private int f71836f;

    /* renamed from: g  reason: collision with root package name */
    private final b0 f71837g;

    /* renamed from: h  reason: collision with root package name */
    private final LiveData f71838h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final b0 f71839i;

    /* renamed from: j  reason: collision with root package name */
    private final LiveData f71840j;

    /* renamed from: k  reason: collision with root package name */
    private final b0 f71841k;

    /* renamed from: l  reason: collision with root package name */
    private final Map f71842l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final b0 f71843m;

    /* renamed from: n  reason: collision with root package name */
    private final LiveData f71844n;

    /* renamed from: o  reason: collision with root package name */
    private final b0 f71845o;

    /* renamed from: p  reason: collision with root package name */
    private final LiveData f71846p;

    /* renamed from: q  reason: collision with root package name */
    private final b0 f71847q;

    /* renamed from: r  reason: collision with root package name */
    private final b0 f71848r;

    /* renamed from: s  reason: collision with root package name */
    private final b0 f71849s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public Map f71850t;

    public UGCDownloadViewModel() {
        b0 b0Var = new b0();
        this.f71837g = b0Var;
        this.f71838h = b0Var;
        b0 b0Var2 = new b0();
        this.f71839i = b0Var2;
        this.f71840j = b0Var2;
        this.f71841k = new b0();
        this.f71842l = new LinkedHashMap();
        b0 b0Var3 = new b0();
        this.f71843m = b0Var3;
        this.f71844n = b0Var3;
        b0 b0Var4 = new b0();
        this.f71845o = b0Var4;
        this.f71846p = b0Var4;
        this.f71847q = new b0();
        this.f71848r = new b0(CollectionsKt.l());
        this.f71849s = new b0();
        this.f71850t = new LinkedHashMap();
    }

    private final void J() {
        long j11;
        Long size;
        Set<UGCVideoDownload> set = (Set) this.f71837g.f();
        if (set == null) {
            set = SetsKt.f();
        }
        long j12 = 0;
        for (UGCVideoDownload resource : set) {
            UGCVideoDownloadResource resource2 = resource.getResource();
            if (resource2 == null || (size = resource2.getSize()) == null) {
                j11 = 0;
            } else {
                j11 = size.longValue();
            }
            j12 += j11;
        }
        if (j12 > 0) {
            this.f71845o.q(b.a(j12, 1));
        } else {
            this.f71845o.q((Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void k(int i11, int i12) {
        Map map;
        Map map2;
        int i13 = this.f71833c;
        if (i12 <= i13) {
            Map map3 = (Map) this.f71847q.f();
            if (map3 == null || (map2 = MapsKt.w(map3)) == null) {
                map2 = new LinkedHashMap();
            }
            map2.remove(Integer.valueOf(i11));
            this.f71847q.q(map2);
            Integer num = (Integer) this.f71835e.f();
            if (num == null || num.intValue() == i11) {
                this.f71848r.q(CollectionsKt.l());
                return;
            }
            return;
        }
        IntRange t11 = RangesKt.t(0, ((i12 + i13) - 1) / i13);
        ArrayList arrayList = new ArrayList(CollectionsKt.v(t11, 10));
        Iterator it = t11.iterator();
        while (it.hasNext()) {
            int a11 = ((IntIterator) it).a();
            int i14 = this.f71833c;
            int min = Math.min((a11 + 1) * i14, i12);
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            String format = String.format(Locale.US, "%d-%d", Arrays.copyOf(new Object[]{Integer.valueOf((a11 * i14) + 1), Integer.valueOf(min)}, 2));
            Intrinsics.g(format, "format(...)");
            arrayList.add(format);
        }
        Map map4 = (Map) this.f71847q.f();
        if (map4 == null || (map = MapsKt.w(map4)) == null) {
            map = new LinkedHashMap();
        }
        map.put(Integer.valueOf(i11), arrayList);
        this.f71847q.q(map);
        Integer num2 = (Integer) this.f71835e.f();
        if ((num2 == null || num2.intValue() == i11) && !Intrinsics.c(arrayList, (List) this.f71848r.f())) {
            this.f71848r.q(arrayList);
        }
    }

    /* access modifiers changed from: private */
    public final int l(String str, String str2, int i11) {
        List list;
        int intValue;
        MatchResult find$default;
        List a11;
        String str3;
        Integer v11;
        Integer v12;
        Integer num = null;
        if (!(str == null || (v12 = StringsKt.v(str)) == null)) {
            if (v12.intValue() <= 0) {
                v12 = null;
            }
            if (v12 != null) {
                return v12.intValue();
            }
        }
        if (!(str2 == null || (find$default = Regex.find$default(new Regex("^(\\d+)-\\d+$"), str2, 0, 2, (Object) null)) == null || (a11 = find$default.a()) == null || (str3 = (String) a11.get(1)) == null || (v11 = StringsKt.v(str3)) == null)) {
            if (v11.intValue() <= 0) {
                v11 = null;
            }
            if (v11 != null) {
                intValue = (v11.intValue() - 1) / this.f71833c;
                return intValue + 1;
            }
        }
        Map map = (Map) this.f71847q.f();
        if (!(map == null || (list = (List) map.get(Integer.valueOf(i11))) == null)) {
            Integer valueOf = Integer.valueOf(CollectionsKt.n0(list, str2));
            if (valueOf.intValue() >= 0) {
                num = valueOf;
            }
            if (num != null) {
                intValue = num.intValue();
                return intValue + 1;
            }
        }
        return 1;
    }

    /* access modifiers changed from: private */
    public static final a m() {
        return (a) c.f2522e.a().h(a.class);
    }

    /* access modifiers changed from: private */
    public final a r() {
        return (a) this.f71831a.getValue();
    }

    /* access modifiers changed from: private */
    public final b0 v(int i11) {
        b0 b0Var = (b0) this.f71842l.get(Integer.valueOf(i11));
        if (b0Var != null) {
            return b0Var;
        }
        b0 b0Var2 = new b0();
        this.f71842l.put(Integer.valueOf(i11), b0Var2);
        return b0Var2;
    }

    public final int A() {
        return this.f71836f;
    }

    public final LiveData B() {
        return this.f71846p;
    }

    public final b0 C() {
        return this.f71834d;
    }

    public final boolean D() {
        String str;
        List list = (List) this.f71841k.f();
        if (list == null || list.size() <= 1) {
            return false;
        }
        Iterable<UGCVideoDownload> iterable = list;
        ArrayList arrayList = new ArrayList();
        for (UGCVideoDownload ugcVideoId : iterable) {
            String ugcVideoId2 = ugcVideoId.getUgcVideoId();
            if (ugcVideoId2 != null) {
                arrayList.add(ugcVideoId2);
            }
        }
        if (CollectionsKt.W0(arrayList).size() > 1) {
            return false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (UGCVideoDownload resource : iterable) {
            UGCVideoDownloadResource resource2 = resource.getResource();
            if (resource2 != null) {
                str = resource2.getId();
            } else {
                str = null;
            }
            if (str != null) {
                arrayList2.add(str);
            }
        }
        if (CollectionsKt.W0(arrayList2).size() > 1) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        Intrinsics.h(str, "collectionId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCDownloadViewModel$loadResolutions$1(this, str, (Continuation<? super UGCDownloadViewModel$loadResolutions$1>) null), 3, (Object) null);
    }

    public final void F(String str, String str2, String str3, Integer num) {
        int i11;
        Intrinsics.h(str, "collectionId");
        if (num != null) {
            i11 = num.intValue();
        } else {
            Integer num2 = (Integer) this.f71835e.f();
            if (num2 != null) {
                i11 = num2.intValue();
            } else {
                i11 = this.f71832b;
            }
        }
        int i12 = i11;
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCDownloadViewModel$loadUGCListData$1(this, str, str3, i12, str2, v(i12), (Continuation<? super UGCDownloadViewModel$loadUGCListData$1>) null), 3, (Object) null);
    }

    public final void G(String str) {
        Intrinsics.h(str, "ugcVideoId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCDownloadViewModel$loadUGCSingleVideoData$1(this, str, (Continuation<? super UGCDownloadViewModel$loadUGCSingleVideoData$1>) null), 3, (Object) null);
    }

    public final void H(String str) {
        Intrinsics.h(str, "ugcVideoId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCDownloadViewModel$loadUGCSingleVideoDataForDownloadImmediately$1(this, str, (Continuation<? super UGCDownloadViewModel$loadUGCSingleVideoDataForDownloadImmediately$1>) null), 3, (Object) null);
    }

    public final void I(String str, String str2, String str3) {
        List list;
        Map map;
        Intrinsics.h(str, "collectionId");
        Intrinsics.h(str2, "tabName");
        Integer num = (Integer) this.f71835e.f();
        if (num != null) {
            b0 b0Var = (b0) this.f71842l.get(num);
            if (b0Var == null || (map = (Map) b0Var.f()) == null) {
                list = null;
            } else {
                list = (List) map.get(str2);
            }
            Collection collection = list;
            if (collection == null || collection.isEmpty()) {
                F(str, str2, str3, num);
                return;
            }
            b0 b0Var2 = this.f71841k;
            Intrinsics.e(list);
            b0Var2.q(list);
            if (Intrinsics.c(this.f71834d.f(), Boolean.TRUE)) {
                K(true);
            }
        }
    }

    public final void K(boolean z10) {
        Object obj;
        if (z10) {
            List list = (List) this.f71841k.f();
            if (list == null) {
                list = CollectionsKt.l();
            }
            obj = CollectionsKt.V0(list);
        } else {
            obj = new LinkedHashSet();
        }
        this.f71837g.q(obj);
        J();
    }

    public final void L(Set set) {
        Intrinsics.h(set, "items");
        this.f71837g.q(CollectionsKt.V0(set));
        J();
    }

    public final void M(int i11) {
        this.f71836f = i11;
    }

    public final void N() {
        Set y10 = y();
        if (y10.isEmpty()) {
            this.f71837g.q(new LinkedHashSet());
            J();
            return;
        }
        List<UGCVideoDownload> list = (List) this.f71841k.f();
        if (list == null) {
            list = CollectionsKt.l();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (UGCVideoDownload uGCVideoDownload : list) {
            String t11 = t(uGCVideoDownload);
            if (t11 != null && y10.contains(t11)) {
                linkedHashSet.add(uGCVideoDownload);
            }
        }
        this.f71837g.q(linkedHashSet);
        J();
    }

    public final void O(UGCVideoDownload uGCVideoDownload) {
        boolean z10;
        String str;
        Intrinsics.h(uGCVideoDownload, WebConstants.FIELD_ITEM);
        String ugcVideoId = uGCVideoDownload.getUgcVideoId();
        if (ugcVideoId != null && ugcVideoId.length() != 0) {
            Collection collection = (Set) this.f71837g.f();
            if (collection == null) {
                collection = new LinkedHashSet();
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
            boolean D = D();
            Iterator it = linkedHashSet.iterator();
            Intrinsics.g(it, "iterator(...)");
            while (true) {
                z10 = false;
                if (!it.hasNext()) {
                    break;
                }
                UGCVideoDownload uGCVideoDownload2 = (UGCVideoDownload) it.next();
                if (D) {
                    UGCVideoDownloadResource resource = uGCVideoDownload2.getResource();
                    String str2 = null;
                    if (resource != null) {
                        str = resource.getId();
                    } else {
                        str = null;
                    }
                    UGCVideoDownloadResource resource2 = uGCVideoDownload.getResource();
                    if (resource2 != null) {
                        str2 = resource2.getId();
                    }
                    if (!(str == null || str.length() == 0 || str2 == null || str2.length() == 0 || !Intrinsics.c(str, str2))) {
                        z10 = true;
                        continue;
                    }
                } else {
                    z10 = Intrinsics.c(uGCVideoDownload2.getUgcVideoId(), uGCVideoDownload.getUgcVideoId());
                    continue;
                }
                if (z10) {
                    it.remove();
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                linkedHashSet.add(uGCVideoDownload);
            }
            this.f71837g.q(linkedHashSet);
            J();
        }
    }

    public final b0 n() {
        return this.f71849s;
    }

    public final b0 o() {
        return this.f71848r;
    }

    public final b0 p() {
        return this.f71841k;
    }

    public final b0 q() {
        return this.f71835e;
    }

    public final b0 s() {
        return this.f71847q;
    }

    public final String t(UGCVideoDownload uGCVideoDownload) {
        Intrinsics.h(uGCVideoDownload, WebConstants.FIELD_ITEM);
        if (!D()) {
            return uGCVideoDownload.getUgcVideoId();
        }
        UGCVideoDownloadResource resource = uGCVideoDownload.getResource();
        if (resource != null) {
            return resource.getId();
        }
        return null;
    }

    public final Map u() {
        return this.f71842l;
    }

    public final LiveData w() {
        return this.f71844n;
    }

    public final LiveData x() {
        return this.f71838h;
    }

    public final Set y() {
        Set<UGCVideoDownload> set = (Set) this.f71837g.f();
        if (set == null) {
            return SetsKt.f();
        }
        ArrayList arrayList = new ArrayList();
        for (UGCVideoDownload t11 : set) {
            String t12 = t(t11);
            if (t12 != null) {
                arrayList.add(t12);
            }
        }
        return CollectionsKt.W0(arrayList);
    }

    public final LiveData z() {
        return this.f71840j;
    }
}
