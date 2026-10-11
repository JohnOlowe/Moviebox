package com.transsnet.downloader.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.w;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import lj.b;
import zg.c;

/* compiled from: source */
public final class DownloadResourcesDetectorViewModel extends t0 {

    /* renamed from: x  reason: collision with root package name */
    public static final a f71971x = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f71972a = LazyKt.b(new j());

    /* renamed from: b  reason: collision with root package name */
    private n0 f71973b = o0.a(y0.b());

    /* renamed from: c  reason: collision with root package name */
    private final b0 f71974c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f71975d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private final b0 f71976e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final b0 f71977f = new b0();

    /* renamed from: g  reason: collision with root package name */
    private final b0 f71978g = new b0();

    /* renamed from: h  reason: collision with root package name */
    private final b0 f71979h = new b0();

    /* renamed from: i  reason: collision with root package name */
    private final b0 f71980i = new b0();

    /* renamed from: j  reason: collision with root package name */
    private final b0 f71981j = new b0();

    /* renamed from: k  reason: collision with root package name */
    private final b0 f71982k = new b0();

    /* renamed from: l  reason: collision with root package name */
    private final b0 f71983l = new b0();

    /* renamed from: m  reason: collision with root package name */
    private final b0 f71984m = new b0();

    /* renamed from: n  reason: collision with root package name */
    private final b0 f71985n = new b0();

    /* renamed from: o  reason: collision with root package name */
    private final b0 f71986o = new b0();

    /* renamed from: p  reason: collision with root package name */
    private final b0 f71987p = new b0();

    /* renamed from: q  reason: collision with root package name */
    private final b0 f71988q = new b0();

    /* renamed from: r  reason: collision with root package name */
    private final b0 f71989r = new b0();

    /* renamed from: s  reason: collision with root package name */
    private final b0 f71990s = new b0();

    /* renamed from: t  reason: collision with root package name */
    private final b0 f71991t = new b0();

    /* renamed from: u  reason: collision with root package name */
    private final b0 f71992u = new b0();

    /* renamed from: v  reason: collision with root package name */
    private final b0 f71993v = new b0();

    /* renamed from: w  reason: collision with root package name */
    private final b0 f71994w = new b0();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public final qy.a C() {
        return (qy.a) this.f71972a.getValue();
    }

    /* access modifiers changed from: private */
    public static final qy.a J() {
        return (qy.a) c.f2522e.a().h(qy.a.class);
    }

    public static /* synthetic */ void k(DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel, String str, String str2, int i11, String str3, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, Object obj) {
        String str4;
        int i20;
        String str5;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27 = i19;
        if ((i27 & 2) != 0) {
            str4 = "";
        } else {
            str4 = str2;
        }
        if ((i27 & 4) != 0) {
            i20 = 0;
        } else {
            i20 = i11;
        }
        if ((i27 & 8) != 0) {
            str5 = "1";
        } else {
            str5 = str3;
        }
        if ((i27 & 16) != 0) {
            i21 = 20;
        } else {
            i21 = i12;
        }
        int i28 = 1;
        if ((i27 & 32) != 0) {
            i22 = 1;
        } else {
            i22 = i13;
        }
        if ((i27 & 64) != 0) {
            i23 = 1;
        } else {
            i23 = i14;
        }
        if ((i27 & 128) != 0) {
            i24 = 1;
        } else {
            i24 = i15;
        }
        if ((i27 & 256) != 0) {
            i25 = 1;
        } else {
            i25 = i16;
        }
        if ((i27 & 512) == 0) {
            i28 = i17;
        }
        if ((i27 & 1024) != 0) {
            i26 = b.f1681a.b().getInt("download_last_resolution", 0);
        } else {
            i26 = i18;
        }
        downloadResourcesDetectorViewModel.j(str, str4, i20, str5, i21, i22, i23, i24, i25, i28, i26);
    }

    /* access modifiers changed from: private */
    public final void q() {
        boolean z10;
        boolean z11;
        char c11;
        boolean z12;
        my.b bVar;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "DownloadReDetector", "--- getPathInfo", false, 4, (Object) null);
        ArrayList arrayList = new ArrayList();
        List a11 = DownloadSDCardUtil.f2278a.a();
        DownloadEsHelper.a aVar2 = DownloadEsHelper.f2194m;
        aVar2.a().i();
        String e11 = lj.b.f62524a.e();
        String t11 = aVar2.a().t();
        a.C0299a.v(aVar, "DownloadReDetector", "--- savedPath = " + t11, false, 4, (Object) null);
        Iterator it = a11.iterator();
        while (true) {
            z10 = true;
            if (!it.hasNext()) {
                z11 = false;
                break;
            }
            my.b bVar2 = (my.b) it.next();
            if (Intrinsics.c(bVar2.b(), t11)) {
                bVar2.g(true);
                z11 = true;
                break;
            }
        }
        long a12 = w.a();
        b.a aVar3 = lj.b.f62524a;
        String a13 = aVar3.a();
        if (Intrinsics.c(t11, e11) || (a11.isEmpty() && !Intrinsics.c(t11, a13))) {
            c11 = 1;
        } else if (z11) {
            c11 = 2;
        } else {
            c11 = 3;
        }
        String string = Utils.a().getString(R$string.str_download_dialog_path_moviebox_folder);
        Intrinsics.g(string, "getString(...)");
        String str = "getString(...)";
        my.b bVar3 = r9;
        my.b bVar4 = new my.b(e11, "", string, 1, a12, 1);
        if (c11 == 1) {
            z12 = true;
            bVar = bVar3;
        } else {
            bVar = bVar3;
            z12 = false;
        }
        bVar.g(z12);
        String b11 = aVar3.b();
        String string2 = Utils.a().getString(R$string.str_download_dialog_path_albums);
        Intrinsics.g(string2, str);
        my.b bVar5 = new my.b(a13, b11, string2, 3, a12, 2);
        if (c11 != 3) {
            z10 = false;
        }
        bVar5.g(z10);
        arrayList.add(bVar);
        arrayList.add(bVar5);
        arrayList.addAll(a11);
        this.f71978g.n(arrayList);
    }

    /* access modifiers changed from: private */
    public final void w(String str) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "DownloadReDetector", "--- getDownloadSavePathInfo, savedRootPath = " + str, false, 4, (Object) null);
        ArrayList arrayList = new ArrayList();
        long a11 = w.a();
        b.a aVar2 = lj.b.f62524a;
        aVar2.e();
        String a12 = aVar2.a();
        String b11 = aVar2.b();
        String string = Utils.a().getString(R$string.str_download_dialog_path_albums);
        Intrinsics.g(string, "getString(...)");
        my.b bVar = new my.b(a12, b11, string, 3, a11, 2);
        bVar.g(Intrinsics.c(a12, str));
        List a13 = DownloadSDCardUtil.f2278a.a();
        DownloadEsHelper.f2194m.a().i();
        Iterator it = a13.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            my.b bVar2 = (my.b) it.next();
            if (Intrinsics.c(bVar2.b(), str)) {
                bVar2.g(true);
                break;
            }
        }
        arrayList.add(bVar);
        arrayList.addAll(a13);
        this.f71979h.n(arrayList);
    }

    public final b0 A() {
        return this.f71980i;
    }

    public final b0 B() {
        return this.f71977f;
    }

    public final b0 D() {
        return this.f71991t;
    }

    public final b0 E() {
        return this.f71993v;
    }

    public final b0 F() {
        return this.f71988q;
    }

    public final b0 G() {
        return this.f71989r;
    }

    public final b0 H() {
        return this.f71992u;
    }

    public final b0 I() {
        return this.f71990s;
    }

    public final void K(String str) {
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        this.f71990s.q(str);
    }

    public final void L(my.c cVar) {
        Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
        Map map = (Map) this.f71988q.f();
        if (map == null) {
            map = new LinkedHashMap();
        }
        if (cVar.d()) {
            map.remove(Integer.valueOf(cVar.a()));
        } else {
            map.put(Integer.valueOf(cVar.a()), cVar);
        }
        this.f71988q.q(map);
    }

    public final void f(Subject subject) {
        ShortTVFavInfo shortTVFavInfo;
        if (subject != null && (shortTVFavInfo = subject.getShortTVFavInfo()) != null) {
            boolean hasFavorite = shortTVFavInfo.getHasFavorite();
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadResourcesDetectorViewModel$favorite$1(subject, hasFavorite, this, shortTVFavInfo, (Continuation<? super DownloadResourcesDetectorViewModel$favorite$1>) null), 3, (Object) null);
        }
    }

    public final b0 g() {
        return this.f71985n;
    }

    public final b0 h() {
        return this.f71982k;
    }

    public final b0 i() {
        return this.f71976e;
    }

    public final void j(String str, String str2, int i11, String str3, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        String str4 = str3;
        Intrinsics.h(str4, "nextPage");
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new DownloadResourcesDetectorViewModel$getDownloadList$1(i18, str, i13, i14, i11, this, str4, i12, i15, i16, i17, str2, (Continuation<? super DownloadResourcesDetectorViewModel$getDownloadList$1>) null), 3, (Object) null);
    }

    public final void l(String str) {
        Intrinsics.h(str, "savedRootPath");
        t1 unused = k.d(this.f71973b, (CoroutineContext) null, (CoroutineStart) null, new DownloadResourcesDetectorViewModel$getDownloadSavePathInfo$1(this, str, (Continuation<? super DownloadResourcesDetectorViewModel$getDownloadSavePathInfo$1>) null), 3, (Object) null);
    }

    public final b0 m() {
        return this.f71975d;
    }

    public final b0 n() {
        return this.f71984m;
    }

    public final b0 o() {
        return this.f71986o;
    }

    public final b0 p() {
        return this.f71974c;
    }

    public final b0 r() {
        return this.f71978g;
    }

    public final b0 s() {
        return this.f71987p;
    }

    public final void t(String str) {
        Intrinsics.h(str, "subjectId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadResourcesDetectorViewModel$getResourceAllLangInfo$1(this, str, (Continuation<? super DownloadResourcesDetectorViewModel$getResourceAllLangInfo$1>) null), 3, (Object) null);
    }

    public final void u(String str) {
        Intrinsics.h(str, "subjectId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new DownloadResourcesDetectorViewModel$getResourcesSeasonInfo$1(this, str, (Continuation<? super DownloadResourcesDetectorViewModel$getResourcesSeasonInfo$1>) null), 3, (Object) null);
    }

    public final void v() {
        t1 unused = k.d(this.f71973b, (CoroutineContext) null, (CoroutineStart) null, new DownloadResourcesDetectorViewModel$getSDCardPathInfo$1(this, (Continuation<? super DownloadResourcesDetectorViewModel$getSDCardPathInfo$1>) null), 3, (Object) null);
    }

    public final b0 x() {
        return this.f71979h;
    }

    public final b0 y() {
        return this.f71981j;
    }

    public final b0 z() {
        return this.f71983l;
    }
}
