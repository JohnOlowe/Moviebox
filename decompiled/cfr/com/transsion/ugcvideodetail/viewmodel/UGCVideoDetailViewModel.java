/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCCollectionVideoGroupDao;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$a;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$b;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$fetchVideoPlayInfoInternal$1;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getUGCDetailForYouList$1;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getVideoDetail$1;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getVideoDetailBySubject$1;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getVideoPlayList$1;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$loadHistory$1;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$toggleFavorite$1;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$toggleLike$1;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$toggleSubscription$1;
import com.transsion.ugcvideodetail.viewmodel.c;
import com.transsion.ugcvideodetail.viewmodel.d;
import com.transsion.ugcvideodetail.viewmodel.e;
import com.transsnet.downloader.manager.DownloadEsHelper;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a$a;
import rv.a;

public class UGCVideoDetailViewModel
extends t0 {
    public static final UGCVideoDetailViewModel$a H;
    private String A;
    private int B;
    private int C;
    private final b0 D;
    private final LiveData E;
    private final b0 F;
    private final LiveData G;
    private String a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private String e;
    private String f;
    private String g;
    private final b0 h;
    private final b0 i;
    private final b0 j;
    private final b0 k;
    private final LiveData l;
    private final b0 m;
    private final b0 n;
    private final LiveData o;
    private final b0 p;
    private final LiveData q;
    private final b0 r;
    private final b0 s;
    private final LiveData t;
    private final b0 u;
    private final LiveData v;
    private final b0 w;
    private final LiveData x;
    private String y;
    private final Set z;

    static {
        UGCVideoDetailViewModel$a uGCVideoDetailViewModel$a;
        H = uGCVideoDetailViewModel$a = new UGCVideoDetailViewModel$a(null);
    }

    public UGCVideoDetailViewModel() {
        Object object = new c();
        this.b = object = LazyKt.b((Function0)object);
        object = new d();
        this.c = object = LazyKt.b((Function0)object);
        object = new e();
        this.d = object = LazyKt.b((Function0)object);
        this.e = "";
        this.h = object = new b0();
        this.i = object = new b0();
        this.j = object = new b0();
        this.k = object = new b0();
        this.l = object;
        this.m = object = new b0();
        this.n = object = new b0();
        this.o = object;
        this.p = object = new b0();
        this.q = object;
        this.r = object = new b0();
        this.s = object = new b0();
        this.t = object;
        this.u = object = new b0();
        this.v = object;
        this.w = object = new b0();
        this.x = object;
        object = new LinkedHashSet();
        this.z = object;
        this.D = object = new b0();
        this.E = object;
        this.F = object = new b0();
        this.G = object;
    }

    private final a F() {
        return (a)this.b.getValue();
    }

    private final void V(String string2, String string3) {
        n0 n02 = u0.a(this);
        UGCVideoDetailViewModel$getVideoDetail$1 uGCVideoDetailViewModel$getVideoDetail$1 = new UGCVideoDetailViewModel$getVideoDetail$1(this, string2, string3, null);
        kotlinx.coroutines.i.d(n02, null, null, uGCVideoDetailViewModel$getVideoDetail$1, 3, null);
    }

    private final void W(String string2) {
        n0 n02 = u0.a(this);
        UGCVideoDetailViewModel$getVideoDetailBySubject$1 uGCVideoDetailViewModel$getVideoDetailBySubject$1 = new UGCVideoDetailViewModel$getVideoDetailBySubject$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, uGCVideoDetailViewModel$getVideoDetailBySubject$1, 3, null);
    }

    private static final UGCVideoDetailPlayDao Z() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).C1();
    }

    public static /* synthetic */ UGCCollectionVideoGroupDao b() {
        return UGCVideoDetailViewModel.w();
    }

    public static /* synthetic */ a c() {
        return UGCVideoDetailViewModel.x();
    }

    public static /* synthetic */ UGCVideoDetailPlayDao d() {
        return UGCVideoDetailViewModel.Z();
    }

    public static final /* synthetic */ Object e(UGCVideoDetailViewModel uGCVideoDetailViewModel, String string2, Continuation continuation) {
        return uGCVideoDetailViewModel.y(string2, continuation);
    }

    public static final /* synthetic */ int f(UGCVideoDetailViewModel uGCVideoDetailViewModel) {
        return uGCVideoDetailViewModel.C;
    }

    public static final /* synthetic */ int g(UGCVideoDetailViewModel uGCVideoDetailViewModel) {
        return uGCVideoDetailViewModel.B;
    }

    public static final /* synthetic */ a h(UGCVideoDetailViewModel uGCVideoDetailViewModel) {
        return uGCVideoDetailViewModel.F();
    }

    public static final /* synthetic */ String i(UGCVideoDetailViewModel uGCVideoDetailViewModel) {
        return uGCVideoDetailViewModel.a;
    }

    public static final /* synthetic */ b0 j(UGCVideoDetailViewModel uGCVideoDetailViewModel) {
        return uGCVideoDetailViewModel.n;
    }

    public static final /* synthetic */ b0 k(UGCVideoDetailViewModel uGCVideoDetailViewModel) {
        return uGCVideoDetailViewModel.D;
    }

    private final boolean k0(String string2, int n8, int n9) {
        int n10;
        CharSequence charSequence = this.A;
        int n11 = Intrinsics.c(string2, charSequence);
        boolean bl = true;
        if (n11 == 0) {
            return bl;
        }
        n11 = this.B;
        if (n11 > 0 && (n10 = this.C) > 0 && n8 >= n11 && n9 <= n10) {
            a$a a$a = lg.a.a;
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("PlayList range already covered: requested[");
            ((StringBuilder)charSequence).append(n8);
            String string3 = "-";
            ((StringBuilder)charSequence).append(string3);
            ((StringBuilder)charSequence).append(n9);
            ((StringBuilder)charSequence).append("], loaded[");
            ((StringBuilder)charSequence).append(n11);
            ((StringBuilder)charSequence).append(string3);
            ((StringBuilder)charSequence).append(n10);
            ((StringBuilder)charSequence).append("]");
            String string4 = ((StringBuilder)charSequence).toString();
            a$a.f(a$a, "UGCVideoDetailViewModel", string4, false, 4, null);
            return false;
        }
        return bl;
    }

    public static final /* synthetic */ b0 l(UGCVideoDetailViewModel uGCVideoDetailViewModel) {
        return uGCVideoDetailViewModel.p;
    }

    public static final /* synthetic */ b0 m(UGCVideoDetailViewModel uGCVideoDetailViewModel) {
        return uGCVideoDetailViewModel.s;
    }

    public static final /* synthetic */ b0 n(UGCVideoDetailViewModel uGCVideoDetailViewModel) {
        return uGCVideoDetailViewModel.u;
    }

    public static final /* synthetic */ b0 o(UGCVideoDetailViewModel uGCVideoDetailViewModel) {
        return uGCVideoDetailViewModel.F;
    }

    public static final /* synthetic */ void p(UGCVideoDetailViewModel uGCVideoDetailViewModel, String string2) {
        uGCVideoDetailViewModel.A = string2;
    }

    public static final /* synthetic */ void q(UGCVideoDetailViewModel uGCVideoDetailViewModel, int n8) {
        uGCVideoDetailViewModel.C = n8;
    }

    public static final /* synthetic */ void r(UGCVideoDetailViewModel uGCVideoDetailViewModel, int n8) {
        uGCVideoDetailViewModel.B = n8;
    }

    public static final /* synthetic */ void s(UGCVideoDetailViewModel uGCVideoDetailViewModel, String string2) {
        uGCVideoDetailViewModel.a = string2;
    }

    public static final /* synthetic */ boolean t(UGCVideoDetailViewModel uGCVideoDetailViewModel, String string2, int n8, int n9) {
        return uGCVideoDetailViewModel.k0(string2, n8, n9);
    }

    private final void v() {
        this.z.clear();
    }

    private static final UGCCollectionVideoGroupDao w() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).B1();
    }

    private static final a x() {
        return (a)zg.c.e.a().h(a.class);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object y(String var1_1, Continuation var2_3) {
        block14: {
            block15: {
                block16: {
                    var3_4 = var2_3 instanceof UGCVideoDetailViewModel$fetchVideoPlayInfoInternal$1;
                    if (var3_4 == 0) ** GOTO lbl-1000
                    var4_5 = var2_3;
                    var4_5 = (UGCVideoDetailViewModel$fetchVideoPlayInfoInternal$1)var2_3;
                    var5_6 = var4_5.label;
                    var6_7 = -1 << -1;
                    var7_8 = var5_6 & var6_7;
                    if (var7_8 != 0) {
                        var4_5.label = var5_6 -= var6_7;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var4_5 = new UGCVideoDetailViewModel$fetchVideoPlayInfoInternal$1(this, (Continuation)var2_3);
                    }
                    var8_9 = var4_5;
                    var2_3 = var4_5.result;
                    var4_5 = IntrinsicsKt.f();
                    var5_6 = var8_9.label;
                    var9_10 = null;
                    var6_7 = 2;
                    var7_8 = 1;
                    if (var5_6 == 0) break block15;
                    if (var5_6 == var7_8) break block16;
                    if (var5_6 != var6_7) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var1_1 = (DownloadBean)var8_9.L$0;
                    try {
                        ResultKt.b(var2_3);
                        ** GOTO lbl-1000
                    }
                    catch (Throwable var1_2) {
                        break block14;
                    }
                }
                var1_1 = (String)var8_9.L$0;
                {
                    ResultKt.b(var2_3);
                    ** GOTO lbl-1000
                }
            }
            ResultKt.b(var2_3);
            {
                var2_3 = DownloadEsHelper.m;
                var2_3 = var2_3.a();
                var8_9.L$0 = var1_1;
                var8_9.label = var7_8;
                var2_3 = var2_3.R((String)var1_1, var8_9);
                if (var2_3 != var4_5) ** GOTO lbl-1000
                return var4_5;
            }
lbl-1000:
            // 2 sources

            {
                var2_3 = (DownloadBean)var2_3;
                var10_11 = this.F();
                var8_9.L$0 = var2_3;
                var8_9.label = var6_7;
                var7_8 = 0;
                var11_12 = 2;
                var12_13 = var1_1;
                var1_1 = rv.a$a.i((a)var10_11, (String)var1_1, null, var8_9, var11_12, null);
                if (var1_1 == var4_5) {
                    return var4_5;
                }
                var13_14 = var2_3;
                var2_3 = var1_1;
                var1_1 = var13_14;
            }
lbl-1000:
            // 2 sources

            {
                var2_3 = (BaseDto)var2_3;
                if (var1_1 != null && (var4_5 = var1_1.getPath()) != null && (var3_4 = var4_5.length()) != 0) {
                    var4_5 = var2_3.getData();
                    if ((var4_5 = (UGCVideoPlayInfo)var4_5) != null && (var4_5 = var4_5.getResources()) != null) {
                        var4_5 = CollectionsKt.k0((List)var4_5);
                        if ((var4_5 = (UGCVideoPlayStream)var4_5) != null) {
                            var1_1 = var1_1.getPath();
                            Intrinsics.e(var1_1);
                            var4_5.setUrl((String)var1_1);
                            var1_1 = "Mp4";
                            var4_5.setFormat((String)var1_1);
                        }
                    }
                }
                if (!(var14_15 = Intrinsics.c(var1_1 = var2_3.getCode(), var4_5 = "0"))) {
                    return var9_10;
                }
                var1_1 = var2_3.getData();
                return var1_1 = (UGCVideoPlayInfo)var1_1;
            }
        }
        var4_5 = lg.a.a;
        var2_3 = new StringBuilder();
        var2_3.append("fetchVideoPlayInfoInternal error:");
        var2_3.append(var1_2);
        var12_13 = var2_3.toString();
        var15_16 = 4;
        var11_12 = 0;
        var10_11 = "UGCVideoDetailViewModel";
        var7_8 = 0;
        a$a.l((a$a)var4_5, (String)var10_11, (String)var12_13, false, var15_16, null);
        return var9_10;
    }

    public final b0 A() {
        return this.j;
    }

    public final b0 B() {
        return this.i;
    }

    public final b0 C() {
        return this.r;
    }

    public final b0 D() {
        return this.h;
    }

    public final String E() {
        return this.y;
    }

    public final LiveData G() {
        return this.o;
    }

    public final b0 H() {
        return this.m;
    }

    public final LiveData I() {
        return this.E;
    }

    public final LiveData J() {
        return this.l;
    }

    protected final UGCVideoDetailPlayDao K() {
        return (UGCVideoDetailPlayDao)this.c.getValue();
    }

    public final LiveData L() {
        return this.q;
    }

    public final LiveData M() {
        return this.t;
    }

    public final LiveData N() {
        return this.v;
    }

    public String O() {
        return this.g;
    }

    public String P() {
        return this.f;
    }

    public final LiveData Q() {
        return this.x;
    }

    public final LiveData R() {
        return this.G;
    }

    public final int S(int n8) {
        return (n8 + -1) / 50;
    }

    public String T() {
        return this.e;
    }

    public final void U(boolean bl, String string2, String string3) {
        n0 n02 = u0.a(this);
        UGCVideoDetailViewModel$getUGCDetailForYouList$1 uGCVideoDetailViewModel$getUGCDetailForYouList$1 = new UGCVideoDetailViewModel$getUGCDetailForYouList$1(bl, this, string2, string3, null);
        kotlinx.coroutines.i.d(n02, null, null, uGCVideoDetailViewModel$getUGCDetailForYouList$1, 3, null);
    }

    public final void X(String string2, int n8, int n9, boolean bl) {
        Intrinsics.h(string2, "collectionId");
        n0 n02 = u0.a(this);
        UGCVideoDetailViewModel$getVideoPlayList$1 uGCVideoDetailViewModel$getVideoPlayList$1 = new UGCVideoDetailViewModel$getVideoPlayList$1(this, string2, n8, n9, bl, null);
        kotlinx.coroutines.i.d(n02, null, null, uGCVideoDetailViewModel$getVideoPlayList$1, 3, null);
    }

    protected final b0 Y() {
        return this.k;
    }

    public final boolean a0(String string2) {
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            return this.z.contains(string2);
        }
        return false;
    }

    public final void b0(String string2) {
        Intrinsics.h(string2, "ugcVideoId");
        n0 n02 = u0.a(this);
        UGCVideoDetailViewModel$loadHistory$1 uGCVideoDetailViewModel$loadHistory$1 = new UGCVideoDetailViewModel$loadHistory$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, uGCVideoDetailViewModel$loadHistory$1, 3, null);
    }

    public final void c0(String string2, String string3) {
        Intrinsics.h(string2, "ugcVideoId");
        this.v();
        String string4 = this.A;
        boolean bl = Intrinsics.c(string3, string4);
        if (!bl) {
            this.A = null;
            bl = false;
            string4 = null;
            this.B = 0;
            this.C = 0;
        }
        this.V(string2, string3);
    }

    public final void d0(String string2) {
        Intrinsics.h(string2, "subjectId");
        this.v();
        this.W(string2);
    }

    public final void e0(String string2) {
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            Set set = this.z;
            set.add(string2);
        }
    }

    public final void f0(String string2) {
        this.y = string2;
    }

    public void g0(String string2) {
        this.g = string2;
    }

    public void h0(String string2) {
        this.f = string2;
    }

    public final void i0(List list2, String string2) {
        int n8;
        Object object = list2;
        object = list2;
        if (object != null && (n8 = object.isEmpty()) == 0 && string2 != null && (n8 = string2.length()) != 0) {
            object = this.w;
            UGCVideoDetailViewModel$b uGCVideoDetailViewModel$b = new UGCVideoDetailViewModel$b(list2, string2);
            ((b0)object).q(uGCVideoDetailViewModel$b);
        }
    }

    public void j0(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.e = string2;
    }

    public final void l0(String string2, boolean bl) {
        Intrinsics.h(string2, "ugcVideoId");
        n0 n02 = u0.a(this);
        UGCVideoDetailViewModel$toggleFavorite$1 uGCVideoDetailViewModel$toggleFavorite$1 = new UGCVideoDetailViewModel$toggleFavorite$1(this, string2, bl, null);
        kotlinx.coroutines.i.d(n02, null, null, uGCVideoDetailViewModel$toggleFavorite$1, 3, null);
    }

    public final void m0(String string2, boolean bl) {
        Intrinsics.h(string2, "ugcVideoId");
        n0 n02 = u0.a(this);
        UGCVideoDetailViewModel$toggleLike$1 uGCVideoDetailViewModel$toggleLike$1 = new UGCVideoDetailViewModel$toggleLike$1(this, string2, bl, null);
        kotlinx.coroutines.i.d(n02, null, null, uGCVideoDetailViewModel$toggleLike$1, 3, null);
    }

    public final void n0(String string2, boolean bl) {
        Intrinsics.h(string2, "targetUID");
        n0 n02 = u0.a(this);
        UGCVideoDetailViewModel$toggleSubscription$1 uGCVideoDetailViewModel$toggleSubscription$1 = new UGCVideoDetailViewModel$toggleSubscription$1(this, string2, bl, null);
        kotlinx.coroutines.i.d(n02, null, null, uGCVideoDetailViewModel$toggleSubscription$1, 3, null);
    }

    public final void u(List object, boolean bl) {
        boolean bl2;
        Object object2 = object;
        object2 = (Collection)object;
        if (object2 != null && !(bl2 = object2.isEmpty())) {
            Object object3;
            Serializable serializable;
            boolean bl3;
            object2 = (List)this.r.f();
            if (object2 == null) {
                object2 = new ArrayList();
            }
            LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<Object, Object>();
            object2 = ((Iterable)object2).iterator();
            while (bl3 = object2.hasNext()) {
                serializable = (UGCVideo)object2.next();
                String string2 = ((UGCVideo)serializable).getUgcVideoId();
                if (string2 == null) continue;
                linkedHashMap.put(string2, serializable);
            }
            if (bl) {
                object = ((Iterable)object).iterator();
                while (bl = object.hasNext()) {
                    object3 = (UGCVideo)object.next();
                    object2 = ((UGCVideo)object3).getUgcVideoId();
                    if (object2 == null) continue;
                    linkedHashMap.put(object2, object3);
                }
            } else {
                object = ((Iterable)CollectionsKt.T((List)object)).iterator();
                while (bl = object.hasNext()) {
                    object3 = (UGCVideo)object.next();
                    object2 = ((UGCVideo)object3).getUgcVideoId();
                    if (object2 == null || (bl3 = ((AbstractMap)linkedHashMap).containsKey(object2))) continue;
                    serializable = new LinkedHashMap();
                    serializable.put(object2, object3);
                    ((AbstractMap)((Object)serializable)).putAll(linkedHashMap);
                    linkedHashMap.clear();
                    ((AbstractMap)linkedHashMap).putAll((Map<Object, Object>)((Object)serializable));
                }
            }
            object = this.r;
            object3 = linkedHashMap.values();
            object2 = "<get-values>(...)";
            Intrinsics.g(object3, (String)object2);
            object3 = CollectionsKt.U0((Collection)object3);
            ((b0)object).q(object3);
        }
    }

    protected final UGCCollectionVideoGroupDao z() {
        return (UGCCollectionVideoGroupDao)this.d.getValue();
    }
}

