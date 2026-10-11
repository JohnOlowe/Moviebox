/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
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
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.gyf.immersionbar.ImmersionBar;
import com.to.aboomy.pager2banner.Banner;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.base.widget.SafeRecyclerView;
import com.transsion.shorttv_pugc.base.fragment.PageStatusFragment;
import com.transsion.shorttv_pugc.base.widget.NpaGridLayoutManager;
import com.transsion.shorttv_pugc.base.widget.StateView;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.Image;
import com.transsion.shorttv_pugc.bean.Pager;
import com.transsion.shorttv_pugc.bean.ShortTVRespData;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVBannerAdapter;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVTrendingAdapter;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment$a;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment$b;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment$c;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment$d;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment$e;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment$f;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment$g;
import com.transsion.shorttv_pugc.ui.fragment.a;
import com.transsion.shorttv_pugc.ui.fragment.b;
import com.transsion.shorttv_pugc.ui.fragment.c;
import com.transsion.shorttv_pugc.ui.fragment.d;
import com.transsion.shorttv_pugc.ui.fragment.e;
import com.transsion.shorttv_pugc.ui.fragment.f;
import com.transsion.shorttv_pugc.ui.fragment.g;
import com.transsion.shorttv_pugc.ui.fragment.h;
import com.transsion.shorttv_pugc.ui.fragment.i;
import com.transsion.shorttv_pugc.ui.fragment.j;
import com.transsion.shorttv_pugc.ui.fragment.k;
import com.transsion.shorttv_pugc.ui.fragment.l;
import com.transsion.shorttv_pugc.ui.fragment.m;
import com.transsion.shorttv_pugc.ui.widget.ShortTVDiscoverHeaderView;
import com.transsion.shorttv_pugc.ui.widget.ShortTVFavoriteView;
import com.transsion.shorttv_pugc.ui.widget.ShortTvLoadMoreView;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import java.io.Serializable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kt.b$a;
import lg.a$a;
import ms.q0;
import ms.x;

public class ShortTVDiscoverFragment
extends PageStatusFragment {
    private RecyclerView$r A;
    private boolean B;
    private int C;
    private final bt.b D;
    private BiddingListManager E;
    private final String i;
    private ShortTVTrendingAdapter j;
    private String k;
    private ShortTvViewModel l;
    private final Lazy m;
    private ShortTVFavoriteView n;
    private boolean o;
    private boolean p;
    private int q;
    private Map r;
    private q0 s;
    private ShortTVBannerAdapter t;
    private final Lazy u;
    private int v;
    private long w;
    private boolean x;
    private final int y;
    private Function1 z;

    public ShortTVDiscoverFragment() {
        int n8;
        Object object = this.getClass().getSimpleName();
        this.i = object;
        this.k = "1";
        object = new k();
        this.m = object = LazyKt.b((Function0)object);
        this.o = n8 = 1;
        this.p = n8;
        this.q = 13;
        object = new LinkedHashMap();
        this.r = object;
        object = new l(this);
        this.u = object = LazyKt.b((Function0)object);
        this.v = -1;
        this.y = n8 = com.blankj.utilcode.util.d.c();
        ShortTVDiscoverFragment$b shortTVDiscoverFragment$b = new ShortTVDiscoverFragment$b(this);
        this.D = object = new bt.b(0.6f, shortTVDiscoverFragment$b, false, 4, null);
    }

    private final void A0(RecyclerView object) {
        int n8;
        if (object != null) {
            object = ((RecyclerView)object).getLayoutManager();
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = object instanceof LinearLayoutManager;
        if (n9 != 0 && (n8 = ((LinearLayoutManager)(object = (LinearLayoutManager)object)).findFirstVisibleItemPosition()) == 0 && (object = this.j) != null && (object = ((BaseQuickAdapter)object).Z()) != null) {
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

    private final void B0(boolean bl) {
        int n8;
        Object object;
        if (bl && (bl = this.J0())) {
            object = ImmersionBar.with(this);
            n8 = 0;
            ((ImmersionBar)object).statusBarDarkFont(false);
            ((ImmersionBar)object).init();
        } else {
            object = this.requireContext();
            n8 = R$color.short_tv_bg_02;
            n8 = androidx.core.content.b.getColor((Context)object, n8);
            object = ImmersionBar.with(this);
            ht.f f9 = ht.f.a;
            boolean bl2 = f9.a() ^ true;
            ((ImmersionBar)object).statusBarDarkFont(bl2);
            ((ImmersionBar)object).init();
        }
        object = (x)this.getMViewBinding();
        if (object != null && (object = ((x)object).g) != null) {
            ((View)object).setBackgroundColor(n8);
        }
    }

    private final com.transsion.shorttv_pugc.utils.a C0() {
        return (com.transsion.shorttv_pugc.utils.a)this.u.getValue();
    }

    private static final Unit D0(ShortTVDiscoverFragment object) {
        ((ShortTVDiscoverFragment)object).retryLoadData();
        object = ((PageStatusFragment)object).getLogViewConfig();
        if (object != null && (object = ((hj.b)object).f()) != null) {
            com.transsion.shorttv_pugc.base.widget.j.b((String)object);
        }
        return Unit.a;
    }

    private final ut.b H0() {
        return (ut.b)this.m.getValue();
    }

    private final boolean J0() {
        Object object = this.t;
        boolean bl = false;
        if (object == null) {
            return false;
        }
        Intrinsics.e(object);
        object = ((ShortTVBannerAdapter)object).getData();
        int n8 = object.size();
        if (n8 > 0) {
            bl = true;
        }
        return bl;
    }

    private static final Unit K0(ShortTVDiscoverFragment shortTVDiscoverFragment, int n8, BiddingNativeManager biddingNativeManager) {
        Object object = shortTVDiscoverFragment;
        Object object2 = biddingNativeManager;
        Object object3 = "wrapperNativeManager";
        Intrinsics.h(biddingNativeManager, (String)object3);
        if (biddingNativeManager != null) {
            int n9;
            int n10;
            Object object4 = object3;
            int n11 = 0x3FFFFF;
            int n12 = 0;
            long l8 = 0L;
            long l9 = 0L;
            int n13 = -1;
            object3 = new Subject(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, false, null, n13, n11, null);
            ((Subject)object3).setNonAdDelegate(biddingNativeManager);
            object2 = shortTVDiscoverFragment.j;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n10 = object2.size();
            } else {
                n10 = 0;
                object2 = null;
            }
            object4 = shortTVDiscoverFragment.getContext();
            n9 = object4 != null && (n9 = (int)(ht.a.a((Context)object4) ? 1 : 0)) == (n12 = 1) && (n9 = n8 % 2) != 0 ? n8 + -1 : n8;
            if (n9 <= n10) {
                object = ((ShortTVDiscoverFragment)object).j;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n9, object3);
                }
            } else {
                object = ((ShortTVDiscoverFragment)object).j;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n10, object3);
                }
            }
        }
        return Unit.a;
    }

    private final void L0() {
        Object object = this.getPageName();
        int n8 = 1;
        float f9 = Float.MIN_VALUE;
        Object object2 = new ShortTVTrendingAdapter((String)object, n8 != 0);
        object = ((BaseQuickAdapter)object2).h0();
        Object object3 = new ShortTvLoadMoreView();
        ((r6.f)object).C((q6.a)object3);
        ((BaseQuickAdapter)object2).h0().z(n8 != 0);
        ((BaseQuickAdapter)object2).h0().y(n8 != 0);
        object = ((BaseQuickAdapter)object2).h0();
        int n9 = 3;
        ((r6.f)object).E(n9);
        object = ((BaseQuickAdapter)object2).h0();
        object3 = new a(this);
        ((r6.f)object).D((p6.f)object3);
        object = new ShortTVDiscoverFragment$c();
        ((BaseQuickAdapter)object2).R0((DiffUtil$e)object);
        object = new e(this);
        ((BaseQuickAdapter)object2).w1((p6.d)object);
        int n10 = R$id.btn_download;
        object = new int[]{n10};
        ((BaseQuickAdapter)object2).l((int[])object);
        object = new f(this, n8 != 0);
        ((BaseQuickAdapter)object2).s1((p6.b)object);
        this.j = object2;
        object2 = (x)this.getMViewBinding();
        n10 = 2;
        if (object2 != null && (object2 = ((x)object2).b) != null) {
            object3 = ((View)object2).getContext();
            Object object4 = new NpaGridLayoutManager((Context)object3, n10);
            object3 = new ShortTVDiscoverFragment$d(this, (SafeRecyclerView)object2);
            ((GridLayoutManager)object4).d0((GridLayoutManager$c)object3);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object4);
            object4 = this.j;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object4);
            object4 = this.D;
            ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object4);
            this.y0();
            object4 = new ShortTVDiscoverFragment$e();
            ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object4);
        }
        if ((object2 = (x)this.getMViewBinding()) != null && (object2 = ((x)object2).c) != null) {
            f9 = 30.0f;
            n8 = a0.a(f9);
            n9 = this.y + n8;
            n8 = n8 * n10 + n9;
            n10 = 0;
            ((SwipeRefreshLayout)object2).setProgressViewOffset(false, n9, n8);
            object = new g((SwipeRefreshLayout)object2, this);
            ((SwipeRefreshLayout)object2).setOnRefreshListener((SwipeRefreshLayout$j)object);
        }
    }

    private static final void M0(SwipeRefreshLayout swipeRefreshLayout, ShortTVDiscoverFragment object) {
        nh.m m8 = nh.m.a;
        int n8 = m8.e();
        if (n8 == 0) {
            object = kt.b.a;
            n8 = R$string.short_tv_no_network_toast;
            ((b$a)object).d(n8);
            swipeRefreshLayout.setRefreshing(false);
            return;
        }
        ((ShortTVDiscoverFragment)object).b1();
    }

    private static final void N0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        shortTVDiscoverFragment.loadMore();
    }

    private static final void O0(ShortTVDiscoverFragment shortTVDiscoverFragment, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof Subject;
        if (bl) {
            object2 = shortTVDiscoverFragment.H0();
            string2 = shortTVDiscoverFragment.getPageName();
            object = (Subject)object;
            String string3 = shortTVDiscoverFragment.E0();
            ((ut.b)object2).b(string2, (Subject)object, n8, string3);
            bl = false;
            object2 = null;
            shortTVDiscoverFragment.Z0((Subject)object, false);
        }
    }

    private static final void P0(ShortTVDiscoverFragment shortTVDiscoverFragment, boolean bl, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl2 = object instanceof Subject;
        if (bl2) {
            object2 = shortTVDiscoverFragment.H0();
            string2 = shortTVDiscoverFragment.getPageName();
            object = (Subject)object;
            String string3 = shortTVDiscoverFragment.E0();
            ((ut.b)object2).b(string2, (Subject)object, n8, string3);
            shortTVDiscoverFragment.Z0((Subject)object, bl);
        }
    }

    private static final void Q0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        int n8 = shortTVDiscoverFragment.isAdded();
        if (n8 == 0) {
            return;
        }
        Object object = (x)shortTVDiscoverFragment.getMViewBinding();
        if (object != null && (object = ((x)object).b) != null) {
            n8 = ((RecyclerView)object).computeVerticalScrollOffset();
        } else {
            n8 = 0;
            object = null;
        }
        shortTVDiscoverFragment.C = 0;
        shortTVDiscoverFragment.Y0(n8);
    }

    private static final Unit R0(ShortTVDiscoverFragment shortTVDiscoverFragment, ShortTVRespData shortTVRespData) {
        shortTVDiscoverFragment.hideLoading();
        shortTVDiscoverFragment.f1(shortTVRespData);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit S0(ShortTVDiscoverFragment shortTVDiscoverFragment, ShortTVRespData object) {
        List list2 = object != null ? ((ShortTVRespData)object).getItems() : null;
        String string2 = "TAG";
        if (list2 != null) {
            object = ((ShortTVRespData)object).getItems();
            Intrinsics.e(object);
            object = (Collection)object;
            boolean bl = object.isEmpty();
            if (!bl) {
                a$a a$a = lg.a.a;
                String string3 = shortTVDiscoverFragment.i;
                Intrinsics.g(string3, string2);
                int n8 = 4;
                String string4 = "addHeaderView, has Favorite";
                a$a.f(a$a, string3, string4, false, n8, null);
                shortTVDiscoverFragment.x0();
                return Unit.a;
            }
        }
        a$a a$a = lg.a.a;
        String string5 = shortTVDiscoverFragment.i;
        Intrinsics.g(string5, string2);
        int n9 = 4;
        String string6 = "addHeaderView, has no Favorite";
        a$a.z(a$a, string5, string6, false, n9, null);
        shortTVDiscoverFragment.d1();
        return Unit.a;
    }

    private static final void T0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        LoadMoreStatus loadMoreStatus;
        Object object = shortTVDiscoverFragment.j;
        object = object != null && (object = ((BaseQuickAdapter)object).h0()) != null ? ((r6.f)object).i() : null;
        if (object == (loadMoreStatus = LoadMoreStatus.End)) {
            return;
        }
        a$a a$a = lg.a.a;
        String string2 = shortTVDiscoverFragment.i;
        Intrinsics.g(string2, "TAG");
        a$a.f(a$a, string2, "load more\uff0c loadData", false, 4, null);
        shortTVDiscoverFragment.W0(false);
    }

    private static final void U0(ShortTVDiscoverFragment object) {
        object = ((ShortTVDiscoverFragment)object).j;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).v();
        }
    }

    private final void V0() {
        ShortTvViewModel shortTvViewModel = this.l;
        if (shortTvViewModel != null) {
            int n8 = this.q;
            shortTvViewModel.H(n8);
        }
    }

    private final void W0(boolean bl) {
        ShortTvViewModel shortTvViewModel = this.l;
        if (shortTvViewModel != null) {
            String string2 = this.k;
            int n8 = 8;
            shortTvViewModel.K(string2, n8, bl);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void X0() {
        int n8;
        ShortTVDiscoverFragment shortTVDiscoverFragment = this;
        int n9 = this.v;
        if (n9 < 0) return;
        Object object = this.t;
        if (object != null && (object = ((ShortTVBannerAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        if (n9 >= n8) {
            return;
        }
        long l8 = shortTVDiscoverFragment.w;
        long l9 = 0L;
        long l10 = l8 - l9;
        n9 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n9 > 0) {
            l8 = System.currentTimeMillis();
            l9 = shortTVDiscoverFragment.w;
            l9 = l8 - l9;
        }
        long l11 = l9;
        Object object2 = shortTVDiscoverFragment.t;
        if (object2 == null) return;
        if ((object2 = ((ShortTVBannerAdapter)object2).getData()) == null) return;
        n8 = shortTVDiscoverFragment.v;
        if ((object2 = (BannerData)object2.get(n8)) == null) return;
        com.transsion.shorttv_pugc.utils.a a9 = this.C0();
        String string2 = this.getPageName();
        String string3 = ShortTvItemType.BANNER.getValue();
        String string4 = ((BannerData)object2).getSubjectId();
        Boolean bl = ((BannerData)object2).getHasResource();
        String string5 = ((BannerData)object2).getDeepLink();
        n8 = shortTVDiscoverFragment.v;
        Integer n10 = n8;
        object = ((BannerData)object2).getImage();
        if (object != null) {
            object = ((Image)object).getUrl();
        } else {
            n8 = 0;
            object = null;
        }
        n9 = ((BannerData)object2).getBuiltIn() ? 1 : 0;
        Boolean bl2 = n9 != 0;
        int n11 = 4144;
        String string6 = "opt";
        com.transsion.shorttv_pugc.utils.a.b(a9, string2, string6, string3, string4, null, null, bl, string5, n10, (String)object, l11, bl2, null, n11, null);
    }

    private final void Y0(int n8) {
        int n9;
        this.C = n8 == 0 ? 0 : (n9 = this.C + n8);
        n8 = com.blankj.utilcode.util.y.e() * 9 / 16;
        n9 = Math.abs(this.C);
        boolean bl = true;
        if (n9 > (n8 /= 2)) {
            n8 = this.B ? 1 : 0;
            if (n8 == 0) {
                this.B0(false);
                this.B = bl;
            }
        } else {
            n8 = this.B ? 1 : 0;
            if (n8 != 0) {
                this.B0(bl);
                this.B = false;
            }
        }
    }

    private final void Z0(Subject subject, boolean bl) {
        Context context = this.getContext();
        if (context != null) {
            qt.a a9 = qt.a.a;
            Context context2 = context;
            context2 = (FragmentActivity)context;
            String string2 = this.getPageName();
            String string3 = subject.getOps();
            int n8 = 192;
            String string4 = "download_subject";
            qt.a.b(a9, (FragmentActivity)context2, string2, string3, string4, bl, subject, null, null, n8, null);
        }
    }

    private static final ut.b a1() {
        ut.b b9 = new ut.b();
        return b9;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void c1(boolean bl) {
        ViewGroup.LayoutParams layoutParams;
        String string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
        if (bl) {
            ViewGroup.LayoutParams layoutParams2;
            Object object = (x)this.getMViewBinding();
            if (object != null && (object = ((x)object).f) != null) {
                layoutParams2 = ((View)object).getLayoutParams();
                if (layoutParams2 == null) {
                    object = new NullPointerException(string2);
                    throw object;
                }
                layoutParams2 = (ConstraintLayout$b)layoutParams2;
                boolean bl2 = false;
                ((ViewGroup.MarginLayoutParams)layoutParams2).height = 0;
                ((View)object).setLayoutParams(layoutParams2);
            }
            if ((object = (x)this.getMViewBinding()) == null) return;
            object = ((x)object).e;
            if (object == null) return;
            layoutParams2 = ((View)object).getLayoutParams();
            if (layoutParams2 != null) {
                int n8;
                layoutParams2 = (ConstraintLayout$b)layoutParams2;
                ((ViewGroup.MarginLayoutParams)layoutParams2).height = n8 = ct.a.a(90);
                ((View)object).setLayoutParams(layoutParams2);
                return;
            }
            object = new NullPointerException(string2);
            throw object;
        }
        Object object = (x)this.getMViewBinding();
        if (object != null && (object = ((x)object).f) != null) {
            layoutParams = ((View)object).getLayoutParams();
            if (layoutParams == null) {
                object = new NullPointerException(string2);
                throw object;
            }
            layoutParams = (ConstraintLayout$b)layoutParams;
            int n9 = this.y;
            int n10 = ct.a.a(44);
            ((ViewGroup.MarginLayoutParams)layoutParams).height = n9 += n10;
            ((View)object).setLayoutParams(layoutParams);
        }
        if ((object = (x)this.getMViewBinding()) == null) return;
        object = ((x)object).e;
        if (object == null) return;
        layoutParams = ((View)object).getLayoutParams();
        if (layoutParams != null) {
            int n11;
            layoutParams = (ConstraintLayout$b)layoutParams;
            ((ViewGroup.MarginLayoutParams)layoutParams).height = n11 = ct.a.a(10);
            ((View)object).setLayoutParams(layoutParams);
            return;
        }
        object = new NullPointerException(string2);
        throw object;
    }

    private final void d1() {
        ShortTVFavoriteView shortTVFavoriteView = this.n;
        if (shortTVFavoriteView == null) {
            return;
        }
        ShortTVTrendingAdapter shortTVTrendingAdapter = this.j;
        if (shortTVTrendingAdapter != null) {
            Intrinsics.e(shortTVFavoriteView);
            shortTVTrendingAdapter.J0(shortTVFavoriteView);
        }
        this.n = null;
    }

    public static /* synthetic */ Unit f0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        return ShortTVDiscoverFragment.D0(shortTVDiscoverFragment);
    }

    private final void f1(ShortTVRespData object) {
        boolean bl;
        if (object == null) {
            boolean bl2;
            object = this.s;
            boolean bl3 = true;
            if (object == null && (bl2 = (object = this.r).isEmpty()) && (object = this.j) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = object.isEmpty()) == bl3) {
                this.g1();
            } else {
                object = this.j;
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null && (bl2 = ((r6.f)object).r()) == bl3 && (object = this.j) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    ((r6.f)object).v();
                }
            }
            return;
        }
        Object object2 = ((ShortTVRespData)object).getPager();
        if (object2 == null || (object2 = ((Pager)object2).getNextPage()) == null) {
            object2 = "1";
        }
        this.k = object2;
        a$a a$a = lg.a.a;
        String string2 = this.i;
        Intrinsics.g(string2, "TAG");
        object2 = this.k;
        Object object3 = ((ShortTVRespData)object).getItems();
        Boolean bl4 = null;
        if (object3 != null) {
            int n8 = object3.size();
            object3 = n8;
        } else {
            boolean bl5 = false;
            object3 = null;
        }
        Serializable serializable = ((ShortTVRespData)object).getPager();
        if (serializable != null) {
            bl4 = ((Pager)serializable).getHasMore();
        }
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("updateTreadingList,nextPage :");
        ((StringBuilder)serializable).append((String)object2);
        ((StringBuilder)serializable).append(", size:");
        ((StringBuilder)serializable).append(object3);
        ((StringBuilder)serializable).append(", hasMore:");
        ((StringBuilder)serializable).append(bl4);
        object3 = ((StringBuilder)serializable).toString();
        int n9 = 4;
        bl4 = null;
        a$a.f(a$a, string2, (String)object3, false, n9, null);
        object2 = ((ShortTVRespData)object).getItems();
        boolean bl6 = ((ShortTVRespData)object).isRefresh();
        object = ((ShortTVRespData)object).getPager();
        if (object != null && (object = ((Pager)object).getHasMore()) != null) {
            bl = (Boolean)object;
        } else {
            bl = false;
            object = null;
        }
        this.h1((List)object2, bl6, bl);
    }

    public static /* synthetic */ void g0(SwipeRefreshLayout swipeRefreshLayout, ShortTVDiscoverFragment shortTVDiscoverFragment) {
        ShortTVDiscoverFragment.M0(swipeRefreshLayout, shortTVDiscoverFragment);
    }

    public static /* synthetic */ com.transsion.shorttv_pugc.utils.a h0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        return ShortTVDiscoverFragment.z0(shortTVDiscoverFragment);
    }

    private final void hideLoading() {
        this.showContentView();
    }

    public static /* synthetic */ void i0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        ShortTVDiscoverFragment.N0(shortTVDiscoverFragment);
    }

    private final void initAd() {
        BiddingListManager biddingListManager = new BiddingListManager();
        Object object = (x)this.getMViewBinding();
        object = object != null ? ((x)object).b : null;
        biddingListManager.F((RecyclerView)object);
        object = androidx.lifecycle.v.a(this);
        biddingListManager.A((n0)object);
        biddingListManager.G("ShortTvDiscoverMostTrendingScene");
        object = new m(this);
        biddingListManager.z((Function2)object);
        this.E = biddingListManager;
    }

    public static /* synthetic */ void j0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        ShortTVDiscoverFragment.Q0(shortTVDiscoverFragment);
    }

    public static /* synthetic */ Unit k0(ShortTVDiscoverFragment shortTVDiscoverFragment, ShortTVRespData shortTVRespData) {
        return ShortTVDiscoverFragment.S0(shortTVDiscoverFragment, shortTVRespData);
    }

    public static /* synthetic */ void l0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        ShortTVDiscoverFragment.U0(shortTVDiscoverFragment);
    }

    private final void loadMore() {
        Object object = lg.a.a;
        Object object2 = this.i;
        Intrinsics.g(object2, "TAG");
        int n8 = 4;
        String string2 = "loadMore";
        a$a.f((a$a)object, (String)object2, string2, false, n8, null);
        object = nh.m.a;
        boolean bl = ((nh.m)object).e();
        if (bl) {
            object = this.j;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((r6.f)object).w();
            }
            if ((object = (x)this.getMViewBinding()) != null && (object = ((x)object).b) != null) {
                object2 = new b(this);
                long l8 = 300L;
                ((View)object).postDelayed((Runnable)object2, l8);
            }
        } else {
            object = kt.b.a;
            int n9 = R$string.short_tv_no_network_toast;
            ((b$a)object).d(n9);
            object = (x)this.getMViewBinding();
            if (object != null && (object = ((x)object).b) != null) {
                object2 = new c(this);
                long l9 = 500L;
                ((View)object).postDelayed((Runnable)object2, l9);
            }
        }
    }

    public static /* synthetic */ Unit m0(ShortTVDiscoverFragment shortTVDiscoverFragment, int n8, BiddingNativeManager biddingNativeManager) {
        return ShortTVDiscoverFragment.K0(shortTVDiscoverFragment, n8, biddingNativeManager);
    }

    public static /* synthetic */ void n0(ShortTVDiscoverFragment shortTVDiscoverFragment, boolean bl, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVDiscoverFragment.P0(shortTVDiscoverFragment, bl, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void o0(ShortTVDiscoverFragment shortTVDiscoverFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVDiscoverFragment.O0(shortTVDiscoverFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit p0(ShortTVDiscoverFragment shortTVDiscoverFragment, ShortTVRespData shortTVRespData) {
        return ShortTVDiscoverFragment.R0(shortTVDiscoverFragment, shortTVRespData);
    }

    public static /* synthetic */ ut.b q0() {
        return ShortTVDiscoverFragment.a1();
    }

    public static /* synthetic */ void r0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        ShortTVDiscoverFragment.T0(shortTVDiscoverFragment);
    }

    public static final /* synthetic */ void s0(ShortTVDiscoverFragment shortTVDiscoverFragment, RecyclerView recyclerView) {
        shortTVDiscoverFragment.A0(recyclerView);
    }

    private final void showLoading() {
        this.showLoadingView();
    }

    public static final /* synthetic */ void t0(ShortTVDiscoverFragment shortTVDiscoverFragment, boolean bl) {
        shortTVDiscoverFragment.B0(bl);
    }

    public static final /* synthetic */ ut.b u0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        return shortTVDiscoverFragment.H0();
    }

    public static final /* synthetic */ boolean v0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        return shortTVDiscoverFragment.J0();
    }

    public static final /* synthetic */ void w0(ShortTVDiscoverFragment shortTVDiscoverFragment, int n8) {
        shortTVDiscoverFragment.Y0(n8);
    }

    private final void x0() {
        Object object = this.n;
        if (object != null) {
            return;
        }
        object = this.getContext();
        if (object != null) {
            ShortTVFavoriteView shortTVFavoriteView;
            Object object2 = "collection";
            ut.b b9 = this.H0();
            this.n = shortTVFavoriteView = new ShortTVFavoriteView(this, (String)object2, b9, (Context)object);
            boolean bl = this.x;
            if (bl) {
                object2 = this.j;
                if (object2 != null) {
                    Intrinsics.e(shortTVFavoriteView);
                    int n8 = 4;
                    int n9 = 2;
                    BaseQuickAdapter.y((BaseQuickAdapter)object2, shortTVFavoriteView, n9, 0, n8, null);
                }
            } else {
                object2 = this.j;
                if (object2 != null) {
                    Intrinsics.e(shortTVFavoriteView);
                    int n10 = 4;
                    int n11 = 1;
                    BaseQuickAdapter.y((BaseQuickAdapter)object2, shortTVFavoriteView, n11, 0, n10, null);
                }
            }
        }
    }

    private final void y0() {
        Object object = (x)this.getMViewBinding();
        if (object != null && (object = ((x)object).b) != null) {
            ShortTVDiscoverFragment$a shortTVDiscoverFragment$a = new ShortTVDiscoverFragment$a(this);
            ((RecyclerView)object).addOnScrollListener(shortTVDiscoverFragment$a);
        }
    }

    private static final com.transsion.shorttv_pugc.utils.a z0(ShortTVDiscoverFragment object) {
        object = ((ShortTVDiscoverFragment)object).getPageName();
        com.transsion.shorttv_pugc.utils.a a9 = new com.transsion.shorttv_pugc.utils.a((String)object);
        return a9;
    }

    public String E0() {
        return "most_trending";
    }

    protected final ShortTVTrendingAdapter F0() {
        return this.j;
    }

    public int G0() {
        return R$layout.pugc_short_tv_layout_skeleton_drawing_discover;
    }

    public x I0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = ms.x.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void b1() {
        this.V0();
        this.k = "1";
    }

    public final void e1(boolean bl) {
        this.B = bl;
    }

    public void g1() {
        nh.m m8 = nh.m.a;
        int n8 = m8.e() ? 1 : 0;
        if (n8 == 0) {
            this.showNoNetworkView(false);
        } else {
            n8 = 1;
            PageStatusFragment.c0(this, false, n8, null);
        }
    }

    public View getEmptyView(boolean bl) {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        object = new d(this);
        stateView.retry((Function0)object);
        int n8 = this.getScreenType();
        String string2 = this.getPageStateLayoutTitle();
        String string3 = this.getEmptyDescText();
        object = stateView;
        stateView.showData(4, n8, false, string2, string3);
        return stateView;
    }

    public View getLoadingView() {
        String string2;
        Object object;
        block6: {
            block5: {
                Object t8;
                int n8;
                Object object2;
                block2: {
                    block3: {
                        block4: {
                            int n9;
                            object = LayoutInflater.from(this.requireContext());
                            int n10 = this.G0();
                            object2 = this.getFlStateView();
                            n8 = 0;
                            object = ((LayoutInflater)object).inflate(n10, (ViewGroup)object2, false);
                            n10 = R$id.v_bar_space;
                            t8 = ((View)object).findViewById(n10);
                            object2 = this.A;
                            string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
                            if (object2 == null) break block2;
                            int n11 = R$id.v_title;
                            object2 = ((View)object).findViewById(n11);
                            Intrinsics.g(object2, "findViewById(...)");
                            ViewGroup.LayoutParams layoutParams = ((View)object2).getLayoutParams();
                            if (layoutParams == null) break block3;
                            layoutParams = (ConstraintLayout$b)layoutParams;
                            float f9 = 10.0f;
                            ((ViewGroup.MarginLayoutParams)layoutParams).topMargin = n9 = a0.a(f9);
                            ((View)object2).setLayoutParams(layoutParams);
                            n11 = this.y;
                            float f10 = 32.0f;
                            int n12 = a0.a(f10);
                            n11 += n12;
                            Intrinsics.e(t8);
                            layoutParams = ((View)t8).getLayoutParams();
                            if (layoutParams == null) break block4;
                            layoutParams = (ConstraintLayout$b)layoutParams;
                            ((ViewGroup.MarginLayoutParams)layoutParams).height = n11;
                            ((View)t8).setLayoutParams(layoutParams);
                            break block5;
                        }
                        object = new NullPointerException(string2);
                        throw object;
                    }
                    object = new NullPointerException(string2);
                    throw object;
                }
                Intrinsics.e(t8);
                object2 = ((View)t8).getLayoutParams();
                if (object2 == null) break block6;
                object2 = (ConstraintLayout$b)object2;
                ((ViewGroup.MarginLayoutParams)object2).height = n8 = this.y;
                ((View)t8).setLayoutParams((ViewGroup.LayoutParams)object2);
            }
            return object;
        }
        object = new NullPointerException(string2);
        throw object;
    }

    public View getNoNetworkView() {
        Object object;
        block3: {
            block2: {
                object = this.l;
                if (object == null || (object = ((ShortTvViewModel)object).R()) == null) break block2;
                Context context = this.requireContext();
                String string2 = "requireContext(...)";
                Intrinsics.g(context, string2);
                object = object.a(context);
                if (object != null) break block3;
            }
            object = super.getNoNetworkView();
        }
        int n8 = ((View)object).getPaddingStart();
        int n9 = ((View)object).getPaddingTop();
        int n10 = this.y;
        n9 += n10;
        n10 = a0.a(35.0f);
        n9 += n10;
        n10 = ((View)object).getPaddingEnd();
        int n11 = ((View)object).getPaddingBottom();
        ((View)object).setPadding(n8, n9, n10, n11);
        return object;
    }

    public String getPageName() {
        return "minitv_explore";
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public int getScreenType() {
        return 4;
    }

    public void h1(List object, boolean bl, boolean bl2) {
        int n8;
        int n9;
        Object object2 = (x)this.getMViewBinding();
        int n10 = 1;
        if (object2 != null && (object2 = ((x)object2).c) != null) {
            ((SwipeRefreshLayout)object2).setEnabled(n10 != 0);
        }
        if (bl) {
            object2 = this.E;
            if (object2 != null) {
                ((BiddingListManager)object2).y();
            }
            if (object != null && (object2 = (Subject)CollectionsKt.k0((List)object)) != null) {
                ((Subject)object2).setShowTitle(n10 != 0);
            }
        }
        object2 = object;
        object2 = (Collection)object;
        if (object2 != null && (n9 = object2.isEmpty()) == 0) {
            Object string2;
            int n82;
            Object object3 = this.j;
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null && (n9 = object3.isEmpty()) == n10 || bl) {
                object = (x)this.getMViewBinding();
                if (object != null && (object = ((x)object).c) != null && (n82 = ((SwipeRefreshLayout)object).isRefreshing()) == n10 && (object = (x)this.getMViewBinding()) != null && (object = ((x)object).c) != null) {
                    ((SwipeRefreshLayout)object).setRefreshing(false);
                }
                if ((object = this.getLogViewConfig()) != null) {
                    ((hj.b)object).k(n10 != 0);
                }
                if ((object = this.j) != null) {
                    ((BaseQuickAdapter)object).n1((Collection)object2);
                }
            } else {
                Object object4;
                string2 = this.j;
                if (string2 == null || (string2 = ((BaseQuickAdapter)string2).getData()) == null) {
                    string2 = CollectionsKt.l();
                }
                object = (Iterable)object;
                object2 = new Object();
                object = object.iterator();
                while ((n9 = object.hasNext()) != 0) {
                    object4 = object3 = object.next();
                    object4 = (Subject)object3;
                    boolean bl3 = string2.contains(object4);
                    if (bl3) continue;
                    object2.add(object3);
                }
                n82 = object2.isEmpty();
                if (n82 != 0) {
                    object3 = lg.a.a;
                    object4 = this.i;
                    Intrinsics.g(object4, "TAG");
                    a$a.f((a$a)object3, (String)object4, "updateList \u5168\u90e8\u53bb\u91cd\u4e86", false, 4, null);
                    return;
                }
                object = this.j;
                if (object != null) {
                    ((BaseQuickAdapter)object).q((Collection)object2);
                }
            }
            if (bl2) {
                object = this.j;
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null && (n82 = ((r6.f)object).r()) == n10 && (object = this.j) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    ((r6.f)object).s();
                }
            } else {
                object = this.j;
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    r6.f.u((r6.f)object, false, n10, null);
                }
            }
            if ((n82 = this.J0()) == 0 && (object = this.A) == null) {
                this.B0(false);
                object = this.z;
                if (object != null) {
                    string2 = Boolean.FALSE;
                    object.invoke(string2);
                }
                this.c1(false);
                object = (x)this.getMViewBinding();
                if (object != null && (object = ((x)object).c) != null) {
                    string2 = ((View)object).getLayoutParams();
                    if (string2 != null) {
                        string2 = (ConstraintLayout$b)string2;
                        float f9 = 80.0f;
                        int n11 = a0.a(f9);
                        ((ViewGroup.MarginLayoutParams)string2).setMargins(0, n11, 0, 0);
                        ((View)object).setLayoutParams((ViewGroup.LayoutParams)string2);
                    } else {
                        object = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        throw object;
                    }
                }
            }
            return;
        }
        if (bl) {
            object = this.getLogViewConfig();
            if (object != null) {
                ((hj.b)object).k(n10 != 0);
            }
            if ((object = this.j) != null) {
                ((BaseQuickAdapter)object).n1((Collection)object2);
            }
        }
        if ((object = this.j) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = object.isEmpty()) == n10) {
            if (bl) {
                object = this.getPageName();
                String string2 = "minitv_explore";
                Intrinsics.c(object, string2);
            }
        } else if (bl2) {
            object = this.j;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null && (n8 = ((r6.f)object).r()) == n10 && (object = this.j) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((r6.f)object).s();
            }
        } else {
            object = this.j;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                r6.f.u((r6.f)object, false, n10, null);
            }
        }
        if ((object = (x)this.getMViewBinding()) != null && (object = ((x)object).c) != null && (n8 = ((SwipeRefreshLayout)object).isRefreshing()) == n10 && (object = (x)this.getMViewBinding()) != null && (object = ((x)object).c) != null) {
            ((SwipeRefreshLayout)object).setRefreshing(false);
        }
    }

    public void initListener() {
        Object object;
        Object object2 = this.A;
        if (object2 != null) {
            object2 = (x)this.getMViewBinding();
            if (object2 != null && (object2 = ((x)object2).b) != null) {
                object = this.A;
                Intrinsics.e(object);
                ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object);
            }
        } else {
            object2 = (x)this.getMViewBinding();
            if (object2 != null && (object2 = ((x)object2).b) != null) {
                object = new ShortTVDiscoverFragment$f(this);
                ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object);
            }
        }
        if ((object2 = (x)this.getMViewBinding()) != null && (object2 = ((x)object2).b) != null) {
            object = new j(this);
            ((View)object2).post((Runnable)object);
        }
    }

    public void initViewData() {
        int n8;
        Object object;
        Object object2 = this.getArguments();
        if (object2 != null) {
            object = "tab_id";
            n8 = ((BaseBundle)object2).getInt((String)object);
        } else {
            n8 = 13;
        }
        this.q = n8;
        object2 = (x)this.getMViewBinding();
        if (object2 != null && (object2 = ((x)object2).f) != null) {
            object = ((View)object2).getLayoutParams();
            if (object != null) {
                int n9;
                object = (ConstraintLayout$b)object;
                ((ViewGroup.MarginLayoutParams)object).height = n9 = this.y;
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
            } else {
                object2 = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                throw object2;
            }
        }
        this.L0();
        this.initAd();
    }

    public void initViewModel() {
        Object object = lg.a.a;
        Object object2 = this.i;
        Intrinsics.g(object2, "TAG");
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("initViewModel ");
        ((StringBuilder)object3).append(this);
        object3 = ((StringBuilder)object3).toString();
        int n8 = 4;
        a$a.f((a$a)object, (String)object2, (String)object3, false, n8, null);
        object = new v0(this);
        object2 = ShortTvViewModel.class;
        this.l = object = (ShortTvViewModel)((v0)object).a((Class)object2);
        if (object != null && (object = ((ShortTvViewModel)object).T()) != null) {
            object2 = new h(this);
            object3 = new ShortTVDiscoverFragment$g((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
        }
        if ((object = this.l) != null && (object = ((ShortTvViewModel)object).x()) != null) {
            object2 = new i(this);
            object3 = new ShortTVDiscoverFragment$g((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
        }
        this.showLoading();
        object = this.getContext();
        if (object != null && (object2 = this.l) != null) {
            ((ShortTvViewModel)object2).W((Context)object);
        }
        this.b1();
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingListManager biddingListManager = this.E;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2 && bl) {
            this.D.e();
            Object object = (x)this.getMViewBinding();
            if (object != null) {
                object = ((x)object).b;
            } else {
                bl2 = false;
                object = null;
            }
            this.A0((RecyclerView)object);
        }
        if (bl2 = this.isResumed()) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
    }

    public void onPause() {
        boolean bl;
        boolean bl2;
        super.onPause();
        this.X0();
        this.D.e();
        Object object = (x)this.getMViewBinding();
        if (object != null) {
            object = ((x)object).b;
        } else {
            bl2 = false;
            object = null;
        }
        this.A0((RecyclerView)object);
        object = this.s;
        if (object != null && (object = ((q0)object).b) != null && (bl2 = ((View)object).isAttachedToWindow()) == (bl = true)) {
            a$a a$a = lg.a.a;
            String string2 = this.i;
            Intrinsics.g(string2, "TAG");
            int n8 = 4;
            String string3 = "onPause banner stopTurning";
            a$a.f(a$a, string2, string3, false, n8, null);
            object = this.s;
            if (object != null && (object = ((q0)object).b) != null) {
                ((Banner)object).stopTurning();
            }
        }
    }

    public void onResume() {
        boolean bl;
        boolean bl2;
        long l8;
        super.onResume();
        this.w = l8 = System.currentTimeMillis();
        Object object = this.s;
        if (object != null && (object = ((q0)object).b) != null && (bl2 = ((View)object).isAttachedToWindow()) == (bl = true)) {
            a$a a$a = lg.a.a;
            String string2 = this.i;
            Intrinsics.g(string2, "TAG");
            int n8 = 4;
            String string3 = "onResume banner startTurning";
            a$a.f(a$a, string2, string3, false, n8, null);
            object = this.s;
            if (object != null && (object = ((q0)object).b) != null) {
                ((Banner)object).startTurning();
            }
        }
    }

    public void onStart() {
        super.onStart();
        boolean bl = this.isVisible();
        if (!bl) {
            return;
        }
        bl = this.o;
        if (bl) {
            bl = false;
            this.o = false;
        }
    }

    public void retryLoadData() {
        int n8;
        Object object = this.j;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = object.size()) == 0) {
            this.showLoading();
            this.b1();
        } else {
            LoadMoreStatus loadMoreStatus;
            LoadMoreStatus loadMoreStatus2;
            object = this.j;
            if (object != null && (loadMoreStatus2 = ((BaseQuickAdapter)object).h0().i()) == (loadMoreStatus = LoadMoreStatus.Fail)) {
                object = ((BaseQuickAdapter)object).h0();
                ((r6.f)object).w();
            }
        }
    }
}

