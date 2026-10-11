/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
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
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.DefaultView;
import com.tn.lib.view.DefaultView$DefaultViewStyle;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$mipmap;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.R$string;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.adapter.trending.provider.e;
import com.transsion.home.bean.MainOperateData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.TrendingRespData;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt;
import com.transsion.home.fragment.tab.TrendingUGCFragment$a;
import com.transsion.home.fragment.tab.TrendingUGCFragment$b;
import com.transsion.home.fragment.tab.TrendingUGCFragment$c;
import com.transsion.home.fragment.tab.TrendingUGCFragment$d;
import com.transsion.home.fragment.tab.TrendingUGCFragment$e;
import com.transsion.home.fragment.tab.TrendingUGCFragment$f;
import com.transsion.home.fragment.tab.TrendingUGCFragment$g;
import com.transsion.home.fragment.tab.TrendingUGCFragment$h;
import com.transsion.home.fragment.tab.a2;
import com.transsion.home.fragment.tab.b2;
import com.transsion.home.fragment.tab.c2;
import com.transsion.home.fragment.tab.d2;
import com.transsion.home.fragment.tab.e2;
import com.transsion.home.fragment.tab.f2;
import com.transsion.home.fragment.tab.g2;
import com.transsion.home.fragment.tab.h2;
import com.transsion.home.fragment.tab.i2;
import com.transsion.home.fragment.tab.j2;
import com.transsion.home.fragment.tab.k2;
import com.transsion.home.fragment.tab.l2;
import com.transsion.home.fragment.tab.m2;
import com.transsion.home.fragment.tab.n2;
import com.transsion.home.fragment.tab.o2;
import com.transsion.home.fragment.tab.y1;
import com.transsion.home.fragment.tab.z1;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import com.transsion.home.viewmodel.TrendingUGCViewModel;
import com.transsion.home.viewmodel.TrendingUGCViewModel$a;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import fk.a;
import gl.m0;
import gl.z;
import hl.b;
import hl.d;
import ig.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import nh.m;
import nh.n;
import r6.f;

public final class TrendingUGCFragment
extends BaseHomeSubFragment {
    public static final TrendingUGCFragment$a r;
    public static final int s;
    private b g;
    private final Handler h;
    private d i;
    private com.transsion.home.adapter.operateUGC.b j;
    private TrendingUGCViewModel k;
    private int l;
    private long m;
    private MainOperateData n;
    private final Lazy o;
    private List p;
    private View q;

    static {
        TrendingUGCFragment$a trendingUGCFragment$a;
        r = trendingUGCFragment$a = new TrendingUGCFragment$a(null);
        s = 8;
    }

    public TrendingUGCFragment() {
        Looper looper = Looper.getMainLooper();
        Object object = new Handler(looper);
        this.h = object;
        this.m = -1;
        object = new k2(this);
        this.o = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void A0(TrendingUGCFragment trendingUGCFragment, List list2) {
        TrendingUGCFragment.B1(trendingUGCFragment, list2);
    }

    private static final void A1(TrendingUGCFragment object) {
        object = ((TrendingUGCFragment)object).j;
        if (object == null) {
            Intrinsics.z("mainAdapter");
            object = null;
        }
        ((BaseQuickAdapter)object).h0().v();
    }

    public static /* synthetic */ Unit B0(TrendingUGCFragment trendingUGCFragment, Function1 function1, MainOperateData mainOperateData) {
        return TrendingUGCFragment.l1(trendingUGCFragment, function1, mainOperateData);
    }

    private static final void B1(TrendingUGCFragment object, List object2) {
        Object object3 = ((Fragment)object).getContext();
        if (object3 == null) {
            return;
        }
        boolean bl = object2.isEmpty();
        object3 = "mainAdapter";
        Object object4 = null;
        if (bl) {
            object = ((TrendingUGCFragment)object).j;
            if (object == null) {
                Intrinsics.z((String)object3);
                object = null;
            }
            object = ((BaseQuickAdapter)object).h0();
            bl = false;
            object2 = null;
            int n8 = 1;
            r6.f.u((f)object, false, n8, null);
        } else {
            object2 = ((TrendingUGCFragment)object).j;
            if (object2 == null) {
                Intrinsics.z((String)object3);
                bl = false;
                object2 = null;
            }
            if (bl = ((f)(object2 = ((BaseQuickAdapter)object2).h0())).r()) {
                object = ((TrendingUGCFragment)object).j;
                if (object == null) {
                    Intrinsics.z((String)object3);
                } else {
                    object4 = object;
                }
                object = ((BaseQuickAdapter)object4).h0();
                ((f)object).s();
            }
        }
    }

    public static /* synthetic */ void C0(TrendingUGCFragment trendingUGCFragment) {
        TrendingUGCFragment.A1(trendingUGCFragment);
    }

    public static /* synthetic */ Unit D0(TrendingUGCFragment trendingUGCFragment, TrendingRespData trendingRespData) {
        return TrendingUGCFragment.n1(trendingUGCFragment, trendingRespData);
    }

    public static /* synthetic */ Unit E0(TrendingUGCFragment trendingUGCFragment) {
        return TrendingUGCFragment.i1(trendingUGCFragment);
    }

    public static /* synthetic */ void F0(TrendingUGCFragment trendingUGCFragment) {
        TrendingUGCFragment.g1(trendingUGCFragment);
    }

    public static /* synthetic */ void G0(TrendingUGCFragment trendingUGCFragment) {
        TrendingUGCFragment.u1(trendingUGCFragment);
    }

    public static /* synthetic */ void H0(TrendingUGCFragment trendingUGCFragment) {
        TrendingUGCFragment.y1(trendingUGCFragment);
    }

    public static final /* synthetic */ float I0(TrendingUGCFragment trendingUGCFragment) {
        return trendingUGCFragment.Y0();
    }

    public static final /* synthetic */ int J0(TrendingUGCFragment trendingUGCFragment) {
        return trendingUGCFragment.l;
    }

    public static final /* synthetic */ com.transsion.home.adapter.operateUGC.b K0(TrendingUGCFragment trendingUGCFragment) {
        return trendingUGCFragment.j;
    }

    public static final /* synthetic */ d L0(TrendingUGCFragment trendingUGCFragment) {
        return trendingUGCFragment.i;
    }

    public static final /* synthetic */ TrendingUGCViewModel M0(TrendingUGCFragment trendingUGCFragment) {
        return trendingUGCFragment.k;
    }

    public static final /* synthetic */ boolean N0(TrendingUGCFragment trendingUGCFragment) {
        return trendingUGCFragment.d1();
    }

    public static final /* synthetic */ void O0(TrendingUGCFragment trendingUGCFragment) {
        trendingUGCFragment.o1();
    }

    public static final /* synthetic */ void P0(TrendingUGCFragment trendingUGCFragment, boolean bl) {
        trendingUGCFragment.p1(bl);
    }

    public static final /* synthetic */ void Q0(TrendingUGCFragment trendingUGCFragment) {
        trendingUGCFragment.v1();
    }

    public static final /* synthetic */ void R0(TrendingUGCFragment trendingUGCFragment, float f9) {
        trendingUGCFragment.w1(f9);
    }

    private final void S0() {
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).d) != null) {
            TrendingUGCFragment$b trendingUGCFragment$b = new TrendingUGCFragment$b(this);
            ((RecyclerView)object).addOnScrollListener(trendingUGCFragment$b);
        }
    }

    private final void T0() {
        float f9;
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).e) != null) {
            object = ((View)object).getLayoutParams();
        } else {
            boolean bl = false;
            f9 = 0.0f;
            object = null;
        }
        String string2 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams";
        Intrinsics.f(object, string2);
        object = (FrameLayout.LayoutParams)object;
        int n8 = this.d1();
        int n9 = 1112014848;
        float f10 = 50.0f;
        if (n8 != 0) {
            ((FrameLayout.LayoutParams)object).topMargin = 0;
            object = (z)this.getMViewBinding();
            if (object != null && (object = ((z)object).e) != null) {
                n8 = this.l;
                n9 = a0.a(f10) + n8;
                ((SwipeRefreshLayout)object).setProgressViewOffset(false, n8, n9);
            }
            object = null;
            this.w1(0.0f);
            boolean bl = true;
            f9 = Float.MIN_VALUE;
            this.b0(bl);
        } else {
            ((FrameLayout.LayoutParams)object).topMargin = n8 = this.l;
            object = (z)this.getMViewBinding();
            if (object != null && (object = ((z)object).d) != null) {
                float f11 = 12.0f;
                n8 = a0.a(f11);
                float f12 = 56.0f;
                int n10 = a0.a(f12);
                ((View)object).setPadding(0, n8, 0, n10);
            }
            if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).e) != null) {
                n8 = a0.a(f10);
                ((SwipeRefreshLayout)object).setProgressViewOffset(false, 0, n8);
            }
            int n11 = 1065353216;
            f9 = 1.0f;
            this.w1(f9);
            this.b0(false);
        }
    }

    private static final void U0(TrendingUGCFragment trendingUGCFragment, DefaultView defaultView, View view) {
        TrendingUGCFragment.q1(trendingUGCFragment, false, 1, null);
        defaultView.setVisibility(8);
    }

    private final View V0(Context object) {
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView((Context)object);
        this.q = noNetworkBigView;
        int n8 = -1;
        object = new ViewGroup.LayoutParams(n8, n8);
        noNetworkBigView.setLayoutParams((ViewGroup.LayoutParams)object);
        NoNetworkBigView.showTitle$default(noNetworkBigView, false, null, 2, null);
        object = new e2(this);
        noNetworkBigView.retry((Function0)object);
        object = new f2(this);
        noNetworkBigView.goToSetting((Function0)object);
        com.tn.lib.view.r.a(this.getPageName());
        return noNetworkBigView;
    }

    private static final Unit W0(TrendingUGCFragment trendingUGCFragment) {
        TrendingUGCFragment.q1(trendingUGCFragment, false, 1, null);
        com.tn.lib.view.r.b(trendingUGCFragment.getPageName());
        return Unit.a;
    }

    private static final Unit X0(TrendingUGCFragment trendingUGCFragment) {
        com.tn.lib.view.r.c(trendingUGCFragment.getPageName());
        return Unit.a;
    }

    private final float Y0() {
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

    private final HomePreferencesViewModel Z0() {
        return (HomePreferencesViewModel)this.o.getValue();
    }

    private final int a1() {
        boolean bl;
        Object object = this.j;
        if (object == null) {
            Intrinsics.z("mainAdapter");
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

    private final boolean c1() {
        boolean bl;
        Object object = this.j;
        if (object == null) {
            Intrinsics.z("mainAdapter");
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

    private final boolean d1() {
        return false;
    }

    private static final HomePreferencesViewModel e1(TrendingUGCFragment fragment) {
        fragment = fragment.requireParentFragment();
        Intrinsics.g(fragment, "requireParentFragment(...)");
        v0 v02 = new v0(fragment);
        return (HomePreferencesViewModel)v02.a(HomePreferencesViewModel.class);
    }

    private final void f1() {
        com.transsion.home.adapter.operateUGC.b b9;
        int n8;
        float f9;
        int n9;
        int n10;
        Object object = this.getContext();
        int n11 = 0;
        float f10 = 0.0f;
        Object object2 = null;
        int n12 = 1;
        float f11 = Float.MIN_VALUE;
        if (object != null && (n10 = com.transsion.baseui.util.b.a((Context)object)) == n12) {
            n9 = n12;
            f9 = f11;
        } else {
            n9 = 0;
            f9 = 0.0f;
        }
        n10 = 4;
        float f12 = 5.6E-45f;
        if (n9 != 0) {
            n11 = y.e();
            if (n11 > (n8 = y.c())) {
                n11 = n10;
                f10 = f12;
            } else {
                n11 = 3;
                f10 = 4.2E-45f;
            }
        } else {
            n11 = 2;
            f10 = 2.8E-45f;
        }
        Object object3 = this.g;
        TrendingUGCViewModel trendingUGCViewModel = this.k;
        Object object4 = b9;
        b9 = new com.transsion.home.adapter.operateUGC.b(n11, (b)object3, n9 != 0, trendingUGCViewModel, this);
        b9.h0().z(n12 != 0);
        b9.h0().y(n12 != 0);
        b9.h0().E(n10);
        object = b9.h0();
        object4 = new l2(this);
        ((f)object).D((p6.f)object4);
        object = new TrendingUGCFragment$d();
        b9.R0((DiffUtil$e)object);
        object = new m2(this);
        b9.U1((Function0)object);
        this.j = b9;
        object4 = this.requireContext();
        object = new NpaGridLayoutManager((Context)object4, n11);
        object4 = new TrendingUGCFragment$e(this, n11);
        ((GridLayoutManager$c)object4).i(n12 != 0);
        ((GridLayoutManager)object).d0((GridLayoutManager$c)object4);
        this.initExposureHelper();
        Object object5 = this.g;
        if (object5 != null && (object4 = (z)this.getMViewBinding()) != null && (object4 = ((z)object4).d) != null) {
            ((RecyclerView)object4).addOnScrollListener((RecyclerView$r)object5);
        }
        object5 = (z)this.getMViewBinding();
        object4 = "mainAdapter";
        Object object6 = null;
        if (object5 != null && (object5 = ((z)object5).d) != null) {
            ((RecyclerView)object5).setLayoutManager((RecyclerView$m)object);
            int n13 = 6;
            ((LinearLayoutManager)object).setInitialPrefetchItemCount(n13);
            f9 = 12.0f;
            n9 = a0.a(f9);
            object3 = new h(n9, n11);
            f10 = 8.0f;
            n11 = a0.a(f10);
            ((h)object3).d(n11);
            ((RecyclerView)object5).addItemDecoration((RecyclerView$l)object3);
            ((RecyclerView)object5).setItemAnimator(null);
            object2 = this.j;
            if (object2 == null) {
                Intrinsics.z((String)object4);
                n11 = 0;
                object2 = null;
                f10 = 0.0f;
            }
            ((RecyclerView)object5).setAdapter((RecyclerView$Adapter)object2);
            object3 = this.j;
            if (object3 == null) {
                Intrinsics.z((String)object4);
                n13 = 0;
                object3 = null;
            }
            object3 = ((BaseQuickAdapter)object3).h0();
            object2 = new a((f)object3);
            ((RecyclerView)object5).addOnScrollListener((RecyclerView$r)object2);
        }
        if ((object2 = this.j) == null) {
            Intrinsics.z((String)object4);
            n11 = 0;
            object2 = null;
            f10 = 0.0f;
        }
        object2 = ((com.transsion.home.adapter.operateUGC.b)object2).S1();
        object5 = this.Z0();
        object3 = this.j;
        if (object3 == null) {
            Intrinsics.z((String)object4);
        } else {
            object6 = object3;
        }
        n8 = this.e0();
        object3 = this.d0();
        if (object3 == null) {
            object3 = "";
        }
        HomePreferencesUiHelperKt.j((e)object2, (HomePreferencesViewModel)object5, (BaseProviderMultiAdapter)object6, n8, (String)object3);
        object2 = (z)this.getMViewBinding();
        if (object2 != null && (object2 = ((z)object2).d) != null) {
            object5 = this.Z0();
            object4 = new n2(this);
            HomePreferencesUiHelperKt.h(this, (RecyclerView)object2, (RecyclerView$m)object, (HomePreferencesViewModel)object5, (Function0)object4);
        }
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).e) != null) {
            object2 = new o2(this);
            ((SwipeRefreshLayout)object).setOnRefreshListener((SwipeRefreshLayout$j)object2);
        }
    }

    private static final void g1(TrendingUGCFragment trendingUGCFragment) {
        trendingUGCFragment.c0();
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
        object = new b2(this, defaultView);
        defaultView.setBtnClickListener((View.OnClickListener)object);
        defaultView.setVisibility(0);
        return defaultView;
    }

    private final String getPageName() {
        return "UgcTrending";
    }

    private static final void h1(TrendingUGCFragment object) {
        object = ((TrendingUGCFragment)object).k;
        if (object != null) {
            ((TrendingUGCViewModel)object).J();
        }
    }

    private static final Unit i1(TrendingUGCFragment trendingUGCFragment) {
        m m8 = nh.m.a;
        boolean bl = m8.e();
        if (bl) {
            trendingUGCFragment.v1();
        }
        return Unit.a;
    }

    private final void initExposureHelper() {
        String string2 = this.getPageName();
        Object object = new d(string2);
        this.i = object;
        TrendingUGCFragment$c trendingUGCFragment$c = new TrendingUGCFragment$c(this);
        this.g = object = new b(0.6f, trendingUGCFragment$c, false, 4, null);
        ((b)object).l(2);
    }

    private final void initViewModel() {
        Object object = new g2(this);
        Object object2 = lg.a.a;
        Object object3 = PreloadTrendingData.n;
        Object object4 = ((PreloadTrendingData$a)object3).a().J();
        object3 = ((PreloadTrendingData$a)object3).a().K();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("preObserve fragment:");
        stringBuilder.append(this);
        String string2 = " ";
        stringBuilder.append(string2);
        stringBuilder.append(object4);
        stringBuilder.append("  ");
        stringBuilder.append(object3);
        object4 = stringBuilder.toString();
        int n8 = 4;
        object3 = "lgx";
        stringBuilder = null;
        a$a.f((a$a)object2, (String)object3, (String)object4, false, n8, null);
        object2 = this.k;
        if (object2 != null && (object2 = ((TrendingUGCViewModel)object2).y()) != null) {
            object3 = new h2(this, (Function1)object);
            object4 = new TrendingUGCFragment$h((Function1)object3);
            ((LiveData)object2).j(this, (c0)object4);
        }
        if ((object2 = this.k) != null && (object2 = ((TrendingUGCViewModel)object2).z()) != null) {
            object3 = new i2(this, (Function1)object);
            object = new TrendingUGCFragment$h((Function1)object3);
            ((LiveData)object2).j(this, (c0)object);
        }
        if ((object = this.k) != null && (object = ((TrendingUGCViewModel)object).E()) != null) {
            object2 = new j2(this);
            object3 = new TrendingUGCFragment$h((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
        }
    }

    private static final int j1(TrendingUGCFragment object) {
        object = ((TrendingUGCFragment)object).j;
        if (object == null) {
            Intrinsics.z("mainAdapter");
            object = null;
        }
        return ((BaseQuickAdapter)object).getData().size();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit k1(TrendingUGCFragment object, boolean n8) {
        Object object2;
        void var12_16;
        int n9;
        List list2;
        int n92;
        int n10;
        Object object3 = ((BaseFragment)object).getLogViewConfig();
        boolean bl = true;
        if (object3 != null) {
            ((hj.b)object3).k(bl);
        }
        object3 = ((TrendingUGCFragment)object).n;
        boolean bl2 = false;
        if (object3 != null && (object3 = ((MainOperateData)object3).getGroupPos()) != null) {
            n10 = (Integer)object3;
        } else {
            n10 = 0;
            object3 = null;
        }
        if (n10 > 0 && (object3 = ((TrendingUGCFragment)object).k) != null) {
            ((TrendingUGCViewModel)object3).u(n8 != 0);
        }
        if ((object3 = ((TrendingUGCFragment)object).n) == null || (object3 = ((MainOperateData)object3).getItems()) == null || (object3 = CollectionsKt.U0((Collection)object3)) == null) {
            object3 = new ArrayList();
        }
        Object object4 = ((TrendingUGCFragment)object).n;
        int n11 = 0;
        List list3 = null;
        if (object4 != null) {
            object4 = ((MainOperateData)object4).getOps();
        } else {
            n92 = 0;
            object4 = null;
        }
        rl.h.c(object3, (String)object4);
        object4 = ((BaseHomeSubFragment)object).d0();
        ((TrendingUGCFragment)object).p = list2 = HomePreferencesUiHelperKt.n(object3);
        a$a a$a = lg.a.a;
        int bl3 = object3.size();
        int n12 = list2.size();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("HomePrefs-UGC buildBlocks, tab=");
        charSequence.append((String)object4);
        charSequence.append(", rawSize=");
        charSequence.append(bl3);
        charSequence.append(", blockSize=");
        charSequence.append(n12);
        charSequence = charSequence.toString();
        int n13 = 4;
        CharSequence charSequence2 = "TrendingUGCFragment";
        Object object5 = a$a;
        a$a.f(a$a, (String)charSequence2, (String)charSequence, false, n13, null);
        if (object4 != null && (n9 = object4.length()) != 0) {
            boolean bl4 = false;
            object5 = null;
        } else {
            boolean bl5 = bl;
        }
        if (var12_16 == false) {
            object5 = list2;
            object5 = list2;
            boolean bl6 = object5.isEmpty();
            if (!bl6) {
                super.Z0().E((String)object4, list2);
                List list4 = super.Z0().t((String)object4, list2);
                int n14 = list4.size();
                charSequence2 = new StringBuilder();
                ((StringBuilder)charSequence2).append("HomePrefs-UGC initialInsert, tab=");
                ((StringBuilder)charSequence2).append((String)object4);
                ((StringBuilder)charSequence2).append("\uff0c size:");
                ((StringBuilder)charSequence2).append(n14);
                charSequence = ((StringBuilder)charSequence2).toString();
                n13 = 4;
                charSequence2 = "TrendingUGCFragment";
                object5 = a$a;
                a$a.f(a$a, (String)charSequence2, (String)charSequence, false, n13, null);
                object4 = list4;
                object4 = list4;
                n92 = object4.isEmpty() ? 1 : 0;
                if (n92 == 0) {
                    HomePreferencesUiHelperKt.g(object3, list2, list4);
                }
                super.r1();
            }
        }
        if ((object4 = ((TrendingUGCFragment)object).j) == null) {
            object4 = "mainAdapter";
            Intrinsics.z((String)object4);
        } else {
            list3 = object4;
        }
        object4 = object3;
        object4 = (Collection)object3;
        ((com.transsion.home.adapter.operateUGC.b)((Object)list3)).n1((Collection)object4);
        ((TrendingUGCFragment)object).hideLoading();
        object4 = (z)((BaseFragment)object).getMViewBinding();
        if (object4 != null && (object4 = ((z)object4).d) != null) {
            n92 = ((RecyclerView)object4).computeVerticalScrollOffset();
        } else {
            n92 = 0;
            object4 = null;
        }
        n11 = 10;
        if (n92 > n11 && (object4 = (z)((BaseFragment)object).getMViewBinding()) != null && (object4 = ((z)object4).d) != null) {
            ((RecyclerView)object4).scrollBy(0, bl ? 1 : 0);
        }
        if (n8 == 0) {
            com.transsion.home.preload.c.b(object3);
        }
        if ((object2 = ((BaseFragment)object).getLogViewConfig()) != null && (n8 = ((hj.b)object2).i()) == 0) {
            bl2 = bl;
        }
        if (bl2) {
            long l8;
            long l9;
            long l10;
            object2 = ((BaseFragment)object).getLogViewConfig();
            if (object2 != null) {
                ((hj.b)object2).k(bl);
            }
            if ((n8 = (l10 = (l9 = ((TrendingUGCFragment)object).m) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0) {
                l9 = System.currentTimeMillis();
                l8 = ((TrendingUGCFragment)object).m;
                object2 = String.valueOf(l9 -= l8);
            } else {
                object2 = "0";
            }
            object = ((BaseFragment)object).getLogViewConfig();
            if (object != null && (object = ((hj.b)object).g()) != null) {
                object3 = "load_duration";
                object = (String)((HashMap)object).put(object3, object2);
            }
        }
        return Unit.a;
    }

    private static final Unit l1(TrendingUGCFragment object, Function1 function1, MainOperateData mainOperateData) {
        int n8;
        Object object2 = ((BaseFragment)object).getLogViewConfig();
        Collection collection = null;
        if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
            Object object3;
            if (mainOperateData != null && (object3 = mainOperateData.getItems()) != null) {
                int n9 = object3.size();
                object3 = n9;
            } else {
                boolean bl = false;
                object3 = null;
            }
            object3 = String.valueOf(object3);
            String string2 = "enterCache";
            object2.put(string2, object3);
        }
        if ((object2 = ((TrendingUGCFragment)object).j) == null) {
            Intrinsics.z("mainAdapter");
            n8 = 0;
            object2 = null;
        }
        if ((n8 = (object2 = ((BaseQuickAdapter)object2).getData()).size()) == 0) {
            if (mainOperateData != null) {
                collection = mainOperateData.getItems();
            }
            if ((collection = (Collection)collection) != null && (n8 = (int)(collection.isEmpty() ? 1 : 0)) == 0) {
                ((TrendingUGCFragment)object).n = mainOperateData;
                object = Boolean.TRUE;
                function1.invoke(object);
            }
        }
        return Unit.a;
    }

    private static final Unit m1(TrendingUGCFragment object, Function1 function1, MainOperateData object2) {
        int n8;
        int n9;
        boolean bl;
        int n10;
        Object object3;
        int n11;
        Object object4;
        Object object5 = (MainOperateData)PreloadTrendingData.n.a().J().f();
        Object object6 = lg.a.a;
        Collection collection = null;
        if (object5 != null && (object4 = ((MainOperateData)object5).getItems()) != null) {
            n11 = object4.size();
            object4 = n11;
        } else {
            n11 = 0;
            object4 = null;
        }
        if (object2 != null && (object3 = ((MainOperateData)object2).getItems()) != null) {
            n10 = object3.size();
            object3 = n10;
        } else {
            n10 = 0;
            object3 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        CharSequence charSequence = "operating preload cache ";
        stringBuilder.append((String)charSequence);
        stringBuilder.append(object4);
        stringBuilder.append("  net:");
        stringBuilder.append(object3);
        object4 = stringBuilder.toString();
        object3 = "PreloadTrending";
        int n12 = 1;
        ((a$a)object6).c((String)object3, (String)object4, n12 != 0);
        object6 = ((BaseFragment)object).getLogViewConfig();
        if (object6 != null && (object6 = ((hj.b)object6).g()) != null) {
            if (object5 != null && (object4 = ((MainOperateData)object5).getItems()) != null) {
                n11 = object4.size();
                object4 = n11;
            } else {
                n11 = 0;
                object4 = null;
            }
            if (object2 != null && (object3 = ((MainOperateData)object2).getItems()) != null) {
                n10 = object3.size();
                object3 = n10;
            } else {
                n10 = 0;
                object3 = null;
            }
            charSequence = new StringBuilder();
            String string2 = "cache:";
            ((StringBuilder)charSequence).append(string2);
            ((StringBuilder)charSequence).append(object4);
            ((StringBuilder)charSequence).append(" net:");
            ((StringBuilder)charSequence).append(object3);
            object4 = ((StringBuilder)charSequence).toString();
            object3 = "enterNet";
            object6.put(object3, object4);
        }
        if (object2 != null) {
            object6 = ((MainOperateData)object2).getItems();
        } else {
            bl = false;
            object6 = null;
        }
        object6 = (Collection)object6;
        if (object6 != null && !(bl = object6.isEmpty())) {
            ((TrendingUGCFragment)object).n = object2;
        } else {
            object6 = ((TrendingUGCFragment)object).n;
            if (object6 == null) {
                ((TrendingUGCFragment)object).n = object5;
            }
        }
        object5 = ((TrendingUGCFragment)object).j;
        if (object5 == null) {
            Intrinsics.z("mainAdapter");
            n9 = 0;
            object5 = null;
        }
        if ((n9 = (object5 = ((BaseQuickAdapter)object5).getData()).size()) > 0 && ((object5 = (z)((BaseFragment)object).getMViewBinding()) == null || (object5 = ((z)object5).e) == null || (n9 = (int)(((SwipeRefreshLayout)object5).isRefreshing() ? 1 : 0)) != n12)) {
            if (object2 != null) {
                collection = ((MainOperateData)object2).getItems();
            }
            if ((collection = (Collection)collection) == null || (n8 = collection.isEmpty()) != 0) {
                return Unit.a;
            }
        }
        if ((object2 = ((TrendingUGCFragment)object).n) != null && (object2 = ((MainOperateData)object2).getItems()) != null && (n8 = (object2 = (Collection)object2).isEmpty() ^ n12) == n12) {
            object = Boolean.FALSE;
            function1.invoke(object);
        } else {
            object = ((TrendingUGCFragment)object).k;
            if (object != null) {
                ((TrendingUGCViewModel)object).J();
            }
        }
        return Unit.a;
    }

    private static final Unit n1(TrendingUGCFragment trendingUGCFragment, TrendingRespData trendingRespData) {
        trendingUGCFragment.z1(trendingRespData);
        return Unit.a;
    }

    private final void o1() {
        int n8;
        Object object;
        TrendingUGCFragment trendingUGCFragment = this;
        int n9 = this.c1();
        if (n9 != 0) {
            return;
        }
        TrendingUGCViewModel trendingUGCViewModel = this.k;
        String string2 = "mainAdapter";
        if (trendingUGCViewModel != null) {
            object = this.j;
            if (object == null) {
                Intrinsics.z(string2);
                n8 = 0;
                object = null;
            }
            object = ((BaseQuickAdapter)object).getData();
            n9 = trendingUGCViewModel.x((List)object);
        } else {
            n9 = 2;
        }
        if (n9 >= 0) {
            object = trendingUGCFragment.j;
            if (object == null) {
                Intrinsics.z(string2);
                n8 = 0;
                object = null;
            }
            if (n9 < (n8 = (object = ((BaseQuickAdapter)object).getData()).size())) {
                OperateItem operateItem;
                object = trendingUGCFragment.j;
                if (object == null) {
                    Intrinsics.z(string2);
                    n8 = 0;
                    object = null;
                }
                object = ((BaseQuickAdapter)object).getData();
                OperateItem operateItem2 = operateItem;
                String string3 = PostItemType.NO_NETWORK.getValue();
                int n10 = 0x7FFFFFFD;
                Object object2 = operateItem;
                operateItem = null;
                operateItem2(null, string3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n10, null);
                object.add(n9, operateItem2);
                object2 = trendingUGCFragment.j;
                if (object2 == null) {
                    Intrinsics.z(string2);
                    object2 = null;
                }
                ((RecyclerView$Adapter)object2).notifyItemInserted(n9);
            }
        }
    }

    private final void p1(boolean n8) {
        Object object;
        if (n8 != 0) {
            int n9;
            object = this.j;
            if (object == null) {
                Intrinsics.z("mainAdapter");
                n8 = 0;
                object = null;
            }
            if ((n8 = (object = ((BaseQuickAdapter)object).getData()).size()) <= (n9 = 2)) {
                this.startLoading();
            }
        }
        if ((object = this.k) != null) {
            Context context = this.requireContext();
            String string2 = "requireContext(...)";
            Intrinsics.g(context, string2);
            ((TrendingUGCViewModel)object).A(context);
        }
    }

    static /* synthetic */ void q1(TrendingUGCFragment trendingUGCFragment, boolean bl, int n8, Object object) {
        int n9;
        int n10 = 1;
        if ((var2_3 &= n10) != 0) {
            n9 = n10;
        }
        trendingUGCFragment.p1(n9 != 0);
    }

    public static /* synthetic */ Unit r0(TrendingUGCFragment trendingUGCFragment) {
        return TrendingUGCFragment.X0(trendingUGCFragment);
    }

    private final void r1() {
        b0 b02 = this.Z0().u();
        u u8 = this.getViewLifecycleOwner();
        c2 c22 = new c2(this);
        TrendingUGCFragment$h trendingUGCFragment$h = new TrendingUGCFragment$h(c22);
        b02.j(u8, trendingUGCFragment$h);
    }

    public static /* synthetic */ HomePreferencesViewModel s0(TrendingUGCFragment trendingUGCFragment) {
        return TrendingUGCFragment.e1(trendingUGCFragment);
    }

    private static final Unit s1(TrendingUGCFragment object, Pair object2) {
        Object object3 = (String)((Pair)object2).component1();
        object2 = (List)((Pair)object2).component2();
        Object object4 = ((BaseHomeSubFragment)object).d0();
        boolean bl = Intrinsics.c(object3, object4);
        if (bl) {
            object3 = object2;
            object3 = (Collection)object2;
            if (object3 != null && !(bl = object3.isEmpty())) {
                object3 = ((TrendingUGCFragment)object).p;
                if (object3 == null) {
                    return Unit.a;
                }
                object4 = ((TrendingUGCFragment)object).j;
                Object object5 = null;
                String string2 = "mainAdapter";
                if (object4 == null) {
                    Intrinsics.z(string2);
                    object4 = null;
                }
                object4 = CollectionsKt.U0(((BaseQuickAdapter)object4).getData());
                HomePreferencesUiHelperKt.g((List)object4, (List)object3, (List)object2);
                object = ((TrendingUGCFragment)object).j;
                if (object == null) {
                    Intrinsics.z(string2);
                } else {
                    object5 = object;
                }
                object4 = (Collection)object4;
                ((com.transsion.home.adapter.operateUGC.b)object5).n1((Collection)object4);
                return Unit.a;
            }
        }
        return Unit.a;
    }

    private final void showEmpty() {
        this.hideLoading();
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        object = this.getEmptyView((Context)object);
        com.transsion.home.adapter.operateUGC.b b9 = this.j;
        if (b9 == null) {
            Intrinsics.z("mainAdapter");
            b9 = null;
        }
        b9.Y0((View)object);
    }

    public static /* synthetic */ void t0(TrendingUGCFragment trendingUGCFragment) {
        TrendingUGCFragment.h1(trendingUGCFragment);
    }

    public static /* synthetic */ Unit u0(TrendingUGCFragment trendingUGCFragment, boolean bl) {
        return TrendingUGCFragment.k1(trendingUGCFragment, bl);
    }

    private static final void u1(TrendingUGCFragment trendingUGCFragment) {
        Object object = (z)trendingUGCFragment.getMViewBinding();
        if (object != null && (object = ((z)object).e) != null) {
            boolean bl = true;
            ((SwipeRefreshLayout)object).setRefreshing(bl);
        }
        trendingUGCFragment.c0();
    }

    public static /* synthetic */ void v0(TrendingUGCFragment trendingUGCFragment, DefaultView defaultView, View view) {
        TrendingUGCFragment.U0(trendingUGCFragment, defaultView, view);
    }

    private final void v1() {
        int n8 = this.a1();
        if (n8 >= 0) {
            int n9;
            Object object = this.j;
            Object object2 = null;
            String string2 = "mainAdapter";
            if (object == null) {
                Intrinsics.z(string2);
                n9 = 0;
                object = null;
            }
            if (n8 < (n9 = (object = ((BaseQuickAdapter)object).getData()).size())) {
                object = this.j;
                if (object == null) {
                    Intrinsics.z(string2);
                    n9 = 0;
                    object = null;
                }
                ((BaseQuickAdapter)object).getData().remove(n8);
                object = this.j;
                if (object == null) {
                    Intrinsics.z(string2);
                } else {
                    object2 = object;
                }
                ((RecyclerView$Adapter)object2).notifyItemRemoved(n8);
            }
        }
    }

    public static /* synthetic */ Unit w0(TrendingUGCFragment trendingUGCFragment) {
        return TrendingUGCFragment.W0(trendingUGCFragment);
    }

    private final void w1(float f9) {
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).f) != null) {
            ((View)object).setAlpha(f9);
        }
    }

    public static /* synthetic */ int x0(TrendingUGCFragment trendingUGCFragment) {
        return TrendingUGCFragment.j1(trendingUGCFragment);
    }

    private final void x1() {
        Handler handler = this.h;
        d2 d22 = new d2(this);
        handler.postDelayed(d22, 200L);
    }

    public static /* synthetic */ Unit y0(TrendingUGCFragment trendingUGCFragment, Pair pair) {
        return TrendingUGCFragment.s1(trendingUGCFragment, pair);
    }

    private static final void y1(TrendingUGCFragment object) {
        Object object2;
        boolean bl = ((Fragment)object).isDetached();
        if (!bl && (bl = ((Fragment)object).isAdded()) && (object2 = ((Fragment)object).getContext()) != null) {
            ((TrendingUGCFragment)object).hideLoading();
            object2 = ((Fragment)object).requireContext();
            String string2 = "requireContext(...)";
            Intrinsics.g(object2, string2);
            object2 = ((TrendingUGCFragment)object).V0((Context)object2);
            object = ((TrendingUGCFragment)object).j;
            if (object == null) {
                Intrinsics.z("mainAdapter");
                object = null;
            }
            ((BaseQuickAdapter)object).Y0((View)object2);
        }
    }

    public static /* synthetic */ Unit z0(TrendingUGCFragment trendingUGCFragment, Function1 function1, MainOperateData mainOperateData) {
        return TrendingUGCFragment.m1(trendingUGCFragment, function1, mainOperateData);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void z1(TrendingRespData object) {
        int n8;
        Object object2 = "mainAdapter";
        Object object3 = null;
        if (object == null) {
            boolean bl;
            this.x1();
            object = this.j;
            if (object == null) {
                Intrinsics.z((String)object2);
                bl = false;
                object = null;
            }
            if (!(bl = ((f)(object = ((BaseQuickAdapter)object).h0())).r())) return;
            object = this.j;
            if (object == null) {
                Intrinsics.z((String)object2);
            } else {
                object3 = object;
            }
            object = ((BaseQuickAdapter)object3).h0();
            ((f)object).v();
            return;
        }
        this.hideLoading();
        Object object4 = lg.a.a;
        Object object5 = ((TrendingRespData)object).getItems();
        if (object5 != null) {
            int n9 = object5.size();
            object5 = n9;
        } else {
            boolean bl = false;
            object5 = null;
        }
        Object object6 = new StringBuilder();
        ((StringBuilder)object6).append("updateTrendingList subjectBean ");
        ((StringBuilder)object6).append(object5);
        object6 = ((StringBuilder)object6).toString();
        int n10 = 4;
        object5 = "TrendingFragment";
        a$a.f((a$a)object4, (String)object5, (String)object6, false, n10, null);
        object = ((TrendingRespData)object).getTransferData();
        object4 = this.j;
        if (object4 == null) {
            Intrinsics.z((String)object2);
            n8 = 0;
            object4 = null;
        }
        if ((n8 = (object4 = ((BaseQuickAdapter)object4).getData()).size()) == 0) {
            object4 = object;
            object4 = (Collection)object;
            if (object4 == null || (n8 = (int)(object4.isEmpty() ? 1 : 0)) != 0) {
                this.showEmpty();
                return;
            }
        }
        long l8 = 200L;
        if (object == null) {
            object = this.h;
            object2 = new z1(this);
            ((Handler)object).postDelayed((Runnable)object2, l8);
            return;
        }
        object6 = this.j;
        if (object6 == null) {
            Intrinsics.z((String)object2);
        } else {
            object3 = object6;
        }
        object2 = object;
        object2 = (Collection)object;
        ((BaseQuickAdapter)object3).q((Collection)object2);
        com.transsion.home.preload.c.a(this.getContext(), (List)object);
        object2 = this.h;
        object3 = new a2(this, (List)object);
        ((Handler)object2).postDelayed((Runnable)object3, l8);
    }

    public z b1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = z.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void c0() {
        super.c0();
        TrendingUGCViewModel trendingUGCViewModel = this.k;
        if (trendingUGCViewModel != null) {
            trendingUGCViewModel.I();
        }
    }

    public RecyclerView f0() {
        Object object = (z)this.getMViewBinding();
        object = object != null ? ((z)object).d : null;
        return object;
    }

    public void hideLoading() {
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
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).e) != null && (bl = ((SwipeRefreshLayout)object).isRefreshing()) == bl2 && (object = (z)this.getMViewBinding()) != null && (object = ((z)object).e) != null) {
            bl2 = false;
            ((SwipeRefreshLayout)object).setRefreshing(false);
        }
    }

    public void initView(View object, Bundle object2) {
        int n8;
        int n9;
        Object object3;
        Intrinsics.h(object, "view");
        super.initView((View)object, (Bundle)object2);
        this.f1();
        object = AppStartReport.a;
        ((AppStartReport)object).l("trending_list");
        this.initViewModel();
        ((AppStartReport)object).l("trending_vm");
        Object object4 = new TrendingUGCFragment$f(this);
        this.setNetListener((n)object4);
        object4 = (z)this.getMViewBinding();
        if (object4 != null && (object4 = ((z)object4).d) != null && (object4 = ((View)object4).getViewTreeObserver()) != null) {
            object3 = new TrendingUGCFragment$g(this);
            ((ViewTreeObserver)object4).addOnPreDrawListener((ViewTreeObserver.OnPreDrawListener)object3);
        }
        this.S0();
        this.l = n9 = this.h0();
        object4 = (z)this.getMViewBinding();
        if (object4 != null && (object4 = ((z)object4).f) != null && (object4 = ((View)object4).getLayoutParams()) != null) {
            ((ViewGroup.LayoutParams)object4).height = n8 = this.l;
        }
        this.T0();
        if (object2 != null) {
            object4 = "operate_items";
            n8 = 0;
            object3 = null;
            int n10 = ((BaseBundle)object2).getBoolean((String)object4, false);
            if (n10 == (n9 = 1)) {
                object2 = this.k;
                n9 = 0;
                object4 = null;
                if (object2 != null) {
                    object2 = ((TrendingUGCViewModel)object2).D();
                } else {
                    boolean bl = false;
                    object2 = null;
                }
                object3 = this.j;
                if (object3 == null) {
                    object3 = "mainAdapter";
                    Intrinsics.z((String)object3);
                } else {
                    object4 = object3;
                }
                object2 = (Collection)object2;
                ((com.transsion.home.adapter.operateUGC.b)object4).n1((Collection)object2);
            }
        }
        ((AppStartReport)object).l("trending_view_init");
    }

    public void l0(int n8, BiddingNativeManager biddingNativeManager) {
        Intrinsics.h(biddingNativeManager, "wrapperNativeManager");
    }

    public void lazyLoadData() {
        int n8;
        boolean bl;
        long l8;
        boolean bl2;
        Object object = this.j;
        String string2 = "mainAdapter";
        if (object == null) {
            Intrinsics.z(string2);
            bl2 = false;
            object = null;
        }
        if (!(bl2 = (object = (Collection)((BaseQuickAdapter)object).getData()).isEmpty())) {
            return;
        }
        this.m = l8 = System.currentTimeMillis();
        object = lg.a.a;
        Object object2 = this.j;
        if (object2 == null) {
            Intrinsics.z(string2);
            bl = false;
            object2 = null;
        }
        object2 = ((BaseQuickAdapter)object2).getData();
        bl = object2.isEmpty();
        Object object3 = this.j;
        if (object3 == null) {
            Intrinsics.z(string2);
            n8 = 0;
            object3 = null;
        }
        int n9 = ((BaseQuickAdapter)object3).getData().size();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("lazyLoadData ");
        ((StringBuilder)object3).append(bl);
        ((StringBuilder)object3).append(" ");
        ((StringBuilder)object3).append(n9);
        string2 = ((StringBuilder)object3).toString();
        n8 = 1;
        ((a$a)object).c("PreloadTrending", string2, n8 != 0);
        TrendingUGCFragment.q1(this, false, n8, null);
    }

    public void logResume() {
        super.logResume();
        rm.e.a.h();
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onConfigurationChanged(Configuration object) {
        boolean bl;
        boolean bl2;
        String string2 = "newConfig";
        Intrinsics.h(object, string2);
        super.onConfigurationChanged((Configuration)object);
        object = this.getContext();
        if (object != null && (bl2 = com.transsion.baseui.util.b.a((Context)object)) == (bl = true)) {
            object = this.j;
            if (object == null) {
                Intrinsics.z("mainAdapter");
                bl2 = false;
                object = null;
            }
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
    }

    public void onCreate(Bundle object) {
        Object object2 = AppStartReport.a;
        AppStartDotState appStartDotState = new AppStartDotState("trending_create", 0L, 2, null);
        ((AppStartReport)object2).f(appStartDotState);
        super.onCreate((Bundle)object);
        object = TrendingUGCViewModel.l;
        object2 = this.requireActivity().getApplication();
        Intrinsics.g(object2, "getApplication(...)");
        this.k = object = ((TrendingUGCViewModel$a)object).a((Application)object2);
    }

    public void onDestroy() {
        super.onDestroy();
        this.h.removeCallbacksAndMessages(null);
        rl.c.a.a();
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
                b b9 = this.g;
                if (b9 != null) {
                    b9.e();
                }
            } else {
                this.logResume();
            }
        }
        com.transsion.baseui.activity.k.h(null, this, bl, null, 9, null);
    }

    public void onPause() {
        super.onPause();
        b b9 = this.g;
        if (b9 != null) {
            b9.e();
        }
    }

    public void onResume() {
        int n8;
        int n9;
        super.onResume();
        Object object = lg.a.a;
        Object object2 = this.q;
        if (object2 != null) {
            n9 = ((View)object2).getVisibility();
            object2 = n9;
        } else {
            n9 = 0;
            object2 = null;
        }
        CharSequence charSequence = new StringBuilder();
        charSequence.append("visible = ");
        charSequence.append(object2);
        charSequence.append("  ");
        charSequence.append(this);
        charSequence = charSequence.toString();
        int n10 = 4;
        object2 = "TrendingFragment";
        a$a.f((a$a)object, (String)object2, (String)charSequence, false, n10, null);
        object = this.q;
        if (object != null && (n8 = ((View)object).getVisibility()) == 0 && (n8 = (int)(((m)(object = nh.m.a)).e() ? 1 : 0)) != 0) {
            object = this.j;
            if (object == null) {
                Intrinsics.z("mainAdapter");
                n8 = 0;
                object = null;
            }
            if ((n8 = (object = ((BaseQuickAdapter)object).getData()).size()) < (n9 = 2)) {
                n8 = 0;
                object = null;
                n9 = 1;
                TrendingUGCFragment.q1(this, false, n9, null);
            }
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        int n8;
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        Object object = this.j;
        boolean bl = false;
        Object object2 = null;
        String string2 = "mainAdapter";
        if (object == null) {
            Intrinsics.z(string2);
            n8 = 0;
            object = null;
        }
        if ((n8 = (object = ((BaseQuickAdapter)object).getData()).size()) > 0) {
            object = this.k;
            if (object != null) {
                com.transsion.home.adapter.operateUGC.b b9 = this.j;
                if (b9 == null) {
                    Intrinsics.z(string2);
                } else {
                    object2 = b9;
                }
                object2 = ((BaseQuickAdapter)object2).getData();
                ((TrendingUGCViewModel)object).N((List)object2);
            }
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

    public void startLoading() {
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).c) != null && (object = ((m0)object).h) != null) {
            c.k((View)object);
        }
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).e) != null) {
            ((SwipeRefreshLayout)object).setEnabled(false);
        }
    }

    public final void t1() {
        boolean bl = this.isAdded();
        if (bl) {
            y1 y12;
            Object object = (z)this.getMViewBinding();
            if (object != null && (object = ((z)object).d) != null) {
                y12 = null;
                ((RecyclerView)object).scrollToPosition(0);
            }
            if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).e) != null) {
                y12 = new y1(this);
                ((View)object).post(y12);
            }
        }
    }
}

