/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.base.fragment.BaseListFragment;
import com.transsion.shorttv.base.widget.BaseLoadMoreView;
import com.transsion.shorttv.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv.bean.Pager;
import com.transsion.shorttv.bean.ShortTVRespData;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.adapter.ShortTVTrendingAdapter;
import com.transsion.shorttv.ui.fragment.ShortTVFavoriteFragment$a;
import com.transsion.shorttv.ui.fragment.ShortTVFavoriteFragment$b;
import com.transsion.shorttv.ui.fragment.ShortTVFavoriteFragment$c;
import com.transsion.shorttv.ui.fragment.ShortTVFavoriteFragment$d;
import com.transsion.shorttv.ui.fragment.ShortTVFavoriteFragment$e;
import com.transsion.shorttv.ui.fragment.ShortTVFavoriteFragment$f;
import com.transsion.shorttv.ui.fragment.ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.shorttv.ui.fragment.ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.shorttv.ui.fragment.s;
import com.transsion.shorttv.ui.fragment.t;
import com.transsion.shorttv.ui.fragment.u;
import com.transsion.shorttv.ui.fragment.v;
import com.transsion.shorttv.ui.fragment.w;
import com.transsion.shorttv.ui.fragment.x;
import com.transsion.shorttv.ui.widget.ShortTVDiscoverHeaderView;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import ms.p;
import ns.a;
import p6.d;
import r6.f;
import xr.b;

public final class ShortTVFavoriteFragment
extends BaseListFragment {
    public static final ShortTVFavoriteFragment$a t;
    private String n;
    private final Lazy o;
    private String p;
    private ShortTVTrendingAdapter q;
    private final Lazy r;
    private final b s;

    static {
        ShortTVFavoriteFragment$a shortTVFavoriteFragment$a;
        t = shortTVFavoriteFragment$a = new ShortTVFavoriteFragment$a(null);
    }

    public ShortTVFavoriteFragment() {
        Object object = Reflection.b(ShortTvViewModel.class);
        Object object2 = new ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$1(this);
        ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$2 shortTVFavoriteFragment$special$$inlined$activityViewModels$default$2 = new ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$2(this);
        this.o = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, shortTVFavoriteFragment$special$$inlined$activityViewModels$default$2);
        object = new t();
        this.r = object = LazyKt.b((Function0)object);
        ShortTVFavoriteFragment$d shortTVFavoriteFragment$d = new ShortTVFavoriteFragment$d(this);
        object2 = object;
        this.s = object = new b(0.6f, shortTVFavoriteFragment$d, false, 4, null);
    }

    public static /* synthetic */ void D0(ShortTVFavoriteFragment shortTVFavoriteFragment) {
        ShortTVFavoriteFragment.N0(shortTVFavoriteFragment);
    }

    public static /* synthetic */ ss.a E0() {
        return ShortTVFavoriteFragment.Y0();
    }

    public static /* synthetic */ Unit F0(ShortTVFavoriteFragment shortTVFavoriteFragment, ShortTVRespData shortTVRespData) {
        return ShortTVFavoriteFragment.W0(shortTVFavoriteFragment, shortTVRespData);
    }

    public static /* synthetic */ void G0(ShortTVFavoriteFragment shortTVFavoriteFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVFavoriteFragment.O0(shortTVFavoriteFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void H0(ShortTVFavoriteFragment shortTVFavoriteFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVFavoriteFragment.P0(shortTVFavoriteFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void I0(ShortTVFavoriteFragment shortTVFavoriteFragment, View view) {
        ShortTVFavoriteFragment.V0(shortTVFavoriteFragment, view);
    }

    public static final /* synthetic */ void J0(ShortTVFavoriteFragment shortTVFavoriteFragment, RecyclerView recyclerView) {
        shortTVFavoriteFragment.M0(recyclerView);
    }

    public static final /* synthetic */ ss.a K0(ShortTVFavoriteFragment shortTVFavoriteFragment) {
        return shortTVFavoriteFragment.T0();
    }

    private final void L0() {
        Object object = (p)this.getMViewBinding();
        if (object != null && (object = ((p)object).e) != null) {
            ShortTVFavoriteFragment$b shortTVFavoriteFragment$b = new ShortTVFavoriteFragment$b(this);
            ((RecyclerView)object).addOnScrollListener(shortTVFavoriteFragment$b);
        }
    }

    private final void M0(RecyclerView object) {
        int n8;
        if (object != null) {
            object = ((RecyclerView)object).getLayoutManager();
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = object instanceof LinearLayoutManager;
        if (n9 != 0 && (n8 = ((LinearLayoutManager)(object = (LinearLayoutManager)object)).findFirstVisibleItemPosition()) == 0 && (object = this.q) != null && (object = ((BaseQuickAdapter)object).Z()) != null) {
            n9 = ((ViewGroup)object).getChildCount();
            for (int i8 = 0; i8 < n9; ++i8) {
                View view = ((ViewGroup)object).getChildAt(i8);
                int n10 = view instanceof ShortTVDiscoverHeaderView;
                if (n10 == 0 || (n10 = view.getVisibility()) != 0) continue;
                view = (ShortTVDiscoverHeaderView)view;
                ((ShortTVDiscoverHeaderView)view).clearExposureCache();
            }
        }
    }

    private static final void N0(ShortTVFavoriteFragment shortTVFavoriteFragment) {
        shortTVFavoriteFragment.loadMore();
    }

    private static final void O0(ShortTVFavoriteFragment shortTVFavoriteFragment, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof Subject;
        if (bl) {
            object2 = shortTVFavoriteFragment.T0();
            string2 = shortTVFavoriteFragment.getPageName();
            object = (Subject)object;
            String string3 = shortTVFavoriteFragment.Q0();
            ((ss.a)object2).c(string2, (Subject)object, n8, string3);
            bl = false;
            object2 = null;
            shortTVFavoriteFragment.X0((Subject)object, false);
        }
    }

    private static final void P0(ShortTVFavoriteFragment shortTVFavoriteFragment, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof Subject;
        if (bl) {
            object2 = shortTVFavoriteFragment.T0();
            string2 = shortTVFavoriteFragment.getPageName();
            object = (Subject)object;
            String string3 = shortTVFavoriteFragment.Q0();
            ((ss.a)object2).c(string2, (Subject)object, n8, string3);
            bl = true;
            shortTVFavoriteFragment.X0((Subject)object, bl);
        }
    }

    private final ShortTvViewModel S0() {
        return (ShortTvViewModel)this.o.getValue();
    }

    private final ss.a T0() {
        return (ss.a)this.r.getValue();
    }

    private final void U0() {
        Object object = (p)this.getMViewBinding();
        if (object != null && (object = ((p)object).e) != null) {
            Context context = ((View)object).getContext();
            Object object2 = new NpaLinearLayoutManager(context);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = this.q;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            object2 = this.s;
            ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
            this.L0();
            object2 = new ShortTVFavoriteFragment$e();
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        }
    }

    private static final void V0(ShortTVFavoriteFragment e9, View view) {
        if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    private static final Unit W0(ShortTVFavoriteFragment shortTVFavoriteFragment, ShortTVRespData object) {
        Object object2;
        Object object3;
        int n8 = 1;
        if (object != null && (object3 = ((ShortTVRespData)object).getItems()) != null) {
            String string2;
            boolean bl = shortTVFavoriteFragment.t0();
            if (!bl && !(bl = Intrinsics.c(object2 = shortTVFavoriteFragment.p, string2 = "1"))) {
                object2 = shortTVFavoriteFragment.k0();
                if (object2 != null) {
                    object3 = (Collection)object3;
                    ((BaseQuickAdapter)object2).q((Collection)object3);
                }
            } else {
                shortTVFavoriteFragment.z0(false);
                bl = object3.isEmpty();
                if (bl) {
                    BaseListFragment.B0(shortTVFavoriteFragment, null, n8, null);
                } else {
                    object2 = shortTVFavoriteFragment.k0();
                    if (object2 != null) {
                        object3 = (Collection)object3;
                        ((BaseQuickAdapter)object2).n1((Collection)object3);
                    }
                }
            }
        } else {
            shortTVFavoriteFragment.C0();
        }
        if (object != null && (object = ((ShortTVRespData)object).getPager()) != null) {
            object3 = ((Pager)object).getHasMore();
            boolean bl = Intrinsics.c(object3, object2 = Boolean.TRUE);
            if (bl) {
                shortTVFavoriteFragment.p = object = ((Pager)object).getNextPage();
                shortTVFavoriteFragment.u0();
            } else {
                BaseListFragment.w0(shortTVFavoriteFragment, false, n8, null);
            }
        }
        return Unit.a;
    }

    private final void X0(Subject subject, boolean bl) {
        Context context = this.getContext();
        if (context != null) {
            a a9 = a.a;
            Context context2 = context;
            context2 = (FragmentActivity)context;
            String string2 = this.getPageName();
            String string3 = subject.getOps();
            int n8 = 192;
            String string4 = "download_subject";
            a.b(a9, (FragmentActivity)context2, string2, string3, string4, bl, subject, null, null, n8, null);
        }
    }

    private static final ss.a Y0() {
        ss.a a9 = new ss.a();
        return a9;
    }

    public final String Q0() {
        return "favorite";
    }

    public final ShortTVTrendingAdapter R0() {
        return this.q;
    }

    public final String getPageName() {
        return "minitv_favorite";
    }

    public String getPageStateLayoutTitle() {
        int n8;
        Object object = this.getContext();
        if (object == null || (object = ((Context)object).getString(n8 = R$string.short_tv_my_list)) == null) {
            object = "";
        }
        return object;
    }

    public BaseQuickAdapter i0() {
        Object object = this.getPageName();
        boolean bl = true;
        ShortTVTrendingAdapter shortTVTrendingAdapter = new ShortTVTrendingAdapter((String)object, bl);
        object = shortTVTrendingAdapter.h0();
        BaseLoadMoreView baseLoadMoreView = new BaseLoadMoreView();
        ((f)object).C(baseLoadMoreView);
        shortTVTrendingAdapter.h0().z(bl);
        shortTVTrendingAdapter.h0().y(bl);
        shortTVTrendingAdapter.h0().E(3);
        object = shortTVTrendingAdapter.h0();
        u u8 = new u(this);
        ((f)object).D(u8);
        object = new ShortTVFavoriteFragment$c();
        shortTVTrendingAdapter.R0((DiffUtil$e)object);
        object = new v(this);
        shortTVTrendingAdapter.w1((d)object);
        int n8 = R$id.btn_download;
        object = new int[]{n8};
        shortTVTrendingAdapter.l((int[])object);
        object = new w(this);
        shortTVTrendingAdapter.s1((p6.b)object);
        this.q = shortTVTrendingAdapter;
        return shortTVTrendingAdapter;
    }

    public void initListener() {
        super.initListener();
        Object object = (p)this.getMViewBinding();
        if (object != null && (object = ((p)object).c) != null) {
            x x8 = new x(this);
            ((View)object).setOnClickListener(x8);
        }
    }

    public void initViewData() {
        super.initViewData();
        this.U0();
        this.z0(true);
    }

    public void initViewModel() {
        b0 b02 = this.S0().c0();
        s s8 = new s(this);
        ShortTVFavoriteFragment$f shortTVFavoriteFragment$f = new ShortTVFavoriteFragment$f(s8);
        b02.j(this, shortTVFavoriteFragment$f);
    }

    public void lazyLoadData() {
        String string2 = this.p;
        String string3 = "1";
        boolean bl = Intrinsics.c(string2, string3);
        ShortTvViewModel shortTvViewModel = this.S0();
        String string4 = this.p;
        if (string4 != null) {
            string3 = string4;
        }
        String string5 = this.n;
        shortTvViewModel.p0(string3, 8, bl, string5);
    }

    public void loadMore() {
        this.lazyLoadData();
    }

    public String m0() {
        int n8;
        Object object = this.getContext();
        if (object == null || (object = ((Context)object).getString(n8 = R$string.short_tv_my_list)) == null) {
            object = "";
        }
        return object;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            String string2 = "ops";
            object = ((BaseBundle)object).getString(string2);
        } else {
            object = null;
        }
        this.n = object;
    }

    public void onResume() {
        super.onResume();
        this.y0();
    }

    public void retryLoadData() {
        this.lazyLoadData();
    }

    public void y0() {
        this.z0(true);
        this.p = "1";
        this.lazyLoadData();
    }
}

