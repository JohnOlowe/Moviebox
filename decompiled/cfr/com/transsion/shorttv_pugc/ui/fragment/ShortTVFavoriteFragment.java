/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import android.app.Activity;
import android.content.Context;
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
import com.transsion.shorttv_pugc.base.fragment.BaseListFragment;
import com.transsion.shorttv_pugc.base.widget.BaseLoadMoreView;
import com.transsion.shorttv_pugc.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv_pugc.bean.Pager;
import com.transsion.shorttv_pugc.bean.ShortTVRespData;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVTrendingAdapter;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVFavoriteFragment$a;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVFavoriteFragment$b;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVFavoriteFragment$c;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVFavoriteFragment$d;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVFavoriteFragment$e;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVFavoriteFragment$f;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.shorttv_pugc.ui.fragment.n;
import com.transsion.shorttv_pugc.ui.fragment.o;
import com.transsion.shorttv_pugc.ui.fragment.p;
import com.transsion.shorttv_pugc.ui.fragment.q;
import com.transsion.shorttv_pugc.ui.fragment.r;
import com.transsion.shorttv_pugc.ui.fragment.s;
import com.transsion.shorttv_pugc.ui.widget.ShortTVDiscoverHeaderView;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import ms.b;
import p6.d;
import qt.a;
import r6.f;

public final class ShortTVFavoriteFragment
extends BaseListFragment {
    public static final ShortTVFavoriteFragment$a s;
    private final Lazy n;
    private String o;
    private ShortTVTrendingAdapter p;
    private final Lazy q;
    private final bt.b r;

    static {
        ShortTVFavoriteFragment$a shortTVFavoriteFragment$a;
        s = shortTVFavoriteFragment$a = new ShortTVFavoriteFragment$a(null);
    }

    public ShortTVFavoriteFragment() {
        Object object = Reflection.b(ShortTvViewModel.class);
        Object object2 = new ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$1(this);
        ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$2 shortTVFavoriteFragment$special$$inlined$activityViewModels$default$2 = new ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$2(this);
        this.n = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, shortTVFavoriteFragment$special$$inlined$activityViewModels$default$2);
        object = new n();
        this.q = object = LazyKt.b((Function0)object);
        ShortTVFavoriteFragment$d shortTVFavoriteFragment$d = new ShortTVFavoriteFragment$d(this);
        object2 = object;
        this.r = object = new bt.b(0.6f, shortTVFavoriteFragment$d, false, 4, null);
    }

    public static /* synthetic */ void D0(ShortTVFavoriteFragment shortTVFavoriteFragment) {
        ShortTVFavoriteFragment.N0(shortTVFavoriteFragment);
    }

    public static /* synthetic */ void E0(ShortTVFavoriteFragment shortTVFavoriteFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVFavoriteFragment.O0(shortTVFavoriteFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void F0(ShortTVFavoriteFragment shortTVFavoriteFragment, View view) {
        ShortTVFavoriteFragment.V0(shortTVFavoriteFragment, view);
    }

    public static /* synthetic */ ut.b G0() {
        return ShortTVFavoriteFragment.Y0();
    }

    public static /* synthetic */ void H0(ShortTVFavoriteFragment shortTVFavoriteFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVFavoriteFragment.P0(shortTVFavoriteFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit I0(ShortTVFavoriteFragment shortTVFavoriteFragment, ShortTVRespData shortTVRespData) {
        return ShortTVFavoriteFragment.W0(shortTVFavoriteFragment, shortTVRespData);
    }

    public static final /* synthetic */ void J0(ShortTVFavoriteFragment shortTVFavoriteFragment, RecyclerView recyclerView) {
        shortTVFavoriteFragment.M0(recyclerView);
    }

    public static final /* synthetic */ ut.b K0(ShortTVFavoriteFragment shortTVFavoriteFragment) {
        return shortTVFavoriteFragment.T0();
    }

    private final void L0() {
        Object object = (b)this.getMViewBinding();
        if (object != null && (object = ((b)object).e) != null) {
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
        if (n9 != 0 && (n8 = ((LinearLayoutManager)(object = (LinearLayoutManager)object)).findFirstVisibleItemPosition()) == 0 && (object = this.p) != null && (object = ((BaseQuickAdapter)object).Z()) != null) {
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
            ((ut.b)object2).b(string2, (Subject)object, n8, string3);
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
            ((ut.b)object2).b(string2, (Subject)object, n8, string3);
            bl = true;
            shortTVFavoriteFragment.X0((Subject)object, bl);
        }
    }

    private final ShortTvViewModel S0() {
        return (ShortTvViewModel)this.n.getValue();
    }

    private final ut.b T0() {
        return (ut.b)this.q.getValue();
    }

    private final void U0() {
        Object object = (b)this.getMViewBinding();
        if (object != null && (object = ((b)object).e) != null) {
            Context context = ((View)object).getContext();
            Object object2 = new NpaLinearLayoutManager(context);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = this.p;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            object2 = this.r;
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
            if (!bl && !(bl = Intrinsics.c(object2 = shortTVFavoriteFragment.o, string2 = "1"))) {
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
                shortTVFavoriteFragment.o = object = ((Pager)object).getNextPage();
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

    private static final ut.b Y0() {
        ut.b b9 = new ut.b();
        return b9;
    }

    public final String Q0() {
        return "favorite";
    }

    public final ShortTVTrendingAdapter R0() {
        return this.p;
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
        q q8 = new q(this);
        ((f)object).D(q8);
        object = new ShortTVFavoriteFragment$c();
        shortTVTrendingAdapter.R0((DiffUtil$e)object);
        object = new r(this);
        shortTVTrendingAdapter.w1((d)object);
        int n8 = R$id.btn_download;
        object = new int[]{n8};
        shortTVTrendingAdapter.l((int[])object);
        object = new s(this);
        shortTVTrendingAdapter.s1((p6.b)object);
        this.p = shortTVTrendingAdapter;
        return shortTVTrendingAdapter;
    }

    public void initListener() {
        super.initListener();
        Object object = (b)this.getMViewBinding();
        if (object != null && (object = ((b)object).c) != null) {
            o o8 = new o(this);
            ((View)object).setOnClickListener(o8);
        }
    }

    public void initViewData() {
        super.initViewData();
        this.U0();
        this.z0(true);
    }

    public void initViewModel() {
        b0 b02 = this.S0().x();
        p p8 = new p(this);
        ShortTVFavoriteFragment$f shortTVFavoriteFragment$f = new ShortTVFavoriteFragment$f(p8);
        b02.j(this, shortTVFavoriteFragment$f);
    }

    public void lazyLoadData() {
        Intrinsics.c(this.o, "1");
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

    public void onResume() {
        super.onResume();
        this.y0();
    }

    public void retryLoadData() {
        this.lazyLoadData();
    }

    public void y0() {
        this.z0(true);
        this.o = "1";
        this.lazyLoadData();
    }
}

