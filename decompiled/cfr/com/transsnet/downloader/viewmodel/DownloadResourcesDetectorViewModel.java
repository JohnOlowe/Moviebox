/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import android.content.Context;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.w;
import com.tencent.mmkv.MMKV;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.DownloadEsHelper$a;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel$a;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel$favorite$1;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel$getDownloadList$1;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel$getDownloadSavePathInfo$1;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel$getResourceAllLangInfo$1;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel$getResourcesSeasonInfo$1;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel$getSDCardPathInfo$1;
import com.transsnet.downloader.viewmodel.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import lj.b$a;
import my.b;
import my.c;
import qy.a;

public final class DownloadResourcesDetectorViewModel
extends t0 {
    public static final DownloadResourcesDetectorViewModel$a x;
    private final Lazy a;
    private n0 b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private final b0 f;
    private final b0 g;
    private final b0 h;
    private final b0 i;
    private final b0 j;
    private final b0 k;
    private final b0 l;
    private final b0 m;
    private final b0 n;
    private final b0 o;
    private final b0 p;
    private final b0 q;
    private final b0 r;
    private final b0 s;
    private final b0 t;
    private final b0 u;
    private final b0 v;
    private final b0 w;

    static {
        DownloadResourcesDetectorViewModel$a downloadResourcesDetectorViewModel$a;
        x = downloadResourcesDetectorViewModel$a = new DownloadResourcesDetectorViewModel$a(null);
    }

    public DownloadResourcesDetectorViewModel() {
        Object object = new j();
        this.a = object = LazyKt.b((Function0)object);
        this.b = object = o0.a(y0.b());
        this.c = object = new b0();
        this.d = object = new b0();
        this.e = object = new b0();
        this.f = object = new b0();
        this.g = object = new b0();
        this.h = object = new b0();
        this.i = object = new b0();
        this.j = object = new b0();
        this.k = object = new b0();
        this.l = object = new b0();
        this.m = object = new b0();
        this.n = object = new b0();
        this.o = object = new b0();
        this.p = object = new b0();
        this.q = object = new b0();
        this.r = object = new b0();
        this.s = object = new b0();
        this.t = object = new b0();
        this.u = object = new b0();
        this.v = object = new b0();
        this.w = object = new b0();
    }

    private final a C() {
        return (a)this.a.getValue();
    }

    private static final a J() {
        return (a)zg.c.e.a().h(a.class);
    }

    public static /* synthetic */ a b() {
        return DownloadResourcesDetectorViewModel.J();
    }

    public static final /* synthetic */ void c(DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel) {
        downloadResourcesDetectorViewModel.q();
    }

    public static final /* synthetic */ void d(DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel, String string2) {
        downloadResourcesDetectorViewModel.w(string2);
    }

    public static final /* synthetic */ a e(DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel) {
        return downloadResourcesDetectorViewModel.C();
    }

    public static /* synthetic */ void k(DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel, String string2, String object, int n8, String string3, int n9, int n10, int n11, int n12, int n13, int n14, int n15, int n16, Object object2) {
        int n17 = n16;
        int n18 = n16 & 2;
        Object object3 = n18 != 0 ? "" : object;
        int n19 = n17 & 4;
        n19 = n19 != 0 ? 0 : n8;
        int n20 = n17 & 8;
        String string4 = n20 != 0 ? "1" : string3;
        int n21 = n17 & 0x10;
        n21 = n21 != 0 ? 20 : n9;
        int n22 = n17 & 0x20;
        int n23 = 1;
        n22 = n22 != 0 ? n23 : n10;
        int n24 = n17 & 0x40;
        n24 = n24 != 0 ? n23 : n11;
        int n25 = n17 & 0x80;
        n25 = n25 != 0 ? n23 : n12;
        int n26 = n17 & 0x100;
        n26 = n26 != 0 ? n23 : n13;
        int n27 = n17 & 0x200;
        if (n27 == 0) {
            n23 = n14;
        }
        if ((n17 &= 0x400) != 0) {
            MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
            String string5 = "download_last_resolution";
            n17 = mMKV.getInt(string5, 0);
        } else {
            n17 = n15;
        }
        object = downloadResourcesDetectorViewModel;
        string3 = object3;
        n9 = n19;
        n11 = n21;
        n12 = n22;
        n13 = n24;
        n14 = n25;
        n15 = n26;
        n16 = n23;
        downloadResourcesDetectorViewModel.j(string2, (String)object3, n19, string4, n21, n22, n24, n25, n26, n23, n17);
    }

    /*
     * WARNING - void declaration
     */
    private final void q() {
        boolean bl;
        void var14_21;
        b b9;
        boolean bl2;
        boolean bl3;
        Object object;
        String string2;
        Object object2;
        Object object3;
        Collection collection;
        ArrayList<Object> arrayList;
        Object object4;
        String string3;
        Object object5;
        block9: {
            block8: {
                String string4;
                object5 = lg.a.a;
                int n8 = 4;
                string3 = null;
                object4 = object5;
                a$a.f((a$a)object5, "DownloadReDetector", "--- getPathInfo", false, n8, null);
                arrayList = new ArrayList<Object>();
                collection = DownloadSDCardUtil.a.a();
                object4 = DownloadEsHelper.m;
                ((DownloadEsHelper$a)object4).a().i();
                object3 = lj.b.a.e();
                object2 = ((DownloadEsHelper$a)object4).a().t();
                object4 = new StringBuilder();
                ((StringBuilder)object4).append("--- savedPath = ");
                ((StringBuilder)object4).append((String)object2);
                string2 = ((StringBuilder)object4).toString();
                object = "DownloadReDetector";
                object4 = object5;
                a$a.v((a$a)object5, (String)object, string2, false, n8, null);
                object4 = collection.iterator();
                do {
                    boolean bl5 = object4.hasNext();
                    bl3 = true;
                    if (!bl5) break block8;
                } while ((n8 = (int)(Intrinsics.c(string4 = ((b)(object = (b)object4.next())).b(), object2) ? 1 : 0)) == 0);
                ((b)object).g(bl3);
                boolean bl4 = bl3;
                break block9;
            }
            boolean bl5 = false;
            object4 = null;
        }
        long l8 = com.blankj.utilcode.util.w.a();
        object = lj.b.a;
        object5 = ((b$a)object).a();
        int n8 = Intrinsics.c(object2, object3);
        int n9 = 3;
        if (n8 == 0 && ((n8 = collection.isEmpty()) == 0 || (bl2 = Intrinsics.c(object2, object5)))) {
            void var14_17;
            if (var14_17 != false) {
                int n10 = 2;
            } else {
                int n11 = n9;
            }
        } else {
            boolean bl6 = bl3;
        }
        object2 = Utils.a();
        n8 = R$string.str_download_dialog_path_moviebox_folder;
        Object object6 = ((Context)object2).getString(n8);
        String string5 = "getString(...)";
        Intrinsics.g(object6, string5);
        int n12 = 1;
        Object object7 = "";
        object2 = b9;
        string3 = string5;
        int n13 = 1;
        b9 = new b((String)object3, (String)object7, (String)object6, n13, l8, n12);
        if (var14_21 == bl3) {
            bl = bl3;
        } else {
            bl = false;
            object3 = null;
        }
        ((b)object2).g(bl);
        string5 = ((b$a)object).b();
        object = Utils.a();
        n8 = R$string.str_download_dialog_path_albums;
        String string6 = ((Context)object).getString(n8);
        Intrinsics.g(string6, string3);
        int n14 = 3;
        int n15 = 2;
        object7 = object3;
        object6 = object5;
        object3 = new b((String)object5, string5, string6, n14, l8, n15);
        int n16 = 3;
        if (var14_21 != n16) {
            bl3 = false;
            string2 = null;
        }
        ((b)object3).g(bl3);
        arrayList.add(object2);
        arrayList.add(object3);
        collection = collection;
        arrayList.addAll(collection);
        object4 = this;
        this.g.n(arrayList);
    }

    private final void w(String string2) {
        b b9;
        ArrayList<b> arrayList = lg.a.a;
        Object object = new StringBuilder();
        ((StringBuilder)object).append("--- getDownloadSavePathInfo, savedRootPath = ");
        ((StringBuilder)object).append(string2);
        Object object2 = ((StringBuilder)object).toString();
        int n8 = 4;
        boolean bl = false;
        a$a.f((a$a)((Object)arrayList), "DownloadReDetector", (String)object2, false, n8, null);
        arrayList = new ArrayList<b>();
        long l8 = com.blankj.utilcode.util.w.a();
        object = lj.b.a;
        ((b$a)object).e();
        String string3 = ((b$a)object).a();
        Object object3 = ((b$a)object).b();
        object = Utils.a();
        int n9 = R$string.str_download_dialog_path_albums;
        String string4 = ((Context)object).getString(n9);
        Intrinsics.g(string4, "getString(...)");
        int n10 = 3;
        int n11 = 2;
        object = b9;
        object2 = string3;
        b9 = new b(string3, (String)object3, string4, n10, l8, n11);
        boolean bl2 = Intrinsics.c(string3, string2);
        b9.g(bl2);
        object = DownloadSDCardUtil.a.a();
        DownloadEsHelper.m.a().i();
        object2 = object.iterator();
        while (bl = object2.hasNext()) {
            object3 = (b)object2.next();
            string4 = ((b)object3).b();
            n8 = Intrinsics.c(string4, string2) ? 1 : 0;
            if (n8 == 0) continue;
            boolean bl3 = true;
            ((b)object3).g(bl3);
            break;
        }
        arrayList.add(b9);
        object = (Collection)object;
        arrayList.addAll((Collection<b>)object);
        this.h.n(arrayList);
    }

    public final b0 A() {
        return this.i;
    }

    public final b0 B() {
        return this.f;
    }

    public final b0 D() {
        return this.t;
    }

    public final b0 E() {
        return this.v;
    }

    public final b0 F() {
        return this.q;
    }

    public final b0 G() {
        return this.r;
    }

    public final b0 H() {
        return this.u;
    }

    public final b0 I() {
        return this.s;
    }

    public final void K(String string2) {
        Intrinsics.h(string2, "type");
        this.s.q(string2);
    }

    public final void L(c object) {
        int n8;
        Intrinsics.h(object, "item");
        LinkedHashMap<Integer, Object> linkedHashMap = (LinkedHashMap<Integer, Object>)this.q.f();
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<Integer, Object>();
        }
        if ((n8 = ((c)object).d()) != 0) {
            int n9 = ((c)object).a();
            object = n9;
            linkedHashMap.remove(object);
        } else {
            n8 = ((c)object).a();
            Integer n10 = n8;
            linkedHashMap.put(n10, object);
        }
        this.q.q(linkedHashMap);
    }

    public final void f(Subject subject) {
        ShortTVFavInfo shortTVFavInfo;
        if (subject != null && (shortTVFavInfo = subject.getShortTVFavInfo()) != null) {
            boolean bl = shortTVFavInfo.getHasFavorite();
            n0 n02 = u0.a(this);
            DownloadResourcesDetectorViewModel$favorite$1 downloadResourcesDetectorViewModel$favorite$1 = new DownloadResourcesDetectorViewModel$favorite$1(subject, bl, this, shortTVFavInfo, null);
            int n8 = 3;
            subject = null;
            n0 n03 = n02;
            n02 = null;
            kotlinx.coroutines.i.d(n03, null, null, downloadResourcesDetectorViewModel$favorite$1, n8, null);
        }
    }

    public final b0 g() {
        return this.n;
    }

    public final b0 h() {
        return this.k;
    }

    public final b0 i() {
        return this.e;
    }

    public final void j(String object, String string2, int n8, String object2, int n9, int n10, int n11, int n12, int n13, int n14, int n15) {
        Intrinsics.h(object2, "nextPage");
        n0 n02 = o0.a(y0.b());
        DownloadResourcesDetectorViewModel$getDownloadList$1 downloadResourcesDetectorViewModel$getDownloadList$1 = new DownloadResourcesDetectorViewModel$getDownloadList$1(n15, (String)object, n10, n11, n8, this, (String)object2, n9, n12, n13, n14, string2, null);
        object = n02;
        object2 = downloadResourcesDetectorViewModel$getDownloadList$1;
        n9 = 3;
        kotlinx.coroutines.i.d(n02, null, null, downloadResourcesDetectorViewModel$getDownloadList$1, n9, null);
    }

    public final void l(String string2) {
        Intrinsics.h(string2, "savedRootPath");
        n0 n02 = this.b;
        DownloadResourcesDetectorViewModel$getDownloadSavePathInfo$1 downloadResourcesDetectorViewModel$getDownloadSavePathInfo$1 = new DownloadResourcesDetectorViewModel$getDownloadSavePathInfo$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadResourcesDetectorViewModel$getDownloadSavePathInfo$1, 3, null);
    }

    public final b0 m() {
        return this.d;
    }

    public final b0 n() {
        return this.m;
    }

    public final b0 o() {
        return this.o;
    }

    public final b0 p() {
        return this.c;
    }

    public final b0 r() {
        return this.g;
    }

    public final b0 s() {
        return this.p;
    }

    public final void t(String string2) {
        Intrinsics.h(string2, "subjectId");
        n0 n02 = u0.a(this);
        DownloadResourcesDetectorViewModel$getResourceAllLangInfo$1 downloadResourcesDetectorViewModel$getResourceAllLangInfo$1 = new DownloadResourcesDetectorViewModel$getResourceAllLangInfo$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadResourcesDetectorViewModel$getResourceAllLangInfo$1, 3, null);
    }

    public final void u(String string2) {
        Intrinsics.h(string2, "subjectId");
        n0 n02 = u0.a(this);
        DownloadResourcesDetectorViewModel$getResourcesSeasonInfo$1 downloadResourcesDetectorViewModel$getResourcesSeasonInfo$1 = new DownloadResourcesDetectorViewModel$getResourcesSeasonInfo$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadResourcesDetectorViewModel$getResourcesSeasonInfo$1, 3, null);
    }

    public final void v() {
        n0 n02 = this.b;
        DownloadResourcesDetectorViewModel$getSDCardPathInfo$1 downloadResourcesDetectorViewModel$getSDCardPathInfo$1 = new DownloadResourcesDetectorViewModel$getSDCardPathInfo$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadResourcesDetectorViewModel$getSDCardPathInfo$1, 3, null);
    }

    public final b0 x() {
        return this.h;
    }

    public final b0 y() {
        return this.j;
    }

    public final b0 z() {
        return this.l;
    }
}

