package com.transsion.shorttv_pugc.base.fragment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.base.widget.StateView;
import com.transsion.shorttv_pugc.base.widget.TnTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.b;
import nh.m;
import r6.f;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u0017\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u0013J\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010\u0013J\r\u0010 \u001a\u00020\n¢\u0006\u0004\b \u0010\u0005J\r\u0010!\u001a\u00020\n¢\u0006\u0004\b!\u0010\u0005J\u0017\u0010#\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020\u0011¢\u0006\u0004\b#\u0010\u001eJ\r\u0010$\u001a\u00020\u0011¢\u0006\u0004\b$\u0010\u0013J\u000f\u0010&\u001a\u00020%H&¢\u0006\u0004\b&\u0010'J\u001d\u0010*\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020)\u0018\u00010(H&¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\nH&¢\u0006\u0004\b,\u0010\u0005J\u000f\u0010-\u001a\u00020\nH&¢\u0006\u0004\b-\u0010\u0005R0\u00103\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020)\u0018\u00010(8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u0010+\"\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/transsion/shorttv_pugc/base/fragment/BaseListFragment;", "T", "Lcom/transsion/shorttv_pugc/base/fragment/LazyFragment;", "Lms/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "n0", "(Landroid/view/LayoutInflater;)Lms/b;", "", "initViewData", "initListener", "Landroidx/recyclerview/widget/RecyclerView$m;", "j0", "()Landroidx/recyclerview/widget/RecyclerView$m;", "q0", "", "r0", "()Z", "Landroid/view/View;", "l0", "()Landroid/view/View;", "C0", "emptyView", "A0", "(Landroid/view/View;)V", "t0", "isRefresh", "z0", "(Z)V", "s0", "x0", "u0", "gone", "v0", "isEmpty", "", "m0", "()Ljava/lang/String;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "i0", "()Lcom/chad/library/adapter/base/BaseQuickAdapter;", "y0", "loadMore", "m", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "k0", "setMBaseAdapter", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;)V", "mBaseAdapter", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class BaseListFragment<T> extends LazyFragment<b> {

    /* renamed from: m  reason: collision with root package name */
    private BaseQuickAdapter f65954m;

    public static /* synthetic */ void B0(BaseListFragment baseListFragment, View view, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                view = baseListFragment.l0();
            }
            baseListFragment.A0(view);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setRvEmptyLayout");
    }

    /* access modifiers changed from: private */
    public static final void o0(BaseListFragment baseListFragment) {
        if (baseListFragment.s0()) {
            baseListFragment.z0(false);
            kt.b.f75609a.e("loading, please try again later ...");
            return;
        }
        baseListFragment.y0();
    }

    /* access modifiers changed from: private */
    public static final void p0(BaseListFragment baseListFragment) {
        if (baseListFragment.t0()) {
            kt.b.f75609a.e("being refreshed, please try again later ...");
            baseListFragment.x0();
            return;
        }
        baseListFragment.loadMore();
    }

    public static /* synthetic */ void w0(BaseListFragment baseListFragment, boolean z10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                z10 = false;
            }
            baseListFragment.v0(z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadMoreEnd");
    }

    public final void A0(View view) {
        Intrinsics.h(view, "emptyView");
        BaseQuickAdapter baseQuickAdapter = this.f65954m;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.Y0(view);
        }
    }

    public void C0() {
        z0(false);
        x0();
        if (isEmpty()) {
            B0(this, (View) null, 1, (Object) null);
        }
        if (!m.f34545a.e()) {
            kt.b.f75609a.e(getString(R$string.short_tv_no_network_toast));
        }
    }

    public abstract BaseQuickAdapter i0();

    public void initListener() {
        SwipeRefreshLayout swipeRefreshLayout;
        b bVar = (b) getMViewBinding();
        if (!(bVar == null || (swipeRefreshLayout = bVar.f75710d) == null)) {
            swipeRefreshLayout.setOnRefreshListener(new a(this));
        }
        BaseQuickAdapter baseQuickAdapter = this.f65954m;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.h0().D(new b(this));
        }
    }

    public void initViewData() {
        b bVar = (b) getMViewBinding();
        if (bVar != null) {
            String m02 = m0();
            if (m02.length() > 0) {
                AppCompatImageView appCompatImageView = bVar.f75709c;
                Intrinsics.g(appCompatImageView, "ivBack");
                ct.b.d(appCompatImageView);
                TnTextView tnTextView = bVar.f75712f;
                Intrinsics.g(tnTextView, "tvTitle");
                ct.b.d(tnTextView);
            } else {
                AppCompatImageView appCompatImageView2 = bVar.f75709c;
                Intrinsics.g(appCompatImageView2, "ivBack");
                ct.b.b(appCompatImageView2);
                TnTextView tnTextView2 = bVar.f75712f;
                Intrinsics.g(tnTextView2, "tvTitle");
                ct.b.b(tnTextView2);
            }
            bVar.f75712f.setText(m02);
        }
        q0();
    }

    public final boolean isEmpty() {
        List<Object> data;
        BaseQuickAdapter baseQuickAdapter = this.f65954m;
        if (baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null || !data.isEmpty()) {
            return false;
        }
        return true;
    }

    public RecyclerView.m j0() {
        return new LinearLayoutManager(requireContext());
    }

    public final BaseQuickAdapter k0() {
        return this.f65954m;
    }

    public View l0() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        StateView stateView = new StateView(requireContext);
        stateView.showData(2, 1, false, "", getEmptyDescText());
        return stateView;
    }

    public abstract void loadMore();

    public abstract String m0();

    /* renamed from: n0 */
    public b getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        b c11 = b.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void q0() {
        RecyclerView recyclerView;
        f fVar;
        b bVar = (b) getMViewBinding();
        if (bVar != null && (recyclerView = bVar.f75711e) != null) {
            recyclerView.setLayoutManager(j0());
            BaseQuickAdapter i02 = i0();
            this.f65954m = i02;
            recyclerView.setAdapter(i02);
            if (r0()) {
                BaseQuickAdapter baseQuickAdapter = this.f65954m;
                if (baseQuickAdapter != null) {
                    fVar = baseQuickAdapter.h0();
                } else {
                    fVar = null;
                }
                recyclerView.addOnScrollListener(new com.transsion.shorttv_pugc.base.widget.f(fVar));
            }
        }
    }

    public boolean r0() {
        return true;
    }

    public final boolean s0() {
        f h02;
        BaseQuickAdapter baseQuickAdapter = this.f65954m;
        if (baseQuickAdapter == null || (h02 = baseQuickAdapter.h0()) == null) {
            return false;
        }
        return h02.r();
    }

    public final boolean t0() {
        SwipeRefreshLayout swipeRefreshLayout;
        b bVar = (b) getMViewBinding();
        if (bVar == null || (swipeRefreshLayout = bVar.f75710d) == null) {
            return false;
        }
        return swipeRefreshLayout.isRefreshing();
    }

    public final void u0() {
        f h02;
        BaseQuickAdapter baseQuickAdapter = this.f65954m;
        if (baseQuickAdapter != null && (h02 = baseQuickAdapter.h0()) != null) {
            h02.s();
        }
    }

    public final void v0(boolean z10) {
        f h02;
        BaseQuickAdapter baseQuickAdapter = this.f65954m;
        if (baseQuickAdapter != null && (h02 = baseQuickAdapter.h0()) != null) {
            h02.t(z10);
        }
    }

    public final void x0() {
        f h02;
        BaseQuickAdapter baseQuickAdapter = this.f65954m;
        if (baseQuickAdapter != null && (h02 = baseQuickAdapter.h0()) != null) {
            h02.v();
        }
    }

    public abstract void y0();

    public final void z0(boolean z10) {
        SwipeRefreshLayout swipeRefreshLayout;
        b bVar = (b) getMViewBinding();
        if (bVar != null && (swipeRefreshLayout = bVar.f75710d) != null) {
            swipeRefreshLayout.setRefreshing(z10);
        }
    }
}
