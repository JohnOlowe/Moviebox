package com.transsion.shorttv_pugc.viewmodel;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.ShorttvModel;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.k1;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import st.d;
import st.e;
import st.f;
import st.h;
import st.i;
import zg.c;

/* compiled from: source */
public final class ShortTvViewModel extends t0 {
    public static final a M = new a((DefaultConstructorMarker) null);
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
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final rt.a f66674a = ((rt.a) c.f2522e.a().h(rt.a.class));

    /* renamed from: b  reason: collision with root package name */
    private final k1 f66675b;

    /* renamed from: c  reason: collision with root package name */
    private final b0 f66676c;

    /* renamed from: d  reason: collision with root package name */
    private final b0 f66677d;

    /* renamed from: e  reason: collision with root package name */
    private final b0 f66678e;

    /* renamed from: f  reason: collision with root package name */
    private final b0 f66679f;

    /* renamed from: g  reason: collision with root package name */
    private final b0 f66680g;

    /* renamed from: h  reason: collision with root package name */
    private final b0 f66681h;

    /* renamed from: i  reason: collision with root package name */
    private final LiveData f66682i;

    /* renamed from: j  reason: collision with root package name */
    private final b0 f66683j;

    /* renamed from: k  reason: collision with root package name */
    private final LiveData f66684k;

    /* renamed from: l  reason: collision with root package name */
    private final b0 f66685l;

    /* renamed from: m  reason: collision with root package name */
    private final LiveData f66686m;

    /* renamed from: n  reason: collision with root package name */
    private final b0 f66687n;

    /* renamed from: o  reason: collision with root package name */
    private final LiveData f66688o;

    /* renamed from: p  reason: collision with root package name */
    private final b0 f66689p;

    /* renamed from: q  reason: collision with root package name */
    private final LiveData f66690q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public final b0 f66691r;

    /* renamed from: s  reason: collision with root package name */
    private final LiveData f66692s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public final b0 f66693t;

    /* renamed from: u  reason: collision with root package name */
    private LiveData f66694u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public final b0 f66695v;

    /* renamed from: w  reason: collision with root package name */
    private final LiveData f66696w;

    /* renamed from: x  reason: collision with root package name */
    private final tt.a f66697x;

    /* renamed from: y  reason: collision with root package name */
    private final Lazy f66698y;

    /* renamed from: z  reason: collision with root package name */
    private final Lazy f66699z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public ShortTvViewModel() {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.g(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.f66675b = m1.c(newSingleThreadExecutor);
        this.f66676c = new b0();
        this.f66677d = new b0();
        this.f66678e = new b0();
        this.f66679f = new b0();
        this.f66680g = new b0();
        b0 b0Var = new b0();
        this.f66681h = b0Var;
        this.f66682i = b0Var;
        b0 b0Var2 = new b0();
        this.f66683j = b0Var2;
        this.f66684k = b0Var2;
        b0 b0Var3 = new b0();
        this.f66685l = b0Var3;
        this.f66686m = b0Var3;
        b0 b0Var4 = new b0();
        this.f66687n = b0Var4;
        this.f66688o = b0Var4;
        b0 b0Var5 = new b0();
        this.f66689p = b0Var5;
        this.f66690q = b0Var5;
        b0 b0Var6 = new b0();
        this.f66691r = b0Var6;
        this.f66692s = b0Var6;
        b0 b0Var7 = new b0();
        this.f66693t = b0Var7;
        this.f66694u = b0Var7;
        b0 b0Var8 = new b0();
        this.f66695v = b0Var8;
        this.f66696w = b0Var8;
        this.f66697x = ys.a.f77538a.b();
        this.f66698y = LazyKt.b(new b(this));
        this.f66699z = LazyKt.b(new c(this));
        this.A = LazyKt.b(new d(this));
        this.B = LazyKt.b(new e(this));
        this.C = LazyKt.b(new f(this));
        this.D = LazyKt.b(new g(this));
        this.E = LazyKt.b(new h(this));
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = "";
    }

    public static /* synthetic */ void a0(ShortTvViewModel shortTvViewModel, String str, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = shortTvViewModel.H;
        }
        shortTvViewModel.Z(str, i11, i12);
    }

    /* access modifiers changed from: private */
    public static final st.c j0(ShortTvViewModel shortTvViewModel) {
        tt.a aVar = shortTvViewModel.f66697x;
        if (aVar != null) {
            return aVar.b();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final d k0(ShortTvViewModel shortTvViewModel) {
        tt.a aVar = shortTvViewModel.f66697x;
        if (aVar != null) {
            return aVar.e();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final e l0(ShortTvViewModel shortTvViewModel) {
        tt.a aVar = shortTvViewModel.f66697x;
        if (aVar != null) {
            return aVar.f();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final f m0(ShortTvViewModel shortTvViewModel) {
        tt.a aVar = shortTvViewModel.f66697x;
        if (aVar != null) {
            return aVar.a();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final h n0(ShortTvViewModel shortTvViewModel) {
        tt.a aVar = shortTvViewModel.f66697x;
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final st.a o0(ShortTvViewModel shortTvViewModel) {
        tt.a aVar = shortTvViewModel.f66697x;
        if (aVar != null) {
            return aVar.i();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final i p0(ShortTvViewModel shortTvViewModel) {
        tt.a aVar = shortTvViewModel.f66697x;
        if (aVar != null) {
            return aVar.c();
        }
        return null;
    }

    public final LiveData A() {
        return this.f66694u;
    }

    public final LiveData B() {
        return this.f66684k;
    }

    public final Object C(String str, Continuation continuation) {
        f O = O();
        if (O != null) {
            return O.c(str, continuation);
        }
        return null;
    }

    public final LiveData D() {
        return this.f66692s;
    }

    public final LiveData E() {
        return this.f66686m;
    }

    public final int F() {
        ShorttvModel.UGCVideo uGCVideo = (ShorttvModel.UGCVideo) CollectionsKt.k0(this.G);
        if (uGCVideo != null) {
            return uGCVideo.getEp();
        }
        return -1;
    }

    public final int G() {
        ShorttvModel.UGCVideo uGCVideo = (ShorttvModel.UGCVideo) CollectionsKt.v0(this.G);
        if (uGCVideo != null) {
            return uGCVideo.getEp();
        }
        return -1;
    }

    public final String I() {
        return this.J;
    }

    public final LiveData J() {
        return this.f66688o;
    }

    public final void K(String str, int i11, boolean z10) {
        Intrinsics.h(str, "nextPage");
    }

    public final st.c L() {
        return (st.c) this.f66698y.getValue();
    }

    public final d M() {
        return (d) this.A.getValue();
    }

    public final e N() {
        return (e) this.f66699z.getValue();
    }

    public final f O() {
        return (f) this.C.getValue();
    }

    public final h P() {
        return (h) this.E.getValue();
    }

    public final st.a Q() {
        return (st.a) this.B.getValue();
    }

    public final i R() {
        return (i) this.D.getValue();
    }

    public final LiveData S() {
        return this.f66690q;
    }

    public final b0 T() {
        return this.f66676c;
    }

    public final boolean U() {
        return this.K;
    }

    public final void V(ShorttvModel.UGCVideo uGCVideo) {
        String ugcVideoId;
        ShorttvModel.UGCVideoInteractiveInfo interactiveInfo;
        Boolean hasLike;
        long j11;
        int i11;
        int i12;
        String likeNum;
        if (uGCVideo != null && (ugcVideoId = uGCVideo.getUgcVideoId()) != null && (interactiveInfo = uGCVideo.getInteractiveInfo()) != null && (hasLike = interactiveInfo.getHasLike()) != null) {
            boolean booleanValue = hasLike.booleanValue();
            interactiveInfo.setHasLike(Boolean.valueOf(!booleanValue));
            ShorttvModel.UGCVideoInteractiveInfo interactiveInfo2 = uGCVideo.getInteractiveInfo();
            if (interactiveInfo2 == null || (likeNum = interactiveInfo2.getLikeNum()) == null) {
                j11 = 0;
            } else {
                j11 = Long.parseLong(likeNum);
            }
            if (booleanValue) {
                i11 = -1;
            } else {
                i11 = 1;
            }
            interactiveInfo.setLikeNum(String.valueOf(j11 + ((long) i11)));
            this.f66685l.q(Boolean.valueOf(!booleanValue));
            if (!booleanValue) {
                i12 = R$string.short_tv_liked;
            } else {
                i12 = R$string.short_tv_liked_removed;
            }
            ShortTvExtKt.m(i12);
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvViewModel$like$1(this, ugcVideoId, booleanValue, (Continuation<? super ShortTvViewModel$like$1>) null), 3, (Object) null);
        }
    }

    public final void W(Context context) {
        Intrinsics.h(context, "context");
    }

    public final void X() {
        this.f66679f.q(this.f66678e.f());
    }

    public final t1 Y(String str, String str2, String str3) {
        return k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvViewModel$requestFirstVideo$1(str, this, str3, str2, (Continuation<? super ShortTvViewModel$requestFirstVideo$1>) null), 3, (Object) null);
    }

    public final void Z(String str, int i11, int i12) {
        t1 unused = k.d(u0.a(this), this.f66675b, (CoroutineStart) null, new ShortTvViewModel$requestVideoCollection$1(str, i11, i12, this, (Continuation<? super ShortTvViewModel$requestVideoCollection$1>) null), 2, (Object) null);
    }

    public final void b0(ShorttvModel.UGCVideo uGCVideo, long j11) {
        if (uGCVideo != null) {
            t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new ShortTvViewModel$saveHistory$1(this, uGCVideo, j11, (Continuation<? super ShortTvViewModel$saveHistory$1>) null), 2, (Object) null);
        }
    }

    public final void c0(int i11) {
        Iterator it = this.F.iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                i12 = -1;
                break;
            } else if (((ShorttvModel.UGCVideo) it.next()).getEp() == i11) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0 || this.f66678e.f() == null) {
            Integer num = (Integer) this.f66678e.f();
            if (num == null || i11 != num.intValue()) {
                this.f66678e.n(Integer.valueOf(i11));
                return;
            }
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "ShortTvViewModel", "scrollToEp：" + i11 + " 当前不存在该集", false, 4, (Object) null);
    }

    public final void d0(String str) {
        this.L = str;
    }

    public final void e0(String str) {
        this.H = str;
    }

    public final void f0(List list) {
        this.I = list;
    }

    public final void g0(String str) {
        this.J = str;
    }

    public final void h0(boolean z10) {
        this.K = z10;
    }

    public final void m() {
        this.f66691r.q((Object) null);
    }

    public final void n(ShorttvModel.UGCVideo uGCVideo) {
        ShorttvModel.UGCVideoInteractiveInfo interactiveInfo;
        Boolean hasFavorite;
        int i11;
        long j11;
        int i12;
        String favoriteNum;
        if (uGCVideo != null && (interactiveInfo = uGCVideo.getInteractiveInfo()) != null && (hasFavorite = interactiveInfo.getHasFavorite()) != null) {
            boolean booleanValue = hasFavorite.booleanValue();
            String ugcVideoId = uGCVideo.getUgcVideoId();
            if (ugcVideoId != null) {
                ShorttvModel.UGCVideoInteractiveInfo interactiveInfo2 = uGCVideo.getInteractiveInfo();
                if (interactiveInfo2 != null) {
                    interactiveInfo2.setHasFavorite(Boolean.valueOf(!booleanValue));
                }
                ShorttvModel.UGCVideoInteractiveInfo interactiveInfo3 = uGCVideo.getInteractiveInfo();
                if (interactiveInfo3 != null) {
                    ShorttvModel.UGCVideoInteractiveInfo interactiveInfo4 = uGCVideo.getInteractiveInfo();
                    if (interactiveInfo4 == null || (favoriteNum = interactiveInfo4.getFavoriteNum()) == null) {
                        j11 = 0;
                    } else {
                        j11 = Long.parseLong(favoriteNum);
                    }
                    if (booleanValue) {
                        i12 = -1;
                    } else {
                        i12 = 1;
                    }
                    interactiveInfo3.setFavoriteNum(String.valueOf(j11 + ((long) i12)));
                }
                this.f66681h.q(Boolean.valueOf(!booleanValue));
                if (!booleanValue) {
                    i11 = R$string.short_tv_favorite;
                } else {
                    i11 = R$string.short_tv_favorite_removed;
                }
                ShortTvExtKt.m(i11);
                t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvViewModel$favorite$1(this, ugcVideoId, booleanValue, (Continuation<? super ShortTvViewModel$favorite$1>) null), 3, (Object) null);
            }
        }
    }

    public final void o(ShorttvModel.UGCVideo uGCVideo) {
        ShorttvModel.UGCVideoCreator creator;
        String uid;
        Boolean hasSubscribe;
        int i11;
        if (uGCVideo != null && (creator = uGCVideo.getCreator()) != null && (uid = creator.getUid()) != null && (hasSubscribe = creator.getHasSubscribe()) != null) {
            boolean booleanValue = hasSubscribe.booleanValue();
            creator.setHasSubscribe(Boolean.valueOf(!booleanValue));
            this.f66683j.q(Boolean.valueOf(!booleanValue));
            if (!booleanValue) {
                i11 = R$string.short_tv_subscribe;
            } else {
                i11 = R$string.short_tv_unsubscribe;
            }
            ShortTvExtKt.m(i11);
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvViewModel$follow$1(this, uid, booleanValue, (Continuation<? super ShortTvViewModel$follow$1>) null), 3, (Object) null);
        }
    }

    public final List p() {
        return this.F;
    }

    public final String q() {
        return this.L;
    }

    public final void q0(boolean z10) {
        this.f66689p.q(Boolean.valueOf(z10));
    }

    public final String r() {
        return this.H;
    }

    public final b0 s() {
        return this.f66678e;
    }

    public final ShorttvModel.UGCVideo t() {
        Integer num = (Integer) this.f66678e.f();
        if (num == null) {
            return null;
        }
        return (ShorttvModel.UGCVideo) this.F.get(ShortTvExtKt.d(num.intValue()));
    }

    public final LiveData u() {
        return this.f66696w;
    }

    public final List v() {
        return this.I;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object w(java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$getDownloadVideo$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$getDownloadVideo$1 r0 = (com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$getDownloadVideo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$getDownloadVideo$1 r0 = new com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$getDownloadVideo$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.b(r6)
            goto L_0x0043
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            kotlin.ResultKt.b(r6)
            st.c r6 = r4.L()
            if (r6 == 0) goto L_0x0053
            r0.label = r3
            java.lang.Object r6 = r6.e(r5, r0)
            if (r6 != r1) goto L_0x0043
            return r1
        L_0x0043:
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r6 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r6
            if (r6 == 0) goto L_0x0053
            java.util.List r5 = r4.I
            if (r5 == 0) goto L_0x0054
            boolean r5 = r5.add(r6)
            kotlin.coroutines.jvm.internal.Boxing.a(r5)
            goto L_0x0054
        L_0x0053:
            r6 = 0
        L_0x0054:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel.w(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final b0 x() {
        return this.f66677d;
    }

    public final LiveData y() {
        return this.f66682i;
    }

    public final List z() {
        return this.G;
    }

    public final void H(int i11) {
    }

    public final void i0(ShorttvModel.UGCVideo uGCVideo) {
    }
}
