/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.content.Context;
import android.content.res.Configuration;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager$c;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import aq.h;
import ay.a;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.tn.lib.view.DefaultView;
import com.tn.lib.view.DefaultView$DefaultViewStyle;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$mipmap;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.R$string;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.fissionapi.IFissionProvider;
import com.transsion.fissionapi.IFissionProvider$a;
import com.transsion.home.R$id;
import com.transsion.home.adapter.trending.BannerADDataHelper;
import com.transsion.home.adapter.trending.provider.e;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.LiveListItem;
import com.transsion.home.bean.MainOperateData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.TrendingRespData;
import com.transsion.home.bean.TrendingRespItem;
import com.transsion.home.bean.TrendingRespItemType;
import com.transsion.home.fragment.home.HomeFragment;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt;
import com.transsion.home.fragment.tab.TrendingFragment$a;
import com.transsion.home.fragment.tab.TrendingFragment$b;
import com.transsion.home.fragment.tab.TrendingFragment$c;
import com.transsion.home.fragment.tab.TrendingFragment$d;
import com.transsion.home.fragment.tab.TrendingFragment$e;
import com.transsion.home.fragment.tab.TrendingFragment$f;
import com.transsion.home.fragment.tab.TrendingFragment$g;
import com.transsion.home.fragment.tab.TrendingFragment$h;
import com.transsion.home.fragment.tab.TrendingFragment$handleOpList$$inlined$sortedBy$1;
import com.transsion.home.fragment.tab.TrendingFragment$i;
import com.transsion.home.fragment.tab.TrendingFragment$initViewModel$2;
import com.transsion.home.fragment.tab.TrendingFragment$j;
import com.transsion.home.fragment.tab.a1;
import com.transsion.home.fragment.tab.b1;
import com.transsion.home.fragment.tab.c1;
import com.transsion.home.fragment.tab.d1;
import com.transsion.home.fragment.tab.e1;
import com.transsion.home.fragment.tab.f1;
import com.transsion.home.fragment.tab.g1;
import com.transsion.home.fragment.tab.h1;
import com.transsion.home.fragment.tab.i1;
import com.transsion.home.fragment.tab.j1;
import com.transsion.home.fragment.tab.k1;
import com.transsion.home.fragment.tab.l1;
import com.transsion.home.fragment.tab.m1;
import com.transsion.home.fragment.tab.n1;
import com.transsion.home.fragment.tab.o1;
import com.transsion.home.fragment.tab.p1;
import com.transsion.home.fragment.tab.q1;
import com.transsion.home.fragment.tab.r1;
import com.transsion.home.fragment.tab.s1;
import com.transsion.home.fragment.tab.t1;
import com.transsion.home.fragment.tab.u0;
import com.transsion.home.fragment.tab.u1;
import com.transsion.home.fragment.tab.v0;
import com.transsion.home.fragment.tab.v1;
import com.transsion.home.fragment.tab.w0;
import com.transsion.home.fragment.tab.x0;
import com.transsion.home.fragment.tab.y0;
import com.transsion.home.fragment.tab.z0;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import com.transsion.home.viewmodel.TrendingViewModel;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$a;
import com.transsion.memberapi.MemberRemindData;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.wrapperad.view.BiddingFloatingIrregularView;
import com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout;
import com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout$a;
import com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout$b;
import gl.m0;
import gl.z;
import hl.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import lg.a$a;
import nh.m;
import nh.n;
import p6.d;
import r6.f;

public final class TrendingFragment
extends BaseHomeSubFragment
implements zm.e {
    public static final TrendingFragment$a B;
    public static final int C;
    private final Handler A;
    private b g;
    private String h = "1";
    private int i = 12;
    private TrendingViewModel j;
    private com.transsion.home.adapter.trending.b k;
    private hl.c l;
    private final Handler m;
    private int n;
    private volatile MainOperateData o;
    private String p;
    private final Lazy q;
    private final Lazy r;
    private Function1 s;
    private androidx.activity.result.b t;
    private final Function1 u;
    private View v;
    private int w;
    private int x;
    private boolean y;
    private boolean z;

    static {
        TrendingFragment$a trendingFragment$a;
        B = trendingFragment$a = new TrendingFragment$a(null);
        C = 8;
    }

    public TrendingFragment() {
        Looper looper = Looper.getMainLooper();
        Object object = new Handler(looper);
        this.m = object;
        object = new f1();
        this.q = object = LazyKt.b((Function0)object);
        object = new o1(this);
        this.r = object = LazyKt.b((Function0)object);
        this.u = object = new p1(this);
        looper = Looper.getMainLooper();
        this.A = object = new Handler(looper);
    }

    public static /* synthetic */ void A0(TrendingFragment trendingFragment, List list2) {
        TrendingFragment.t2(trendingFragment, list2);
    }

    private final int A1(List object) {
        boolean bl;
        object = ((Iterable)object).iterator();
        int n8 = 0;
        String string2 = null;
        while (bl = object.hasNext()) {
            Object object2 = object.next();
            int n9 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            if ((n8 = (int)(Intrinsics.c(string2 = ((OperateItem)object2).getType(), object2 = PostItemType.BANNER.getValue()) ? 1 : 0)) != 0) {
                return n9;
            }
            n8 = n9;
        }
        return 0;
    }

    public static /* synthetic */ void B0(TrendingFragment trendingFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        TrendingFragment.P1(trendingFragment, baseQuickAdapter, view, n8);
    }

    private final int B1() {
        boolean bl;
        Object object = this.k;
        if (object == null) {
            Intrinsics.z("mAdapter");
            object = null;
        }
        object = ((Iterable)((BaseQuickAdapter)object).getData()).iterator();
        int n8 = 0;
        while (bl = object.hasNext()) {
            String string2;
            Object object2 = object.next();
            int n9 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            if (bl = Intrinsics.c(object2 = ((OperateItem)object2).getType(), string2 = PostItemType.NO_NETWORK.getValue())) {
                return n8;
            }
            n8 = n9;
        }
        return -1;
    }

    public static /* synthetic */ void C0(TrendingFragment trendingFragment, boolean bl, int n8) {
        TrendingFragment.r1(trendingFragment, bl, n8);
    }

    private final String C1() {
        boolean bl;
        Object object = this.p;
        if (object == null && (bl = (object = this.getParentFragment()) instanceof HomeFragment)) {
            this.p = object = ((HomeFragment)object).J0();
        }
        object = this.p;
        boolean bl2 = TextUtils.isEmpty((CharSequence)object);
        Object object2 = "Trending";
        if (bl2) {
            return object2;
        }
        object = this.p;
        if (object != null) {
            object2 = object;
        }
        return object2;
    }

    public static /* synthetic */ void D0(TrendingFragment trendingFragment, DefaultView defaultView, View view) {
        TrendingFragment.s1(trendingFragment, defaultView, view);
    }

    public static /* synthetic */ int E0(TrendingFragment trendingFragment) {
        return TrendingFragment.R1(trendingFragment);
    }

    public static /* synthetic */ void F0(TrendingFragment trendingFragment, Ref$BooleanRef booleanRef) {
        TrendingFragment.U1(trendingFragment, booleanRef);
    }

    private final void F1(List list2) {
        int n8;
        int n9;
        int n10;
        int n11;
        boolean bl;
        String string2;
        String string3;
        String string4;
        boolean bl2;
        Object object;
        int n12;
        Object object2;
        Object object3;
        boolean bl3;
        Object object4;
        TrendingFragment trendingFragment = this;
        List list3 = list2;
        Object object5 = this.o;
        int n13 = 0;
        Object object6 = null;
        if (object5 != null && (object5 = ((MainOperateData)object5).getItems()) != null) {
            object5 = (Iterable)object5;
            object4 = new TrendingFragment$handleOpList$$inlined$sortedBy$1();
            if ((object5 = CollectionsKt.I0((Iterable)object5, (Comparator)object4)) != null) {
                object5 = ((Iterable)object5).iterator();
                while (bl3 = object5.hasNext()) {
                    object4 = (OperateItem)object5.next();
                    object3 = ((OperateItem)object4).getType();
                    n12 = Intrinsics.c(object3, object2 = PostItemType.BANNER.getValue());
                    if (n12 != 0) {
                        object2 = ((OperateItem)object4).getBanner();
                        if (object2 != null) {
                            object2 = ((BannerBean)object2).getBanners();
                        } else {
                            n12 = 0;
                            object2 = null;
                        }
                        if ((object2 = (Collection)object2) == null || (n12 = object2.isEmpty()) != 0) continue;
                        object2 = ((OperateItem)object4).getBanner();
                        if (object2 != null) {
                            object = trendingFragment.G1((OperateItem)object4);
                            ((BannerBean)object2).setBanners((List)object);
                        }
                    }
                    if ((n12 = Intrinsics.c(object3, object2 = PostItemType.SPORT_LIVE.getValue())) != 0) {
                        object2 = ((OperateItem)object4).getLiveList();
                        if (object2 != null) {
                            object2 = (Iterable)object2;
                            object = new ArrayList();
                            object2 = object2.iterator();
                            while (bl2 = object2.hasNext()) {
                                string3 = string4 = (String)object2.next();
                                string3 = ((LiveListItem)((Object)string4)).getStatus();
                                bl = Intrinsics.c(string3, string2 = "MatchEnded");
                                if (bl) continue;
                                object.add(string4);
                            }
                        } else {
                            object = null;
                        }
                        if (object == null || (n12 = object.isEmpty()) != 0) continue;
                    }
                    if ((object2 = trendingFragment.k) == null) {
                        Intrinsics.z("mAdapter");
                        n12 = 0;
                        object2 = null;
                    }
                    object2 = ((com.transsion.home.adapter.trending.b)object2).S1().keySet();
                    object = "<get-keys>(...)";
                    Intrinsics.g(object2, (String)object);
                    n12 = CollectionsKt.b0((Iterable)(object2 = (Iterable)object2), object3);
                    if (n12 == 0) continue;
                    object2 = ((OperateItem)object4).getSubjects();
                    if (object2 != null) {
                        n12 = object2.size();
                        object = PostItemType.OP_SUBJECTS_MOVIE.getValue();
                        n11 = Intrinsics.c(object3, object);
                        if (n11 != 0 && n12 < (n11 = 3)) continue;
                    }
                    list3.add(object4);
                }
            }
        }
        if ((object5 = this.getLogViewConfig()) != null && (object5 = ((hj.b)object5).g()) != null) {
            object4 = trendingFragment.o;
            if (object4 != null) {
                object6 = ((MainOperateData)object4).getSourceFrom();
            }
            object4 = "fill_opt_type";
            object5 = ((HashMap)object5).put(object4, object6);
        }
        if ((n10 = ((m)(object5 = nh.m.a)).e()) == 0 && (n10 = this.A1(list2)) >= 0 && n10 < (n13 = list2.size())) {
            object4 = object6;
            object2 = PostItemType.NO_NETWORK.getValue();
            n9 = 0x7FFFFFFD;
            n11 = 0;
            object3 = null;
            object = null;
            bl2 = false;
            string4 = null;
            bl = false;
            string3 = null;
            string2 = null;
            n8 = 0;
            object6 = new OperateItem(null, (String)object2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n9, null);
            list3.add(n10, object6);
        }
        object3 = PostItemType.FEEDS_TITLE.getValue();
        n10 = com.transsion.postdetail.R$string.short_tv_most_trending;
        object4 = trendingFragment.getString(n10);
        object6 = object5;
        n8 = 0x7FFFFFFC;
        n9 = 0;
        n12 = 0;
        object2 = null;
        object = null;
        bl2 = false;
        string4 = null;
        bl = false;
        string3 = null;
        string2 = null;
        object5 = new OperateItem((String)object4, (String)object3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n8, null);
        list3.add(object5);
        object5 = trendingFragment.o;
        n13 = 0;
        object6 = null;
        if (object5 != null && (object5 = ((MainOperateData)object5).getGroupPos()) != null) {
            n10 = (Integer)object5;
        } else {
            n10 = 0;
            object5 = null;
        }
        bl3 = true;
        if (n10 > 0) {
            aq.h.a.m(bl3);
            object5 = trendingFragment.o;
            if (object5 != null && (object5 = ((MainOperateData)object5).getGroupPos()) != null) {
                n10 = (Integer)object5;
            } else {
                n10 = 0;
                object5 = null;
            }
            n11 = list2.size();
            if (n10 >= n11) {
                object2 = object5;
                object3 = PostItemType.ROOM;
                string4 = ((PostItemType)((Object)object3)).getValue();
                int n14 = 0x7FFFFFFD;
                object = null;
                bl = false;
                string3 = null;
                string2 = null;
                n8 = 0;
                n9 = 0;
                object5 = new OperateItem(null, string4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n14, null);
                list3.add(object5);
            } else {
                object2 = PostItemType.ROOM;
                String string5 = ((PostItemType)((Object)object2)).getValue();
                int n15 = 0x7FFFFFFD;
                object3 = new OperateItem(null, string5, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n15, null);
                list3.add(n10, object3);
            }
        }
        object5 = aq.h.a;
        object3 = trendingFragment.o;
        if (object3 != null && (object3 = ((MainOperateData)object3).getGroupPos()) != null) {
            n11 = (Integer)object3;
        } else {
            n11 = 0;
            object3 = null;
        }
        if (n11 > 0) {
            n13 = bl3 ? 1 : 0;
        }
        ((h)object5).m(n13 != 0);
        object5 = this.d0();
        object6 = this.z1();
        HomePreferencesUiHelperKt.f((String)object5, (HomePreferencesViewModel)object6, list3);
    }

    public static /* synthetic */ Unit G0(TrendingFragment trendingFragment, String string2) {
        return TrendingFragment.n2(trendingFragment, string2);
    }

    private final List G1(OperateItem list2) {
        BannerBean bannerBean = ((OperateItem)((Object)list2)).getBanner();
        if (bannerBean != null) {
            boolean bl = true;
            bannerBean.setRefreshAd(bl);
        }
        list2 = (list2 = ((OperateItem)((Object)list2)).getBanner()) != null && (list2 = ((BannerBean)((Object)list2)).getBanners()) != null ? CollectionsKt.U0(list2) : null;
        return list2;
    }

    public static /* synthetic */ Unit H0(TrendingFragment trendingFragment, Function1 function1) {
        return TrendingFragment.e2(trendingFragment, function1);
    }

    private final boolean H1() {
        boolean bl;
        Object object = this.k;
        if (object == null) {
            Intrinsics.z("mAdapter");
            object = null;
        }
        object = ((Iterable)((BaseQuickAdapter)object).getData()).iterator();
        while (bl = object.hasNext()) {
            String string2;
            String string3 = ((OperateItem)object.next()).getType();
            bl = Intrinsics.c(string3, string2 = PostItemType.NO_NETWORK.getValue());
            if (!bl) continue;
            return true;
        }
        return false;
    }

    public static /* synthetic */ Unit I0(TrendingFragment trendingFragment, Function1 function1, MainOperateData mainOperateData) {
        return TrendingFragment.l1(trendingFragment, function1, mainOperateData);
    }

    private final boolean I1() {
        int n8;
        Object object = this.k;
        Object object2 = null;
        String string2 = "mAdapter";
        if (object == null) {
            Intrinsics.z(string2);
            n8 = 0;
            object = null;
        }
        if ((n8 = (object = ((BaseQuickAdapter)object).getData()).size()) > 0) {
            object = this.k;
            if (object == null) {
                Intrinsics.z(string2);
            } else {
                object2 = object;
            }
            object = ((OperateItem)((BaseQuickAdapter)object2).getData().get(0)).getType();
            object2 = PostItemType.BANNER.getValue();
            return Intrinsics.c(object, object2);
        }
        return false;
    }

    public static /* synthetic */ void J0(TrendingFragment trendingFragment, List list2, boolean bl) {
        TrendingFragment.k1(trendingFragment, list2, bl);
    }

    private final boolean J1(List object) {
        object = object != null && (object = (OperateItem)CollectionsKt.k0((List)object)) != null ? ((OperateItem)object).getType() : null;
        String string2 = PostItemType.BANNER.getValue();
        return Intrinsics.c(object, string2);
    }

    public static /* synthetic */ HomePreferencesViewModel K0(TrendingFragment trendingFragment) {
        return TrendingFragment.K1(trendingFragment);
    }

    private static final HomePreferencesViewModel K1(TrendingFragment fragment) {
        fragment = fragment.requireParentFragment();
        Intrinsics.g(fragment, "requireParentFragment(...)");
        androidx.lifecycle.v0 v02 = new androidx.lifecycle.v0(fragment);
        return (HomePreferencesViewModel)v02.a(HomePreferencesViewModel.class);
    }

    public static /* synthetic */ void L0(TrendingFragment trendingFragment) {
        TrendingFragment.i2(trendingFragment);
    }

    private static final void L1(TrendingFragment trendingFragment) {
        int n8;
        Object object = (z)trendingFragment.getMViewBinding();
        int n9 = 0;
        if (object != null && (object = ((z)object).e) != null) {
            n8 = ((SwipeRefreshLayout)object).getProgressViewStartOffset();
        } else {
            n8 = 0;
            object = null;
        }
        trendingFragment.w = n8;
        object = (z)trendingFragment.getMViewBinding();
        if (object != null && (object = ((z)object).e) != null) {
            n9 = ((SwipeRefreshLayout)object).getProgressViewEndOffset();
        }
        trendingFragment.x = n9;
    }

    public static /* synthetic */ void M0(int n8, int n9, TrendingFragment trendingFragment, OperateItem operateItem) {
        TrendingFragment.f2(n8, n9, trendingFragment, operateItem);
    }

    private final void M1() {
        com.transsion.home.adapter.trending.b b9;
        float f9;
        int n8;
        int n9;
        Object object = this.getContext();
        int n10 = 4;
        float f10 = 5.6E-45f;
        int n11 = 1;
        if (object != null && (n9 = (int)(com.transsion.baseui.util.b.a((Context)object) ? 1 : 0)) == n11) {
            n9 = com.blankj.utilcode.util.y.e();
            if (n9 > (n8 = com.blankj.utilcode.util.y.c())) {
                n9 = 5;
                f9 = 7.0E-45f;
            } else {
                n9 = n10;
                f9 = f10;
            }
        } else {
            n9 = 3;
            f9 = 4.2E-45f;
        }
        Object object2 = this.g;
        Object object3 = this.getActivity();
        Intrinsics.f(object3, "null cannot be cast to non-null type com.transsion.home.preload.MainXMLPreload");
        Object object4 = ((com.transsion.home.preload.a)object3).d();
        TrendingViewModel trendingViewModel = this.j;
        Object object5 = this.u;
        object3 = this.getContext();
        int n12 = 0;
        float f11 = 0.0f;
        Object object6 = null;
        int n13 = object3 != null && (n8 = (int)(com.transsion.baseui.util.b.a((Context)object3) ? 1 : 0)) == n11 ? n11 : 0;
        object3 = b9;
        object6 = this;
        b9 = new com.transsion.home.adapter.trending.b((b)object2, (com.transsion.home.preload.b)object4, this, trendingViewModel, (Function1)object5, n13 != 0, n9);
        b9.h0().z(n11 != 0);
        b9.h0().y(n11 != 0);
        b9.h0().E(n10);
        Object object7 = b9.h0();
        object3 = new v1(this);
        ((f)object7).D((p6.f)object3);
        object7 = new TrendingFragment$f();
        b9.R0((DiffUtil$e)object7);
        object7 = new v0(this);
        b9.w1((d)object7);
        n10 = R$id.ll_download;
        object7 = new int[]{n10};
        b9.l((int[])object7);
        object7 = new w0(this, b9);
        b9.s1((p6.b)object7);
        object7 = new x0(this);
        b9.U1((Function0)object7);
        this.k = b9;
        object7 = b9.S1();
        object3 = PostItemType.PREFERENCES.getValue();
        object7 = ((HashMap)object7).get(object3);
        n8 = object7 instanceof e;
        object2 = null;
        if (n8 != 0) {
            object7 = (e)object7;
        } else {
            n10 = 0;
            object7 = null;
            f10 = 0.0f;
        }
        object3 = "mAdapter";
        if (object7 != null) {
            object4 = this.z1();
            object6 = this.k;
            if (object6 == null) {
                Intrinsics.z((String)object3);
                n12 = 0;
                object6 = null;
                f11 = 0.0f;
            }
            int n14 = this.e0();
            object5 = this.d0();
            if (object5 == null) {
                object5 = "";
            }
            HomePreferencesUiHelperKt.j((e)object7, (HomePreferencesViewModel)object4, (BaseProviderMultiAdapter)object6, n14, (String)object5);
        }
        object4 = this.requireContext();
        object7 = new NpaGridLayoutManager((Context)object4, n9);
        object4 = new TrendingFragment$g(this, n9);
        ((GridLayoutManager$c)object4).i(n11 != 0);
        ((GridLayoutManager)object7).d0((GridLayoutManager$c)object4);
        this.initExposureHelper();
        Object object8 = (z)this.getMViewBinding();
        if (object8 != null) {
            object8 = ((z)object8).d;
        } else {
            n11 = 0;
            object8 = null;
        }
        object4 = this.g;
        if (object4 != null && object8 != null) {
            ((RecyclerView)object8).addOnScrollListener((RecyclerView$r)object4);
        }
        if (object8 != null) {
            ((RecyclerView)object8).setLayoutManager((RecyclerView$m)object7);
            int n15 = 6;
            ((LinearLayoutManager)object7).setInitialPrefetchItemCount(n15);
            f11 = 12.0f;
            n12 = a0.a(f11);
            object4 = new ig.h(n12, n9);
            f9 = 6.0f;
            n9 = a0.a(f9);
            ((ig.h)object4).d(n9);
            ((RecyclerView)object8).addItemDecoration((RecyclerView$l)object4);
            ((RecyclerView)object8).setItemAnimator(null);
            object = this.k;
            if (object == null) {
                Intrinsics.z((String)object3);
                n9 = 0;
                object = null;
                f9 = 0.0f;
            }
            ((RecyclerView)object8).setAdapter((RecyclerView$Adapter)object);
            object4 = this.k;
            if (object4 == null) {
                Intrinsics.z((String)object3);
            } else {
                object2 = object4;
            }
            object3 = ((BaseQuickAdapter)object2).h0();
            object = new fk.a((f)object3);
            ((RecyclerView)object8).addOnScrollListener((RecyclerView$r)object);
        }
        if (object8 != null) {
            object = this.z1();
            object3 = new y0(this);
            HomePreferencesUiHelperKt.h(this, (RecyclerView)object8, (RecyclerView$m)object7, (HomePreferencesViewModel)object, (Function0)object3);
        }
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).e) != null) {
            object7 = new z0(this);
            ((SwipeRefreshLayout)object).setOnRefreshListener((SwipeRefreshLayout$j)object7);
        }
    }

    public static /* synthetic */ void N0(TrendingFragment trendingFragment) {
        TrendingFragment.L1(trendingFragment);
    }

    private static final Unit N1(TrendingFragment trendingFragment) {
        m m8 = nh.m.a;
        boolean bl = m8.e();
        if (bl) {
            trendingFragment.j2();
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit O0(TrendingFragment trendingFragment) {
        return TrendingFragment.v1(trendingFragment);
    }

    private static final void O1(TrendingFragment trendingFragment) {
        trendingFragment.b2();
    }

    public static /* synthetic */ Unit P0(TrendingFragment trendingFragment, TrendingRespData trendingRespData) {
        return TrendingFragment.V1(trendingFragment, trendingRespData);
    }

    private static final void P1(TrendingFragment object, BaseQuickAdapter object2, View object3, int n8) {
        Intrinsics.h(object2, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object3, string2);
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        int n9 = object2 instanceof OperateItem;
        if (n9 != 0 && (object3 = ((OperateItem)(object2 = (OperateItem)object2)).getFeedsSubject()) != null && (object3 = ((Subject)object3).getSubjectId()) != null && (n9 = object3.length()) > 0) {
            object3 = ((OperateItem)object2).getFeedsSubject();
            Intrinsics.e(object3);
            string2 = "opt_feeds";
            rl.h.f((Subject)object3, string2);
            object = ((TrendingFragment)object).l;
            if (object != null) {
                object2 = ((OperateItem)object2).getFeedsSubject();
                Intrinsics.e(object2);
                ((hl.c)object).b(n8, (Subject)object2);
            }
        }
    }

    public static /* synthetic */ Unit Q0(TrendingFragment trendingFragment) {
        return TrendingFragment.u1(trendingFragment);
    }

    private static final void Q1(TrendingFragment object, com.transsion.home.adapter.trending.b object2, BaseQuickAdapter object3, View object4, int n8) {
        int n9;
        Intrinsics.h(object3, "adapter");
        Intrinsics.h(object4, "view");
        Object object5 = com.transsion.baseui.util.c.a;
        int n92 = ((View)object4).getId();
        long l8 = 2000L;
        boolean n10 = ((com.transsion.baseui.util.c)object5).a(n92, l8);
        if (n10) {
            return;
        }
        object3 = ((BaseQuickAdapter)object3).getItem(n8);
        boolean bl = object3 instanceof OperateItem;
        n92 = 0;
        Object object6 = null;
        object3 = bl ? (OperateItem)object3 : null;
        int n11 = ((View)object4).getId();
        if (n11 == (n9 = R$id.ll_download)) {
            if (object3 != null) {
                object6 = ((OperateItem)object3).getFeedsSubject();
            }
            object4 = super.getPageName();
            object2 = ((BaseQuickAdapter)object2).getContext();
            object5 = "opt_feeds";
            object6 = rl.h.g((Subject)object6, (String)object4, (Context)object2, (String)object5);
        }
        if (object3 != null && (object2 = ((OperateItem)object3).getFeedsSubject()) != null && (object = ((TrendingFragment)object).j) != null) {
            if (object6 == null) {
                object6 = "";
            }
            ((TrendingViewModel)object).a0((Subject)object2, n8, (String)object6);
        }
    }

    public static /* synthetic */ void R0(TrendingFragment trendingFragment, Map map2) {
        TrendingFragment.T1(trendingFragment, map2);
    }

    private static final int R1(TrendingFragment object) {
        object = ((TrendingFragment)object).k;
        if (object == null) {
            Intrinsics.z("mAdapter");
            object = null;
        }
        return ((BaseQuickAdapter)object).getData().size();
    }

    public static /* synthetic */ void S0(TrendingFragment trendingFragment, com.transsion.home.adapter.trending.b b9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        TrendingFragment.Q1(trendingFragment, b9, baseQuickAdapter, view, n8);
    }

    private static final void S1(TrendingFragment trendingFragment) {
        trendingFragment.c0();
        trendingFragment.c2();
    }

    public static final /* synthetic */ boolean T0(TrendingFragment trendingFragment) {
        return trendingFragment.y;
    }

    private static final void T1(TrendingFragment trendingFragment, Map object) {
        Object object2;
        boolean bl;
        Intrinsics.h(object, "permissions");
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = bl = true;
        object = object.entrySet().iterator();
        while (bl = object.hasNext()) {
            object2 = (Boolean)((Map.Entry)object.next()).getValue();
            bl = (Boolean)object2;
            if (bl) continue;
            bl = false;
            object2 = null;
            ref$BooleanRef.element = false;
        }
        object = (z)trendingFragment.getMViewBinding();
        if (object != null && (object = ((z)object).d) != null) {
            object2 = new s1(trendingFragment, ref$BooleanRef);
            ((View)object).post((Runnable)object2);
        }
    }

    public static final /* synthetic */ float U0(TrendingFragment trendingFragment) {
        return trendingFragment.y1();
    }

    private static final void U1(TrendingFragment object, Ref$BooleanRef serializable) {
        object = ((TrendingFragment)object).s;
        if (object != null) {
            boolean bl = serializable.element;
            serializable = Boolean.valueOf(bl);
            object.invoke(serializable);
        }
    }

    public static final /* synthetic */ com.transsion.home.adapter.trending.b V0(TrendingFragment trendingFragment) {
        return trendingFragment.k;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit V1(TrendingFragment trendingFragment, TrendingRespData trendingRespData) {
        String string2;
        Object object;
        void var4_9;
        void var4_6;
        Object object2 = trendingFragment.o;
        boolean bl2 = false;
        if (object2 != null && (object2 = ((MainOperateData)object2).getItems()) != null) {
            int bl = object2.size();
        } else {
            boolean bl = false;
            object2 = null;
        }
        boolean bl = true;
        if (var4_6 > 0) {
            boolean bl3 = bl;
        } else {
            boolean bl4 = false;
            object2 = null;
        }
        if (var4_9 == false) {
            int n8;
            object = trendingFragment.k;
            if (object == null) {
                Intrinsics.z("mAdapter");
                n8 = 0;
                object = null;
            }
            if ((n8 = (object = ((BaseQuickAdapter)object).getData()).size()) > 0 && (n8 = (int)(Intrinsics.c(object = trendingFragment.h, string2 = "1") ? 1 : 0)) != 0) {
                bl2 = bl;
            }
        }
        a$a a$a = lg.a.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("load feeds isFresh ");
        ((StringBuilder)object).append(bl2);
        ((StringBuilder)object).append(" hasOperating ");
        ((StringBuilder)object).append((boolean)var4_9);
        string2 = ((StringBuilder)object).toString();
        a$a.f(a$a, "PreloadTrending", string2, false, 4, null);
        trendingFragment.r2(trendingRespData, bl2);
        return Unit.a;
    }

    public static final /* synthetic */ int W0(TrendingFragment trendingFragment) {
        return trendingFragment.n;
    }

    private final void W1(MemberRemindData memberRemindData) {
        boolean bl;
        TrendingFragment trendingFragment = this;
        Object object = this.k;
        Object object2 = null;
        String string2 = "mAdapter";
        if (object == null) {
            Intrinsics.z(string2);
            bl = false;
            object = null;
        }
        if (bl = (object = ((BaseQuickAdapter)object).getData()).isEmpty()) {
            return;
        }
        Object object3 = object;
        String string3 = PostItemType.MEMBER_BANNER.getValue();
        int n8 = 2130706429;
        object = new OperateItem(null, string3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, memberRemindData, null, null, null, null, null, null, n8, null);
        object3 = trendingFragment.k;
        if (object3 == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object3;
        }
        ((BaseQuickAdapter)object2).n(1, object);
    }

    public static final /* synthetic */ TrendingViewModel X0(TrendingFragment trendingFragment) {
        return trendingFragment.j;
    }

    private final void X1() {
        TrendingFragment trendingFragment = this;
        int n8 = this.H1();
        if (n8 != 0) {
            return;
        }
        Object object = this.k;
        String string2 = "mAdapter";
        if (object == null) {
            Intrinsics.z(string2);
            n8 = 0;
            object = null;
        }
        if ((n8 = trendingFragment.A1((List)(object = ((BaseQuickAdapter)object).getData()))) >= 0) {
            int n9;
            Object object2 = trendingFragment.k;
            if (object2 == null) {
                Intrinsics.z(string2);
                n9 = 0;
                object2 = null;
            }
            if (n8 < (n9 = (object2 = ((BaseQuickAdapter)object2).getData()).size())) {
                OperateItem operateItem;
                object2 = trendingFragment.k;
                if (object2 == null) {
                    Intrinsics.z(string2);
                    n9 = 0;
                    object2 = null;
                }
                object2 = ((BaseQuickAdapter)object2).getData();
                OperateItem operateItem2 = operateItem;
                String string3 = PostItemType.NO_NETWORK.getValue();
                int n10 = 0x7FFFFFFD;
                Object object3 = operateItem;
                operateItem = null;
                operateItem2(null, string3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n10, null);
                object2.add(n8, operateItem2);
                object3 = trendingFragment.k;
                if (object3 == null) {
                    Intrinsics.z(string2);
                    object3 = null;
                }
                ((RecyclerView$Adapter)object3).notifyItemInserted(n8);
            }
        }
    }

    public static final /* synthetic */ boolean Y0(TrendingFragment trendingFragment) {
        return trendingFragment.I1();
    }

    private final void Y1(boolean n8) {
        Object object;
        if (n8 != 0) {
            int n9;
            object = this.k;
            if (object == null) {
                Intrinsics.z("mAdapter");
                n8 = 0;
                object = null;
            }
            if ((n8 = (object = ((BaseQuickAdapter)object).getData()).size()) <= (n9 = 2)) {
                this.showProgress();
            }
        }
        object = PreloadTrendingData.n.a();
        Context context = this.requireContext();
        Intrinsics.g(context, "requireContext(...)");
        ((PreloadTrendingData)object).U(context);
    }

    public static final /* synthetic */ void Z0(TrendingFragment trendingFragment) {
        trendingFragment.X1();
    }

    static /* synthetic */ void Z1(TrendingFragment trendingFragment, boolean bl, int n8, Object object) {
        int n9;
        int n10 = 1;
        if ((var2_3 &= n10) != 0) {
            n9 = n10;
        }
        trendingFragment.Y1(n9 != 0);
    }

    public static final /* synthetic */ void a1(TrendingFragment trendingFragment, boolean bl) {
        trendingFragment.Y1(bl);
    }

    private final void a2() {
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).b) != null) {
            ((BiddingFloatingIrregularView)object).loadAd();
        }
    }

    public static final /* synthetic */ void b1(TrendingFragment trendingFragment) {
        trendingFragment.j2();
    }

    private final void b2() {
        int n8 = this.i;
        if (n8 <= 0) {
            n8 = 12;
        }
        TrendingViewModel trendingViewModel = this.j;
        if (trendingViewModel != null) {
            boolean bl;
            String string2 = this.h;
            com.transsion.home.adapter.trending.b b9 = this.k;
            if (b9 == null) {
                Intrinsics.z("mAdapter");
                bl = false;
                b9 = null;
            }
            bl = b9.T1();
            trendingViewModel.Y(string2, n8, bl);
        }
    }

    public static final /* synthetic */ void c1(TrendingFragment trendingFragment, int n8) {
        trendingFragment.l2(n8);
    }

    private final void c2() {
        Handler handler = this.A;
        u1 u12 = null;
        handler.removeCallbacksAndMessages(null);
        boolean bl = this.y;
        if (!bl) {
            handler = this.A;
            u12 = new u1(this);
            long l8 = 500L;
            handler.postDelayed(u12, l8);
        }
    }

    public static final /* synthetic */ void d1(TrendingFragment trendingFragment, boolean bl) {
        trendingFragment.y = bl;
    }

    private static final void d2(TrendingFragment e9) {
        boolean bl = (e9 = ((Fragment)e9).getActivity()) instanceof BaseActivity;
        if ((e9 = bl ? (BaseActivity)e9 : null) != null) {
            ((BaseActivity)e9).loadTwoLevelAd();
        }
    }

    public static final /* synthetic */ void e1(TrendingFragment trendingFragment, float f9) {
        trendingFragment.o2(f9);
    }

    private static final Unit e2(TrendingFragment object, Function1 stringArray) {
        String string2 = "callback";
        Intrinsics.h(stringArray, string2);
        ((TrendingFragment)object).s = stringArray;
        object = ((TrendingFragment)object).t;
        if (object != null) {
            string2 = "android.permission.WRITE_CALENDAR";
            stringArray = new String[]{"android.permission.READ_CALENDAR", string2};
            ((androidx.activity.result.b)object).a(stringArray);
        }
        return Unit.a;
    }

    private final void f1(List list2, TrendingRespItem trendingRespItem) {
        int n8;
        Object object = trendingRespItem.getType();
        Object object2 = TrendingRespItemType.SUBJECT;
        int n9 = object2.getValue();
        if (object != null && (n8 = ((Integer)object).intValue()) == n9 && (object = trendingRespItem.getSubject()) != null) {
            object2 = object;
            String string2 = PostItemType.SUBJECT.getValue();
            Subject subject = trendingRespItem.getSubject();
            int n10 = 2147479549;
            object = new OperateItem(null, string2, null, null, null, null, null, null, null, null, null, null, subject, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n10, null);
            object2 = list2;
            list2.add(object);
        }
    }

    private static final void f2(int n8, int n9, TrendingFragment trendingFragment, OperateItem operateItem) {
        com.transsion.home.adapter.trending.b b9 = null;
        String string2 = "mAdapter";
        if (n8 >= 0 && n8 <= n9) {
            com.transsion.home.adapter.trending.b b10 = trendingFragment.k;
            if (b10 == null) {
                Intrinsics.z(string2);
            } else {
                b9 = b10;
            }
            b9.n(n8, operateItem);
        } else {
            com.transsion.home.adapter.trending.b b11 = trendingFragment.k;
            if (b11 == null) {
                Intrinsics.z(string2);
            } else {
                b9 = b11;
            }
            b9.p(operateItem);
        }
    }

    private final void g1() {
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).d) != null) {
            TrendingFragment$b trendingFragment$b = new TrendingFragment$b(this);
            ((RecyclerView)object).addOnScrollListener(trendingFragment$b);
        }
    }

    private final void g2() {
        block12: {
            Object object;
            int n8;
            Object object2;
            Object object3;
            block15: {
                boolean bl;
                block13: {
                    block14: {
                        String string2;
                        bl = this.y;
                        if (!bl) break block12;
                        object3 = (z)this.getMViewBinding();
                        object2 = null;
                        if (object3 != null && (object3 = ((z)object3).e) != null) {
                            object3 = ((CustomSwipeRefreshLayout)object3).getCurrentState();
                        } else {
                            bl = false;
                            object3 = null;
                        }
                        if (object3 == null) break block12;
                        n8 = ((String)object3).hashCode();
                        int n9 = -1435393951;
                        object = "IDLE";
                        if (n8 == n9) break block13;
                        n9 = 2242516;
                        if (n8 == n9) break block14;
                        n9 = 1803427515;
                        if (n8 == n9 && (bl = ((String)object3).equals(string2 = "REFRESH"))) {
                            object3 = CustomSwipeRefreshLayout.Companion;
                            bl = ((CustomSwipeRefreshLayout$a)object3).b();
                            object3 = bl ? "HOVER_FULL" : "HOVER_HALF";
                            n8 = this.isVisible() ? 1 : 0;
                            if (n8 != 0) {
                                object = object3;
                            }
                            if ((n8 = (object3 = this.getActivity()) instanceof BaseActivity) != 0) {
                                object2 = object3;
                                object2 = (BaseActivity)object3;
                            }
                            if (object2 != null) {
                                ((BaseActivity)object2).onAction((String)object, 0.0f, 0.0f);
                            }
                        }
                        break block12;
                    }
                    bl = ((String)object3).equals(object);
                    if (bl) break block15;
                    break block12;
                }
                String string3 = "SECOND_FLOOR";
                bl = ((String)object3).equals(string3);
                if (!bl) break block12;
            }
            if ((n8 = (object3 = this.getActivity()) instanceof BaseActivity) != 0) {
                object2 = object3;
                object2 = (BaseActivity)object3;
            }
            if (object2 != null) {
                ((BaseActivity)object2).onAction((String)object, 0.0f, 0.0f);
            }
        }
    }

    private final View getEmptyView(Context object) {
        DefaultView defaultView = new DefaultView((Context)object);
        defaultView.setDefaultImageViewVisibility(0);
        int n8 = R$mipmap.ic_no_content;
        defaultView.setDefaultImage(n8);
        n8 = com.tn.lib.widget.R$string.no_content;
        Object object2 = ((Context)object).getString(n8);
        String string2 = "getString(...)";
        Intrinsics.g(object2, string2);
        defaultView.setDescText((CharSequence)object2);
        object2 = DefaultView$DefaultViewStyle.STYLE_IMAGE_DESC_BTN;
        defaultView.setStyle((DefaultView$DefaultViewStyle)((Object)object2));
        defaultView.setBtnVisibility(0);
        n8 = R$string.retry_text;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, string2);
        defaultView.setBtnText((CharSequence)object);
        object = new l1(this, defaultView);
        defaultView.setBtnClickListener((View.OnClickListener)object);
        defaultView.setVisibility(0);
        return defaultView;
    }

    private final String getPageName() {
        return this.C1();
    }

    private final void h1() {
        boolean bl;
        Object object = (z)this.getMViewBinding();
        String string2 = "IDLE";
        if (object != null && (object = ((z)object).e) != null) {
            ((CustomSwipeRefreshLayout)object).setCurrentState(string2);
        }
        if ((object = (bl = (object = this.getActivity()) instanceof BaseActivity) ? (BaseActivity)object : null) != null) {
            bl = false;
            ((BaseActivity)object).onAction(string2, 0.0f, 0.0f);
        }
    }

    private final void hideProgress() {
        boolean bl;
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).c) != null && (object = ((m0)object).h) != null) {
            c.g((View)object);
        }
        object = (z)this.getMViewBinding();
        boolean bl2 = true;
        if (object != null && (object = ((z)object).e) != null) {
            ((SwipeRefreshLayout)object).setEnabled(bl2);
        }
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).e) != null && (bl = ((SwipeRefreshLayout)object).isRefreshing()) == bl2) {
            object = (z)this.getMViewBinding();
            if (object != null && (object = ((z)object).e) != null) {
                bl2 = false;
                ((SwipeRefreshLayout)object).setRefreshing(false);
            }
            this.g2();
        }
    }

    private final void i1() {
        Object object = new d1(this);
        Object object2 = lg.a.a;
        PreloadTrendingData$a preloadTrendingData$a = PreloadTrendingData.n;
        Object object3 = preloadTrendingData$a.a().J();
        Object object4 = preloadTrendingData$a.a().K();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("preObserve fragment:");
        stringBuilder.append(this);
        stringBuilder.append(" ");
        stringBuilder.append(object3);
        stringBuilder.append("  ");
        stringBuilder.append(object4);
        object4 = stringBuilder.toString();
        a$a.f((a$a)object2, "lgx", (String)object4, false, 4, null);
        object2 = preloadTrendingData$a.a().J();
        object3 = new e1(this, (Function1)object);
        object4 = new TrendingFragment$j((Function1)object3);
        ((LiveData)object2).j(this, (c0)object4);
        object2 = preloadTrendingData$a.a().K();
        object3 = new g1(this, (Function1)object);
        object = new TrendingFragment$j((Function1)object3);
        ((LiveData)object2).j(this, (c0)object);
    }

    private static final void i2(TrendingFragment trendingFragment) {
        Object object = (z)trendingFragment.getMViewBinding();
        if (object != null && (object = ((z)object).e) != null) {
            boolean bl = true;
            ((SwipeRefreshLayout)object).setRefreshing(bl);
        }
        trendingFragment.c0();
    }

    private final void initAd() {
        Object object;
        Object object2 = (z)this.getMViewBinding();
        if (object2 != null && (object2 = ((z)object2).e) != null) {
            object = new c1(this);
            ((View)object2).post((Runnable)object);
        }
        if ((object2 = (z)this.getMViewBinding()) != null && (object2 = ((z)object2).e) != null) {
            object = new TrendingFragment$d(this);
            ((CustomSwipeRefreshLayout)object2).setOnSwipeActionListener((CustomSwipeRefreshLayout$b)object);
        }
    }

    private final void initExposureHelper() {
        String string2 = this.getPageName();
        Object object = new hl.c(string2);
        this.l = object;
        TrendingFragment$e trendingFragment$e = new TrendingFragment$e(this);
        this.g = object = new b(0.6f, trendingFragment$e, false, 4, null);
        ((b)object).l(2);
    }

    private final void initViewModel() {
        Object object;
        Object object2;
        Object object3 = this.j;
        if (object3 != null) {
            object3 = ((TrendingViewModel)object3).X();
            object2 = new a1(this);
            object = new TrendingFragment$j((Function1)object2);
            ((LiveData)object3).j(this, (c0)object);
        }
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        object3 = null;
        TrendingFragment$initViewModel$2 trendingFragment$initViewModel$2 = new TrendingFragment$initViewModel$2(this, null);
        int n8 = 3;
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, trendingFragment$initViewModel$2, n8, null);
        this.i1();
        object2 = this.z1();
        object = this.k;
        if (object == null) {
            object = "mAdapter";
            Intrinsics.z((String)object);
        } else {
            object3 = object;
        }
        HomePreferencesUiHelperKt.o(this, (HomePreferencesViewModel)object2, (BaseProviderMultiAdapter)object3);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit j1(TrendingFragment object, boolean bl) {
        void var7_11;
        Object object2;
        Object object3;
        int n9;
        ArrayList arrayList = ((BaseFragment)object).getLogViewConfig();
        int n10 = 1;
        if (arrayList != null) {
            ((hj.b)((Object)arrayList)).k(n10 != 0);
        }
        if ((arrayList = ((TrendingFragment)object).o) != null && (arrayList = ((MainOperateData)((Object)arrayList)).getGroupPos()) != null) {
            n9 = (Integer)((Object)arrayList);
        } else {
            n9 = 0;
            arrayList = null;
        }
        if (n9 > 0 && (arrayList = ((TrendingFragment)object).j) != null) {
            ((TrendingViewModel)((Object)arrayList)).T(bl);
        }
        arrayList = new ArrayList();
        super.F1(arrayList);
        Object object4 = ((BaseHomeSubFragment)object).d0();
        if (object4 != null) {
            object3 = super.z1();
            ((HomePreferencesViewModel)object3).E((String)object4, arrayList);
        }
        if ((object4 = ((TrendingFragment)object).o) != null) {
            object4 = ((MainOperateData)object4).getOps();
        } else {
            boolean n8 = false;
            object4 = null;
        }
        rl.h.c(arrayList, (String)object4);
        boolean bl2 = super.J1(arrayList);
        object3 = (z)((BaseFragment)object).getMViewBinding();
        if (object3 != null && (object3 = ((z)object3).d) != null) {
            object2 = new j1((TrendingFragment)object, arrayList, bl2);
            ((View)object3).post((Runnable)object2);
        }
        if ((object4 = (z)((BaseFragment)object).getMViewBinding()) != null && (object4 = ((z)object4).d) != null && (object4 = ((View)object4).getViewTreeObserver()) != null) {
            object3 = new TrendingFragment$c((TrendingFragment)object);
            ((ViewTreeObserver)object4).addOnPreDrawListener((ViewTreeObserver.OnPreDrawListener)object3);
        }
        object2 = lg.a.a;
        object4 = new StringBuilder();
        object3 = "hide1 fragment:";
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(object);
        String string2 = ((StringBuilder)object4).toString();
        int n8 = 4;
        String string3 = "lgx";
        a$a.f((a$a)object2, string3, string2, false, n8, null);
        super.hideProgress();
        object4 = (z)((BaseFragment)object).getMViewBinding();
        if (object4 != null && (object4 = ((z)object4).d) != null) {
            int n11 = ((RecyclerView)object4).computeVerticalScrollOffset();
        } else {
            boolean bl3 = false;
            object4 = null;
        }
        int n12 = 10;
        if (var7_11 > n12 && (object = (z)((BaseFragment)object).getMViewBinding()) != null && (object = ((z)object).d) != null) {
            ((RecyclerView)object).scrollBy(0, n10);
        }
        if (!bl) {
            com.transsion.home.preload.c.b(arrayList);
        }
        return Unit.a;
    }

    private final void j2() {
        int n8 = this.B1();
        if (n8 >= 0) {
            int n9;
            Object object = this.k;
            Object object2 = null;
            String string2 = "mAdapter";
            if (object == null) {
                Intrinsics.z(string2);
                n9 = 0;
                object = null;
            }
            if (n8 < (n9 = (object = ((BaseQuickAdapter)object).getData()).size())) {
                object = this.k;
                if (object == null) {
                    Intrinsics.z(string2);
                    n9 = 0;
                    object = null;
                }
                ((BaseQuickAdapter)object).getData().remove(n8);
                object = this.k;
                if (object == null) {
                    Intrinsics.z(string2);
                } else {
                    object2 = object;
                }
                ((RecyclerView$Adapter)object2).notifyItemRemoved(n8);
            }
        }
    }

    private static final void k1(TrendingFragment trendingFragment, List collection, boolean bl) {
        com.transsion.home.adapter.trending.b b9 = trendingFragment.k;
        if (b9 == null) {
            Intrinsics.z("mAdapter");
            b9 = null;
        }
        collection = collection;
        b9.n1(collection);
        trendingFragment.W1(null);
        TrendingFragment.q1(trendingFragment, bl, 0, 2, null);
    }

    private final List k2(List object) {
        boolean bl;
        Object object2;
        Object object3;
        int n8;
        ArrayList arrayList = new ArrayList();
        Object object4 = this.k;
        if (object4 == null) {
            Intrinsics.z("mAdapter");
            object4 = null;
        }
        object4 = ((BaseQuickAdapter)object4).getData();
        Object object5 = new ArrayList();
        object4 = object4.iterator();
        while ((n8 = object4.hasNext()) != 0) {
            object3 = object4.next();
            object2 = object3;
            object2 = ((OperateItem)object3).getFeedsSubject();
            if (object2 == null) continue;
            object5.add(object3);
        }
        n8 = CollectionsKt.v(object5, 10);
        object4 = new Object(n8);
        object5 = object5.iterator();
        while ((n8 = (int)(object5.hasNext() ? 1 : 0)) != 0) {
            object3 = ((OperateItem)object5.next()).getFeedsSubject();
            if (object3 != null) {
                object3 = ((Subject)object3).getSubjectId();
            } else {
                n8 = 0;
                object3 = null;
            }
            object4.add(object3);
        }
        object = object.iterator();
        while (bl = object.hasNext()) {
            object5 = (TrendingRespItem)object.next();
            object3 = ((TrendingRespItem)object5).getSubject();
            if (object3 != null) {
                object3 = ((TrendingRespItem)object5).getSubject();
                if (object3 != null) {
                    object3 = ((Subject)object3).getSubjectId();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                n8 = object4.contains(object3) ? 1 : 0;
                if (n8 != 0) {
                    object2 = lg.a.a;
                    object3 = ((TrendingRespItem)object5).getSubject();
                    if (object3 != null) {
                        object3 = ((Subject)object3).getTitle();
                    } else {
                        n8 = 0;
                        object3 = null;
                    }
                    object5 = ((TrendingRespItem)object5).getSubject();
                    if (object5 != null) {
                        object5 = ((Subject)object5).getSubjectId();
                    } else {
                        bl = false;
                        object5 = null;
                    }
                    CharSequence charSequence = new StringBuilder();
                    charSequence.append("find same item title...");
                    charSequence.append((String)object3);
                    object3 = " id  ";
                    charSequence.append((String)object3);
                    charSequence.append((String)object5);
                    String string2 = charSequence.toString();
                    int n9 = 4;
                    charSequence = "Trending";
                    a$a.f(object2, (String)charSequence, string2, false, n9, null);
                    continue;
                }
            }
            this.f1(arrayList, (TrendingRespItem)object5);
        }
        return arrayList;
    }

    private static final Unit l1(TrendingFragment object, Function1 function1, MainOperateData mainOperateData) {
        int n8;
        Object object2 = lg.a.a;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("observe1 fragment:");
        ((StringBuilder)object3).append(object);
        Object object4 = ((StringBuilder)object3).toString();
        int n9 = 4;
        String string2 = null;
        a$a.f((a$a)object2, "lgx", (String)object4, false, n9, null);
        object2 = ((BaseFragment)object).getLogViewConfig();
        object3 = null;
        if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
            if (mainOperateData != null && (object4 = mainOperateData.getItems()) != null) {
                int n10 = object4.size();
                object4 = n10;
            } else {
                boolean bl = false;
                object4 = null;
            }
            object4 = String.valueOf(object4);
            string2 = "enterCache";
            object2.put(string2, object4);
        }
        if ((object2 = ((TrendingFragment)object).k) == null) {
            Intrinsics.z("mAdapter");
            n8 = 0;
            object2 = null;
        }
        if ((n8 = (object2 = ((BaseQuickAdapter)object2).getData()).size()) == 0) {
            if (mainOperateData != null) {
                object3 = mainOperateData.getItems();
            }
            if ((object3 = (Collection)object3) != null && (n8 = (int)(object3.isEmpty() ? 1 : 0)) == 0) {
                ((TrendingFragment)object).o = mainOperateData;
                object = Boolean.TRUE;
                function1.invoke(object);
            }
        }
        return Unit.a;
    }

    private final void l2(int n8) {
        int n9;
        Object object = this.getLogViewConfig();
        String string2 = "scrollPosition";
        if (object != null && (object = ((hj.b)object).g()) != null && (object = (String)((HashMap)object).get(string2)) != null && (object = StringsKt.v((String)object)) != null) {
            n9 = (Integer)object;
        } else {
            n9 = 0;
            object = null;
        }
        Object object2 = this.getLogViewConfig();
        if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
            n8 = RangesKt.f(n9, n8);
            String string3 = String.valueOf(n8);
            object2.put(string2, string3);
        }
    }

    private static final Unit m1(TrendingFragment object, Function1 function1, MainOperateData object2) {
        int n8;
        int n9;
        int n10;
        Object object3 = lg.a.a;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("observe2 fragment:");
        ((StringBuilder)object4).append(object);
        Object object5 = ((StringBuilder)object4).toString();
        int n11 = 4;
        int n12 = 0;
        Object object6 = null;
        int n13 = 0;
        Object object7 = null;
        object4 = object3;
        a$a.f((a$a)object3, "lgx", (String)object5, false, n11, null);
        object4 = (MainOperateData)PreloadTrendingData.n.a().J().f();
        if (object4 != null && (object5 = ((MainOperateData)object4).getItems()) != null) {
            n10 = object5.size();
            object5 = n10;
        } else {
            n10 = 0;
            object5 = null;
        }
        if (object2 != null && (object7 = ((MainOperateData)object2).getItems()) != null) {
            n13 = object7.size();
            object7 = n13;
        } else {
            n13 = 0;
            object7 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        object6 = "operating preload cache ";
        stringBuilder.append((String)object6);
        stringBuilder.append(object5);
        stringBuilder.append("  net:");
        stringBuilder.append(object7);
        object5 = stringBuilder.toString();
        object7 = "PreloadTrending";
        n11 = 1;
        ((a$a)object3).c((String)object7, (String)object5, n11 != 0);
        object5 = ((BaseFragment)object).getLogViewConfig();
        if (object5 != null && (object5 = ((hj.b)object5).g()) != null) {
            if (object4 != null && (object7 = ((MainOperateData)object4).getItems()) != null) {
                n13 = object7.size();
                object7 = n13;
            } else {
                n13 = 0;
                object7 = null;
            }
            if (object2 != null && (object6 = ((MainOperateData)object2).getItems()) != null) {
                n12 = object6.size();
                object6 = n12;
            } else {
                n12 = 0;
                object6 = null;
            }
            object3 = new StringBuilder();
            String string2 = "cache:";
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append(object7);
            ((StringBuilder)object3).append(" net:");
            ((StringBuilder)object3).append(object6);
            object7 = ((StringBuilder)object3).toString();
            object6 = "enterNet";
            object5.put(object6, object7);
        }
        if (object2 != null) {
            object5 = ((MainOperateData)object2).getItems();
        } else {
            n10 = 0;
            object5 = null;
        }
        object5 = (Collection)object5;
        if (object5 != null && (n10 = (int)(object5.isEmpty() ? 1 : 0)) == 0) {
            ((TrendingFragment)object).o = object2;
        } else {
            object5 = ((TrendingFragment)object).o;
            if (object5 == null) {
                ((TrendingFragment)object).o = object4;
            }
        }
        object4 = ((TrendingFragment)object).k;
        if (object4 == null) {
            Intrinsics.z("mAdapter");
            n9 = 0;
            object4 = null;
        }
        if ((n9 = (object4 = ((BaseQuickAdapter)object4).getData()).size()) > 0 && ((object4 = (z)((BaseFragment)object).getMViewBinding()) == null || (object4 = ((z)object4).e) == null || (n9 = (int)(((SwipeRefreshLayout)object4).isRefreshing() ? 1 : 0)) != n11)) {
            if (object2 != null) {
                object2 = ((MainOperateData)object2).getItems();
            } else {
                n8 = 0;
                object2 = null;
            }
            object2 = (Collection)object2;
            if (object2 == null || (n8 = (int)(object2.isEmpty() ? 1 : 0)) != 0) {
                return Unit.a;
            }
        }
        if ((object2 = ((TrendingFragment)object).o) != null && (object2 = ((MainOperateData)object2).getItems()) != null && (n8 = (object2 = (Collection)object2).isEmpty() ^ n11) == n11) {
            object = Boolean.FALSE;
            function1.invoke(object);
        } else {
            ((TrendingFragment)object).b2();
            int n14 = 3;
            n8 = 0;
            object2 = null;
            TrendingFragment.q1((TrendingFragment)object, false, 0, n14, null);
        }
        return Unit.a;
    }

    private final void n1() {
        b b9 = this.g;
        if (b9 != null) {
            b9.e();
        }
    }

    private static final Unit n2(TrendingFragment object, String string2) {
        String string3 = "state";
        Intrinsics.h(string2, string3);
        object = (z)((BaseFragment)object).getMViewBinding();
        if (object != null && (object = ((z)object).e) != null) {
            ((CustomSwipeRefreshLayout)object).setCurrentState(string2);
        }
        return Unit.a;
    }

    private static final IFissionProvider o1() {
        Object[] objectArray = new Object[]{};
        return (IFissionProvider)TheRouter.d(IFissionProvider.class, objectArray);
    }

    private final void o2(float f9) {
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).f) != null) {
            ((View)object).setAlpha(f9);
        }
    }

    private final void p1(boolean n8, int n9) {
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).e) != null) {
            int n10;
            Object object2 = ((View)object).getLayoutParams();
            boolean bl = object2 instanceof FrameLayout.LayoutParams;
            if (bl) {
                object2 = (FrameLayout.LayoutParams)object2;
            } else {
                n10 = 0;
                object2 = null;
            }
            if (object2 == null) {
                n10 = 2;
                if (n9 < n10) {
                    object2 = new t1(this, n8 != 0, n9);
                    ((View)object).post((Runnable)object2);
                }
                return;
            }
            n9 = 1112014848;
            float f9 = 50.0f;
            object = null;
            if (n8 != 0) {
                ((FrameLayout.LayoutParams)object2).topMargin = 0;
                Object object3 = (z)this.getMViewBinding();
                if (object3 != null && (object3 = ((z)object3).e) != null) {
                    n10 = this.n;
                    n9 = a0.a(f9) + n10;
                    ((SwipeRefreshLayout)object3).setProgressViewOffset(false, n10, n9);
                }
                object3 = null;
                this.o2(0.0f);
                n8 = 1;
                float f10 = Float.MIN_VALUE;
                this.b0(n8 != 0);
            } else {
                float f11;
                Object object4 = (z)this.getMViewBinding();
                if (object4 != null && (object4 = ((z)object4).f) != null) {
                    n8 = ((View)object4).getHeight();
                } else {
                    n8 = 0;
                    object4 = null;
                    f11 = 0.0f;
                }
                if (n8 <= 0) {
                    n8 = this.n;
                }
                ((FrameLayout.LayoutParams)object2).topMargin = n8;
                object4 = (z)this.getMViewBinding();
                if (object4 != null && (object4 = ((z)object4).e) != null) {
                    n9 = a0.a(f9);
                    ((SwipeRefreshLayout)object4).setProgressViewOffset(false, 0, n9);
                }
                n8 = 1065353216;
                f11 = 1.0f;
                this.o2(f11);
                this.b0(false);
            }
        }
    }

    private final void p2() {
        Handler handler = this.m;
        k1 k12 = new k1(this);
        handler.postDelayed(k12, 200L);
    }

    static /* synthetic */ void q1(TrendingFragment trendingFragment, boolean bl, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            bl = trendingFragment.I1();
        }
        if ((n9 &= 2) != 0) {
            n8 = 0;
        }
        trendingFragment.p1(bl, n8);
    }

    private static final void q2(TrendingFragment object) {
        Object object2;
        boolean bl = ((Fragment)object).isDetached();
        if (!bl && (bl = ((Fragment)object).isAdded()) && (object2 = ((Fragment)object).getContext()) != null) {
            ((TrendingFragment)object).hideProgress();
            object2 = ((Fragment)object).requireContext();
            String string2 = "requireContext(...)";
            Intrinsics.g(object2, string2);
            object2 = ((TrendingFragment)object).t1((Context)object2);
            object = ((TrendingFragment)object).k;
            if (object == null) {
                Intrinsics.z("mAdapter");
                object = null;
            }
            ((BaseQuickAdapter)object).Y0((View)object2);
        }
    }

    public static /* synthetic */ Unit r0(TrendingFragment trendingFragment, Function1 function1, MainOperateData mainOperateData) {
        return TrendingFragment.m1(trendingFragment, function1, mainOperateData);
    }

    private static final void r1(TrendingFragment trendingFragment, boolean bl, int n8) {
        boolean bl2 = trendingFragment.isAdded();
        if (bl2) {
            trendingFragment.p1(bl, ++n8);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void r2(TrendingRespData object, boolean bl) {
        Object object2;
        int n8;
        a$a a$a = lg.a.a;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("updateTrendingList baseBean.data=");
        ((StringBuilder)object3).append(object);
        Object object4 = ((StringBuilder)object3).toString();
        int n9 = 4;
        CharSequence charSequence = "PreloadTrending";
        object3 = a$a;
        a$a.f(a$a, (String)charSequence, (String)object4, false, n9, null);
        String string2 = "mAdapter";
        Object object5 = null;
        if (object == null) {
            boolean bl2;
            object = this.o;
            if (object != null) {
                object = ((MainOperateData)object).getItems();
            } else {
                bl2 = false;
                object = null;
            }
            object = (Collection)object;
            if (object == null || (bl2 = object.isEmpty())) {
                this.p2();
            }
            if ((object = this.k) == null) {
                Intrinsics.z(string2);
                bl2 = false;
                object = null;
            }
            if (!(bl2 = ((f)(object = ((BaseQuickAdapter)object).h0())).r())) return;
            object = this.k;
            if (object == null) {
                Intrinsics.z(string2);
            } else {
                object5 = object;
            }
            object = ((BaseQuickAdapter)object5).h0();
            ((f)object).v();
            return;
        }
        this.hideProgress();
        object3 = ((TrendingRespData)object).getItems();
        if (object3 != null) {
            n8 = object3.size();
            object3 = n8;
        } else {
            n8 = 0;
            object3 = null;
        }
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("updateTrendingList subjectBean ");
        ((StringBuilder)charSequence).append(object3);
        object4 = ((StringBuilder)charSequence).toString();
        n9 = 4;
        charSequence = "TrendingFragment";
        object3 = a$a;
        a$a.f(a$a, (String)charSequence, (String)object4, false, n9, null);
        object3 = ((TrendingRespData)object).getPager();
        n8 = object3 != null && (object3 = ((Pager)object3).getPerPage()) != null ? (Integer)object3 : this.i;
        this.i = n8;
        object3 = ((TrendingRespData)object).getPager();
        if (object3 == null || (object3 = ((Pager)object3).getNextPage()) == null) {
            object3 = "1";
        }
        this.h = object3;
        object = ((TrendingRespData)object).getItems();
        if (bl) {
            boolean bl3;
            object2 = object;
            object2 = (Collection)object;
            if (object2 != null && !(bl3 = object2.isEmpty())) {
                object2 = new ArrayList();
                object = object.iterator();
                while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                    object3 = (TrendingRespItem)object.next();
                    this.f1((List)object2, (TrendingRespItem)object3);
                }
                object = this.k;
                if (object == null) {
                    Intrinsics.z(string2);
                } else {
                    object5 = object;
                }
                ((com.transsion.home.adapter.trending.b)object5).n1((Collection)object2);
                return;
            }
        }
        if ((object2 = this.k) == null) {
            Intrinsics.z(string2);
        } else {
            object5 = object2;
        }
        object2 = ((BaseQuickAdapter)object5).getData();
        int n10 = object2.size();
        if (n10 == 0) {
            boolean bl4;
            object2 = object;
            object2 = (Collection)object;
            if (object2 == null || (bl4 = object2.isEmpty())) {
                this.showEmpty();
                return;
            }
        }
        long l8 = 200L;
        if (object == null) {
            object = this.m;
            object2 = new h1(this);
            ((Handler)object).postDelayed((Runnable)object2, l8);
            return;
        }
        object = this.k2((List)object);
        com.transsion.home.preload.c.a(this.getContext(), (List)object);
        object2 = this.m;
        object4 = new i1(this, (List)object);
        ((Handler)object2).postDelayed((Runnable)object4, l8);
    }

    public static /* synthetic */ void s0(TrendingFragment trendingFragment) {
        TrendingFragment.s2(trendingFragment);
    }

    private static final void s1(TrendingFragment trendingFragment, DefaultView defaultView, View view) {
        TrendingFragment.Z1(trendingFragment, false, 1, null);
        defaultView.setVisibility(8);
    }

    private static final void s2(TrendingFragment object) {
        object = ((TrendingFragment)object).k;
        if (object == null) {
            Intrinsics.z("mAdapter");
            object = null;
        }
        ((BaseQuickAdapter)object).h0().v();
    }

    private final void showEmpty() {
        this.hideProgress();
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        object = this.getEmptyView((Context)object);
        com.transsion.home.adapter.trending.b b9 = this.k;
        if (b9 == null) {
            Intrinsics.z("mAdapter");
            b9 = null;
        }
        b9.Y0((View)object);
    }

    private final void showProgress() {
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).c) != null && (object = ((m0)object).h) != null) {
            c.k((View)object);
        }
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).e) != null) {
            ((SwipeRefreshLayout)object).setEnabled(false);
        }
    }

    public static /* synthetic */ Unit t0(TrendingFragment trendingFragment, boolean bl) {
        return TrendingFragment.j1(trendingFragment, bl);
    }

    private final View t1(Context object) {
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView((Context)object);
        this.v = noNetworkBigView;
        int n8 = -1;
        object = new ViewGroup.LayoutParams(n8, n8);
        noNetworkBigView.setLayoutParams((ViewGroup.LayoutParams)object);
        NoNetworkBigView.showTitle$default(noNetworkBigView, false, null, 2, null);
        object = new m1(this);
        noNetworkBigView.retry((Function0)object);
        object = new n1(this);
        noNetworkBigView.goToSetting((Function0)object);
        com.tn.lib.view.r.a(this.getPageName());
        return noNetworkBigView;
    }

    private static final void t2(TrendingFragment object, List object2) {
        boolean bl;
        Object object3 = ((Fragment)object).getContext();
        if (object3 == null) {
            return;
        }
        boolean bl2 = object2.isEmpty();
        String string2 = "mAdapter";
        Object object4 = null;
        if (bl2) {
            object = ((TrendingFragment)object).k;
            if (object == null) {
                Intrinsics.z(string2);
                object = null;
            }
            r6.f.u(((BaseQuickAdapter)object).h0(), false, 1, null);
            return;
        }
        object3 = ((TrendingFragment)object).k;
        if (object3 == null) {
            Intrinsics.z(string2);
            bl2 = false;
            object3 = null;
        }
        object2 = (Collection)object2;
        ((BaseQuickAdapter)object3).q((Collection)object2);
        object2 = ((TrendingFragment)object).k;
        if (object2 == null) {
            Intrinsics.z(string2);
            bl = false;
            object2 = null;
        }
        if (bl = ((f)(object2 = ((BaseQuickAdapter)object2).h0())).r()) {
            object = ((TrendingFragment)object).k;
            if (object == null) {
                Intrinsics.z(string2);
            } else {
                object4 = object;
            }
            object = ((BaseQuickAdapter)object4).h0();
            ((f)object).s();
        }
    }

    public static /* synthetic */ void u0(TrendingFragment trendingFragment) {
        TrendingFragment.q2(trendingFragment);
    }

    private static final Unit u1(TrendingFragment trendingFragment) {
        TrendingFragment.Z1(trendingFragment, false, 1, null);
        com.tn.lib.view.r.b(trendingFragment.getPageName());
        return Unit.a;
    }

    public static /* synthetic */ IFissionProvider v0() {
        return TrendingFragment.o1();
    }

    private static final Unit v1(TrendingFragment trendingFragment) {
        com.tn.lib.view.r.c(trendingFragment.getPageName());
        return Unit.a;
    }

    public static /* synthetic */ Unit w0(TrendingFragment trendingFragment) {
        return TrendingFragment.N1(trendingFragment);
    }

    private final String w1() {
        return a.a.b();
    }

    public static /* synthetic */ void x0(TrendingFragment trendingFragment) {
        TrendingFragment.d2(trendingFragment);
    }

    private final IFissionProvider x1() {
        return (IFissionProvider)this.q.getValue();
    }

    public static /* synthetic */ void y0(TrendingFragment trendingFragment) {
        TrendingFragment.S1(trendingFragment);
    }

    private final float y1() {
        float f9;
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).f) != null) {
            f9 = ((View)object).getAlpha();
        } else {
            f9 = 0.0f;
            object = null;
        }
        return f9;
    }

    public static /* synthetic */ void z0(TrendingFragment trendingFragment) {
        TrendingFragment.O1(trendingFragment);
    }

    private final HomePreferencesViewModel z1() {
        return (HomePreferencesViewModel)this.r.getValue();
    }

    public final hl.c D1() {
        return this.l;
    }

    public z E1(LayoutInflater object) {
        boolean bl;
        Boolean bl2;
        Intrinsics.h(object, "inflater");
        Object object2 = this.getActivity();
        Intrinsics.f(object2, "null cannot be cast to non-null type com.transsion.home.preload.MainXMLPreload");
        object2 = ((com.transsion.home.preload.a)object2).d();
        View view = null;
        if (object2 != null) {
            boolean bl3 = object2.e();
            bl2 = bl3;
        } else {
            boolean bl4 = false;
            bl2 = null;
        }
        if (object2 != null) {
            view = object2.f();
        }
        if (view != null && (bl = Intrinsics.c(bl2, object2 = Boolean.FALSE))) {
            a$a.f(lg.a.a, "MainXMLPreload", "postlist root ", false, 4, null);
            object = gl.z.a(view);
            Intrinsics.g(object, "bind(...)");
            return object;
        }
        object = gl.z.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void c0() {
        super.c0();
        Object object = this.i0();
        if (object != null) {
            boolean bl = true;
            ((BiddingListManager)object).C(bl);
        }
        this.h = "1";
        object = this.getContext();
        if (object != null) {
            boolean bl;
            PreloadTrendingData preloadTrendingData = PreloadTrendingData.n.a();
            Object object2 = this.o;
            if (object2 == null || (object2 = ((MainOperateData)object2).getVersion()) == null) {
                object2 = "";
            }
            if (!(bl = preloadTrendingData.X((Context)object, (String)object2))) {
                this.hideProgress();
            }
        }
    }

    public RecyclerView f0() {
        Object object = (z)this.getMViewBinding();
        object = object != null ? ((z)object).d : null;
        return object;
    }

    public String g0() {
        return this.w1();
    }

    public final void h2() {
        boolean bl = this.isAdded();
        if (bl) {
            r1 r12;
            Object object = (z)this.getMViewBinding();
            if (object != null && (object = ((z)object).d) != null) {
                r12 = null;
                ((RecyclerView)object).scrollToPosition(0);
            }
            if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).e) != null) {
                r12 = new r1(this);
                ((View)object).post(r12);
            }
        }
    }

    public void initView(View object, Bundle object2) {
        Object object3;
        int n8;
        int n9;
        Object object4;
        Object object5 = "view";
        Intrinsics.h(object, (String)object5);
        super.initView((View)object, (Bundle)object2);
        object = this.j;
        if (object != null) {
            object5 = this.getPageName();
            ((AbsSubjectListViewModel)object).N((String)object5);
        }
        this.M1();
        object = AppStartReport.a;
        ((AppStartReport)object).l("trending_list");
        this.initViewModel();
        ((AppStartReport)object).l("trending_vm");
        object5 = new TrendingFragment$h(this);
        this.setNetListener((n)object5);
        object5 = (z)this.getMViewBinding();
        if (object5 != null && (object5 = ((z)object5).d) != null && (object5 = ((View)object5).getViewTreeObserver()) != null) {
            object4 = new TrendingFragment$i(this);
            ((ViewTreeObserver)object5).addOnPreDrawListener((ViewTreeObserver.OnPreDrawListener)object4);
        }
        object5 = new f.h();
        object4 = new u0(this);
        this.t = object5 = this.registerForActivityResult((f.a)object5, (androidx.activity.result.a)object4);
        this.g1();
        this.n = n9 = this.h0();
        object5 = (z)this.getMViewBinding();
        if (object5 != null && (object5 = ((z)object5).f) != null && (object5 = ((View)object5).getLayoutParams()) != null) {
            ((ViewGroup.LayoutParams)object5).height = n8 = this.n;
        }
        object5 = (z)this.getMViewBinding();
        n8 = 0;
        object4 = null;
        if (object5 != null && (object5 = ((z)object5).e) != null) {
            object5 = ((View)object5).getLayoutParams();
        } else {
            n9 = 0;
            object5 = null;
        }
        int n10 = object5 instanceof FrameLayout.LayoutParams;
        if (n10 != 0) {
            object5 = (FrameLayout.LayoutParams)object5;
        } else {
            n9 = 0;
            object5 = null;
        }
        if (object5 != null) {
            ((FrameLayout.LayoutParams)object5).topMargin = n10 = this.n;
            object3 = (z)this.getMViewBinding();
            if (object3 != null && (object3 = ((z)object3).e) != null) {
                ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object5);
            }
        }
        if (object2 != null) {
            object5 = "operate_items";
            n10 = 0;
            object3 = null;
            int n11 = ((BaseBundle)object2).getBoolean((String)object5, false);
            if (n11 == (n9 = 1)) {
                Object object6 = lg.a.a;
                int n12 = 4;
                String string2 = "lgx";
                String string3 = "get save instance";
                a$a.f((a$a)object6, string2, string3, false, n12, null);
                object2 = PreloadTrendingData.n.a().L();
                object5 = this.k;
                if (object5 == null) {
                    Intrinsics.z("mAdapter");
                    n9 = 0;
                    object5 = null;
                }
                object6 = object2;
                object6 = (Collection)object2;
                ((com.transsion.home.adapter.trending.b)object5).n1((Collection)object6);
                boolean bl = this.J1((List)object2);
                n9 = 2;
                TrendingFragment.q1(this, bl, 0, n9, null);
            }
        }
        this.initAd();
        ((AppStartReport)object).l("trending_view_init");
    }

    /*
     * Unable to fully structure code
     */
    public void l0(int var1_1, BiddingNativeManager var2_2) {
        block9: {
            block11: {
                block10: {
                    var3_3 = this;
                    var4_4 = var1_1;
                    var5_5 = var2_2;
                    var6_6 = "wrapperNativeManager";
                    Intrinsics.h(var2_2, (String)var6_6);
                    if (var2_2 == null) break block9;
                    var7_7 = var6_6;
                    var8_8 = -1 >>> 1;
                    var9_9 = 0;
                    var10_10 = null;
                    var6_6 = new OperateItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, var8_8, null);
                    var6_6.setNonAdDelegate(var2_2);
                    var5_5 = this.k;
                    var11_11 = false;
                    var7_7 = null;
                    var12_12 = "mAdapter";
                    if (var5_5 == null) {
                        Intrinsics.z((String)var12_12);
                        var13_13 = 0;
                        var5_5 = null;
                    }
                    var5_5 = var5_5.getData();
                    var13_13 = var5_5.size();
                    var10_10 = var3_3.k;
                    if (var10_10 == null) {
                        Intrinsics.z((String)var12_12);
                        var9_9 = 0;
                        var10_10 = null;
                    }
                    if ((var9_9 = var10_10.T1()) == 0) break block10;
                    var9_9 = 1;
                    if (var9_9 > var4_4 || var4_4 >= var13_13) ** GOTO lbl-1000
                    var10_10 = var3_3.k;
                    if (var10_10 == null) {
                        Intrinsics.z((String)var12_12);
                    } else {
                        var7_7 = var10_10;
                    }
                    var7_7 = ((OperateItem)var7_7.getData().get(var4_4)).getType();
                    var12_12 = PostItemType.SUBJECT.getValue();
                    var11_11 = Intrinsics.c(var7_7, var12_12);
                    if (!var11_11) {
                        var7_7 = PostItemType.TRENDING_NATIVE_AD.getValue();
                    } else lbl-1000:
                    // 2 sources

                    {
                        var7_7 = PostItemType.SUBJECT.getValue();
                    }
                    break block11;
                }
                var7_7 = PostItemType.TRENDING_NATIVE_AD.getValue();
            }
            var6_6.setType((String)var7_7);
            var7_7 = var6_6.getType();
            var12_12 = PostItemType.SUBJECT.getValue();
            var11_11 = Intrinsics.c(var7_7, var12_12);
            if (var11_11) {
                var14_14 = this.i0();
                if (var14_14 != null) {
                    var13_13 = 0;
                    var5_5 = null;
                    var14_14.C(false);
                }
                return;
            }
            var7_7 = (z)this.getMViewBinding();
            if (var7_7 != null && (var7_7 = var7_7.d) != null) {
                var12_12 = new b1(var4_4, var13_13, var3_3, (OperateItem)var6_6);
                var7_7.post((Runnable)var12_12);
            }
        }
    }

    public void lazyLoadData() {
        int n8;
        int n9;
        Object object = this.o;
        int n10 = 1;
        if (object != null && (object = ((MainOperateData)object).getItems()) != null && (n9 = (object = (Collection)object).isEmpty() ^ n10) == n10) {
            return;
        }
        a$a a$a = lg.a.a;
        object = this.o;
        if (object == null) {
            n9 = n10;
        } else {
            n9 = 0;
            object = null;
        }
        com.transsion.home.adapter.trending.b b9 = this.k;
        if (b9 == null) {
            Intrinsics.z("mAdapter");
            n8 = 0;
            b9 = null;
        }
        n8 = b9.getData().size();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("lazyLoadData ");
        charSequence.append(n9 != 0);
        charSequence.append(" ");
        charSequence.append(n8);
        object = charSequence.toString();
        a$a.c("PreloadTrending", (String)object, n10 != 0);
        object = new StringBuilder();
        ((StringBuilder)object).append("load1 fragment:");
        ((StringBuilder)object).append(this);
        charSequence = ((StringBuilder)object).toString();
        a$a.f(a$a, "lgx", (String)charSequence, false, 4, null);
        TrendingFragment.Z1(this, false, n10, null);
    }

    public void logResume() {
        super.logResume();
        IFissionProvider iFissionProvider = this.x1();
        if (iFissionProvider != null) {
            int n8 = 1;
            IFissionProvider$a.a(iFissionProvider, false, n8, null);
        }
        if ((iFissionProvider = this.x1()) != null) {
            iFissionProvider.c(false);
        }
        rm.e.a.h();
    }

    public final void m2() {
        FragmentActivity fragmentActivity = this.getActivity();
        boolean bl = fragmentActivity instanceof BaseActivity;
        fragmentActivity = bl ? (BaseActivity)fragmentActivity : null;
        if (fragmentActivity != null) {
            q1 q12 = new q1(this);
            ((BaseActivity)fragmentActivity).setStateCallback(q12);
        }
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onConfigurationChanged(Configuration object) {
        boolean bl;
        Intrinsics.h(object, "newConfig");
        super.onConfigurationChanged((Configuration)object);
        object = this.k;
        Object object2 = null;
        String string2 = "mAdapter";
        if (object == null) {
            Intrinsics.z(string2);
            bl = false;
            object = null;
        }
        if (bl = ((com.transsion.home.adapter.trending.b)object).T1()) {
            object = this.k;
            if (object == null) {
                Intrinsics.z(string2);
            } else {
                object2 = object;
            }
            ((RecyclerView$Adapter)object2).notifyDataSetChanged();
        }
    }

    public void onCreate(Bundle object) {
        AppStartDotState appStartDotState;
        Object object2;
        Object object3 = this.getLogViewConfig();
        if (object3 != null && (object3 = ((hj.b)object3).g()) != null) {
            object2 = "onCreate";
            String string2 = "true";
            object3.put(object2, string2);
        }
        object3 = AppStartReport.a;
        object2 = appStartDotState;
        appStartDotState = new AppStartDotState("trending_create", 0L, 2, null);
        ((AppStartReport)object3).f(appStartDotState);
        super.onCreate((Bundle)object);
        object = new androidx.lifecycle.v0(this);
        this.j = object = (TrendingViewModel)((androidx.lifecycle.v0)object).a(TrendingViewModel.class);
        this.m2();
    }

    public void onDestroy() {
        super.onDestroy();
        this.m.removeCallbacksAndMessages(null);
        rl.c.a.a();
        BannerADDataHelper.a.j();
    }

    public void onDestroyView() {
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean bl) {
        boolean bl2;
        super.onHiddenChanged(bl);
        if (bl) {
            this.h1();
        }
        if (bl2 = this.isResumed()) {
            if (bl) {
                this.logPause();
                this.n1();
            } else {
                this.logResume();
                this.a2();
            }
        }
        com.transsion.baseui.activity.k.h(null, this, bl, null, 9, null);
    }

    public void onPause() {
        super.onPause();
        this.n1();
        com.transsion.baseui.activity.k.l(null, this, null, 5, null);
    }

    public void onResume() {
        int n8;
        int n9;
        super.onResume();
        Object object = lg.a.a;
        Object object2 = this.v;
        if (object2 != null) {
            n9 = ((View)object2).getVisibility();
            object2 = n9;
        } else {
            n9 = 0;
            object2 = null;
        }
        CharSequence charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("visible = ");
        ((StringBuilder)charSequence).append(object2);
        ((StringBuilder)charSequence).append("  ");
        ((StringBuilder)charSequence).append(this);
        charSequence = ((StringBuilder)charSequence).toString();
        int n10 = 4;
        object2 = "TrendingFragment";
        String string2 = null;
        a$a.f((a$a)object, (String)object2, (String)charSequence, false, n10, null);
        object = this.v;
        n9 = 1;
        if (object != null && (n8 = ((View)object).getVisibility()) == 0 && (n8 = (int)(((m)(object = nh.m.a)).e() ? 1 : 0)) != 0) {
            int n11;
            object = this.k;
            if (object == null) {
                Intrinsics.z("mAdapter");
                n8 = 0;
                object = null;
            }
            if ((n8 = (object = ((BaseQuickAdapter)object).getData()).size()) < (n11 = 2)) {
                n8 = 0;
                object = null;
                TrendingFragment.Z1(this, false, n9, null);
            }
        }
        n8 = this.isVisible() ? 1 : 0;
        charSequence = new StringBuilder();
        string2 = "visible=";
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(n8 != 0);
        object = ((StringBuilder)charSequence).toString();
        com.transsion.baseui.activity.k.p(null, this, (String)object, n9, null);
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            charSequence = "scrollPosition";
            string2 = "0";
            object.put(charSequence, string2);
        }
        if ((n8 = (int)(this.z ? 1 : 0)) == 0) {
            this.c2();
            this.a2();
            this.z = n9;
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        int n8;
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        Object object = this.k;
        boolean bl = false;
        Object object2 = null;
        String string2 = "mAdapter";
        if (object == null) {
            Intrinsics.z(string2);
            n8 = 0;
            object = null;
        }
        if ((n8 = (object = ((BaseQuickAdapter)object).getData()).size()) > 0) {
            object = PreloadTrendingData.n.a();
            com.transsion.home.adapter.trending.b b9 = this.k;
            if (b9 == null) {
                Intrinsics.z(string2);
            } else {
                object2 = b9;
            }
            object2 = ((BaseQuickAdapter)object2).getData();
            ((PreloadTrendingData)object).b0((List)object2);
            object = "operate_items";
            bl = true;
            bundle.putBoolean((String)object, bl);
        }
    }

    public void onViewCreated(View object, Bundle parcelable) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)parcelable);
        object = AppStartReport.a;
        parcelable = new AppStartDotState("trending_render", 0L, 2, null);
        ((AppStartReport)object).f((AppStartDotState)parcelable);
    }

    public void p0() {
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).d) != null) {
            ((RecyclerView)object).smoothScrollToPosition(0);
        }
    }
}

