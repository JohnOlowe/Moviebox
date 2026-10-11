/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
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
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.baseui.widget.BaseLoadMoreView;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.shorttv.ShortTVFavoriteFragment$a;
import com.transsion.postdetail.shorttv.ShortTVFavoriteFragment$b;
import com.transsion.postdetail.shorttv.ShortTVFavoriteFragment$c;
import com.transsion.postdetail.shorttv.ShortTVFavoriteFragment$d;
import com.transsion.postdetail.shorttv.ShortTVFavoriteFragment$e;
import com.transsion.postdetail.shorttv.ShortTVFavoriteFragment$f;
import com.transsion.postdetail.shorttv.ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.postdetail.shorttv.ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.postdetail.shorttv.adapter.ShortTVTrendingAdapter;
import com.transsion.postdetail.shorttv.d;
import com.transsion.postdetail.shorttv.e;
import com.transsion.postdetail.shorttv.f;
import com.transsion.postdetail.shorttv.g;
import com.transsion.postdetail.shorttv.h;
import com.transsion.postdetail.shorttv.j;
import com.transsion.postdetail.shorttv.viewmodel.ShortTVContentViewModel;
import com.transsion.postdetail.shorttv.widget.ShortTVDiscoverHeaderView;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import sj.b;

public final class ShortTVFavoriteFragment
extends BaseListFragment {
    public static final ShortTVFavoriteFragment$a g;
    private final Lazy b;
    private String c;
    private ShortTVTrendingAdapter d;
    private final Lazy e;
    private final b f;

    static {
        ShortTVFavoriteFragment$a shortTVFavoriteFragment$a;
        g = shortTVFavoriteFragment$a = new ShortTVFavoriteFragment$a(null);
    }

    public ShortTVFavoriteFragment() {
        Object object = Reflection.b(ShortTVContentViewModel.class);
        Object object2 = new ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$1(this);
        ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$2 shortTVFavoriteFragment$special$$inlined$activityViewModels$default$2 = new ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$2(this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, shortTVFavoriteFragment$special$$inlined$activityViewModels$default$2);
        object = new d();
        this.e = object = LazyKt.b((Function0)object);
        ShortTVFavoriteFragment$d shortTVFavoriteFragment$d = new ShortTVFavoriteFragment$d(this);
        object2 = object;
        this.f = object = new b(0.6f, shortTVFavoriteFragment$d, false, 4, null);
    }

    public static /* synthetic */ void O0(ShortTVFavoriteFragment shortTVFavoriteFragment) {
        ShortTVFavoriteFragment.X0(shortTVFavoriteFragment);
    }

    public static /* synthetic */ void P0(ShortTVFavoriteFragment shortTVFavoriteFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVFavoriteFragment.Z0(shortTVFavoriteFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ j Q0() {
        return ShortTVFavoriteFragment.h1();
    }

    public static /* synthetic */ void R0(ShortTVFavoriteFragment shortTVFavoriteFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVFavoriteFragment.Y0(shortTVFavoriteFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit S0(ShortTVFavoriteFragment shortTVFavoriteFragment, ShortTVRespData shortTVRespData) {
        return ShortTVFavoriteFragment.f1(shortTVFavoriteFragment, shortTVRespData);
    }

    public static final /* synthetic */ void T0(ShortTVFavoriteFragment shortTVFavoriteFragment, RecyclerView recyclerView) {
        shortTVFavoriteFragment.W0(recyclerView);
    }

    public static final /* synthetic */ j U0(ShortTVFavoriteFragment shortTVFavoriteFragment) {
        return shortTVFavoriteFragment.d1();
    }

    private final void V0() {
        Object object = (bk.b)this.getMViewBinding();
        if (object != null && (object = ((bk.b)object).d) != null) {
            ShortTVFavoriteFragment$b shortTVFavoriteFragment$b = new ShortTVFavoriteFragment$b(this);
            ((RecyclerView)object).addOnScrollListener(shortTVFavoriteFragment$b);
        }
    }

    private final void W0(RecyclerView object) {
        int n8;
        if (object != null) {
            object = ((RecyclerView)object).getLayoutManager();
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = object instanceof LinearLayoutManager;
        if (n9 != 0 && (n8 = ((LinearLayoutManager)(object = (LinearLayoutManager)object)).findFirstVisibleItemPosition()) == 0 && (object = this.d) != null && (object = ((BaseQuickAdapter)object).Z()) != null) {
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

    private static final void X0(ShortTVFavoriteFragment shortTVFavoriteFragment) {
        shortTVFavoriteFragment.loadMore();
    }

    private static final void Y0(ShortTVFavoriteFragment shortTVFavoriteFragment, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof Subject;
        if (bl) {
            object2 = shortTVFavoriteFragment.d1();
            string2 = shortTVFavoriteFragment.getPageName();
            object = (Subject)object;
            String string3 = shortTVFavoriteFragment.a1();
            ((j)object2).b(string2, (Subject)object, n8, string3);
            bl = false;
            object2 = null;
            shortTVFavoriteFragment.g1((Subject)object, false);
        }
    }

    private static final void Z0(ShortTVFavoriteFragment shortTVFavoriteFragment, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof Subject;
        if (bl) {
            object2 = shortTVFavoriteFragment.d1();
            string2 = shortTVFavoriteFragment.getPageName();
            object = (Subject)object;
            String string3 = shortTVFavoriteFragment.a1();
            ((j)object2).b(string2, (Subject)object, n8, string3);
            bl = true;
            shortTVFavoriteFragment.g1((Subject)object, bl);
        }
    }

    private final ShortTVContentViewModel c1() {
        return (ShortTVContentViewModel)this.b.getValue();
    }

    private final j d1() {
        return (j)this.e.getValue();
    }

    private final void e1() {
        Object object = (bk.b)this.getMViewBinding();
        if (object != null && (object = ((bk.b)object).d) != null) {
            Context context = ((View)object).getContext();
            Object object2 = new NpaLinearLayoutManager(context);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = this.d;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            object2 = this.f;
            ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
            this.V0();
            object2 = new ShortTVFavoriteFragment$e();
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        }
    }

    private static final Unit f1(ShortTVFavoriteFragment shortTVFavoriteFragment, ShortTVRespData object) {
        Object object2;
        Object object3;
        int n8 = 1;
        if (object != null && (object3 = ((ShortTVRespData)object).getItems()) != null) {
            String string2;
            boolean bl = shortTVFavoriteFragment.A0();
            if (!bl && !(bl = Intrinsics.c(object2 = shortTVFavoriteFragment.c, string2 = "1"))) {
                object2 = shortTVFavoriteFragment.p0();
                if (object2 != null) {
                    object3 = (Collection)object3;
                    ((BaseQuickAdapter)object2).q((Collection)object3);
                }
            } else {
                shortTVFavoriteFragment.I0(false);
                bl = object3.isEmpty();
                if (bl) {
                    BaseListFragment.K0(shortTVFavoriteFragment, null, n8, null);
                } else {
                    object2 = shortTVFavoriteFragment.p0();
                    if (object2 != null) {
                        object3 = (Collection)object3;
                        ((BaseQuickAdapter)object2).n1((Collection)object3);
                    }
                }
            }
        } else {
            shortTVFavoriteFragment.N0();
        }
        if (object != null && (object = ((ShortTVRespData)object).getPager()) != null) {
            object3 = ((Pager)object).getHasMore();
            boolean bl = Intrinsics.c(object3, object2 = Boolean.TRUE);
            if (bl) {
                shortTVFavoriteFragment.c = object = ((Pager)object).getNextPage();
                shortTVFavoriteFragment.B0();
            } else {
                BaseListFragment.D0(shortTVFavoriteFragment, false, n8, null);
            }
        }
        return Unit.a;
    }

    private final void g1(Subject subject, boolean bl) {
        Context context = this.getContext();
        if (context != null) {
            DownloadManagerApi$a downloadManagerApi$a = DownloadManagerApi.j;
            DownloadManagerApi downloadManagerApi = downloadManagerApi$a.a();
            Context context2 = context;
            context2 = (FragmentActivity)context;
            String string2 = this.getPageName();
            String string3 = subject.getOps();
            int n8 = 384;
            String string4 = "";
            String string5 = "download_subject";
            DownloadManagerApi.e0(downloadManagerApi, (FragmentActivity)context2, string2, string4, string3, string5, bl, subject, null, null, n8, null);
        }
    }

    private static final j h1() {
        j j8 = new j();
        return j8;
    }

    public void G0() {
        this.I0(true);
        this.c = "1";
        this.lazyLoadData();
    }

    public final String a1() {
        return "favorite";
    }

    public final ShortTVTrendingAdapter b1() {
        return this.d;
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

    public void initViewData() {
        super.initViewData();
        this.e1();
        this.I0(true);
    }

    public void initViewModel() {
        b0 b02 = this.c1().h();
        e e9 = new e(this);
        ShortTVFavoriteFragment$f shortTVFavoriteFragment$f = new ShortTVFavoriteFragment$f(e9);
        b02.j(this, shortTVFavoriteFragment$f);
    }

    public void lazyLoadData() {
        String string2 = this.c;
        String string3 = "1";
        boolean bl = Intrinsics.c(string2, string3);
        ShortTVContentViewModel shortTVContentViewModel = this.c1();
        String string4 = this.c;
        if (string4 != null) {
            string3 = string4;
        }
        shortTVContentViewModel.l(string3, 8, bl);
    }

    public void loadMore() {
        this.lazyLoadData();
    }

    public BaseQuickAdapter m0() {
        Object object = this.getPageName();
        boolean bl = true;
        ShortTVTrendingAdapter shortTVTrendingAdapter = new ShortTVTrendingAdapter((String)object, bl);
        object = shortTVTrendingAdapter.h0();
        BaseLoadMoreView baseLoadMoreView = new BaseLoadMoreView();
        ((r6.f)object).C(baseLoadMoreView);
        shortTVTrendingAdapter.h0().z(bl);
        shortTVTrendingAdapter.h0().y(bl);
        shortTVTrendingAdapter.h0().E(3);
        object = shortTVTrendingAdapter.h0();
        f f9 = new f(this);
        ((r6.f)object).D(f9);
        object = new ShortTVFavoriteFragment$c();
        shortTVTrendingAdapter.R0((DiffUtil$e)object);
        object = new g(this);
        shortTVTrendingAdapter.w1((p6.d)object);
        int n8 = R$id.btn_download;
        object = new int[]{n8};
        shortTVTrendingAdapter.l((int[])object);
        object = new h(this);
        shortTVTrendingAdapter.s1((p6.b)object);
        this.d = shortTVTrendingAdapter;
        return shortTVTrendingAdapter;
    }

    public void onResume() {
        super.onResume();
        this.G0();
    }

    public void retryLoadData() {
        this.lazyLoadData();
    }

    public String s0() {
        int n8;
        Object object = this.getContext();
        if (object == null || (object = ((Context)object).getString(n8 = R$string.short_tv_my_list)) == null) {
            object = "";
        }
        return object;
    }
}

