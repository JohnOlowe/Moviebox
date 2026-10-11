package com.transsion.moviedetail.viewmodel;

import android.app.Application;
import android.text.SpannableStringBuilder;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.cloud.tmc.integration.event.EventConstants;
import com.google.gson.JsonObject;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.baselib.locale.d;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.preload.MovieDetailDownloadListLoader;
import com.transsion.moviedetail.preload.MovieDetailResourcesSeasonLoader;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import zg.c;

/* compiled from: source */
public final class MovieDetailViewModel extends b {

    /* renamed from: r  reason: collision with root package name */
    public static final a f56336r = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f56337b = LazyKt.b(new d());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f56338c = LazyKt.b(new e());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f56339d = LazyKt.b(new f());

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f56340e = LazyKt.b(new g());

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f56341f = LazyKt.a(LazyThreadSafetyMode.NONE, new h());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f56342g = LazyKt.b(new i());

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f56343h = LazyKt.b(new j());

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f56344i = LazyKt.b(new k());
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final b0 f56345j = new b0();

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f56346k = LazyKt.b(new l());

    /* renamed from: l  reason: collision with root package name */
    private final b0 f56347l = new b0();

    /* renamed from: m  reason: collision with root package name */
    private com.transsion.moviedetail.preload.b f56348m;

    /* renamed from: n  reason: collision with root package name */
    private MovieDetailDownloadListLoader f56349n;

    /* renamed from: o  reason: collision with root package name */
    private MovieDetailResourcesSeasonLoader f56350o;

    /* renamed from: p  reason: collision with root package name */
    private final Lazy f56351p = LazyKt.b(new m());

    /* renamed from: q  reason: collision with root package name */
    private boolean f56352q;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MovieDetailViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    private final Locale C(String str) {
        if (str == null) {
            return null;
        }
        try {
            if (str.length() == 0) {
                return null;
            }
            if (Intrinsics.c(str, "in_id")) {
                return new Locale("id");
            }
            return new Locale(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ void E(MovieDetailViewModel movieDetailViewModel, String str, Integer num, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            num = null;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        movieDetailViewModel.D(str, num, z10);
    }

    private final b0 G() {
        return (b0) this.f56343h.getValue();
    }

    private final void M(String str) {
        MovieDetailResourcesSeasonLoader movieDetailResourcesSeasonLoader = this.f56350o;
        if (movieDetailResourcesSeasonLoader != null) {
            if (str == null) {
                str = "";
            }
            movieDetailResourcesSeasonLoader.p(str);
        }
        MovieDetailResourcesSeasonLoader movieDetailResourcesSeasonLoader2 = this.f56350o;
        if (movieDetailResourcesSeasonLoader2 != null) {
            movieDetailResourcesSeasonLoader2.f(L());
        }
    }

    /* access modifiers changed from: private */
    public final fn.a N() {
        return (fn.a) this.f56341f.getValue();
    }

    /* access modifiers changed from: private */
    public final qy.a O() {
        return (qy.a) this.f56342g.getValue();
    }

    /* access modifiers changed from: private */
    public final b0 R() {
        return (b0) this.f56344i.getValue();
    }

    public static /* synthetic */ void T(MovieDetailViewModel movieDetailViewModel, int i11, String str, Integer num, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            num = null;
        }
        movieDetailViewModel.S(i11, str, num);
    }

    /* access modifiers changed from: private */
    public static final b0 U() {
        return new b0();
    }

    public static /* synthetic */ void W(MovieDetailViewModel movieDetailViewModel, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        movieDetailViewModel.V(str, z10);
    }

    /* access modifiers changed from: private */
    public static final b0 X() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 Y() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 Z() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final qy.a a0() {
        return (qy.a) c.f2522e.a().h(qy.a.class);
    }

    /* access modifiers changed from: private */
    public static final fn.a b0() {
        return (fn.a) c.f2522e.a().h(fn.a.class);
    }

    /* access modifiers changed from: private */
    public static final b0 c0() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 e0() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 q() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 r() {
        return new b0();
    }

    public static /* synthetic */ void u(MovieDetailViewModel movieDetailViewModel, String str, Integer num, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 1;
        }
        movieDetailViewModel.t(str, num, i11, z10);
    }

    public final LiveData A() {
        return this.f56345j;
    }

    public final boolean B() {
        return this.f56352q;
    }

    public final void D(String str, Integer num, boolean z10) {
        Intrinsics.h(str, "subjectId");
        com.transsion.moviedetail.preload.b bVar = this.f56348m;
        if (bVar != null) {
            bVar.q(str);
        }
        com.transsion.moviedetail.preload.b bVar2 = this.f56348m;
        if (bVar2 != null) {
            bVar2.p(num);
        }
        com.transsion.moviedetail.preload.b bVar3 = this.f56348m;
        if (bVar3 != null) {
            bVar3.o(z10);
        }
        com.transsion.moviedetail.preload.b bVar4 = this.f56348m;
        if (bVar4 != null) {
            bVar4.f(G());
        }
    }

    public final LiveData F() {
        return G();
    }

    public final b0 H() {
        return this.f56347l;
    }

    public final b0 I() {
        return (b0) this.f56340e.getValue();
    }

    public final void J() {
        this.f56352q = true;
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new MovieDetailViewModel$getRoomPostEntrance$1(this, (Continuation<? super MovieDetailViewModel$getRoomPostEntrance$1>) null), 3, (Object) null);
    }

    public final b0 K() {
        return (b0) this.f56346k.getValue();
    }

    public final b0 L() {
        return (b0) this.f56338c.getValue();
    }

    public final b0 P() {
        return (b0) this.f56351p.getValue();
    }

    public final LiveData Q() {
        return R();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: qm.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: qm.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: qm.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: qm.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: qm.b} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void S(int r10, java.lang.String r11, java.lang.Integer r12) {
        /*
            r9 = this;
            java.lang.String r0 = "subjectId"
            kotlin.jvm.internal.Intrinsics.h(r11, r0)
            qm.e r0 = qm.e.f62997a
            java.util.List r10 = r0.a(r10)
            r0 = 0
            if (r10 == 0) goto L_0x002b
            r1 = r10
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x0015:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0027
            java.lang.Object r2 = r1.next()
            r3 = r2
            qm.b r3 = (qm.b) r3
            boolean r3 = r3 instanceof com.transsion.moviedetail.preload.b
            if (r3 == 0) goto L_0x0015
            goto L_0x0028
        L_0x0027:
            r2 = r0
        L_0x0028:
            qm.b r2 = (qm.b) r2
            goto L_0x002c
        L_0x002b:
            r2 = r0
        L_0x002c:
            com.transsion.moviedetail.preload.b r2 = (com.transsion.moviedetail.preload.b) r2
            if (r2 != 0) goto L_0x003b
            com.transsion.moviedetail.preload.b r2 = new com.transsion.moviedetail.preload.b
            r7 = 4
            r8 = 0
            r6 = 0
            r3 = r2
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8)
        L_0x003b:
            r9.f56348m = r2
            if (r10 == 0) goto L_0x005c
            r12 = r10
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        L_0x0046:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L_0x0058
            java.lang.Object r1 = r12.next()
            r2 = r1
            qm.b r2 = (qm.b) r2
            boolean r2 = r2 instanceof com.transsion.moviedetail.preload.MovieDetailDownloadListLoader
            if (r2 == 0) goto L_0x0046
            goto L_0x0059
        L_0x0058:
            r1 = r0
        L_0x0059:
            qm.b r1 = (qm.b) r1
            goto L_0x005d
        L_0x005c:
            r1 = r0
        L_0x005d:
            com.transsion.moviedetail.preload.MovieDetailDownloadListLoader r1 = (com.transsion.moviedetail.preload.MovieDetailDownloadListLoader) r1
            if (r1 != 0) goto L_0x0066
            com.transsion.moviedetail.preload.MovieDetailDownloadListLoader r1 = new com.transsion.moviedetail.preload.MovieDetailDownloadListLoader
            r1.<init>(r11)
        L_0x0066:
            r9.f56349n = r1
            if (r10 == 0) goto L_0x0084
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
        L_0x0070:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto L_0x0082
            java.lang.Object r12 = r10.next()
            r1 = r12
            qm.b r1 = (qm.b) r1
            boolean r1 = r1 instanceof com.transsion.moviedetail.preload.MovieDetailResourcesSeasonLoader
            if (r1 == 0) goto L_0x0070
            r0 = r12
        L_0x0082:
            qm.b r0 = (qm.b) r0
        L_0x0084:
            com.transsion.moviedetail.preload.MovieDetailResourcesSeasonLoader r0 = (com.transsion.moviedetail.preload.MovieDetailResourcesSeasonLoader) r0
            if (r0 != 0) goto L_0x008d
            com.transsion.moviedetail.preload.MovieDetailResourcesSeasonLoader r0 = new com.transsion.moviedetail.preload.MovieDetailResourcesSeasonLoader
            r0.<init>(r11)
        L_0x008d:
            r9.f56350o = r0
            r9.M(r11)
            r9.z(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.viewmodel.MovieDetailViewModel.S(int, java.lang.String, java.lang.Integer):void");
    }

    public final void V(String str, boolean z10) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new MovieDetailViewModel$postRequestResource$1(str, z10, this, (Continuation<? super MovieDetailViewModel$postRequestResource$1>) null), 3, (Object) null);
    }

    public final void d0(String str, int i11) {
        Intrinsics.h(str, "subjectId");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("subjectId", str);
        jsonObject.addProperty(EventConstants.KEY_ACTION, (Number) Integer.valueOf(i11));
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new MovieDetailViewModel$wantToSee$1(jsonObject, this, (Continuation<? super MovieDetailViewModel$wantToSee$1>) null), 3, (Object) null);
    }

    public final void s(boolean z10, String str, Integer num, int i11, boolean z11) {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new MovieDetailViewModel$fetchLocalRec$1(z10, str, num, i11, z11, this, (Continuation<? super MovieDetailViewModel$fetchLocalRec$1>) null), 2, (Object) null);
    }

    public final void t(String str, Integer num, int i11, boolean z10) {
        if (str != null && str.length() != 0) {
            t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new MovieDetailViewModel$fetchRec$1(str, num, i11, z10, this, (Continuation<? super MovieDetailViewModel$fetchRec$1>) null), 2, (Object) null);
        }
    }

    public final CharSequence v(String str) {
        List list;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        List S0;
        if (str == null || (S0 = StringsKt.S0(str, new String[]{","}, false, 0, 6, (Object) null)) == null) {
            list = null;
        } else {
            list = CollectionsKt.U0(S0);
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        d.b bVar = d.f1643f;
        Locale l11 = bVar.e().l();
        Locale k11 = bVar.e().k();
        int i11 = -1;
        int i12 = 0;
        if (Intrinsics.c(l11, k11)) {
            Iterator it = list.iterator();
            int i13 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Locale C = C((String) it.next());
                if (C != null) {
                    str6 = C.getLanguage();
                } else {
                    str6 = null;
                }
                if (l11 != null) {
                    str7 = l11.getLanguage();
                } else {
                    str7 = null;
                }
                if (Intrinsics.c(str6, str7)) {
                    i11 = i13;
                    break;
                }
                i13++;
            }
            if (i11 > 0) {
                list.add(0, list.remove(i11));
            }
        } else {
            Iterator it2 = list.iterator();
            int i14 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i14 = -1;
                    break;
                }
                Locale C2 = C((String) it2.next());
                if (C2 != null) {
                    str4 = C2.getLanguage();
                } else {
                    str4 = null;
                }
                if (k11 != null) {
                    str5 = k11.getLanguage();
                } else {
                    str5 = null;
                }
                if (Intrinsics.c(str4, str5)) {
                    break;
                }
                i14++;
            }
            if (i14 > 0) {
                list.add(0, list.remove(i14));
            }
            Iterator it3 = list.iterator();
            int i15 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Locale C3 = C((String) it3.next());
                if (C3 != null) {
                    str2 = C3.getLanguage();
                } else {
                    str2 = null;
                }
                if (l11 != null) {
                    str3 = l11.getLanguage();
                } else {
                    str3 = null;
                }
                if (Intrinsics.c(str2, str3)) {
                    i11 = i15;
                    break;
                }
                i15++;
            }
            if (i11 > 0) {
                list.add(0, list.remove(i11));
            }
        }
        Application b11 = b();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(b11.getString(R$string.movie_detail_subtitles));
        spannableStringBuilder.append(" ");
        for (Object next : list) {
            int i16 = i12 + 1;
            if (i12 < 0) {
                CollectionsKt.u();
            }
            spannableStringBuilder.append((String) next);
            if (i12 != list.size() - 1) {
                spannableStringBuilder.append(", ");
            }
            i12 = i16;
        }
        return spannableStringBuilder;
    }

    public final b0 w() {
        return (b0) this.f56339d.getValue();
    }

    public final void x(String str, int i11, int i12, int i13, int i14) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new MovieDetailViewModel$getDownloadList$1(this, str, i14, i11, i12, i13, (Continuation<? super MovieDetailViewModel$getDownloadList$1>) null), 3, (Object) null);
    }

    public final b0 y() {
        return (b0) this.f56337b.getValue();
    }

    public final void z(String str) {
        MovieDetailDownloadListLoader movieDetailDownloadListLoader = this.f56349n;
        if (movieDetailDownloadListLoader != null) {
            if (str == null) {
                str = "";
            }
            movieDetailDownloadListLoader.p(str);
        }
        MovieDetailDownloadListLoader movieDetailDownloadListLoader2 = this.f56349n;
        if (movieDetailDownloadListLoader2 != null) {
            movieDetailDownloadListLoader2.f(y());
        }
    }
}
