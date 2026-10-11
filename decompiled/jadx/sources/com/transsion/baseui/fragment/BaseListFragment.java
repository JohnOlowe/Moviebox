package com.transsion.baseui.fragment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import bk.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.StateView;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.R$layout;
import fk.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import r6.f;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0005J\u0017\u0010\u001b\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u001cJ\r\u0010\u001f\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010\u0013J\u0015\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u0011¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\n¢\u0006\u0004\b#\u0010\u0005J\r\u0010$\u001a\u00020\u0011¢\u0006\u0004\b$\u0010\u0013J\r\u0010%\u001a\u00020\n¢\u0006\u0004\b%\u0010\u0005J\r\u0010&\u001a\u00020\n¢\u0006\u0004\b&\u0010\u0005J\u0017\u0010(\u001a\u00020\n2\b\b\u0002\u0010'\u001a\u00020\u0011¢\u0006\u0004\b(\u0010\"J\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010\u0005J\r\u0010*\u001a\u00020\u0011¢\u0006\u0004\b*\u0010\u0013J\u000f\u0010,\u001a\u00020+H&¢\u0006\u0004\b,\u0010-J\u001d\u00100\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020/\u0018\u00010.H&¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\nH&¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\nH&¢\u0006\u0004\b3\u0010\u0005R0\u00109\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020/\u0018\u00010.8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00101\"\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/transsion/baseui/fragment/BaseListFragment;", "T", "Lcom/transsion/baseui/fragment/LazyFragment;", "Lbk/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "t0", "(Landroid/view/LayoutInflater;)Lbk/b;", "", "initViewData", "initListener", "Landroidx/recyclerview/widget/RecyclerView$m;", "o0", "()Landroidx/recyclerview/widget/RecyclerView$m;", "x0", "", "y0", "()Z", "Landroid/view/View;", "q0", "()Landroid/view/View;", "r0", "N0", "u0", "emptyView", "J0", "(Landroid/view/View;)V", "loadingView", "L0", "A0", "isRefresh", "I0", "(Z)V", "n0", "z0", "E0", "B0", "gone", "C0", "F0", "isEmpty", "", "s0", "()Ljava/lang/String;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "m0", "()Lcom/chad/library/adapter/base/BaseQuickAdapter;", "G0", "loadMore", "a", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "p0", "H0", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;)V", "mBaseAdapter", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class BaseListFragment<T> extends LazyFragment<b> {

    /* renamed from: a  reason: collision with root package name */
    private BaseQuickAdapter f52639a;

    public static /* synthetic */ void D0(BaseListFragment baseListFragment, boolean z10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                z10 = false;
            }
            baseListFragment.C0(z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadMoreEnd");
    }

    public static /* synthetic */ void K0(BaseListFragment baseListFragment, View view, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                view = baseListFragment.q0();
            }
            baseListFragment.J0(view);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setRvEmptyLayout");
    }

    public static /* synthetic */ void M0(BaseListFragment baseListFragment, View view, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                view = baseListFragment.r0();
            }
            baseListFragment.L0(view);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setRvLoadingLayout");
    }

    /* access modifiers changed from: private */
    public static final void v0(BaseListFragment baseListFragment) {
        if (baseListFragment.z0()) {
            baseListFragment.I0(false);
            uh.b.f35468a.e("loading, please try again later ...");
            return;
        }
        baseListFragment.G0();
    }

    /* access modifiers changed from: private */
    public static final void w0(BaseListFragment baseListFragment) {
        if (baseListFragment.A0()) {
            uh.b.f35468a.e("being refreshed, please try again later ...");
            baseListFragment.E0();
            return;
        }
        baseListFragment.loadMore();
    }

    public final boolean A0() {
        SwipeRefreshLayout swipeRefreshLayout;
        b bVar = (b) getMViewBinding();
        if (bVar == null || (swipeRefreshLayout = bVar.f50316c) == null) {
            return false;
        }
        return swipeRefreshLayout.isRefreshing();
    }

    public final void B0() {
        f h02;
        BaseQuickAdapter baseQuickAdapter = this.f52639a;
        if (baseQuickAdapter != null && (h02 = baseQuickAdapter.h0()) != null) {
            h02.s();
        }
    }

    public final void C0(boolean z10) {
        f h02;
        BaseQuickAdapter baseQuickAdapter = this.f52639a;
        if (baseQuickAdapter != null && (h02 = baseQuickAdapter.h0()) != null) {
            h02.t(z10);
        }
    }

    public final void E0() {
        f h02;
        BaseQuickAdapter baseQuickAdapter = this.f52639a;
        if (baseQuickAdapter != null && (h02 = baseQuickAdapter.h0()) != null) {
            h02.v();
        }
    }

    public final void F0() {
        f h02;
        BaseQuickAdapter baseQuickAdapter = this.f52639a;
        if (baseQuickAdapter != null && (h02 = baseQuickAdapter.h0()) != null) {
            h02.w();
        }
    }

    public abstract void G0();

    public final void H0(BaseQuickAdapter baseQuickAdapter) {
        this.f52639a = baseQuickAdapter;
    }

    public final void I0(boolean z10) {
        SwipeRefreshLayout swipeRefreshLayout;
        b bVar = (b) getMViewBinding();
        if (bVar != null && (swipeRefreshLayout = bVar.f50316c) != null) {
            swipeRefreshLayout.setRefreshing(z10);
        }
    }

    public final void J0(View view) {
        Intrinsics.h(view, "emptyView");
        BaseQuickAdapter baseQuickAdapter = this.f52639a;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.Y0(view);
        }
    }

    public final void L0(View view) {
        Intrinsics.h(view, "loadingView");
        BaseQuickAdapter baseQuickAdapter = this.f52639a;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.Y0(view);
        }
    }

    public void N0() {
        I0(false);
        E0();
        if (isEmpty()) {
            K0(this, (View) null, 1, (Object) null);
        }
        if (!m.f34545a.e()) {
            uh.b.f35468a.e(getString(R$string.no_network_toast));
        }
    }

    public void initListener() {
        SwipeRefreshLayout swipeRefreshLayout;
        b bVar = (b) getMViewBinding();
        if (!(bVar == null || (swipeRefreshLayout = bVar.f50316c) == null)) {
            swipeRefreshLayout.setOnRefreshListener(new b(this));
        }
        BaseQuickAdapter baseQuickAdapter = this.f52639a;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.h0().D(new c(this));
        }
    }

    public void initViewData() {
        TitleLayout titleLayout;
        b bVar = (b) getMViewBinding();
        if (!(bVar == null || (titleLayout = bVar.f50318e) == null)) {
            titleLayout.setTitleText(s0());
        }
        x0();
    }

    public final boolean isEmpty() {
        List<Object> data;
        BaseQuickAdapter baseQuickAdapter = this.f52639a;
        if (baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null || !data.isEmpty()) {
            return false;
        }
        return true;
    }

    public abstract void loadMore();

    public abstract BaseQuickAdapter m0();

    public final void n0() {
        SwipeRefreshLayout swipeRefreshLayout;
        b bVar = (b) getMViewBinding();
        if (bVar != null && (swipeRefreshLayout = bVar.f50316c) != null) {
            swipeRefreshLayout.setEnabled(false);
        }
    }

    public RecyclerView.m o0() {
        return new LinearLayoutManager(requireContext());
    }

    public final BaseQuickAdapter p0() {
        return this.f52639a;
    }

    public View q0() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        StateView stateView = new StateView(requireContext);
        stateView.showData(2, 1, false, "", getEmptyDescText());
        return stateView;
    }

    public View r0() {
        View inflate = LayoutInflater.from(requireContext()).inflate(R$layout.default_rv_loading_layout, (ViewGroup) null);
        Intrinsics.g(inflate, "inflate(...)");
        return inflate;
    }

    public abstract String s0();

    /* renamed from: t0 */
    public b getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        b c11 = b.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void u0() {
        TitleLayout titleLayout;
        b bVar = (b) getMViewBinding();
        if (bVar != null && (titleLayout = bVar.f50318e) != null) {
            titleLayout.setVisibility(8);
        }
    }

    public void x0() {
        RecyclerView recyclerView;
        f fVar;
        b bVar = (b) getMViewBinding();
        if (bVar != null && (recyclerView = bVar.f50317d) != null) {
            recyclerView.setLayoutManager(o0());
            BaseQuickAdapter m02 = m0();
            this.f52639a = m02;
            recyclerView.setAdapter(m02);
            if (y0()) {
                BaseQuickAdapter baseQuickAdapter = this.f52639a;
                if (baseQuickAdapter != null) {
                    fVar = baseQuickAdapter.h0();
                } else {
                    fVar = null;
                }
                recyclerView.addOnScrollListener(new a(fVar));
            }
        }
    }

    public boolean y0() {
        return true;
    }

    public final boolean z0() {
        f h02;
        BaseQuickAdapter baseQuickAdapter = this.f52639a;
        if (baseQuickAdapter == null || (h02 = baseQuickAdapter.h0()) == null) {
            return false;
        }
        return h02.r();
    }
}
