/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import android.content.Context;
import android.os.Parcelable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.google.gson.Gson;
import com.tencent.mmkv.MMKV;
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
import com.transsion.shorttv.bean.Video;
import com.transsion.shorttv.constants.BannerType;
import com.transsion.shorttv.db.ShortTvAdUnlockDao;
import com.transsion.shorttv.db.ShortTvDatabase;
import com.transsion.shorttv.db.ShortTvDatabase$b;
import com.transsion.shorttv.db.ShortTvFavoriteDao;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$a;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$favorite$1;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$forceRefreshSubjectInfo$1;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getOperatingList$1;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTVDubInfo$1;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTVFavoriteList$1;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTVTrending$1;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTvEpisodes$1;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTvEpisodesInfo$1;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTvEpisodesInfo$2;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getTrailerItem$2;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$loadCache$1;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$saveAdUnlockedEps$1;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$saveHistory$1;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$updateFavorite$1;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$updateLiveHistory$1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import js.e;
import js.k;
import js.l;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;
import lg.a$a;
import lr.b;
import lr.c;
import nh.m;
import qs.d;
import qs.f;
import qs.g;
import qs.h;
import rs.a;

public final class ShortTvViewModel
extends t0 {
    public static final ShortTvViewModel$a d0;
    private final HashMap A;
    private final Set B;
    private final b0 C;
    private final b0 D;
    private final LiveData E;
    private final b0 F;
    private final LiveData G;
    private final b0 H;
    private final LiveData I;
    private final b0 J;
    private final LiveData K;
    private final b0 L;
    private LiveData M;
    private final Lazy N;
    private final Lazy O;
    private final Lazy P;
    private final a Q;
    private final Lazy R;
    private final Lazy S;
    private final Lazy T;
    private final Lazy U;
    private final Lazy V;
    private final Lazy W;
    private final Lazy X;
    private final Lazy Y;
    private final Lazy Z;
    private final os.a a;
    private final HashMap a0;
    private AtomicBoolean b;
    private t1 b0;
    private AtomicBoolean c;
    private final HashMap c0;
    private final b0 d;
    private final b0 e;
    private final b0 f;
    private final b0 g;
    private final LiveData h;
    private String i;
    private boolean j;
    private volatile boolean k;
    private final b0 l;
    private final LiveData m;
    private final b0 n;
    private final b0 o;
    private final LiveData p;
    private final b0 q;
    private final LiveData r;
    private final b0 s;
    private final LiveData t;
    private List u;
    private ConcurrentHashMap v;
    private final b0 w;
    private final b0 x;
    private final b0 y;
    private final b0 z;

    static {
        ShortTvViewModel$a shortTvViewModel$a;
        d0 = shortTvViewModel$a = new ShortTvViewModel$a(null);
    }

    public ShortTvViewModel() {
        HashMap hashMap = (os.a)zg.c.e.a().h(os.a.class);
        this.a = hashMap;
        hashMap = new HashMap(false);
        this.b = hashMap;
        hashMap = new HashMap(false);
        this.c = hashMap;
        hashMap = new HashMap();
        this.d = hashMap;
        hashMap = new HashMap();
        this.e = hashMap;
        hashMap = new HashMap();
        this.f = hashMap;
        hashMap = new HashMap();
        this.g = hashMap;
        this.h = hashMap;
        hashMap = new HashMap();
        this.l = hashMap;
        this.m = hashMap;
        hashMap = new HashMap();
        this.n = hashMap;
        hashMap = new HashMap();
        this.o = hashMap;
        this.p = hashMap;
        hashMap = new HashMap();
        this.q = hashMap;
        this.r = hashMap;
        hashMap = new HashMap();
        this.s = hashMap;
        this.t = hashMap;
        hashMap = new HashMap();
        this.u = hashMap;
        this.v = hashMap;
        hashMap = new HashMap();
        this.w = hashMap;
        hashMap = new HashMap();
        this.x = hashMap;
        hashMap = new HashMap();
        this.y = hashMap;
        hashMap = new HashMap();
        this.z = hashMap;
        hashMap = new HashMap();
        this.A = hashMap;
        super();
        this.B = hashMap;
        hashMap = new HashMap();
        this.C = hashMap;
        hashMap = new HashMap();
        this.D = hashMap;
        this.E = hashMap;
        hashMap = new HashMap();
        this.F = hashMap;
        this.G = hashMap;
        hashMap = new HashMap();
        this.H = hashMap;
        this.I = hashMap;
        hashMap = new HashMap();
        this.J = hashMap;
        this.K = hashMap;
        hashMap = new HashMap();
        this.L = hashMap;
        this.M = hashMap;
        hashMap = new HashMap();
        hashMap = LazyKt.b((Function0)((Object)hashMap));
        this.N = hashMap;
        hashMap = new HashMap(this);
        hashMap = LazyKt.b((Function0)((Object)hashMap));
        this.O = hashMap;
        hashMap = new HashMap(this);
        hashMap = LazyKt.b((Function0)((Object)hashMap));
        this.P = hashMap;
        hashMap = lr.c.a.c();
        this.Q = hashMap;
        hashMap = new HashMap(this);
        hashMap = LazyKt.b((Function0)((Object)hashMap));
        this.R = hashMap;
        hashMap = new HashMap(this);
        hashMap = LazyKt.b((Function0)((Object)hashMap));
        this.S = hashMap;
        hashMap = new HashMap(this);
        hashMap = LazyKt.b((Function0)((Object)hashMap));
        this.T = hashMap;
        hashMap = new HashMap(this);
        hashMap = LazyKt.b((Function0)((Object)hashMap));
        this.U = hashMap;
        hashMap = new HashMap(this);
        hashMap = LazyKt.b((Function0)((Object)hashMap));
        this.V = hashMap;
        hashMap = new HashMap(this);
        hashMap = LazyKt.b((Function0)((Object)hashMap));
        this.W = hashMap;
        hashMap = new HashMap(this);
        hashMap = LazyKt.b((Function0)((Object)hashMap));
        this.X = hashMap;
        hashMap = new HashMap(this);
        hashMap = LazyKt.b((Function0)((Object)hashMap));
        this.Y = hashMap;
        hashMap = new HashMap(this);
        hashMap = LazyKt.b((Function0)((Object)hashMap));
        this.Z = hashMap;
        this.a0 = hashMap = new HashMap();
        this.c0 = hashMap = new HashMap();
    }

    public static final /* synthetic */ b0 A(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.s;
    }

    public static final /* synthetic */ b0 B(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.q;
    }

    public static final /* synthetic */ b0 C(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.g;
    }

    public static final /* synthetic */ b0 D(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.L;
    }

    public static final /* synthetic */ boolean E(ShortTvViewModel shortTvViewModel, List list2) {
        return shortTvViewModel.L0(list2);
    }

    public static final /* synthetic */ void F(ShortTvViewModel shortTvViewModel, OperatingResp operatingResp) {
        shortTvViewModel.M0(operatingResp);
    }

    public static final /* synthetic */ void G(ShortTvViewModel shortTvViewModel, String string2, List list2) {
        shortTvViewModel.X0(string2, list2);
    }

    public static final /* synthetic */ void H(ShortTvViewModel shortTvViewModel, OperatingResp operatingResp) {
        shortTvViewModel.c1(operatingResp);
    }

    public static final /* synthetic */ void I(ShortTvViewModel shortTvViewModel, String string2, ShortTVFavInfo shortTVFavInfo) {
        shortTvViewModel.r1(string2, shortTVFavInfo);
    }

    private final Object I0(String string2, Subject subject, Continuation continuation) {
        i0 i02 = y0.b();
        ShortTvViewModel$getTrailerItem$2 shortTvViewModel$getTrailerItem$2 = new ShortTvViewModel$getTrailerItem$2(subject, string2, null);
        return kotlinx.coroutines.i.g(i02, shortTvViewModel$getTrailerItem$2, continuation);
    }

    private static final ShortTvAdUnlockDao J(ShortTvViewModel object) {
        boolean bl;
        object = Result.Companion;
        object = ShortTvDatabase.p;
        Object object2 = Utils.a();
        Object object3 = "getApp(...)";
        Intrinsics.g(object2, (String)object3);
        object = ((ShortTvDatabase$b)object).b((Context)object2);
        object = ((ShortTvDatabase)object).j0();
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 != null) {
            object3 = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("adUnlockDao init failed: ");
            charSequence.append(object2);
            String string2 = charSequence.toString();
            int n8 = 4;
            charSequence = "ShortTvViewModel";
            a$a.l((a$a)object3, (String)charSequence, string2, false, n8, null);
        }
        if (bl = Result.isFailure-impl(object)) {
            object = null;
        }
        return (ShortTvAdUnlockDao)object;
    }

    private final boolean L0(List iterator) {
        int n8;
        Integer n9;
        List list2 = this.u;
        int n10 = list2.size();
        Object object = this.u;
        int n11 = CollectionsKt.v((Iterable)object, 10);
        List<Object> list3 = new List<Object>(n11);
        object = object.iterator();
        while ((n11 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            n11 = ((ShortTVItem)object.next()).getEp();
            n9 = n11;
            list3.add(n9);
        }
        object = CollectionsKt.V0(list3);
        if (iterator != null) {
            boolean bl;
            iterator = (Iterable)((Object)iterator);
            list3 = new List<Object>();
            iterator = iterator.iterator();
            while ((n11 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                Integer n12 = n9 = iterator.next();
                n12 = ((ShortTVItem)((Object)n9)).getEp();
                boolean bl2 = object.contains(n12);
                if (bl2) continue;
                list3.add(n9);
            }
            iterator = list3.iterator();
            while (bl = iterator.hasNext()) {
                object = (ShortTVItem)iterator.next();
                list3 = this.u;
                list3.add(object);
            }
        }
        if ((n8 = (iterator = this.u).size()) > n10) {
            n8 = 1;
        } else {
            n8 = 0;
            iterator = null;
        }
        return n8;
    }

    private final void M0(OperatingResp operatingResp) {
        Object object;
        if (operatingResp != null && (object = operatingResp.getItems()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                Object object2;
                Object object3;
                boolean bl2;
                Parcelable parcelable = (OperateItem)object.next();
                Iterator iterator = operatingResp.getOps();
                ((OperateItem)parcelable).setOps((String)((Object)iterator));
                iterator = ((OperateItem)parcelable).getBanner();
                if (iterator != null && (iterator = ((BannerBean)((Object)iterator)).getBanners()) != null) {
                    iterator = ((Iterable)((Object)iterator)).iterator();
                    while (bl2 = iterator.hasNext()) {
                        object3 = (BannerData)iterator.next();
                        if (object3 == null) continue;
                        object2 = operatingResp.getOps();
                        ((BannerData)object3).setOps((String)object2);
                    }
                }
                if ((iterator = ((OperateItem)parcelable).getSubjects()) != null) {
                    iterator = ((Iterable)((Object)iterator)).iterator();
                    while (bl2 = iterator.hasNext()) {
                        object3 = (AppointSubject)iterator.next();
                        object2 = operatingResp.getOps();
                        ((Subject)object3).setOps((String)object2);
                    }
                }
                if ((iterator = ((OperateItem)parcelable).getCustomData()) != null && (iterator = ((CustomData)((Object)iterator)).getItems()) != null) {
                    iterator = ((Iterable)((Object)iterator)).iterator();
                    while (bl2 = iterator.hasNext()) {
                        object3 = (BannerData)iterator.next();
                        object2 = operatingResp.getOps();
                        ((BannerData)object3).setOps((String)object2);
                    }
                }
                if ((iterator = ((OperateItem)parcelable).getRankings()) != null) {
                    iterator = ((Iterable)((Object)iterator)).iterator();
                    while (bl2 = iterator.hasNext()) {
                        object3 = (Subject)iterator.next();
                        object2 = operatingResp.getOps();
                        ((Subject)object3).setOps((String)object2);
                    }
                }
                if ((iterator = ((OperateItem)parcelable).getRankingListData()) != null && (iterator = ((RankingListData)((Object)iterator)).getItems()) != null) {
                    iterator = ((Iterable)((Object)iterator)).iterator();
                    while (bl2 = iterator.hasNext()) {
                        boolean bl3;
                        object3 = (RankingListItem)iterator.next();
                        object2 = operatingResp.getOps();
                        ((RankingListItem)object3).setOps((String)object2);
                        if ((object3 = ((RankingListItem)object3).getSubjects()) == null) continue;
                        object3 = ((Iterable)object3).iterator();
                        while (bl3 = object3.hasNext()) {
                            object2 = (Subject)object3.next();
                            String string2 = operatingResp.getOps();
                            ((Subject)object2).setOps(string2);
                        }
                    }
                }
                if ((parcelable = ((OperateItem)parcelable).getPlayListData()) == null) continue;
                iterator = operatingResp.getOps();
                ((PlayListItem)parcelable).setOps((String)((Object)iterator));
            }
        }
    }

    private static final ShortTvFavoriteDao Q(ShortTvViewModel object) {
        boolean bl;
        object = Result.Companion;
        object = ShortTvDatabase.p;
        Object object2 = Utils.a();
        Object object3 = "getApp(...)";
        Intrinsics.g(object2, (String)object3);
        object = ((ShortTvDatabase$b)object).b((Context)object2);
        object = ((ShortTvDatabase)object).k0();
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 != null) {
            object3 = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("favoriteDao init failed: ");
            charSequence.append(object2);
            String string2 = charSequence.toString();
            int n8 = 4;
            charSequence = "ShortTvViewModel";
            a$a.l((a$a)object3, (String)charSequence, string2, false, n8, null);
        }
        if (bl = Result.isFailure-impl(object)) {
            object = null;
        }
        return (ShortTvFavoriteDao)object;
    }

    private final void R(OperatingResp iterator) {
        if ((iterator = ((OperatingResp)((Object)iterator)).getItems()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                ArrayList arrayList;
                Parcelable parcelable = (OperateItem)iterator.next();
                Object object = ((OperateItem)parcelable).getType();
                boolean bl2 = Intrinsics.c(object, arrayList = ShortTvItemType.BANNER.getValue());
                if (!bl2) continue;
                object = ((OperateItem)parcelable).getBanner();
                if (object != null && (object = ((BannerBean)object).getBanners()) != null && (object = CollectionsKt.U0((Collection)object)) != null) {
                    boolean bl3;
                    object = (Iterable)object;
                    arrayList = new ArrayList();
                    object = object.iterator();
                    while (bl3 = object.hasNext()) {
                        BannerType bannerType;
                        int n8;
                        BannerType bannerType2;
                        int n9;
                        int n10;
                        Object t8 = object.next();
                        Object object2 = t8;
                        object2 = (BannerData)t8;
                        if (object2 != null && (n10 = ((BannerData)object2).getType()) == (n9 = (bannerType2 = BannerType.GUIDE).ordinal()) || object2 != null && (n8 = ((BannerData)object2).getType()) == (n10 = (bannerType = BannerType.AD).ordinal())) continue;
                        arrayList.add(t8);
                    }
                } else {
                    arrayList = null;
                }
                if ((parcelable = ((OperateItem)parcelable).getBanner()) == null) continue;
                ((BannerBean)parcelable).setBanners(arrayList);
            }
        }
    }

    private final ShortTvAdUnlockDao U() {
        return (ShortTvAdUnlockDao)this.P.getValue();
    }

    private static final ps.a V0() {
        ps.a a9 = new ps.a();
        return a9;
    }

    private final void X0(String string2, List list2) {
        int n8;
        Object object;
        int n9;
        Object object2;
        ShortTvViewModel shortTvViewModel = this;
        Object object3 = string2;
        a$a a$a = lg.a.a;
        List list3 = null;
        if (list2 != null && (object2 = (ShortTVItem)CollectionsKt.k0(list2)) != null) {
            n9 = ((ShortTVItem)object2).getEp();
            object2 = n9;
        } else {
            n9 = 0;
            object2 = null;
        }
        if (list2 != null && (object = (ShortTVItem)CollectionsKt.v0(list2)) != null) {
            n8 = ((ShortTVItem)object).getEp();
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("--------putEpisodeMap subjectId");
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append("----ep:");
        ((StringBuilder)object4).append(object2);
        ((StringBuilder)object4).append("-");
        ((StringBuilder)object4).append(object);
        object4 = ((StringBuilder)object4).toString();
        int n10 = 4;
        object = "ShortTvViewModel";
        int n11 = 0;
        object2 = a$a;
        a$a.f(a$a, (String)object, (String)object4, false, n10, null);
        object2 = list2;
        object2 = list2;
        if (object2 != null && (n9 = (int)(object2.isEmpty() ? 1 : 0)) == 0) {
            int n12;
            object2 = shortTvViewModel.v;
            n9 = ((ConcurrentHashMap)object2).contains(object3) ? 1 : 0;
            if (n9 != 0) {
                object2 = shortTvViewModel.v;
                object3 = (b0)((ConcurrentHashMap)object2).get(object3);
            } else {
                object2 = new b0();
                object = new ArrayList();
                ((b0)object2).q(object);
                object = shortTvViewModel.v;
                object.put(object3, object2);
                object3 = object2;
            }
            if (object3 != null) {
                object2 = ((LiveData)object3).f();
                list3 = object2;
                list3 = (List)object2;
            }
            if (list3 == null) {
                list3 = new List();
                if (object3 != null) {
                    ((b0)object3).q(list3);
                }
            }
            int n13 = object3 != null && (object3 = (List)((LiveData)object3).f()) != null && (object3 = (ShortTVItem)CollectionsKt.k0((List)object3)) != null ? (n12 = ((ShortTVItem)object3).getEp()) : 0;
            object3 = (ShortTVItem)CollectionsKt.k0(list2);
            int n14 = object3 != null ? (n12 = ((ShortTVItem)object3).getEp()) : 0;
            object3 = (Boolean)shortTvViewModel.x.f();
            int n15 = object3 != null ? (n12 = (int)(((Boolean)object3).booleanValue() ? 1 : 0)) : 0;
            object3 = shortTvViewModel.w.f();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("putEpisodeMap isNeedPlayCurEp");
            ((StringBuilder)object2).append(n15 != 0);
            ((StringBuilder)object2).append(",playingEp: ");
            ((StringBuilder)object2).append(object3);
            ((StringBuilder)object2).append(" ");
            object = ((StringBuilder)object2).toString();
            n11 = 4;
            n10 = 0;
            object2 = "ShortTvViewModel";
            int n16 = 0;
            object4 = null;
            object3 = a$a;
            a$a.f(a$a, (String)object2, (String)object, false, n11, null);
            object3 = list2.iterator();
            while ((n9 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                object2 = (ShortTVItem)object3.next();
                if (n15 == 0) continue;
                n8 = ((ShortTVItem)object2).getEp();
                object4 = (Integer)shortTvViewModel.w.f();
                if (object4 == null || n8 != (n16 = ((Integer)object4).intValue())) continue;
                a$a a$a2 = lg.a.a;
                n12 = ((ShortTVItem)object2).getEp();
                object = new StringBuilder();
                object4 = "AudioTrack change----play  ep:";
                ((StringBuilder)object).append((String)object4);
                ((StringBuilder)object).append(n12);
                String string3 = ((StringBuilder)object).toString();
                int n17 = 4;
                String string4 = "ShortTvViewModel";
                a$a.f(a$a2, string4, string3, false, n17, null);
                object3 = shortTvViewModel.x;
                object = Boolean.FALSE;
                ((b0)object3).q(object);
                object3 = shortTvViewModel.y;
                ((b0)object3).q(object2);
                break;
            }
            if (n13 > n14) {
                object3 = list2;
                object3 = list2;
                list3.addAll(0, object3);
            } else {
                object3 = list2;
                object3 = list2;
                list3.addAll(object3);
            }
        }
    }

    public static /* synthetic */ f b(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.j1(shortTvViewModel);
    }

    private final ShortTvFavoriteDao b0() {
        return (ShortTvFavoriteDao)this.O.getValue();
    }

    public static /* synthetic */ ShortTvFavoriteDao c(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.Q(shortTvViewModel);
    }

    private final void c1(OperatingResp object) {
        Object object2 = ((OperatingResp)object).getItems();
        if (object2 != null) {
            object2 = (Collection)object2;
            int n8 = object2.isEmpty();
            int n9 = 1;
            if ((n8 ^= n9) == n9) {
                a$a a$a = lg.a.a;
                object2 = ((OperatingResp)object).getBanners();
                if (object2 != null) {
                    n8 = object2.size();
                    object2 = n8;
                } else {
                    n8 = 0;
                    object2 = null;
                }
                CharSequence charSequence = new StringBuilder();
                charSequence.append("Cache--\u4fdd\u5b58\u8fd0\u8425\u4f4d\u7f13\u5b58 banner:");
                charSequence.append(object2);
                String string2 = charSequence.toString();
                int n10 = 4;
                String string3 = "ShortTvViewModel";
                a$a.v(a$a, string3, string2, false, n10, null);
                this.R((OperatingResp)object);
                object2 = new Gson();
                object = ((Gson)object2).toJson(object);
                object2 = com.transsion.shorttv.utils.h.a.d();
                charSequence = "short_tv_operating_data";
                ((MMKV)object2).putString((String)charSequence, (String)object);
            }
        }
    }

    public static /* synthetic */ h d(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.l1(shortTvViewModel);
    }

    public static /* synthetic */ qs.l e(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.p1(shortTvViewModel);
    }

    public static /* synthetic */ d f(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.h1(shortTvViewModel);
    }

    public static /* synthetic */ qs.e g(ShortTvViewModel shortTvViewModel) {
        ShortTvViewModel.i1(shortTvViewModel);
        return null;
    }

    public static /* synthetic */ qs.a h(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.o1(shortTvViewModel);
    }

    private static final d h1(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).Q;
        object = object != null ? object.b() : null;
        return object;
    }

    public static /* synthetic */ qs.k i(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.n1(shortTvViewModel);
    }

    private static final qs.e i1(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).Q;
        if (object != null) {
            object.j();
        }
        return null;
    }

    public static /* synthetic */ ps.a j() {
        return ShortTvViewModel.V0();
    }

    private static final f j1(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).Q;
        object = object != null ? object.e() : null;
        return object;
    }

    public static /* synthetic */ qs.i k(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.m1(shortTvViewModel);
    }

    private final ps.a k0() {
        return (ps.a)this.N.getValue();
    }

    private static final g k1(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).Q;
        object = object != null ? object.f() : null;
        return object;
    }

    public static /* synthetic */ g l(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.k1(shortTvViewModel);
    }

    private static final h l1(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).Q;
        object = object != null ? object.a() : null;
        return object;
    }

    public static /* synthetic */ ShortTvAdUnlockDao m(ShortTvViewModel shortTvViewModel) {
        return ShortTvViewModel.J(shortTvViewModel);
    }

    private static final qs.i m1(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).Q;
        object = object != null ? object.l() : null;
        return object;
    }

    public static final /* synthetic */ ShortTvAdUnlockDao n(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.U();
    }

    private static final qs.k n1(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).Q;
        object = object != null ? object.d() : null;
        return object;
    }

    public static final /* synthetic */ HashMap o(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.a0;
    }

    private static final qs.a o1(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).Q;
        object = object != null ? object.i() : null;
        return object;
    }

    public static final /* synthetic */ ShortTvFavoriteDao p(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.b0();
    }

    private static final qs.l p1(ShortTvViewModel object) {
        object = ((ShortTvViewModel)object).Q;
        object = object != null ? object.c() : null;
        return object;
    }

    public static final /* synthetic */ HashMap q(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.c0;
    }

    public static /* synthetic */ void q0(ShortTvViewModel shortTvViewModel, String string2, int n8, boolean bl, String string3, int n9, Object object) {
        if ((n9 &= 8) != 0) {
            string3 = null;
        }
        shortTvViewModel.p0(string2, n8, bl, string3);
    }

    public static final /* synthetic */ AtomicBoolean r(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.b;
    }

    private final void r1(String string2, ShortTVFavInfo shortTVFavInfo) {
        if (shortTVFavInfo == null) {
            return;
        }
        n0 n02 = u0.a(this);
        ShortTvViewModel$updateFavorite$1 shortTvViewModel$updateFavorite$1 = new ShortTvViewModel$updateFavorite$1(this, shortTVFavInfo, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, shortTvViewModel$updateFavorite$1, 3, null);
    }

    public static final /* synthetic */ ps.a s(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.k0();
    }

    public static final /* synthetic */ os.a t(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.a;
    }

    public static final /* synthetic */ Object u(ShortTvViewModel shortTvViewModel, String string2, Subject subject, Continuation continuation) {
        return shortTvViewModel.I0(string2, subject, continuation);
    }

    public static final /* synthetic */ AtomicBoolean v(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.c;
    }

    public static final /* synthetic */ b0 w(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.o;
    }

    public static final /* synthetic */ b0 x(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.D;
    }

    public static final /* synthetic */ b0 y(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.F;
    }

    public static final /* synthetic */ b0 z(ShortTvViewModel shortTvViewModel) {
        return shortTvViewModel.J;
    }

    public final h A0() {
        return (h)this.V.getValue();
    }

    public final qs.i B0() {
        return (qs.i)this.Z.getValue();
    }

    public final qs.k C0() {
        return (qs.k)this.X.getValue();
    }

    public final qs.a D0() {
        return (qs.a)this.U.getValue();
    }

    public final qs.l E0() {
        return (qs.l)this.W.getValue();
    }

    public final LiveData F0() {
        return this.r;
    }

    public final LiveData G0() {
        return this.I;
    }

    public final LiveData H0() {
        return this.h;
    }

    public final LiveData J0() {
        return this.M;
    }

    public final void K(int n8, long l8) {
        Integer n9;
        Set set;
        boolean bl;
        if (n8 > 0 && !(bl = (set = this.B).contains(n9 = Integer.valueOf(n8)))) {
            Integer n10 = n8;
            Long l9 = l8;
            HashMap hashMap = this.A;
            hashMap.put(n10, l9);
        }
    }

    public final b0 K0() {
        return this.e;
    }

    public final void L(int n8) {
        Set set = this.B;
        Integer n9 = n8;
        set.remove(n9);
    }

    public final void M(String object) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(object, "subjectId");
        Object object2 = this.c0.keySet();
        Intrinsics.g(object2, "<get-keys>(...)");
        object2 = (Iterable)object2;
        Cloneable cloneable = new ArrayList();
        object2 = object2.iterator();
        while (bl2 = object2.hasNext()) {
            Object e9;
            Object object3 = e9 = object2.next();
            object3 = (String)e9;
            Intrinsics.e(object3);
            int n8 = 2;
            boolean bl3 = StringsKt.W(object3, (String)object, false, n8, null);
            if (!bl3) continue;
            cloneable.add(e9);
        }
        object = cloneable.iterator();
        while (bl = object.hasNext()) {
            object2 = (String)object.next();
            cloneable = this.c0;
            ((HashMap)cloneable).remove(object2);
        }
    }

    public final void N() {
        this.F.q(null);
    }

    public final boolean N0() {
        return this.k;
    }

    public final void O() {
        this.J.q(null);
    }

    public final boolean O0() {
        return this.j;
    }

    public final void P(Subject subject) {
        ShortTVFavInfo shortTVFavInfo;
        if (subject != null && (shortTVFavInfo = subject.getShortTVFavInfo()) != null) {
            String string2 = subject.getSubjectId();
            if (string2 == null) {
                return;
            }
            boolean bl = shortTVFavInfo.getHasFavorite();
            n0 n02 = u0.a(this);
            ShortTvViewModel$favorite$1 shortTvViewModel$favorite$1 = new ShortTvViewModel$favorite$1(this, subject, string2, bl, shortTVFavInfo, null);
            int n8 = 3;
            subject = null;
            n0 n03 = n02;
            n02 = null;
            kotlinx.coroutines.i.d(n03, null, null, shortTvViewModel$favorite$1, n8, null);
        }
    }

    public final void P0(Context context) {
        Intrinsics.h(context, "context");
        a$a a$a = lg.a.a;
        String[] stringArray = new String[]{"Cache---\u5f00\u59cb\u5904\u7406\u7f13\u5b58"};
        a$a.r(a$a, "ShortTvViewModel", stringArray, false, 4, null);
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        ShortTvViewModel$loadCache$1 shortTvViewModel$loadCache$1 = new ShortTvViewModel$loadCache$1(this, context, null);
        kotlinx.coroutines.i.d(n02, i02, null, shortTvViewModel$loadCache$1, 2, null);
    }

    public final void Q0(Set collection) {
        Object object = "eps";
        Intrinsics.h(collection, (String)object);
        boolean bl = collection.isEmpty();
        if (bl) {
            return;
        }
        object = (Subject)this.g.f();
        if (object != null && (object = ((Subject)object).getAdUnlockedEps()) != null) {
            collection = collection;
            object.addAll(collection);
        }
    }

    public final void R0(int n8) {
        Subject subject = (Subject)this.g.f();
        if (subject != null) {
            subject.setPaid(n8);
        }
    }

    public final int S(int n8, ShortTvInnerPlayBean object, Subject subject, int n9, boolean bl) {
        c c9 = lr.c.a;
        b b9 = c9.b();
        boolean bl2 = b9.b();
        int n10 = 1;
        if (n8 >= 0) {
            if (n8 == 0 && !bl2) {
                n8 = n10;
            }
        } else {
            int n11;
            n8 = 0;
            Object object2 = null;
            if (object != null && ((n11 = ((ShortTvInnerPlayBean)object).getEp()) != 0 || bl2)) {
                object = n11;
            } else {
                n11 = 0;
                object = null;
            }
            if (object != null) {
                n8 = (Integer)object;
            } else {
                if (subject != null) {
                    object2 = subject.getTrailer();
                }
                if (object2 != null && (n8 = (int)(((b)(object2 = c9.b())).b() ? 1 : 0)) != 0) {
                    n8 = 0;
                    object2 = null;
                } else {
                    n8 = n10;
                }
            }
            if (!(n9 < 0 || bl && object != null && (n11 = ((Integer)object).intValue()) != n9)) {
                n8 = n9;
            }
        }
        return n8;
    }

    public final void S0() {
        b0 b02 = this.l;
        Unit unit = Unit.a;
        b02.q(unit);
    }

    public final void T(String string2, int n8) {
        Intrinsics.h(string2, "subjectId");
        HashMap hashMap = this.a0;
        Object object = new StringBuilder();
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(n8);
        String string3 = ((StringBuilder)object).toString();
        hashMap.remove(string3);
        this.M(string2);
        object = u0.a(this);
        i0 i02 = y0.b();
        ShortTvViewModel$forceRefreshSubjectInfo$1 shortTvViewModel$forceRefreshSubjectInfo$1 = new ShortTvViewModel$forceRefreshSubjectInfo$1(this, string2, null);
        kotlinx.coroutines.i.d((n0)object, i02, null, shortTvViewModel$forceRefreshSubjectInfo$1, 2, null);
    }

    public final void T0() {
        b0 b02 = this.z;
        Object object = this.w.f();
        b02.q(object);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void U0(String string2, int n8, lo.f f9) {
        Iterator iterator = string2;
        lo.f f10 = f9;
        Intrinsics.h(string2, "subjectId");
        Object object = this.v;
        iterator = (b0)((ConcurrentHashMap)object).get(string2);
        if (iterator != null && (iterator = (List)((LiveData)((Object)iterator)).f()) != null) {
            int n9;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while ((n9 = iterator.hasNext()) != 0) {
                String string3;
                Object object2;
                Object object3;
                int n10;
                boolean bl;
                Object object4;
                block5: {
                    boolean bl2;
                    object = (ShortTVItem)iterator.next();
                    object4 = com.transsion.shorttv.utils.h.a.d();
                    bl = false;
                    n10 = ((MMKV)object4).getInt("k_short_tv_resolution", 0);
                    object3 = ((ShortTVItem)object).getVideo();
                    if (object3 == null || (object3 = ((Media)object3).getAddressList()) == null) continue;
                    object3 = ((Iterable)object3).iterator();
                    while (bl2 = object3.hasNext()) {
                        object2 = object3.next();
                        Object t8 = object2;
                        String string4 = ((Video)object2).getResolution();
                        boolean bl3 = Intrinsics.c(string4, string3 = String.valueOf(n10));
                        if (!bl3) continue;
                        break block5;
                    }
                    bl2 = false;
                    object2 = null;
                }
                if ((object2 = (Video)object2) == null) continue;
                if (f10 != null && (object4 = f9.a()) != null) {
                    object3 = ((Video)object2).getUrl();
                    bl = object4.containsKey(object3);
                }
                if (bl) continue;
                n10 = ((ShortTVItem)object).getEp() - n8 + 1;
                n9 = ((ShortTVItem)object).getEp();
                n9 = n10 > 0 ? n9 - n8 + 1 : (n9 += n8);
                int n11 = n9;
                if (f10 == null) continue;
                string3 = ((Video)object2).getUrl();
                object4 = ((Video)object2).getUrl();
                if (object4 == null) {
                    object4 = "";
                }
                int n12 = 24;
                Object object5 = object;
                object = new ao.e(string3, (String)object4, n11, null, null, n12, null);
                f10.addDataSource((ao.e)object);
            }
        }
    }

    public final b0 V() {
        return this.y;
    }

    public final long W(int n8) {
        HashMap hashMap = this.A;
        Number number = n8;
        long l8 = (number = (Long)hashMap.get(number)) != null ? (Long)number : 0L;
        return l8;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void W0(String string2, int n8, lo.f f9) {
        Object object;
        Intrinsics.h(string2, "resolution");
        Iterator iterator = (Subject)this.h.f();
        if (iterator != null && (iterator = ((Subject)((Object)iterator)).getSubjectId()) != null && (iterator = (b0)((ConcurrentHashMap)(object = this.v)).get(iterator)) != null && (iterator = (List)((LiveData)((Object)iterator)).f()) != null) {
            int n9;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while ((n9 = iterator.hasNext()) != 0) {
                int n10;
                Object object2;
                Object object3;
                block6: {
                    boolean bl;
                    object = (ShortTVItem)iterator.next();
                    object3 = ((ShortTVItem)object).getVideo();
                    if (object3 == null || (object3 = ((Media)object3).getAddressList()) == null) continue;
                    object3 = ((Iterable)object3).iterator();
                    while (bl = object3.hasNext()) {
                        object2 = object3.next();
                        Object t8 = object2;
                        String string3 = ((Video)object2).getResolution();
                        boolean bl2 = Intrinsics.c(string3, string2);
                        if (!bl2) continue;
                        break block6;
                    }
                    bl = false;
                    object2 = null;
                }
                if ((object2 = (Video)object2) == null) continue;
                if (f9 != null && (object3 = f9.a()) != null) {
                    String string4 = ((Video)object2).getUrl();
                    n10 = object3.containsKey(string4);
                } else {
                    n10 = 0;
                    object3 = null;
                }
                if (n10 != 0) continue;
                n10 = ((ShortTVItem)object).getEp() - n8 + 1;
                n9 = ((ShortTVItem)object).getEp();
                n9 = n10 > 0 ? n9 - n8 + 1 : (n9 += n8);
                int n11 = n9;
                if (f9 == null) continue;
                String string5 = ((Video)object2).getUrl();
                object3 = ((Video)object2).getUrl();
                if (object3 == null) {
                    object3 = "";
                }
                int n12 = 24;
                Object object4 = object;
                object = new ao.e(string5, (String)object3, n11, null, null, n12, null);
                f9.addDataSource((ao.e)object);
            }
        }
    }

    public final b0 X() {
        return this.x;
    }

    public final String Y() {
        return this.i;
    }

    public final void Y0() {
        Object object = this.b0;
        int n8 = 1;
        if (object != null) {
            t1$a.b((t1)object, null, n8, null);
        }
        this.b0 = null;
        this.j = n8;
        this.i = null;
        this.k = false;
        this.b.set(false);
        this.c.set(false);
        this.g.q(null);
        this.o.q(null);
        this.q.q(null);
        this.s.q(null);
        object = this.D;
        Boolean bl = Boolean.FALSE;
        ((b0)object).q(bl);
        this.F.q(null);
        this.H.q(bl);
        this.J.q(null);
        this.L.q(bl);
        this.C.q(bl);
        this.x.q(bl);
        this.u.clear();
        this.v.clear();
        this.a0.clear();
        this.c0.clear();
        this.A.clear();
        this.B.clear();
    }

    public final LiveData Z() {
        return this.p;
    }

    public final void Z0(int n8) {
        Object object = this.A;
        Integer n9 = n8;
        ((HashMap)object).remove(n9);
        object = this.B;
        Integer n10 = n8;
        object.add(n10);
    }

    public final b0 a0() {
        Object object = (Subject)this.h.f();
        if (object != null && (object = ((Subject)object).getSubjectId()) != null) {
            ConcurrentHashMap concurrentHashMap = this.v;
            object = (b0)concurrentHashMap.get(object);
        } else {
            object = null;
        }
        return object;
    }

    public final void a1(String string2) {
        Intrinsics.h(string2, "subjectId");
        a$a a$a = lg.a.a;
        Set set = (Subject)this.h.f();
        set = set != null ? ((Subject)((Object)set)).getAdUnlockedEps() : null;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("will saveAdUnlockedEps, eps: ");
        charSequence.append(set);
        set = charSequence.toString();
        String[] stringArray = new String[]{set};
        int n8 = 4;
        charSequence = "ShortTvViewModel";
        a$a.r(a$a, (String)charSequence, stringArray, false, n8, null);
        set = (Subject)this.h.f();
        if (set != null && (set = ((Subject)((Object)set)).getAdUnlockedEps()) != null) {
            boolean bl = set.isEmpty();
            if (bl) {
                return;
            }
            n0 n02 = u0.a(this);
            ShortTvViewModel$saveAdUnlockedEps$1 shortTvViewModel$saveAdUnlockedEps$1 = new ShortTvViewModel$saveAdUnlockedEps$1(string2, set, this, null);
            int n9 = 3;
            kotlinx.coroutines.i.d(n02, null, null, shortTvViewModel$saveAdUnlockedEps$1, n9, null);
        }
    }

    public final void b1(Subject subject, ShortTVItem shortTVItem, long l8) {
        Object object;
        boolean bl;
        if (subject != null && shortTVItem != null && !(bl = ((zr.b)(object = zr.b.a)).c(subject, shortTVItem))) {
            n0 n02 = u0.a(this);
            i0 i02 = y0.b();
            object = new ShortTvViewModel$saveHistory$1(this, subject, shortTVItem, l8, null);
            int n8 = 2;
            kotlinx.coroutines.i.d(n02, i02, null, (Function2)object, n8, null);
        }
    }

    public final b0 c0() {
        return this.f;
    }

    public final LiveData d0() {
        return this.E;
    }

    public final void d1(int n8) {
        int n9;
        Object object;
        int n10;
        Object object2;
        block5: {
            int n11;
            object2 = (List)this.r.f();
            if (object2 == null) {
                object2 = CollectionsKt.l();
            }
            object2 = object2.iterator();
            n10 = 0;
            while ((n11 = object2.hasNext()) != 0) {
                object = (k)object2.next();
                boolean bl = object instanceof e;
                if (!bl || (n11 = ((e)(object = (e)object)).c()) != n8) {
                    ++n10;
                    continue;
                }
                break block5;
            }
            n10 = -1;
        }
        if (n10 < 0) {
            object = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("scrollToEp\uff1a");
            ((StringBuilder)object2).append(n8);
            ((StringBuilder)object2).append(" \u5f53\u524d\u4e0d\u5b58\u5728\u8be5\u96c6");
            String string2 = ((StringBuilder)object2).toString();
            a$a.f((a$a)object, "ShortTvViewModel", string2, false, 4, null);
            return;
        }
        object2 = (Integer)this.w.f();
        if (object2 == null || n8 != (n9 = ((Integer)object2).intValue())) {
            object2 = this.w;
            Integer n12 = n8;
            ((b0)object2).q(n12);
        }
    }

    public final LiveData e0() {
        return this.G;
    }

    public final void e1(boolean bl) {
        this.k = bl;
    }

    public final LiveData f0() {
        return this.K;
    }

    public final void f1(String string2) {
        this.i = string2;
    }

    public final b0 g0() {
        return this.z;
    }

    public final void g1(boolean bl) {
        this.j = bl;
    }

    public final void h0(int n8) {
        m m8 = nh.m.a;
        boolean bl = m8.e();
        if (!bl) {
            this.d.q(null);
            return;
        }
        com.transsion.shorttv.utils.h.a.d().getString("key_short_tv_operation_version", "");
        n0 n02 = u0.a(this);
        ShortTvViewModel$getOperatingList$1 shortTvViewModel$getOperatingList$1 = new ShortTvViewModel$getOperatingList$1(this, n8, null);
        kotlinx.coroutines.i.d(n02, null, null, shortTvViewModel$getOperatingList$1, 3, null);
    }

    public final b0 i0() {
        return this.d;
    }

    public final b0 j0() {
        return this.w;
    }

    public final b0 l0() {
        return this.n;
    }

    public final LiveData m0() {
        return this.m;
    }

    public final void n0(String string2) {
        String string3 = "subjectId";
        Intrinsics.h(string2, string3);
        int n8 = string2.length();
        if (n8 == 0) {
            return;
        }
        n0 n02 = u0.a(this);
        ShortTvViewModel$getShortTVDubInfo$1 shortTvViewModel$getShortTVDubInfo$1 = new ShortTvViewModel$getShortTVDubInfo$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, shortTvViewModel$getShortTVDubInfo$1, 3, null);
    }

    public final void o0() {
        ShortTvViewModel.q0(this, "1", 8, false, null, 8, null);
    }

    public final void p0(String string2, int n8, boolean bl, String string3) {
        Intrinsics.h(string2, "nextPage");
        n0 n02 = u0.a(this);
        ShortTvViewModel$getShortTVFavoriteList$1 shortTvViewModel$getShortTVFavoriteList$1 = new ShortTvViewModel$getShortTVFavoriteList$1(this, string2, n8, bl, string3, null);
        kotlinx.coroutines.i.d(n02, null, null, shortTvViewModel$getShortTVFavoriteList$1, 3, null);
    }

    public final void q1(boolean bl) {
        b0 b02 = this.H;
        Boolean bl2 = bl;
        b02.q(bl2);
    }

    public final void r0(String string2, int n8, boolean bl) {
        Intrinsics.h(string2, "nextPage");
        ImmVideoRequestEntity immVideoRequestEntity = new ImmVideoRequestEntity();
        immVideoRequestEntity.setPage(string2);
        immVideoRequestEntity.setPerPage(n8);
        string2 = yg.b.a.h();
        immVideoRequestEntity.setSessionId(string2);
        n0 n02 = u0.a(this);
        ShortTvViewModel$getShortTVTrending$1 shortTvViewModel$getShortTVTrending$1 = new ShortTvViewModel$getShortTVTrending$1(immVideoRequestEntity, this, bl, null);
        kotlinx.coroutines.i.d(n02, null, null, shortTvViewModel$getShortTVTrending$1, 3, null);
    }

    public final d s0() {
        return (d)this.R.getValue();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void s1(Subject subject, e e9, long l8) {
        ShortTvInnerPlayBean shortTvInnerPlayBean;
        if (subject == null || e9 == null) {
            ShortTvViewModel shortTvViewModel = this;
            return;
        }
        Object object = e9.e();
        Object object2 = e9.d();
        if (object2 == null || (object2 = ((ShortTVItem)object2).getId()) == null) {
            object2 = "";
        }
        Object object3 = object2;
        int n8 = e9.c();
        object2 = e9.d();
        int n9 = object2 != null ? ((ShortTVItem)object2).getSe() : 1;
        int n10 = n9;
        int n11 = subject.getTotalEpisode();
        String string2 = subject.getTitle();
        Object object4 = subject.getDescription();
        object2 = subject.getCover();
        Object object5 = object2 != null ? (object2 = ((Cover)object2).getUrl()) : null;
        object2 = subject.getCover();
        Object object6 = object2 != null ? (object2 = ((Cover)object2).getThumbnail()) : null;
        object2 = e9.d();
        Object object7 = object2 != null ? (object2 = ((ShortTVItem)object2).getVideoId()) : null;
        object2 = e9.d();
        Object object8 = object2 != null && (object2 = ((ShortTVItem)object2).getVideo()) != null && (object2 = ((Media)object2).getVideoAddress()) != null ? (object2 = ((Video)object2).getUrl()) : null;
        long l9 = System.currentTimeMillis();
        int n12 = 8192;
        object2 = shortTvInnerPlayBean;
        ShortTvInnerPlayBean shortTvInnerPlayBean2 = shortTvInnerPlayBean;
        shortTvInnerPlayBean = object8;
        ((ShortTvInnerPlayBean)object2)((String)object, (String)object3, n8, n10, n11, l8, string2, (String)object4, (String)object5, (String)object6, (String)object7, (String)object8, l9, null, n12, null);
        a$a a$a = lg.a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("updateLiveHistory:");
        object = shortTvInnerPlayBean2;
        ((StringBuilder)object2).append(shortTvInnerPlayBean2);
        String string3 = ((StringBuilder)object2).toString();
        int n13 = 4;
        String string4 = "ShortTvViewModel";
        a$a.f(a$a, string4, string3, false, n13, null);
        object2 = this;
        this.J.q(shortTvInnerPlayBean2);
        object = u0.a(this);
        object4 = y0.b();
        string2 = null;
        object3 = object5;
        object5 = new ShortTvViewModel$updateLiveHistory$1(this, subject, e9, l8, null);
        int n14 = 2;
        n11 = 0;
        kotlinx.coroutines.i.d((n0)object, (CoroutineContext)object4, null, (Function2)object5, n14, null);
    }

    public final LiveData t0() {
        return this.t;
    }

    public final ConcurrentHashMap u0() {
        return this.v;
    }

    public final void v0(String string2, Subject subject, int n8, boolean bl) {
        ShortTvViewModel$getShortTvEpisodes$1 shortTvViewModel$getShortTvEpisodes$1;
        int n9;
        int n10;
        ShortTvViewModel shortTvViewModel = this;
        Object object = string2;
        Serializable serializable = this.a0;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(n8);
        object2 = ((StringBuilder)object2).toString();
        serializable = (Integer)((HashMap)serializable).get(object2);
        if (serializable != null && (n10 = ((Integer)serializable).intValue()) == (n9 = 2)) {
            a$a.f(lg.a.a, "ShortTvViewModel", "getShortTvEpisodes \u5df2\u7ecf\u663e\u793a\u5168\u90e8\u6570\u636e", false, 4, null);
            return;
        }
        object2 = shortTvViewModel.b0;
        if (object2 != null && (n10 = (int)(object2.isActive() ? 1 : 0)) == (n9 = 1)) {
            return;
        }
        n10 = 0;
        object2 = null;
        if (object == null && (object = subject != null ? subject.getSubjectId() : null) == null) {
            return;
        }
        String string3 = object;
        object = (Subject)shortTvViewModel.g.f();
        Object object3 = object != null ? (object = ((Subject)object).getSubjectId()) : null;
        n0 n02 = u0.a(this);
        object = shortTvViewModel$getShortTvEpisodes$1;
        object2 = this;
        shortTvViewModel$getShortTvEpisodes$1 = new ShortTvViewModel$getShortTvEpisodes$1((Integer)serializable, this, string3, (String)object3, subject, n8, bl, null);
        shortTvViewModel.b0 = object = kotlinx.coroutines.i.d(n02, null, null, shortTvViewModel$getShortTvEpisodes$1, 3, null);
    }

    public final void w0(String charSequence, int n8) {
        int n9;
        Object object = "subjectId";
        Intrinsics.h(charSequence, (String)object);
        int n10 = n8 + -1;
        int n11 = n10 / 20 * 20;
        int n12 = 1;
        int n13 = n11 + 1;
        Object object2 = this.c0;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)charSequence);
        ((StringBuilder)object3).append(n8);
        object3 = ((StringBuilder)object3).toString();
        object2 = (Integer)((HashMap)object2).get(object3);
        object3 = "getShortTvEpisodes start\uff1a";
        if (object2 != null && (n9 = ((Integer)object2).intValue()) == 0) {
            Object object4 = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(n13);
            ((StringBuilder)object2).append(" data not null");
            Object object5 = ((StringBuilder)object2).toString();
            int n14 = 4;
            CharSequence charSequence2 = "ShortTvViewModel";
            int n15 = 0;
            a$a.f((a$a)object4, charSequence2, (String)object5, false, n14, null);
            object2 = (List)this.r.f();
            n12 = 0;
            Subject subject = null;
            if (object2 != null) {
                object = (k)CollectionsKt.l0((List)object2, n10);
            } else {
                n10 = 0;
                object = null;
            }
            n11 = object instanceof e;
            if (n11 != 0) {
                object2 = zr.b.a;
                object3 = this.h;
                if (object3 != null) {
                    subject = (Subject)((LiveData)object3).f();
                }
                if ((n11 = (int)(((zr.b)object2).c(subject, (ShortTVItem)(object3 = ((e)(object = (e)object)).d())) ? 1 : 0)) == 0 && (n10 = (int)(js.l.b((e)object) ? 1 : 0)) != 0) {
                    object = u0.a(this);
                    object3 = object2;
                    n9 = n8;
                    object4 = this;
                    charSequence2 = charSequence;
                    object2 = new ShortTvViewModel$getShortTvEpisodesInfo$1(n13, n8, this, (String)charSequence, null);
                    n15 = 3;
                    n14 = 0;
                    object4 = null;
                    charSequence2 = null;
                    Object object6 = object;
                    object5 = object2;
                    kotlinx.coroutines.i.d((n0)object, null, null, (Function2)object2, n15, null);
                }
            }
            return;
        }
        if (object2 != null && (n10 = ((Integer)object2).intValue()) == n12) {
            a$a a$a = lg.a.a;
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object3);
            ((StringBuilder)charSequence).append(n13);
            String string2 = "  loading";
            ((StringBuilder)charSequence).append(string2);
            String string3 = ((StringBuilder)charSequence).toString();
            int n16 = 4;
            boolean bl = false;
            String string4 = "ShortTvViewModel";
            Object var12_15 = null;
            a$a.f(a$a, string4, string3, false, n16, null);
        } else {
            object = this.c0;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)charSequence);
            ((StringBuilder)object2).append(n8);
            object2 = ((StringBuilder)object2).toString();
            Integer n17 = n12;
            object.put(object2, n17);
            object = u0.a(this);
            object3 = object2;
            Object object7 = this;
            CharSequence charSequence3 = charSequence;
            object2 = new ShortTvViewModel$getShortTvEpisodesInfo$2(n13, this, (String)charSequence, n8, null);
            int n18 = 3;
            boolean bl = false;
            charSequence3 = null;
            Object var14_22 = null;
            object7 = object;
            Object object8 = object2;
            kotlinx.coroutines.i.d((n0)object, null, null, (Function2)object2, n18, null);
        }
    }

    public final qs.e x0() {
        android.support.v4.media.session.c.a(this.Y.getValue());
        return null;
    }

    public final f y0() {
        return (f)this.T.getValue();
    }

    public final g z0() {
        return (g)this.S.getValue();
    }
}

