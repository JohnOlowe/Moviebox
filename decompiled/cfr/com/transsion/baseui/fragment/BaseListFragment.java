/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.fragment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.StateView;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.R$layout;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.baseui.fragment.b;
import com.transsion.baseui.fragment.c;
import fk.a;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import p6.f;
import uh.b$a;

public abstract class BaseListFragment
extends LazyFragment {
    private BaseQuickAdapter a;

    public static /* synthetic */ void D0(BaseListFragment object, boolean bl, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                bl = false;
            }
            ((BaseListFragment)object).C0(bl);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadMoreEnd");
        throw object;
    }

    public static /* synthetic */ void K0(BaseListFragment object, View view, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                view = ((BaseListFragment)object).q0();
            }
            ((BaseListFragment)object).J0(view);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setRvEmptyLayout");
        throw object;
    }

    public static /* synthetic */ void M0(BaseListFragment object, View view, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                view = ((BaseListFragment)object).r0();
            }
            ((BaseListFragment)object).L0(view);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setRvLoadingLayout");
        throw object;
    }

    public static /* synthetic */ void k0(BaseListFragment baseListFragment) {
        BaseListFragment.w0(baseListFragment);
    }

    public static /* synthetic */ void l0(BaseListFragment baseListFragment) {
        BaseListFragment.v0(baseListFragment);
    }

    private static final void v0(BaseListFragment baseListFragment) {
        boolean bl = baseListFragment.z0();
        if (bl) {
            baseListFragment.I0(false);
            uh.b.a.e("loading, please try again later ...");
            return;
        }
        baseListFragment.G0();
    }

    private static final void w0(BaseListFragment baseListFragment) {
        boolean bl = baseListFragment.A0();
        if (bl) {
            uh.b.a.e("being refreshed, please try again later ...");
            baseListFragment.E0();
            return;
        }
        baseListFragment.loadMore();
    }

    public final boolean A0() {
        boolean bl;
        Object object = (bk.b)this.getMViewBinding();
        if (object != null && (object = ((bk.b)object).c) != null) {
            bl = ((SwipeRefreshLayout)object).isRefreshing();
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public final void B0() {
        Object object = this.a;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).s();
        }
    }

    public final void C0(boolean bl) {
        Object object = this.a;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).t(bl);
        }
    }

    public final void E0() {
        Object object = this.a;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).v();
        }
    }

    public final void F0() {
        Object object = this.a;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).w();
        }
    }

    public abstract void G0();

    public final void H0(BaseQuickAdapter baseQuickAdapter) {
        this.a = baseQuickAdapter;
    }

    public final void I0(boolean bl) {
        Object object = (bk.b)this.getMViewBinding();
        if (object != null && (object = ((bk.b)object).c) != null) {
            ((SwipeRefreshLayout)object).setRefreshing(bl);
        }
    }

    public final void J0(View view) {
        Intrinsics.h(view, "emptyView");
        BaseQuickAdapter baseQuickAdapter = this.a;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.Y0(view);
        }
    }

    public final void L0(View view) {
        Intrinsics.h(view, "loadingView");
        BaseQuickAdapter baseQuickAdapter = this.a;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.Y0(view);
        }
    }

    public void N0() {
        boolean bl;
        String string2;
        int n8;
        Object object = null;
        this.I0(false);
        this.E0();
        boolean n9 = this.isEmpty();
        if (n9) {
            int n10 = 1;
            n8 = 0;
            string2 = null;
            BaseListFragment.K0(this, null, n10, null);
        }
        if (!(bl = ((m)(object = m.a)).e())) {
            object = uh.b.a;
            n8 = R$string.no_network_toast;
            string2 = this.getString(n8);
            ((b$a)object).e(string2);
        }
    }

    public void initListener() {
        Object object;
        Object object2 = (bk.b)this.getMViewBinding();
        if (object2 != null && (object2 = ((bk.b)object2).c) != null) {
            object = new b(this);
            ((SwipeRefreshLayout)object2).setOnRefreshListener((SwipeRefreshLayout$j)object);
        }
        if ((object2 = this.a) != null) {
            object2 = ((BaseQuickAdapter)object2).h0();
            object = new c(this);
            ((r6.f)object2).D((f)object);
        }
    }

    public void initViewData() {
        Object object = (bk.b)this.getMViewBinding();
        if (object != null && (object = ((bk.b)object).e) != null) {
            String string2 = this.s0();
            ((TitleLayout)object).setTitleText(string2);
        }
        this.x0();
    }

    public final boolean isEmpty() {
        boolean bl;
        boolean bl2;
        Object object = this.a;
        boolean bl3 = false;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = object.isEmpty()) == (bl = true)) {
            bl3 = bl;
        }
        return bl3;
    }

    public abstract void loadMore();

    public abstract BaseQuickAdapter m0();

    public final void n0() {
        Object object = (bk.b)this.getMViewBinding();
        if (object != null && (object = ((bk.b)object).c) != null) {
            ((SwipeRefreshLayout)object).setEnabled(false);
        }
    }

    public RecyclerView$m o0() {
        Context context = this.requireContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        return linearLayoutManager;
    }

    public final BaseQuickAdapter p0() {
        return this.a;
    }

    public View q0() {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        String string2 = this.getEmptyDescText();
        object = stateView;
        stateView.showData(2, 1, false, "", string2);
        return stateView;
    }

    public View r0() {
        Object object = LayoutInflater.from(this.requireContext());
        int n8 = R$layout.default_rv_loading_layout;
        object = ((LayoutInflater)object).inflate(n8, null);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public abstract String s0();

    public bk.b t0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = bk.b.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final void u0() {
        Object object = (bk.b)this.getMViewBinding();
        if (object != null && (object = ((bk.b)object).e) != null) {
            int n8 = 8;
            ((View)object).setVisibility(n8);
        }
    }

    public void x0() {
        Object object = (bk.b)this.getMViewBinding();
        if (object != null && (object = ((bk.b)object).d) != null) {
            Object object2 = this.o0();
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            this.a = object2 = this.m0();
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            boolean bl = this.y0();
            if (bl) {
                Object object3 = this.a;
                object3 = object3 != null ? ((BaseQuickAdapter)object3).h0() : null;
                object2 = new a((r6.f)object3);
                ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
            }
        }
    }

    public boolean y0() {
        return true;
    }

    public final boolean z0() {
        boolean bl;
        Object object = this.a;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            bl = ((r6.f)object).r();
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }
}

