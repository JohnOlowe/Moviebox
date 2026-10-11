package com.transsion.shorttv.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.google.gson.Gson;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.shorttv.bean.AppointSubject;
import com.transsion.shorttv.bean.BannerBean;
import com.transsion.shorttv.bean.BannerData;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.CustomData;
import com.transsion.shorttv.bean.ImmVideoRequestEntity;
import com.transsion.shorttv.bean.Media;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.OperatingResp;
import com.transsion.shorttv.bean.PlayListItem;
import com.transsion.shorttv.bean.RankingListData;
import com.transsion.shorttv.bean.RankingListItem;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv.bean.ShortTvItemType;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.Trailer;
import com.transsion.shorttv.bean.Video;
import com.transsion.shorttv.constants.BannerType;
import com.transsion.shorttv.db.ShortTvAdUnlockDao;
import com.transsion.shorttv.db.ShortTvDatabase;
import com.transsion.shorttv.db.ShortTvFavoriteDao;
import com.transsion.shorttv.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.i;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import qs.d;
import qs.e;
import qs.f;
import qs.g;
import qs.k;
import qs.l;
import zg.c;
import zr.b;

/* compiled from: source */
public final class ShortTvViewModel extends t0 {

    /* renamed from: d0  reason: collision with root package name */
    public static final a f65882d0 = new a((DefaultConstructorMarker) null);
    private final HashMap A;
    private final Set B;
    private final b0 C;
    /* access modifiers changed from: private */
    public final b0 D;
    private final LiveData E;
    /* access modifiers changed from: private */
    public final b0 F;
    private final LiveData G;
    private final b0 H;
    private final LiveData I;
    /* access modifiers changed from: private */
    public final b0 J;
    private final LiveData K;
    /* access modifiers changed from: private */
    public final b0 L;
    private LiveData M;
    private final Lazy N;
    private final Lazy O;
    private final Lazy P;
    private final rs.a Q;
    private final Lazy R;
    private final Lazy S;
    private final Lazy T;
    private final Lazy U;
    private final Lazy V;
    private final Lazy W;

    /* renamed from: X  reason: collision with root package name */
    private final Lazy f65883X;
    private final Lazy Y;
    private final Lazy Z;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final os.a f65884a = ((os.a) c.f2522e.a().h(os.a.class));
    /* access modifiers changed from: private */

    /* renamed from: a0  reason: collision with root package name */
    public final HashMap f65885a0;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public AtomicBoolean f65886b = new AtomicBoolean(false);

    /* renamed from: b0  reason: collision with root package name */
    private t1 f65887b0;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public AtomicBoolean f65888c = new AtomicBoolean(false);
    /* access modifiers changed from: private */

    /* renamed from: c0  reason: collision with root package name */
    public final HashMap f65889c0;

    /* renamed from: d  reason: collision with root package name */
    private final b0 f65890d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private final b0 f65891e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final b0 f65892f = new b0();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final b0 f65893g;

    /* renamed from: h  reason: collision with root package name */
    private final LiveData f65894h;

    /* renamed from: i  reason: collision with root package name */
    private String f65895i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f65896j;

    /* renamed from: k  reason: collision with root package name */
    private volatile boolean f65897k;

    /* renamed from: l  reason: collision with root package name */
    private final b0 f65898l;

    /* renamed from: m  reason: collision with root package name */
    private final LiveData f65899m;

    /* renamed from: n  reason: collision with root package name */
    private final b0 f65900n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public final b0 f65901o;

    /* renamed from: p  reason: collision with root package name */
    private final LiveData f65902p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public final b0 f65903q;

    /* renamed from: r  reason: collision with root package name */
    private final LiveData f65904r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public final b0 f65905s;

    /* renamed from: t  reason: collision with root package name */
    private final LiveData f65906t;

    /* renamed from: u  reason: collision with root package name */
    private List f65907u;

    /* renamed from: v  reason: collision with root package name */
    private ConcurrentHashMap f65908v;

    /* renamed from: w  reason: collision with root package name */
    private final b0 f65909w;

    /* renamed from: x  reason: collision with root package name */
    private final b0 f65910x;

    /* renamed from: y  reason: collision with root package name */
    private final b0 f65911y;

    /* renamed from: z  reason: collision with root package name */
    private final b0 f65912z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public ShortTvViewModel() {
        b0 b0Var = new b0();
        this.f65893g = b0Var;
        this.f65894h = b0Var;
        b0 b0Var2 = new b0();
        this.f65898l = b0Var2;
        this.f65899m = b0Var2;
        this.f65900n = new b0();
        b0 b0Var3 = new b0();
        this.f65901o = b0Var3;
        this.f65902p = b0Var3;
        b0 b0Var4 = new b0();
        this.f65903q = b0Var4;
        this.f65904r = b0Var4;
        b0 b0Var5 = new b0();
        this.f65905s = b0Var5;
        this.f65906t = b0Var5;
        this.f65907u = new ArrayList();
        this.f65908v = new ConcurrentHashMap();
        this.f65909w = new b0();
        this.f65910x = new b0();
        this.f65911y = new b0();
        this.f65912z = new b0();
        this.A = new HashMap();
        this.B = new LinkedHashSet();
        this.C = new b0();
        b0 b0Var6 = new b0();
        this.D = b0Var6;
        this.E = b0Var6;
        b0 b0Var7 = new b0();
        this.F = b0Var7;
        this.G = b0Var7;
        b0 b0Var8 = new b0();
        this.H = b0Var8;
        this.I = b0Var8;
        b0 b0Var9 = new b0();
        this.J = b0Var9;
        this.K = b0Var9;
        b0 b0Var10 = new b0();
        this.L = b0Var10;
        this.M = b0Var10;
        this.N = LazyKt.b(new c());
        this.O = LazyKt.b(new h(this));
        this.P = LazyKt.b(new i(this));
        this.Q = lr.c.f75639a.c();
        this.R = LazyKt.b(new j(this));
        this.S = LazyKt.b(new k(this));
        this.T = LazyKt.b(new l(this));
        this.U = LazyKt.b(new m(this));
        this.V = LazyKt.b(new n(this));
        this.W = LazyKt.b(new d(this));
        this.f65883X = LazyKt.b(new e(this));
        this.Y = LazyKt.b(new f(this));
        this.Z = LazyKt.b(new g(this));
        this.f65885a0 = new HashMap();
        this.f65889c0 = new HashMap();
    }

    /* access modifiers changed from: private */
    public final Object I0(String str, Subject subject, Continuation continuation) {
        return i.g(y0.b(), new ShortTvViewModel$getTrailerItem$2(subject, str, (Continuation<? super ShortTvViewModel$getTrailerItem$2>) null), continuation);
    }

    /* access modifiers changed from: private */
    public static final ShortTvAdUnlockDao J(ShortTvViewModel shortTvViewModel) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            ShortTvDatabase.b bVar = ShortTvDatabase.f65214p;
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            obj = Result.m1constructorimpl(bVar.b(a11).j0());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r02 = Result.m4exceptionOrNullimpl(obj);
        if (r02 != null) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "ShortTvViewModel", "adUnlockDao init failed: " + r02, false, 4, (Object) null);
        }
        if (Result.m7isFailureimpl(obj)) {
            obj = null;
        }
        return (ShortTvAdUnlockDao) obj;
    }

    /* access modifiers changed from: private */
    public final boolean L0(List list) {
        int size = this.f65907u.size();
        Iterable<ShortTVItem> iterable = this.f65907u;
        ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
        for (ShortTVItem ep2 : iterable) {
            arrayList.add(Integer.valueOf(ep2.getEp()));
        }
        Set V0 = CollectionsKt.V0(arrayList);
        if (list != null) {
            ArrayList<ShortTVItem> arrayList2 = new ArrayList<>();
            for (Object next : list) {
                if (!V0.contains(Integer.valueOf(((ShortTVItem) next).getEp()))) {
                    arrayList2.add(next);
                }
            }
            for (ShortTVItem add : arrayList2) {
                this.f65907u.add(add);
            }
        }
        if (this.f65907u.size() > size) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final void M0(OperatingResp operatingResp) {
        List<OperateItem> items;
        List<RankingListItem> items2;
        List<BannerData> items3;
        List<BannerData> banners;
        if (operatingResp != null && (items = operatingResp.getItems()) != null) {
            for (OperateItem operateItem : items) {
                operateItem.setOps(operatingResp.getOps());
                BannerBean banner = operateItem.getBanner();
                if (!(banner == null || (banners = banner.getBanners()) == null)) {
                    for (BannerData bannerData : banners) {
                        if (bannerData != null) {
                            bannerData.setOps(operatingResp.getOps());
                        }
                    }
                }
                List<AppointSubject> subjects = operateItem.getSubjects();
                if (subjects != null) {
                    for (AppointSubject ops : subjects) {
                        ops.setOps(operatingResp.getOps());
                    }
                }
                CustomData customData = operateItem.getCustomData();
                if (!(customData == null || (items3 = customData.getItems()) == null)) {
                    for (BannerData ops2 : items3) {
                        ops2.setOps(operatingResp.getOps());
                    }
                }
                List<Subject> rankings = operateItem.getRankings();
                if (rankings != null) {
                    for (Subject ops3 : rankings) {
                        ops3.setOps(operatingResp.getOps());
                    }
                }
                RankingListData rankingListData = operateItem.getRankingListData();
                if (!(rankingListData == null || (items2 = rankingListData.getItems()) == null)) {
                    for (RankingListItem rankingListItem : items2) {
                        rankingListItem.setOps(operatingResp.getOps());
                        List<Subject> subjects2 = rankingListItem.getSubjects();
                        if (subjects2 != null) {
                            for (Subject ops4 : subjects2) {
                                ops4.setOps(operatingResp.getOps());
                            }
                        }
                    }
                }
                PlayListItem playListData = operateItem.getPlayListData();
                if (playListData != null) {
                    playListData.setOps(operatingResp.getOps());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final ShortTvFavoriteDao Q(ShortTvViewModel shortTvViewModel) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            ShortTvDatabase.b bVar = ShortTvDatabase.f65214p;
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            obj = Result.m1constructorimpl(bVar.b(a11).k0());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r02 = Result.m4exceptionOrNullimpl(obj);
        if (r02 != null) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "ShortTvViewModel", "favoriteDao init failed: " + r02, false, 4, (Object) null);
        }
        if (Result.m7isFailureimpl(obj)) {
            obj = null;
        }
        return (ShortTvFavoriteDao) obj;
    }

    private final void R(OperatingResp operatingResp) {
        ArrayList arrayList;
        List<BannerData> banners;
        List U0;
        List<OperateItem> items = operatingResp.getItems();
        if (items != null) {
            for (OperateItem operateItem : items) {
                if (Intrinsics.c(operateItem.getType(), ShortTvItemType.BANNER.getValue())) {
                    BannerBean banner = operateItem.getBanner();
                    if (banner == null || (banners = banner.getBanners()) == null || (U0 = CollectionsKt.U0(banners)) == null) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList();
                        for (Object next : U0) {
                            BannerData bannerData = (BannerData) next;
                            if ((bannerData == null || bannerData.getType() != BannerType.GUIDE.ordinal()) && (bannerData == null || bannerData.getType() != BannerType.AD.ordinal())) {
                                arrayList.add(next);
                            }
                        }
                    }
                    BannerBean banner2 = operateItem.getBanner();
                    if (banner2 != null) {
                        banner2.setBanners(arrayList);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final ShortTvAdUnlockDao U() {
        return (ShortTvAdUnlockDao) this.P.getValue();
    }

    /* access modifiers changed from: private */
    public static final ps.a V0() {
        return new ps.a();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.util.List} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void X0(java.lang.String r20, java.util.List r21) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            lg.a$a r8 = lg.a.f27369a
            r9 = 0
            if (r21 == 0) goto L_0x001a
            java.lang.Object r2 = kotlin.collections.CollectionsKt.k0(r21)
            com.transsion.shorttv.bean.ShortTVItem r2 = (com.transsion.shorttv.bean.ShortTVItem) r2
            if (r2 == 0) goto L_0x001a
            int r2 = r2.getEp()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x001b
        L_0x001a:
            r2 = r9
        L_0x001b:
            if (r21 == 0) goto L_0x002e
            java.lang.Object r3 = kotlin.collections.CollectionsKt.v0(r21)
            com.transsion.shorttv.bean.ShortTVItem r3 = (com.transsion.shorttv.bean.ShortTVItem) r3
            if (r3 == 0) goto L_0x002e
            int r3 = r3.getEp()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x002f
        L_0x002e:
            r3 = r9
        L_0x002f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "--------putEpisodeMap subjectId"
            r4.append(r5)
            r4.append(r1)
            java.lang.String r5 = "----ep:"
            r4.append(r5)
            r4.append(r2)
            java.lang.String r2 = "-"
            r4.append(r2)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            r6 = 4
            r7 = 0
            java.lang.String r3 = "ShortTvViewModel"
            r5 = 0
            r2 = r8
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)
            r2 = r21
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L_0x016d
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0067
            goto L_0x016d
        L_0x0067:
            java.util.concurrent.ConcurrentHashMap r2 = r0.f65908v
            boolean r2 = r2.contains(r1)
            if (r2 == 0) goto L_0x0078
            java.util.concurrent.ConcurrentHashMap r2 = r0.f65908v
            java.lang.Object r1 = r2.get(r1)
            androidx.lifecycle.b0 r1 = (androidx.lifecycle.b0) r1
            goto L_0x008b
        L_0x0078:
            androidx.lifecycle.b0 r2 = new androidx.lifecycle.b0
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.q(r3)
            java.util.concurrent.ConcurrentHashMap r3 = r0.f65908v
            r3.put(r1, r2)
            r1 = r2
        L_0x008b:
            if (r1 == 0) goto L_0x0094
            java.lang.Object r2 = r1.f()
            r9 = r2
            java.util.List r9 = (java.util.List) r9
        L_0x0094:
            if (r9 != 0) goto L_0x00a0
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            if (r1 == 0) goto L_0x00a0
            r1.q(r9)
        L_0x00a0:
            r7 = 0
            if (r1 == 0) goto L_0x00b9
            java.lang.Object r1 = r1.f()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L_0x00b9
            java.lang.Object r1 = kotlin.collections.CollectionsKt.k0(r1)
            com.transsion.shorttv.bean.ShortTVItem r1 = (com.transsion.shorttv.bean.ShortTVItem) r1
            if (r1 == 0) goto L_0x00b9
            int r1 = r1.getEp()
            r10 = r1
            goto L_0x00ba
        L_0x00b9:
            r10 = r7
        L_0x00ba:
            java.lang.Object r1 = kotlin.collections.CollectionsKt.k0(r21)
            com.transsion.shorttv.bean.ShortTVItem r1 = (com.transsion.shorttv.bean.ShortTVItem) r1
            if (r1 == 0) goto L_0x00c8
            int r1 = r1.getEp()
            r11 = r1
            goto L_0x00c9
        L_0x00c8:
            r11 = r7
        L_0x00c9:
            androidx.lifecycle.b0 r1 = r0.f65910x
            java.lang.Object r1 = r1.f()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L_0x00d9
            boolean r1 = r1.booleanValue()
            r12 = r1
            goto L_0x00da
        L_0x00d9:
            r12 = r7
        L_0x00da:
            androidx.lifecycle.b0 r1 = r0.f65909w
            java.lang.Object r1 = r1.f()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "putEpisodeMap isNeedPlayCurEp"
            r2.append(r3)
            r2.append(r12)
            java.lang.String r3 = ",playingEp: "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = " "
            r2.append(r1)
            java.lang.String r3 = r2.toString()
            r5 = 4
            r6 = 0
            java.lang.String r2 = "ShortTvViewModel"
            r4 = 0
            r1 = r8
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            java.util.Iterator r1 = r21.iterator()
        L_0x010b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x015c
            java.lang.Object r2 = r1.next()
            com.transsion.shorttv.bean.ShortTVItem r2 = (com.transsion.shorttv.bean.ShortTVItem) r2
            if (r12 == 0) goto L_0x010b
            int r3 = r2.getEp()
            androidx.lifecycle.b0 r4 = r0.f65909w
            java.lang.Object r4 = r4.f()
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 != 0) goto L_0x0128
            goto L_0x010b
        L_0x0128:
            int r4 = r4.intValue()
            if (r3 != r4) goto L_0x010b
            lg.a$a r13 = lg.a.f27369a
            int r1 = r2.getEp()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "AudioTrack change----play  ep:"
            r3.append(r4)
            r3.append(r1)
            java.lang.String r15 = r3.toString()
            r17 = 4
            r18 = 0
            java.lang.String r14 = "ShortTvViewModel"
            r16 = 0
            lg.a.C0299a.f(r13, r14, r15, r16, r17, r18)
            androidx.lifecycle.b0 r1 = r0.f65910x
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r1.q(r3)
            androidx.lifecycle.b0 r1 = r0.f65911y
            r1.q(r2)
        L_0x015c:
            if (r10 <= r11) goto L_0x0166
            r1 = r21
            java.util.Collection r1 = (java.util.Collection) r1
            r9.addAll(r7, r1)
            goto L_0x016d
        L_0x0166:
            r1 = r21
            java.util.Collection r1 = (java.util.Collection) r1
            r9.addAll(r1)
        L_0x016d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.viewmodel.ShortTvViewModel.X0(java.lang.String, java.util.List):void");
    }

    /* access modifiers changed from: private */
    public final ShortTvFavoriteDao b0() {
        return (ShortTvFavoriteDao) this.O.getValue();
    }

    /* access modifiers changed from: private */
    public final void c1(OperatingResp operatingResp) {
        Integer num;
        List<OperateItem> items = operatingResp.getItems();
        if (items != null && (!items.isEmpty())) {
            a.C0299a aVar = lg.a.f27369a;
            List<BannerData> banners = operatingResp.getBanners();
            if (banners != null) {
                num = Integer.valueOf(banners.size());
            } else {
                num = null;
            }
            a.C0299a.v(aVar, "ShortTvViewModel", "Cache--保存运营位缓存 banner:" + num, false, 4, (Object) null);
            R(operatingResp);
            h.f65860a.d().putString("short_tv_operating_data", new Gson().toJson((Object) operatingResp));
        }
    }

    /* access modifiers changed from: private */
    public static final d h1(ShortTvViewModel shortTvViewModel) {
        rs.a aVar = shortTvViewModel.Q;
        if (aVar != null) {
            return aVar.b();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final e i1(ShortTvViewModel shortTvViewModel) {
        rs.a aVar = shortTvViewModel.Q;
        if (aVar == null) {
            return null;
        }
        aVar.j();
        return null;
    }

    /* access modifiers changed from: private */
    public static final f j1(ShortTvViewModel shortTvViewModel) {
        rs.a aVar = shortTvViewModel.Q;
        if (aVar != null) {
            return aVar.e();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final ps.a k0() {
        return (ps.a) this.N.getValue();
    }

    /* access modifiers changed from: private */
    public static final g k1(ShortTvViewModel shortTvViewModel) {
        rs.a aVar = shortTvViewModel.Q;
        if (aVar != null) {
            return aVar.f();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final qs.h l1(ShortTvViewModel shortTvViewModel) {
        rs.a aVar = shortTvViewModel.Q;
        if (aVar != null) {
            return aVar.a();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final qs.i m1(ShortTvViewModel shortTvViewModel) {
        rs.a aVar = shortTvViewModel.Q;
        if (aVar != null) {
            return aVar.l();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final k n1(ShortTvViewModel shortTvViewModel) {
        rs.a aVar = shortTvViewModel.Q;
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final qs.a o1(ShortTvViewModel shortTvViewModel) {
        rs.a aVar = shortTvViewModel.Q;
        if (aVar != null) {
            return aVar.i();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final l p1(ShortTvViewModel shortTvViewModel) {
        rs.a aVar = shortTvViewModel.Q;
        if (aVar != null) {
            return aVar.c();
        }
        return null;
    }

    public static /* synthetic */ void q0(ShortTvViewModel shortTvViewModel, String str, int i11, boolean z10, String str2, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            str2 = null;
        }
        shortTvViewModel.p0(str, i11, z10, str2);
    }

    /* access modifiers changed from: private */
    public final void r1(String str, ShortTVFavInfo shortTVFavInfo) {
        if (shortTVFavInfo != null) {
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvViewModel$updateFavorite$1(this, shortTVFavInfo, str, (Continuation<? super ShortTvViewModel$updateFavorite$1>) null), 3, (Object) null);
        }
    }

    public final qs.h A0() {
        return (qs.h) this.V.getValue();
    }

    public final qs.i B0() {
        return (qs.i) this.Z.getValue();
    }

    public final k C0() {
        return (k) this.f65883X.getValue();
    }

    public final qs.a D0() {
        return (qs.a) this.U.getValue();
    }

    public final l E0() {
        return (l) this.W.getValue();
    }

    public final LiveData F0() {
        return this.f65904r;
    }

    public final LiveData G0() {
        return this.I;
    }

    public final LiveData H0() {
        return this.f65894h;
    }

    public final LiveData J0() {
        return this.M;
    }

    public final void K(int i11, long j11) {
        if (i11 > 0 && !this.B.contains(Integer.valueOf(i11))) {
            this.A.put(Integer.valueOf(i11), Long.valueOf(j11));
        }
    }

    public final b0 K0() {
        return this.f65891e;
    }

    public final void L(int i11) {
        this.B.remove(Integer.valueOf(i11));
    }

    public final void M(String str) {
        Intrinsics.h(str, "subjectId");
        Set keySet = this.f65889c0.keySet();
        Intrinsics.g(keySet, "<get-keys>(...)");
        ArrayList<String> arrayList = new ArrayList<>();
        for (Object next : keySet) {
            String str2 = (String) next;
            Intrinsics.e(str2);
            if (StringsKt.W(str2, str, false, 2, (Object) null)) {
                arrayList.add(next);
            }
        }
        for (String remove : arrayList) {
            this.f65889c0.remove(remove);
        }
    }

    public final void N() {
        this.F.q((Object) null);
    }

    public final boolean N0() {
        return this.f65897k;
    }

    public final void O() {
        this.J.q((Object) null);
    }

    public final boolean O0() {
        return this.f65896j;
    }

    public final void P(Subject subject) {
        ShortTVFavInfo shortTVFavInfo;
        String subjectId;
        if (subject != null && (shortTVFavInfo = subject.getShortTVFavInfo()) != null && (subjectId = subject.getSubjectId()) != null) {
            boolean hasFavorite = shortTVFavInfo.getHasFavorite();
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvViewModel$favorite$1(this, subject, subjectId, hasFavorite, shortTVFavInfo, (Continuation<? super ShortTvViewModel$favorite$1>) null), 3, (Object) null);
        }
    }

    public final void P0(Context context) {
        Intrinsics.h(context, "context");
        a.C0299a.r(lg.a.f27369a, "ShortTvViewModel", new String[]{"Cache---开始处理缓存"}, false, 4, (Object) null);
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new ShortTvViewModel$loadCache$1(this, context, (Continuation<? super ShortTvViewModel$loadCache$1>) null), 2, (Object) null);
    }

    public final void Q0(Set set) {
        Subject subject;
        Set<Integer> adUnlockedEps;
        Intrinsics.h(set, "eps");
        if (!set.isEmpty() && (subject = (Subject) this.f65893g.f()) != null && (adUnlockedEps = subject.getAdUnlockedEps()) != null) {
            adUnlockedEps.addAll(set);
        }
    }

    public final void R0(int i11) {
        Subject subject = (Subject) this.f65893g.f();
        if (subject != null) {
            subject.setPaid(i11);
        }
    }

    public final int S(int i11, ShortTvInnerPlayBean shortTvInnerPlayBean, Subject subject, int i12, boolean z10) {
        Integer num;
        int i13;
        int ep2;
        lr.c cVar = lr.c.f75639a;
        boolean b11 = cVar.b().b();
        if (i11 < 0) {
            Trailer trailer = null;
            if (shortTvInnerPlayBean == null || ((ep2 = shortTvInnerPlayBean.getEp()) == 0 && !b11)) {
                num = null;
            } else {
                num = Integer.valueOf(ep2);
            }
            if (num != null) {
                i13 = num.intValue();
            } else {
                if (subject != null) {
                    trailer = subject.getTrailer();
                }
                if (trailer == null || !cVar.b().b()) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
            }
            if (i12 < 0) {
                return i13;
            }
            if (!z10 || num == null || num.intValue() == i12) {
                return i12;
            }
            return i13;
        } else if (i11 != 0 || b11) {
            return i11;
        } else {
            return 1;
        }
    }

    public final void S0() {
        this.f65898l.q(Unit.f74408a);
    }

    public final void T(String str, int i11) {
        Intrinsics.h(str, "subjectId");
        HashMap hashMap = this.f65885a0;
        hashMap.remove(str + i11);
        M(str);
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new ShortTvViewModel$forceRefreshSubjectInfo$1(this, str, (Continuation<? super ShortTvViewModel$forceRefreshSubjectInfo$1>) null), 2, (Object) null);
    }

    public final void T0() {
        this.f65912z.q(this.f65909w.f());
    }

    public final void U0(String str, int i11, lo.f fVar) {
        List<ShortTVItem> list;
        List<Video> addressList;
        Object obj;
        int i12;
        Map a11;
        String str2 = str;
        lo.f fVar2 = fVar;
        Intrinsics.h(str2, "subjectId");
        b0 b0Var = (b0) this.f65908v.get(str2);
        if (b0Var != null && (list = (List) b0Var.f()) != null) {
            for (ShortTVItem shortTVItem : list) {
                boolean z10 = false;
                int i13 = h.f65860a.d().getInt("k_short_tv_resolution", 0);
                Media video = shortTVItem.getVideo();
                if (!(video == null || (addressList = video.getAddressList()) == null)) {
                    Iterator it = addressList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (Intrinsics.c(((Video) obj).getResolution(), String.valueOf(i13))) {
                            break;
                        }
                    }
                    Video video2 = (Video) obj;
                    if (video2 != null) {
                        if (!(fVar2 == null || (a11 = fVar.a()) == null)) {
                            z10 = a11.containsKey(video2.getUrl());
                        }
                        if (!z10) {
                            int ep2 = (shortTVItem.getEp() - i11) + 1;
                            int ep3 = shortTVItem.getEp();
                            if (ep2 > 0) {
                                i12 = (ep3 - i11) + 1;
                            } else {
                                i12 = ep3 + i11;
                            }
                            int i14 = i12;
                            if (fVar2 != null) {
                                String url = video2.getUrl();
                                String url2 = video2.getUrl();
                                if (url2 == null) {
                                    url2 = "";
                                }
                                fVar2.addDataSource(new ao.e(url, url2, i14, (PlayMimeType) null, (MediaItem) null, 24, (DefaultConstructorMarker) null));
                            }
                        }
                    }
                }
            }
        }
    }

    public final b0 V() {
        return this.f65911y;
    }

    public final long W(int i11) {
        Long l11 = (Long) this.A.get(Integer.valueOf(i11));
        if (l11 != null) {
            return l11.longValue();
        }
        return 0;
    }

    public final void W0(String str, int i11, lo.f fVar) {
        String subjectId;
        b0 b0Var;
        List<ShortTVItem> list;
        List<Video> addressList;
        Object obj;
        boolean z10;
        int i12;
        Map a11;
        Intrinsics.h(str, "resolution");
        Subject subject = (Subject) this.f65894h.f();
        if (subject != null && (subjectId = subject.getSubjectId()) != null && (b0Var = (b0) this.f65908v.get(subjectId)) != null && (list = (List) b0Var.f()) != null) {
            for (ShortTVItem shortTVItem : list) {
                Media video = shortTVItem.getVideo();
                if (!(video == null || (addressList = video.getAddressList()) == null)) {
                    Iterator it = addressList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (Intrinsics.c(((Video) obj).getResolution(), str)) {
                            break;
                        }
                    }
                    Video video2 = (Video) obj;
                    if (video2 != null) {
                        if (fVar == null || (a11 = fVar.a()) == null) {
                            z10 = false;
                        } else {
                            z10 = a11.containsKey(video2.getUrl());
                        }
                        if (!z10) {
                            int ep2 = (shortTVItem.getEp() - i11) + 1;
                            int ep3 = shortTVItem.getEp();
                            if (ep2 > 0) {
                                i12 = (ep3 - i11) + 1;
                            } else {
                                i12 = ep3 + i11;
                            }
                            int i13 = i12;
                            if (fVar != null) {
                                String url = video2.getUrl();
                                String url2 = video2.getUrl();
                                if (url2 == null) {
                                    url2 = "";
                                }
                                fVar.addDataSource(new ao.e(url, url2, i13, (PlayMimeType) null, (MediaItem) null, 24, (DefaultConstructorMarker) null));
                            }
                        }
                    }
                }
            }
        }
    }

    public final b0 X() {
        return this.f65910x;
    }

    public final String Y() {
        return this.f65895i;
    }

    public final void Y0() {
        t1 t1Var = this.f65887b0;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f65887b0 = null;
        this.f65896j = true;
        this.f65895i = null;
        this.f65897k = false;
        this.f65886b.set(false);
        this.f65888c.set(false);
        this.f65893g.q((Object) null);
        this.f65901o.q((Object) null);
        this.f65903q.q((Object) null);
        this.f65905s.q((Object) null);
        b0 b0Var = this.D;
        Boolean bool = Boolean.FALSE;
        b0Var.q(bool);
        this.F.q((Object) null);
        this.H.q(bool);
        this.J.q((Object) null);
        this.L.q(bool);
        this.C.q(bool);
        this.f65910x.q(bool);
        this.f65907u.clear();
        this.f65908v.clear();
        this.f65885a0.clear();
        this.f65889c0.clear();
        this.A.clear();
        this.B.clear();
    }

    public final LiveData Z() {
        return this.f65902p;
    }

    public final void Z0(int i11) {
        this.A.remove(Integer.valueOf(i11));
        this.B.add(Integer.valueOf(i11));
    }

    public final b0 a0() {
        String subjectId;
        Subject subject = (Subject) this.f65894h.f();
        if (subject == null || (subjectId = subject.getSubjectId()) == null) {
            return null;
        }
        return (b0) this.f65908v.get(subjectId);
    }

    public final void a1(String str) {
        Set<Integer> set;
        Set<Integer> adUnlockedEps;
        Intrinsics.h(str, "subjectId");
        a.C0299a aVar = lg.a.f27369a;
        Subject subject = (Subject) this.f65894h.f();
        if (subject != null) {
            set = subject.getAdUnlockedEps();
        } else {
            set = null;
        }
        a.C0299a.r(aVar, "ShortTvViewModel", new String[]{"will saveAdUnlockedEps, eps: " + set}, false, 4, (Object) null);
        Subject subject2 = (Subject) this.f65894h.f();
        if (subject2 != null && (adUnlockedEps = subject2.getAdUnlockedEps()) != null && !adUnlockedEps.isEmpty()) {
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvViewModel$saveAdUnlockedEps$1(str, adUnlockedEps, this, (Continuation<? super ShortTvViewModel$saveAdUnlockedEps$1>) null), 3, (Object) null);
        }
    }

    public final void b1(Subject subject, ShortTVItem shortTVItem, long j11) {
        if (subject != null && shortTVItem != null && !b.f77580a.c(subject, shortTVItem)) {
            t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new ShortTvViewModel$saveHistory$1(this, subject, shortTVItem, j11, (Continuation<? super ShortTvViewModel$saveHistory$1>) null), 2, (Object) null);
        }
    }

    public final b0 c0() {
        return this.f65892f;
    }

    public final LiveData d0() {
        return this.E;
    }

    public final void d1(int i11) {
        List list = (List) this.f65904r.f();
        if (list == null) {
            list = CollectionsKt.l();
        }
        Iterator it = list.iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                i12 = -1;
                break;
            }
            js.k kVar = (js.k) it.next();
            if ((kVar instanceof js.e) && ((js.e) kVar).c() == i11) {
                break;
            }
            i12++;
        }
        if (i12 < 0) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "ShortTvViewModel", "scrollToEp：" + i11 + " 当前不存在该集", false, 4, (Object) null);
            return;
        }
        Integer num = (Integer) this.f65909w.f();
        if (num == null || i11 != num.intValue()) {
            this.f65909w.q(Integer.valueOf(i11));
        }
    }

    public final LiveData e0() {
        return this.G;
    }

    public final void e1(boolean z10) {
        this.f65897k = z10;
    }

    public final LiveData f0() {
        return this.K;
    }

    public final void f1(String str) {
        this.f65895i = str;
    }

    public final b0 g0() {
        return this.f65912z;
    }

    public final void g1(boolean z10) {
        this.f65896j = z10;
    }

    public final void h0(int i11) {
        if (!m.f34545a.e()) {
            this.f65890d.q((Object) null);
            return;
        }
        h.f65860a.d().getString("key_short_tv_operation_version", "");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvViewModel$getOperatingList$1(this, i11, (Continuation<? super ShortTvViewModel$getOperatingList$1>) null), 3, (Object) null);
    }

    public final b0 i0() {
        return this.f65890d;
    }

    public final b0 j0() {
        return this.f65909w;
    }

    public final b0 l0() {
        return this.f65900n;
    }

    public final LiveData m0() {
        return this.f65899m;
    }

    public final void n0(String str) {
        Intrinsics.h(str, "subjectId");
        if (str.length() != 0) {
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvViewModel$getShortTVDubInfo$1(this, str, (Continuation<? super ShortTvViewModel$getShortTVDubInfo$1>) null), 3, (Object) null);
        }
    }

    public final void o0() {
        q0(this, "1", 8, false, (String) null, 8, (Object) null);
    }

    public final void p0(String str, int i11, boolean z10, String str2) {
        Intrinsics.h(str, "nextPage");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvViewModel$getShortTVFavoriteList$1(this, str, i11, z10, str2, (Continuation<? super ShortTvViewModel$getShortTVFavoriteList$1>) null), 3, (Object) null);
    }

    public final void q1(boolean z10) {
        this.H.q(Boolean.valueOf(z10));
    }

    public final void r0(String str, int i11, boolean z10) {
        Intrinsics.h(str, "nextPage");
        ImmVideoRequestEntity immVideoRequestEntity = new ImmVideoRequestEntity();
        immVideoRequestEntity.setPage(str);
        immVideoRequestEntity.setPerPage(i11);
        immVideoRequestEntity.setSessionId(yg.b.f27678a.h());
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvViewModel$getShortTVTrending$1(immVideoRequestEntity, this, z10, (Continuation<? super ShortTvViewModel$getShortTVTrending$1>) null), 3, (Object) null);
    }

    public final d s0() {
        return (d) this.R.getValue();
    }

    public final void s1(Subject subject, js.e eVar, long j11) {
        String str;
        int i11;
        String str2;
        String str3;
        String str4;
        String str5;
        Media video;
        Video videoAddress;
        if (subject == null || eVar == null) {
            return;
        }
        String e11 = eVar.e();
        ShortTVItem d11 = eVar.d();
        if (d11 == null || (str = d11.getId()) == null) {
            str = "";
        }
        String str6 = str;
        int c11 = eVar.c();
        ShortTVItem d12 = eVar.d();
        if (d12 != null) {
            i11 = d12.getSe();
        } else {
            i11 = 1;
        }
        int i12 = i11;
        int totalEpisode = subject.getTotalEpisode();
        String title = subject.getTitle();
        String description = subject.getDescription();
        Cover cover = subject.getCover();
        if (cover != null) {
            str2 = cover.getUrl();
        } else {
            str2 = null;
        }
        Cover cover2 = subject.getCover();
        if (cover2 != null) {
            str3 = cover2.getThumbnail();
        } else {
            str3 = null;
        }
        ShortTVItem d13 = eVar.d();
        if (d13 != null) {
            str4 = d13.getVideoId();
        } else {
            str4 = null;
        }
        ShortTVItem d14 = eVar.d();
        if (d14 == null || (video = d14.getVideo()) == null || (videoAddress = video.getVideoAddress()) == null) {
            str5 = null;
        } else {
            str5 = videoAddress.getUrl();
        }
        long j12 = j11;
        ShortTvInnerPlayBean shortTvInnerPlayBean = r0;
        ShortTvInnerPlayBean shortTvInnerPlayBean2 = new ShortTvInnerPlayBean(e11, str6, c11, i12, totalEpisode, j12, title, description, str2, str3, str4, str5, System.currentTimeMillis(), (String) null, 8192, (DefaultConstructorMarker) null);
        a.C0299a aVar = lg.a.f27369a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("updateLiveHistory:");
        ShortTvInnerPlayBean shortTvInnerPlayBean3 = shortTvInnerPlayBean;
        sb2.append(shortTvInnerPlayBean3);
        a.C0299a.f(aVar, "ShortTvViewModel", sb2.toString(), false, 4, (Object) null);
        this.J.q(shortTvInnerPlayBean3);
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new ShortTvViewModel$updateLiveHistory$1(this, subject, eVar, j12, (Continuation<? super ShortTvViewModel$updateLiveHistory$1>) null), 2, (Object) null);
    }

    public final LiveData t0() {
        return this.f65906t;
    }

    public final ConcurrentHashMap u0() {
        return this.f65908v;
    }

    public final void v0(String str, Subject subject, int i11, boolean z10) {
        String str2;
        String str3 = str;
        Integer num = (Integer) this.f65885a0.get(str3 + i11);
        if (num != null && num.intValue() == 2) {
            a.C0299a.f(lg.a.f27369a, "ShortTvViewModel", "getShortTvEpisodes 已经显示全部数据", false, 4, (Object) null);
            return;
        }
        t1 t1Var = this.f65887b0;
        if (t1Var == null || !t1Var.isActive()) {
            if (str3 == null) {
                if (subject != null) {
                    str3 = subject.getSubjectId();
                } else {
                    str3 = null;
                }
                if (str3 == null) {
                    return;
                }
            }
            String str4 = str3;
            Subject subject2 = (Subject) this.f65893g.f();
            if (subject2 != null) {
                str2 = subject2.getSubjectId();
            } else {
                str2 = null;
            }
            this.f65887b0 = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvViewModel$getShortTvEpisodes$1(num, this, str4, str2, subject, i11, z10, (Continuation<? super ShortTvViewModel$getShortTvEpisodes$1>) null), 3, (Object) null);
        }
    }

    public final void w0(String str, int i11) {
        js.k kVar;
        Intrinsics.h(str, "subjectId");
        int i12 = i11 - 1;
        int i13 = ((i12 / 20) * 20) + 1;
        Integer num = (Integer) this.f65889c0.get(str + i11);
        if (num != null && num.intValue() == 0) {
            a.C0299a.f(lg.a.f27369a, "ShortTvViewModel", "getShortTvEpisodes start：" + i13 + " data not null", false, 4, (Object) null);
            List list = (List) this.f65904r.f();
            Subject subject = null;
            if (list != null) {
                kVar = (js.k) CollectionsKt.l0(list, i12);
            } else {
                kVar = null;
            }
            if (kVar instanceof js.e) {
                b bVar = b.f77580a;
                LiveData liveData = this.f65894h;
                if (liveData != null) {
                    subject = (Subject) liveData.f();
                }
                js.e eVar = (js.e) kVar;
                if (!bVar.c(subject, eVar.d()) && js.l.b(eVar)) {
                    t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvViewModel$getShortTvEpisodesInfo$1(i13, i11, this, str, (Continuation<? super ShortTvViewModel$getShortTvEpisodesInfo$1>) null), 3, (Object) null);
                }
            }
        } else if (num != null && num.intValue() == 1) {
            a.C0299a.f(lg.a.f27369a, "ShortTvViewModel", "getShortTvEpisodes start：" + i13 + "  loading", false, 4, (Object) null);
        } else {
            this.f65889c0.put(str + i11, 1);
            t1 unused2 = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvViewModel$getShortTvEpisodesInfo$2(i13, this, str, i11, (Continuation<? super ShortTvViewModel$getShortTvEpisodesInfo$2>) null), 3, (Object) null);
        }
    }

    public final e x0() {
        android.support.v4.media.session.c.a(this.Y.getValue());
        return null;
    }

    public final f y0() {
        return (f) this.T.getValue();
    }

    public final g z0() {
        return (g) this.S.getValue();
    }
}
