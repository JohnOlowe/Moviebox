/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.fragment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.base.fragment.LazyFragment;
import com.transsion.shorttv_pugc.base.fragment.a;
import com.transsion.shorttv_pugc.base.fragment.b;
import com.transsion.shorttv_pugc.base.widget.StateView;
import com.transsion.shorttv_pugc.base.widget.f;
import kotlin.jvm.internal.Intrinsics;
import kt.b$a;
import nh.m;

public abstract class BaseListFragment
extends LazyFragment {
    private BaseQuickAdapter m;

    public static /* synthetic */ void B0(BaseListFragment object, View view, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                view = ((BaseListFragment)object).l0();
            }
            ((BaseListFragment)object).A0(view);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setRvEmptyLayout");
        throw object;
    }

    public static /* synthetic */ void g0(BaseListFragment baseListFragment) {
        BaseListFragment.o0(baseListFragment);
    }

    public static /* synthetic */ void h0(BaseListFragment baseListFragment) {
        BaseListFragment.p0(baseListFragment);
    }

    private static final void o0(BaseListFragment baseListFragment) {
        boolean bl = baseListFragment.s0();
        if (bl) {
            baseListFragment.z0(false);
            kt.b.a.e("loading, please try again later ...");
            return;
        }
        baseListFragment.y0();
    }

    private static final void p0(BaseListFragment baseListFragment) {
        boolean bl = baseListFragment.t0();
        if (bl) {
            kt.b.a.e("being refreshed, please try again later ...");
            baseListFragment.x0();
            return;
        }
        baseListFragment.loadMore();
    }

    public static /* synthetic */ void w0(BaseListFragment object, boolean bl, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                bl = false;
            }
            ((BaseListFragment)object).v0(bl);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadMoreEnd");
        throw object;
    }

    public final void A0(View view) {
        Intrinsics.h(view, "emptyView");
        BaseQuickAdapter baseQuickAdapter = this.m;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.Y0(view);
        }
    }

    public void C0() {
        boolean bl;
        String string2;
        int n8;
        Object object = null;
        this.z0(false);
        this.x0();
        boolean n9 = this.isEmpty();
        if (n9) {
            int n10 = 1;
            n8 = 0;
            string2 = null;
            BaseListFragment.B0(this, null, n10, null);
        }
        if (!(bl = ((m)(object = nh.m.a)).e())) {
            object = kt.b.a;
            n8 = R$string.short_tv_no_network_toast;
            string2 = this.getString(n8);
            ((b$a)object).e(string2);
        }
    }

    public abstract BaseQuickAdapter i0();

    public void initListener() {
        Object object;
        Object object2 = (ms.b)this.getMViewBinding();
        if (object2 != null && (object2 = ((ms.b)object2).d) != null) {
            object = new a(this);
            ((SwipeRefreshLayout)object2).setOnRefreshListener((SwipeRefreshLayout$j)object);
        }
        if ((object2 = this.m) != null) {
            object2 = ((BaseQuickAdapter)object2).h0();
            object = new b(this);
            ((r6.f)object2).D((p6.f)object);
        }
    }

    public void initViewData() {
        Object object = (ms.b)this.getMViewBinding();
        if (object != null) {
            String string2 = this.m0();
            int n8 = string2.length();
            String string3 = "tvTitle";
            String string4 = "ivBack";
            if (n8 > 0) {
                View view = ((ms.b)object).c;
                Intrinsics.g(view, string4);
                ct.b.d(view);
                view = ((ms.b)object).f;
                Intrinsics.g(view, string3);
                ct.b.d(view);
            } else {
                View view = ((ms.b)object).c;
                Intrinsics.g(view, string4);
                ct.b.b(view);
                view = ((ms.b)object).f;
                Intrinsics.g(view, string3);
                ct.b.b(view);
            }
            object = ((ms.b)object).f;
            ((TextView)object).setText(string2);
        }
        this.q0();
    }

    public final boolean isEmpty() {
        boolean bl;
        boolean bl2;
        Object object = this.m;
        boolean bl3 = false;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = object.isEmpty()) == (bl = true)) {
            bl3 = bl;
        }
        return bl3;
    }

    public RecyclerView$m j0() {
        Context context = this.requireContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        return linearLayoutManager;
    }

    public final BaseQuickAdapter k0() {
        return this.m;
    }

    public View l0() {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        String string2 = this.getEmptyDescText();
        object = stateView;
        stateView.showData(2, 1, false, "", string2);
        return stateView;
    }

    public abstract void loadMore();

    public abstract String m0();

    public ms.b n0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = ms.b.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void q0() {
        Object object = (ms.b)this.getMViewBinding();
        if (object != null && (object = ((ms.b)object).e) != null) {
            Object object2 = this.j0();
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            this.m = object2 = this.i0();
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            boolean bl = this.r0();
            if (bl) {
                Object object3 = this.m;
                object3 = object3 != null ? ((BaseQuickAdapter)object3).h0() : null;
                object2 = new f((r6.f)object3);
                ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
            }
        }
    }

    public boolean r0() {
        return true;
    }

    public final boolean s0() {
        boolean bl;
        Object object = this.m;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            bl = ((r6.f)object).r();
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public final boolean t0() {
        boolean bl;
        Object object = (ms.b)this.getMViewBinding();
        if (object != null && (object = ((ms.b)object).d) != null) {
            bl = ((SwipeRefreshLayout)object).isRefreshing();
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public final void u0() {
        Object object = this.m;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).s();
        }
    }

    public final void v0(boolean bl) {
        Object object = this.m;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).t(bl);
        }
    }

    public final void x0() {
        Object object = this.m;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).v();
        }
    }

    public abstract void y0();

    public final void z0(boolean bl) {
        Object object = (ms.b)this.getMViewBinding();
        if (object != null && (object = ((ms.b)object).d) != null) {
            ((SwipeRefreshLayout)object).setRefreshing(bl);
        }
    }
}

