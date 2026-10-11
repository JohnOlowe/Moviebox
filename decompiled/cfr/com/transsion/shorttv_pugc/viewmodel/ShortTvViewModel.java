/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.viewmodel;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCreator;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoInteractiveInfo;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$a;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$favorite$1;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$follow$1;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$getDownloadVideo$1;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$like$1;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$requestFirstVideo$1;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$requestVideoCollection$1;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$saveHistory$1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.k1;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a$a;
import st.a;
import st.c;
import st.d;
import st.e;
import st.f;
import st.h;
import st.i;

public final class ShortTvViewModel
extends t0 {
    public static final ShortTvViewModel$a M;
    private final Lazy A;
    private final Lazy B;
    private final Lazy C;
    private final Lazy D;
    private final Lazy E;
    private final List F;
    private final List G;
    private String H;
    private List I;
    private String J;
    private boolean K;
    private String L;
    private final rt.a a;
    private final k1 b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private final b0 f;
    private final b0 g;
    private final b0 h;
    private final LiveData i;
    private final b0 j;
    private final LiveData k;
    private final b0 l;
    private final LiveData m;
    private final b0 n;
    private final LiveData o;
    private final b0 p;
    private final LiveData q;
    private final b0 r;
    private final LiveData s;
    private final b0 t;
    private LiveData u;
    private final b0 v;
    private final LiveData w;
    private final tt.a x;
    private final Lazy y;
    private final Lazy z;

    static {
        ShortTvViewModel$a shortTvViewModel$a;
        M = shortTvViewModel$a = new ShortTvViewModel$a(null);
    }

    public ShortTvViewModel() {
        ArrayList arrayList = (rt.a)zg.c.e.a().h(rt.a.class);
        this.a = arrayList;
        arrayList = Executors.newSingleThreadExecutor();
        Intrinsics.g(arrayList, "newSingleThreadExecutor(...)");
        arrayList = m1.c((ExecutorService)((Object)arrayList));
        this.b = arrayList;
        arrayList = new ArrayList();
        this.c = arrayList;
        arrayList = new ArrayList();
        this.d = arrayList;
        arrayList = new ArrayList();
        this.e = arrayList;
        arrayList = new ArrayList();
        this.f = arrayList;
        arrayList = new ArrayList();
        this.g = arrayList;
        arrayList = new ArrayList();
        this.h = arrayList;
        this.i = arrayList;
        arrayList = new ArrayList();
        this.j = arrayList;
        this.k = arrayList;
        arrayList = new ArrayList();
        this.l = arrayList;
        this.m = arrayList;
        arrayList = new ArrayList();
        this.n = arrayList;
        this.o = arrayList;
        arrayList = new ArrayList();
        this.p = arrayList;
        this.q = arrayList;
        arrayList = new ArrayList();
        this.r = arrayList;
        this.s = arrayList;
        arrayList = new ArrayList();
        this.t = arrayList;
        this.u = arrayList;
        arrayList = new ArrayList();
        this.v = arrayList;
        this.w = arrayList;
        arrayList = ys.a.a.b();
        this.x = arrayList;
        arrayList = new ArrayList(this);
        arrayList = LazyKt.b((Function0)((Object)arrayList));
        this.y = arrayList;
        arrayList = new ArrayList(this);
        arrayList = LazyKt.b((Function0)((Object)arrayList));
        this.z = arrayList;
        arrayList = new ArrayList(this);
        arrayList = LazyKt.b((Function0)((Object)arrayList));
        this.A = arrayList;
        arrayList = new ArrayList(this);
        arrayList = LazyKt.b((Function0)((Object)arrayList));
        this.B = arrayList;
        arrayList = new ArrayList(this);
        arrayList = LazyKt.b((Function0)((Object)arrayList));
        this.C = arrayList;
        arrayList = new ArrayList(this);
        arrayList = LazyKt.b((Function0)((Object)arrayList));
        this.D = arrayList;
        arrayList = new ArrayList(this);
        arrayList = LazyKt.b((Function0)((Object)arrayList));
        this.E = arrayList;
        this.F = arrayList = new ArrayList();
        this.G = arrayList = new ArrayList();
        this.H = "";
    }

    public static /* synthetic */ void a0(ShortTvViewModel shortTvViewModel, String string2, int n8, int n9, int n10, Object object) {
        if ((n10 &= 1) != 0) {
            string2 = shortTvViewModel.H;
        }
        shortTvViewModel.Z(string2, n8, n9);
    }

    public static /* synthetic */ f b(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.m0(shortTvViewModel);
    }

    public static /* synthetic */ h c(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.n0(shortTvViewModel);
    }

    public static /* synthetic */ c d(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.j0(shortTvViewModel);
    }

    public static /* synthetic */ e e(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.l0(shortTvViewModel);
    }

    public static /* synthetic */ d f(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.k0(shortTvViewModel);
    }

    public static /* synthetic */ i g(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.p0(shortTvViewModel);
    }

    public static /* synthetic */ a h(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.o0(shortTvViewModel);
    }

    public static final /* synthetic */ rt.a i(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.a;
    }

    public static final /* synthetic */ b0 j(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.v;
    }

    private static final c j0(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).x;
        object = object != null ? object.b() : null;
        return object;
    }

    public static final /* synthetic */ b0 k(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.t;
    }

    private static final d k0(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).x;
        object = object != null ? object.e() : null;
        return object;
    }

    public static final /* synthetic */ b0 l(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.r;
    }

    private static final e l0(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).x;
        object = object != null ? object.f() : null;
        return object;
    }

    private static final f m0(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).x;
        object = object != null ? object.a() : null;
        return object;
    }

    private static final h n0(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).x;
        object = object != null ? object.d() : null;
        return object;
    }

    private static final a o0(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).x;
        object = object != null ? object.i() : null;
        return object;
    }

    private static final i p0(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).x;
        object = object != null ? object.c() : null;
        return object;
    }

    public final LiveData A() {
        return this.u;
    }

    public final LiveData B() {
        return this.k;
    }

    public final Object C(String string2, Continuation continuation) {
        f f9 = this.O();
        if (f9 != null) {
            return f9.c(string2, continuation);
        }
        return null;
    }

    public final LiveData D() {
        return this.s;
    }

    public final LiveData E() {
        return this.m;
    }

    public final int F() {
        ShorttvModel$UGCVideo shorttvModel$UGCVideo = (ShorttvModel$UGCVideo)CollectionsKt.k0(this.G);
        int n8 = shorttvModel$UGCVideo != null ? shorttvModel$UGCVideo.getEp() : -1;
        return n8;
    }

    public final int G() {
        ShorttvModel$UGCVideo shorttvModel$UGCVideo = (ShorttvModel$UGCVideo)CollectionsKt.v0(this.G);
        int n8 = shorttvModel$UGCVideo != null ? shorttvModel$UGCVideo.getEp() : -1;
        return n8;
    }

    public final void H(int n8) {
    }

    public final String I() {
        return this.J;
    }

    public final LiveData J() {
        return this.o;
    }

    public final void K(String string2, int n8, boolean bl) {
        Intrinsics.h(string2, "nextPage");
    }

    public final c L() {
        return (c)this.y.getValue();
    }

    public final d M() {
        return (d)this.A.getValue();
    }

    public final e N() {
        return (e)this.z.getValue();
    }

    public final f O() {
        return (f)this.C.getValue();
    }

    public final h P() {
        return (h)this.E.getValue();
    }

    public final a Q() {
        return (a)this.B.getValue();
    }

    public final i R() {
        return (i)this.D.getValue();
    }

    public final LiveData S() {
        return this.q;
    }

    public final b0 T() {
        return this.c;
    }

    public final boolean U() {
        return this.K;
    }

    public final void V(ShorttvModel$UGCVideo object) {
        String string2;
        if (object != null && (string2 = ((ShorttvModel$UGCVideo)object).getUgcVideoId()) != null) {
            Serializable serializable = ((ShorttvModel$UGCVideo)object).getInteractiveInfo();
            if (serializable == null) {
                return;
            }
            Boolean bl = serializable.getHasLike();
            if (bl != null) {
                boolean bl2 = bl;
                boolean bl3 = bl2 ^ true;
                Object object2 = bl3;
                serializable.setHasLike((Boolean)object2);
                object = ((ShorttvModel$UGCVideo)object).getInteractiveInfo();
                long l8 = object != null && (object = ((ShorttvModel$UGCVideoInteractiveInfo)object).getLikeNum()) != null ? Long.parseLong((String)object) : 0L;
                int n8 = bl2 ? -1 : 1;
                long l9 = n8;
                object = String.valueOf(l8 += l9);
                serializable.setLikeNum((String)object);
                object = this.l;
                boolean bl4 = bl2 ^ true;
                serializable = Boolean.valueOf(bl4);
                ((b0)object).q(serializable);
                n8 = !bl2 ? R$string.short_tv_liked : R$string.short_tv_liked_removed;
                ShortTvExtKt.m(n8);
                object2 = u0.a(this);
                n8 = 0;
                object = null;
                ShortTvViewModel$like$1 shortTvViewModel$like$1 = new ShortTvViewModel$like$1(this, string2, bl2, null);
                int n9 = 3;
                kotlinx.coroutines.i.d((n0)object2, null, null, shortTvViewModel$like$1, n9, null);
            }
        }
    }

    public final void W(Context context) {
        Intrinsics.h(context, "context");
    }

    public final void X() {
        b0 b02 = this.f;
        Object object = this.e.f();
        b02.q(object);
    }

    public final t1 Y(String string2, String string3, String string4) {
        n0 n02 = u0.a(this);
        ShortTvViewModel$requestFirstVideo$1 shortTvViewModel$requestFirstVideo$1 = new ShortTvViewModel$requestFirstVideo$1(string2, this, string4, string3, null);
        return kotlinx.coroutines.i.d(n02, null, null, shortTvViewModel$requestFirstVideo$1, 3, null);
    }

    public final void Z(String string2, int n8, int n9) {
        n0 n02 = u0.a(this);
        k1 k12 = this.b;
        ShortTvViewModel$requestVideoCollection$1 shortTvViewModel$requestVideoCollection$1 = new ShortTvViewModel$requestVideoCollection$1(string2, n8, n9, this, null);
        kotlinx.coroutines.i.d(n02, k12, null, shortTvViewModel$requestVideoCollection$1, 2, null);
    }

    public final void b0(ShorttvModel$UGCVideo shorttvModel$UGCVideo, long l8) {
        if (shorttvModel$UGCVideo == null) {
            return;
        }
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        ShortTvViewModel$saveHistory$1 shortTvViewModel$saveHistory$1 = new ShortTvViewModel$saveHistory$1(this, shorttvModel$UGCVideo, l8, null);
        kotlinx.coroutines.i.d(n02, i02, null, shortTvViewModel$saveHistory$1, 2, null);
    }

    public final void c0(int n8) {
        int n9;
        a$a a$a;
        int n10;
        Object object;
        block4: {
            int n11;
            object = this.F.iterator();
            n10 = 0;
            a$a = null;
            while ((n11 = object.hasNext()) != 0) {
                ShorttvModel$UGCVideo shorttvModel$UGCVideo = (ShorttvModel$UGCVideo)object.next();
                n11 = shorttvModel$UGCVideo.getEp();
                if (n11 != n8) {
                    ++n10;
                    continue;
                }
                break block4;
            }
            n10 = -1;
        }
        if (n10 < 0 && (object = this.e.f()) != null) {
            a$a = lg.a.a;
            object = new StringBuilder();
            ((StringBuilder)object).append("scrollToEp\uff1a");
            ((StringBuilder)object).append(n8);
            ((StringBuilder)object).append(" \u5f53\u524d\u4e0d\u5b58\u5728\u8be5\u96c6");
            String string2 = ((StringBuilder)object).toString();
            a$a.f(a$a, "ShortTvViewModel", string2, false, 4, null);
            return;
        }
        object = (Integer)this.e.f();
        if (object == null || n8 != (n9 = ((Integer)object).intValue())) {
            object = this.e;
            Integer n12 = n8;
            ((b0)object).n(n12);
        }
    }

    public final void d0(String string2) {
        this.L = string2;
    }

    public final void e0(String string2) {
        this.H = string2;
    }

    public final void f0(List list2) {
        this.I = list2;
    }

    public final void g0(String string2) {
        this.J = string2;
    }

    public final void h0(boolean bl) {
        this.K = bl;
    }

    public final void i0(ShorttvModel$UGCVideo shorttvModel$UGCVideo) {
    }

    public final void m() {
        this.r.q(null);
    }

    public final void n(ShorttvModel$UGCVideo object) {
        Serializable serializable;
        if (object != null && (serializable = ((ShorttvModel$UGCVideo)object).getInteractiveInfo()) != null && (serializable = ((ShorttvModel$UGCVideoInteractiveInfo)serializable).getHasFavorite()) != null) {
            int n8;
            Boolean bl;
            boolean bl2;
            boolean bl3 = (Boolean)serializable;
            String string2 = ((ShorttvModel$UGCVideo)object).getUgcVideoId();
            if (string2 == null) {
                return;
            }
            Object object2 = ((ShorttvModel$UGCVideo)object).getInteractiveInfo();
            if (object2 != null) {
                bl2 = bl3 ^ true;
                bl = bl2;
                ((ShorttvModel$UGCVideoInteractiveInfo)object2).setHasFavorite(bl);
            }
            if ((object2 = ((ShorttvModel$UGCVideo)object).getInteractiveInfo()) != null) {
                long l8 = (object = ((ShorttvModel$UGCVideo)object).getInteractiveInfo()) != null && (object = ((ShorttvModel$UGCVideoInteractiveInfo)object).getFavoriteNum()) != null ? Long.parseLong((String)object) : 0L;
                n8 = bl3 ? -1 : 1;
                long l9 = n8;
                object = String.valueOf(l8 += l9);
                ((ShorttvModel$UGCVideoInteractiveInfo)object2).setFavoriteNum((String)object);
            }
            object = this.h;
            boolean bl4 = bl3 ^ true;
            object2 = bl4;
            ((b0)object).q(object2);
            n8 = !bl3 ? R$string.short_tv_favorite : R$string.short_tv_favorite_removed;
            ShortTvExtKt.m(n8);
            object2 = u0.a(this);
            n8 = 0;
            object = null;
            ShortTvViewModel$favorite$1 shortTvViewModel$favorite$1 = new ShortTvViewModel$favorite$1(this, string2, bl3, null);
            int n9 = 3;
            bl2 = false;
            bl = null;
            kotlinx.coroutines.i.d((n0)object2, null, null, shortTvViewModel$favorite$1, n9, null);
        }
    }

    public final void o(ShorttvModel$UGCVideo object) {
        if (object != null && (object = ((ShorttvModel$UGCVideo)object).getCreator()) != null) {
            String string2 = ((ShorttvModel$UGCVideoCreator)object).getUid();
            if (string2 == null) {
                return;
            }
            Boolean bl = ((ShorttvModel$UGCVideoCreator)object).getHasSubscribe();
            if (bl != null) {
                boolean bl2 = bl;
                Object object2 = bl2 ^ true;
                ((ShorttvModel$UGCVideoCreator)object).setHasSubscribe((Boolean)object2);
                object = this.j;
                boolean bl3 = bl2 ^ true;
                object2 = bl3;
                ((b0)object).q(object2);
                int n8 = !bl2 ? R$string.short_tv_subscribe : R$string.short_tv_unsubscribe;
                ShortTvExtKt.m(n8);
                object2 = u0.a(this);
                n8 = 0;
                object = null;
                ShortTvViewModel$follow$1 shortTvViewModel$follow$1 = new ShortTvViewModel$follow$1(this, string2, bl2, null);
                int n9 = 3;
                kotlinx.coroutines.i.d((n0)object2, null, null, shortTvViewModel$follow$1, n9, null);
            }
        }
    }

    public final List p() {
        return this.F;
    }

    public final String q() {
        return this.L;
    }

    public final void q0(boolean bl) {
        b0 b02 = this.p;
        Boolean bl2 = bl;
        b02.q(bl2);
    }

    public final String r() {
        return this.H;
    }

    public final b0 s() {
        return this.e;
    }

    public final ShorttvModel$UGCVideo t() {
        Object object = (Integer)this.e.f();
        if (object != null) {
            int n8 = ((Number)object).intValue();
            List list2 = this.F;
            n8 = ShortTvExtKt.d(n8);
            object = (ShorttvModel$UGCVideo)list2.get(n8);
        } else {
            boolean bl = false;
            object = null;
        }
        return object;
    }

    public final LiveData u() {
        return this.w;
    }

    public final List v() {
        return this.I;
    }

    /*
     * Unable to fully structure code
     */
    public final Object w(String var1_1, Continuation var2_2) {
        block9: {
            block7: {
                block8: {
                    var3_3 = var2_2 instanceof ShortTvViewModel$getDownloadVideo$1;
                    if (!var3_3) ** GOTO lbl-1000
                    var4_4 = var2_2;
                    var4_4 = (ShortTvViewModel$getDownloadVideo$1)var2_2;
                    var5_5 = var4_4.label;
                    var6_6 = -1 << -1;
                    var7_7 = var5_5 & var6_6;
                    if (var7_7 != 0) {
                        var4_4.label = var5_5 -= var6_6;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var4_4 = new ShortTvViewModel$getDownloadVideo$1(this, (Continuation)var2_2);
                    }
                    var2_2 = var4_4.result;
                    var8_8 = IntrinsicsKt.f();
                    var6_6 = var4_4.label;
                    var7_7 = 1;
                    if (var6_6 == 0) break block7;
                    if (var6_6 != var7_7) break block8;
                    ResultKt.b(var2_2);
                    break block9;
                }
                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var1_1;
            }
            ResultKt.b(var2_2);
            var2_2 = this.L();
            if (var2_2 != null) {
                var4_4.label = var7_7;
                if ((var2_2 = var2_2.e((String)var1_1, var4_4)) == var8_8) {
                    return var8_8;
                } else {
                    ** GOTO lbl31
                }
            }
            ** GOTO lbl-1000
        }
        var2_2 = (ShorttvModel$UGCVideo)var2_2;
        if (var2_2 != null) {
            var1_1 = this.I;
            if (var1_1 != null) {
                var9_9 = var1_1.add(var2_2);
                Boxing.a(var9_9);
            }
        } else lbl-1000:
        // 2 sources

        {
            var2_2 = null;
        }
        return var2_2;
    }

    public final b0 x() {
        return this.d;
    }

    public final LiveData y() {
        return this.i;
    }

    public final List z() {
        return this.G;
    }
}

