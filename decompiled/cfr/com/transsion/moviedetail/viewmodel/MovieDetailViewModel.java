/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.google.gson.JsonObject;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.preload.MovieDetailDownloadListLoader;
import com.transsion.moviedetail.preload.MovieDetailResourcesSeasonLoader;
import com.transsion.moviedetail.preload.b;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel$a;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel$fetchLocalRec$1;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel$fetchRec$1;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel$getDownloadList$1;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel$getRoomPostEntrance$1;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel$postRequestResource$1;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel$wantToSee$1;
import com.transsion.moviedetail.viewmodel.d;
import com.transsion.moviedetail.viewmodel.e;
import com.transsion.moviedetail.viewmodel.f;
import com.transsion.moviedetail.viewmodel.g;
import com.transsion.moviedetail.viewmodel.h;
import com.transsion.moviedetail.viewmodel.i;
import com.transsion.moviedetail.viewmodel.j;
import com.transsion.moviedetail.viewmodel.k;
import com.transsion.moviedetail.viewmodel.l;
import com.transsion.moviedetail.viewmodel.m;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import qy.a;
import zg.c;

public final class MovieDetailViewModel
extends androidx.lifecycle.b {
    public static final MovieDetailViewModel$a r;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private final Lazy i;
    private final b0 j;
    private final Lazy k;
    private final b0 l;
    private b m;
    private MovieDetailDownloadListLoader n;
    private MovieDetailResourcesSeasonLoader o;
    private final Lazy p;
    private boolean q;

    static {
        MovieDetailViewModel$a movieDetailViewModel$a;
        r = movieDetailViewModel$a = new MovieDetailViewModel$a(null);
    }

    public MovieDetailViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new d();
        this.b = object = LazyKt.b((Function0)object);
        object = new e();
        this.c = object = LazyKt.b((Function0)object);
        object = new f();
        this.d = object = LazyKt.b((Function0)object);
        object = new g();
        this.e = object = LazyKt.b((Function0)object);
        object = LazyThreadSafetyMode.NONE;
        h h9 = new h();
        object = LazyKt.a((LazyThreadSafetyMode)((Object)object), h9);
        this.f = object;
        object = new i();
        object = LazyKt.b((Function0)object);
        this.g = object;
        object = new j();
        object = LazyKt.b((Function0)object);
        this.h = object;
        object = new k();
        object = LazyKt.b((Function0)object);
        this.i = object;
        object = new b0();
        this.j = object;
        object = new l();
        object = LazyKt.b((Function0)object);
        this.k = object;
        object = new b0();
        this.l = object;
        object = new m();
        object = LazyKt.b((Function0)object);
        this.p = object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final Locale C(String object) {
        Object object2;
        block8: {
            Object object3;
            block9: {
                int n8;
                object2 = null;
                if (object == null) return object2;
                try {
                    n8 = object.length();
                    if (n8 == 0) break block8;
                    object3 = "in_id";
                }
                catch (Exception exception) {
                    return object2;
                }
                n8 = Intrinsics.c(object, object3) ? 1 : 0;
                if (n8 == 0) break block9;
                object3 = "id";
                object = new Locale((String)object3);
                return object;
            }
            object3 = new Locale((String)object);
            return object3;
        }
        return object2;
    }

    public static /* synthetic */ void E(MovieDetailViewModel movieDetailViewModel, String string2, Integer n8, boolean bl, int n9, Object object) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            n8 = null;
        }
        if ((n9 &= 4) != 0) {
            bl = false;
        }
        movieDetailViewModel.D(string2, n8, bl);
    }

    private final b0 G() {
        return (b0)this.h.getValue();
    }

    private final void M(String object) {
        Object object2 = this.o;
        if (object2 != null) {
            if (object == null) {
                object = "";
            }
            ((MovieDetailResourcesSeasonLoader)object2).p((String)object);
        }
        if ((object = this.o) != null) {
            object2 = this.L();
            ((qm.b)object).f((b0)object2);
        }
    }

    private final fn.a N() {
        return (fn.a)this.f.getValue();
    }

    private final a O() {
        return (a)this.g.getValue();
    }

    private final b0 R() {
        return (b0)this.i.getValue();
    }

    public static /* synthetic */ void T(MovieDetailViewModel movieDetailViewModel, int n8, String string2, Integer n9, int n10, Object object) {
        if ((n10 &= 4) != 0) {
            n9 = null;
        }
        movieDetailViewModel.S(n8, string2, n9);
    }

    private static final b0 U() {
        b0 b02 = new b0();
        return b02;
    }

    public static /* synthetic */ void W(MovieDetailViewModel movieDetailViewModel, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        movieDetailViewModel.V(string2, bl);
    }

    private static final b0 X() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 Y() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 Z() {
        b0 b02 = new b0();
        return b02;
    }

    private static final a a0() {
        return (a)zg.c.e.a().h(a.class);
    }

    private static final fn.a b0() {
        return (fn.a)zg.c.e.a().h(fn.a.class);
    }

    public static /* synthetic */ b0 c() {
        return MovieDetailViewModel.U();
    }

    private static final b0 c0() {
        b0 b02 = new b0();
        return b02;
    }

    public static /* synthetic */ b0 d() {
        return MovieDetailViewModel.q();
    }

    public static /* synthetic */ b0 e() {
        return MovieDetailViewModel.c0();
    }

    private static final b0 e0() {
        b0 b02 = new b0();
        return b02;
    }

    public static /* synthetic */ b0 f() {
        return MovieDetailViewModel.Z();
    }

    public static /* synthetic */ b0 g() {
        return MovieDetailViewModel.e0();
    }

    public static /* synthetic */ fn.a h() {
        return MovieDetailViewModel.b0();
    }

    public static /* synthetic */ b0 i() {
        return MovieDetailViewModel.Y();
    }

    public static /* synthetic */ b0 j() {
        return MovieDetailViewModel.r();
    }

    public static /* synthetic */ a k() {
        return MovieDetailViewModel.a0();
    }

    public static /* synthetic */ b0 l() {
        return MovieDetailViewModel.X();
    }

    public static final /* synthetic */ b0 m(MovieDetailViewModel movieDetailViewModel) {
        return movieDetailViewModel.j;
    }

    public static final /* synthetic */ fn.a n(MovieDetailViewModel movieDetailViewModel) {
        return movieDetailViewModel.N();
    }

    public static final /* synthetic */ a o(MovieDetailViewModel movieDetailViewModel) {
        return movieDetailViewModel.O();
    }

    public static final /* synthetic */ b0 p(MovieDetailViewModel movieDetailViewModel) {
        return movieDetailViewModel.R();
    }

    private static final b0 q() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 r() {
        b0 b02 = new b0();
        return b02;
    }

    public static /* synthetic */ void u(MovieDetailViewModel movieDetailViewModel, String string2, Integer n8, int n9, boolean bl, int n10, Object object) {
        if ((n10 &= 4) != 0) {
            n9 = 1;
        }
        movieDetailViewModel.t(string2, n8, n9, bl);
    }

    public final LiveData A() {
        return this.j;
    }

    public final boolean B() {
        return this.q;
    }

    public final void D(String object, Integer object2, boolean bl) {
        Intrinsics.h(object, "subjectId");
        b b9 = this.m;
        if (b9 != null) {
            b9.q((String)object);
        }
        if ((object = this.m) != null) {
            ((b)object).p((Integer)object2);
        }
        if ((object = this.m) != null) {
            ((b)object).o(bl);
        }
        if ((object = this.m) != null) {
            object2 = this.G();
            ((qm.b)object).f((b0)object2);
        }
    }

    public final LiveData F() {
        return this.G();
    }

    public final b0 H() {
        return this.l;
    }

    public final b0 I() {
        return (b0)this.e.getValue();
    }

    public final void J() {
        this.q = true;
        n0 n02 = u0.a(this);
        MovieDetailViewModel$getRoomPostEntrance$1 movieDetailViewModel$getRoomPostEntrance$1 = new MovieDetailViewModel$getRoomPostEntrance$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, movieDetailViewModel$getRoomPostEntrance$1, 3, null);
    }

    public final b0 K() {
        return (b0)this.k.getValue();
    }

    public final b0 L() {
        return (b0)this.c.getValue();
    }

    public final b0 P() {
        return (b0)this.p.getValue();
    }

    public final LiveData Q() {
        return this.R();
    }

    public final void S(int n8, String string2, Integer iterator) {
        boolean bl;
        qm.b b9;
        Object object;
        boolean bl2;
        Object object2;
        Intrinsics.h(string2, "subjectId");
        Object object3 = qm.e.a.a(n8);
        Object object4 = null;
        if (object3 != null) {
            block11: {
                object2 = object3;
                object2 = ((Iterable)object3).iterator();
                while (bl2 = object2.hasNext()) {
                    object = object2.next();
                    b9 = object;
                    b9 = (qm.b)object;
                    boolean bl3 = b9 instanceof b;
                    if (!bl3) continue;
                    break block11;
                }
                bl2 = false;
                object = null;
            }
            object = (qm.b)object;
        } else {
            bl2 = false;
            object = null;
        }
        object = (b)object;
        if (object == null) {
            int n9 = 4;
            b9 = object;
            object = new b(string2, (Integer)((Object)iterator), false, n9, null);
        }
        this.m = object;
        if (object3 != null) {
            block12: {
                iterator = object3;
                iterator = ((Iterable)object3).iterator();
                while (bl = iterator.hasNext()) {
                    object = object2 = iterator.next();
                    object = (qm.b)object2;
                    bl2 = object instanceof MovieDetailDownloadListLoader;
                    if (!bl2) continue;
                    break block12;
                }
                bl = false;
                object2 = null;
            }
            object2 = (qm.b)object2;
        } else {
            bl = false;
            object2 = null;
        }
        object2 = (MovieDetailDownloadListLoader)object2;
        if (object2 == null) {
            object2 = new MovieDetailDownloadListLoader(string2);
        }
        this.n = object2;
        if (object3 != null) {
            boolean bl4;
            object3 = ((Iterable)object3).iterator();
            while (bl4 = object3.hasNext()) {
                iterator = object3.next();
                object2 = iterator;
                object2 = (qm.b)((Object)iterator);
                bl = object2 instanceof MovieDetailResourcesSeasonLoader;
                if (!bl) continue;
                object4 = iterator;
                break;
            }
            object4 = (qm.b)object4;
        }
        if ((object4 = (MovieDetailResourcesSeasonLoader)object4) == null) {
            object4 = new MovieDetailResourcesSeasonLoader(string2);
        }
        this.o = object4;
        this.M(string2);
        this.z(string2);
    }

    public final void V(String string2, boolean bl) {
        n0 n02 = u0.a(this);
        MovieDetailViewModel$postRequestResource$1 movieDetailViewModel$postRequestResource$1 = new MovieDetailViewModel$postRequestResource$1(string2, bl, this, null);
        kotlinx.coroutines.i.d(n02, null, null, movieDetailViewModel$postRequestResource$1, 3, null);
    }

    public final void d0(String object, int n8) {
        String string2 = "subjectId";
        Intrinsics.h(object, string2);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(string2, (String)object);
        object = n8;
        jsonObject.addProperty("action", (Number)object);
        n0 n02 = u0.a(this);
        MovieDetailViewModel$wantToSee$1 movieDetailViewModel$wantToSee$1 = new MovieDetailViewModel$wantToSee$1(jsonObject, this, null);
        kotlinx.coroutines.i.d(n02, null, null, movieDetailViewModel$wantToSee$1, 3, null);
    }

    public final void s(boolean bl, String string2, Integer n8, int n9, boolean bl2) {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        MovieDetailViewModel$fetchLocalRec$1 movieDetailViewModel$fetchLocalRec$1 = new MovieDetailViewModel$fetchLocalRec$1(bl, string2, n8, n9, bl2, this, null);
        kotlinx.coroutines.i.d(n02, i02, null, movieDetailViewModel$fetchLocalRec$1, 2, null);
    }

    public final void t(String string2, Integer n8, int n9, boolean bl) {
        int n10;
        if (string2 != null && (n10 = string2.length()) != 0) {
            n0 n02 = u0.a(this);
            i0 i02 = y0.b();
            MovieDetailViewModel$fetchRec$1 movieDetailViewModel$fetchRec$1 = new MovieDetailViewModel$fetchRec$1(string2, n8, n9, bl, this, null);
            int n11 = 2;
            kotlinx.coroutines.i.d(n02, i02, null, movieDetailViewModel$fetchRec$1, n11, null);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final CharSequence v(String var1_1) {
        var2_2 = null;
        if (var1_1 == null) ** GOTO lbl-1000
        var3_3 = ",";
        var4_4 = new String[]{var3_3};
        var5_5 = 6;
        var6_6 = false;
        var7_7 = null;
        var8_8 = 0;
        var9_9 = 0;
        var10_10 = var1_1;
        if ((var1_1 = StringsKt.S0((CharSequence)var1_1, (String[])var4_4, false, 0, var5_5, null)) != null) {
            var1_1 = CollectionsKt.U0((Collection)var1_1);
        } else lbl-1000:
        // 2 sources

        {
            var1_1 = null;
        }
        var3_3 = var1_1;
        var3_3 = (Collection)var1_1;
        if (var3_3 != null && !(var11_11 = var3_3.isEmpty())) {
            var3_3 = com.transsion.baselib.locale.d.f;
            var10_10 = var3_3.e().l();
            var3_3 = var3_3.e().k();
            var12_12 = Intrinsics.c(var10_10, var3_3);
            var8_8 = -1;
            var9_9 = 0;
            if (var12_12 != 0) {
                var3_3 = var1_1.iterator();
                var12_12 = 0;
                var4_4 = null;
                while ((var5_5 = (int)var3_3.hasNext()) != 0) {
                    var13_13 = (String)var3_3.next();
                    if ((var13_13 = this.C((String)var13_13)) != null) {
                        var13_13 = var13_13.getLanguage();
                    } else {
                        var5_5 = 0;
                        var13_13 = null;
                    }
                    if (var10_10 != null) {
                        var7_7 = var10_10.getLanguage();
                    } else {
                        var6_6 = false;
                        var7_7 = null;
                    }
                    var5_5 = (int)Intrinsics.c(var13_13, var7_7);
                    if (var5_5 != 0) {
                        var8_8 = var12_12;
                        break;
                    }
                    ++var12_12;
                }
                if (var8_8 > 0) {
                    var2_2 = var1_1.remove(var8_8);
                    var1_1.add(0, var2_2);
                }
            } else {
                block27: {
                    var4_4 = var1_1.iterator();
                    var5_5 = 0;
                    var13_13 = null;
                    while (var6_6 = var4_4.hasNext()) {
                        var7_7 = (String)var4_4.next();
                        if ((var7_7 = this.C((String)var7_7)) != null) {
                            var7_7 = var7_7.getLanguage();
                        } else {
                            var6_6 = false;
                            var7_7 = null;
                        }
                        var14_14 = var3_3 != null ? var3_3.getLanguage() : null;
                        var6_6 = Intrinsics.c(var7_7, var14_14);
                        if (!var6_6) {
                            ++var5_5;
                            continue;
                        }
                        break block27;
                    }
                    var5_5 = var8_8;
                }
                if (var5_5 > 0) {
                    var3_3 = var1_1.remove(var5_5);
                    var1_1.add(0, var3_3);
                }
                var3_3 = var1_1.iterator();
                var12_12 = 0;
                var4_4 = null;
                while ((var5_5 = (int)var3_3.hasNext()) != 0) {
                    var13_13 = (String)var3_3.next();
                    if ((var13_13 = this.C((String)var13_13)) != null) {
                        var13_13 = var13_13.getLanguage();
                    } else {
                        var5_5 = 0;
                        var13_13 = null;
                    }
                    if (var10_10 != null) {
                        var7_7 = var10_10.getLanguage();
                    } else {
                        var6_6 = false;
                        var7_7 = null;
                    }
                    var5_5 = (int)Intrinsics.c(var13_13, var7_7);
                    if (var5_5 != 0) {
                        var8_8 = var12_12;
                        break;
                    }
                    ++var12_12;
                }
                if (var8_8 > 0) {
                    var2_2 = var1_1.remove(var8_8);
                    var1_1.add(0, var2_2);
                }
            }
            var2_2 = this.b();
            var3_3 = new Iterator<E>();
            var15_15 = R$string.movie_detail_subtitles;
            var2_2 = var2_2.getString(var15_15);
            var3_3.append((CharSequence)var2_2);
            var3_3.append(" ");
            var2_2 = var1_1;
            var2_2 = ((Iterable)var1_1).iterator();
            while ((var15_15 = (int)var2_2.hasNext()) != 0) {
                var10_10 = var2_2.next();
                var12_12 = var9_9 + 1;
                if (var9_9 < 0) {
                    CollectionsKt.u();
                }
                var10_10 = (String)var10_10;
                var3_3.append((CharSequence)var10_10);
                var15_15 = var1_1.size() + -1;
                if (var9_9 != var15_15) {
                    var10_10 = ", ";
                    var3_3.append((CharSequence)var10_10);
                }
                var9_9 = var12_12;
            }
            return var3_3;
        }
        return null;
    }

    public final b0 w() {
        return (b0)this.d.getValue();
    }

    public final void x(String string2, int n8, int n9, int n10, int n11) {
        n0 n02 = u0.a(this);
        MovieDetailViewModel$getDownloadList$1 movieDetailViewModel$getDownloadList$1 = new MovieDetailViewModel$getDownloadList$1(this, string2, n11, n8, n9, n10, null);
        kotlinx.coroutines.i.d(n02, null, null, movieDetailViewModel$getDownloadList$1, 3, null);
    }

    public final b0 y() {
        return (b0)this.b.getValue();
    }

    public final void z(String object) {
        Object object2 = this.n;
        if (object2 != null) {
            if (object == null) {
                object = "";
            }
            ((MovieDetailDownloadListLoader)object2).p((String)object);
        }
        if ((object = this.n) != null) {
            object2 = this.y();
            ((qm.b)object).f((b0)object2);
        }
    }
}

