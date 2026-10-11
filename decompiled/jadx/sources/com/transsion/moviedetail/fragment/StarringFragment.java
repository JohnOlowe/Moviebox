package com.transsion.moviedetail.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import bg.c;
import cn.n;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetail.activity.MovieDetailActivity;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0004R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/transsion/moviedetail/fragment/StarringFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lcn/n;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "d0", "(Landroid/view/LayoutInflater;)Lcn/n;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "a", "Lkotlin/Lazy;", "c0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class StarringFragment extends BaseFragment<n> {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f55979a = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new StarringFragment$special$$inlined$activityViewModels$default$1(this), new StarringFragment$special$$inlined$activityViewModels$default$2(this));

    /* compiled from: source */
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ StarringFragment f55980a;

        a(StarringFragment starringFragment) {
            this.f55980a = starringFragment;
        }

        public void onGlobalLayout() {
            RecyclerView recyclerView;
            ViewParent parent;
            RecyclerView recyclerView2;
            ViewTreeObserver viewTreeObserver;
            n nVar = (n) this.f55980a.getMViewBinding();
            if (!(nVar == null || (recyclerView2 = nVar.f50842b) == null || (viewTreeObserver = recyclerView2.getViewTreeObserver()) == null)) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            n nVar2 = (n) this.f55980a.getMViewBinding();
            if (nVar2 != null && (recyclerView = nVar2.f50842b) != null && (parent = recyclerView.getParent()) != null) {
                parent.requestLayout();
            }
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f55981a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f55981a = function1;
        }

        public final Function a() {
            return this.f55981a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f55981a.invoke(obj);
        }
    }

    private final MovieDetailViewModel c0() {
        return (MovieDetailViewModel) this.f55979a.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit e0(Fragment fragment, StarringFragment starringFragment, Pair pair) {
        List<Staff> list;
        RecyclerView recyclerView;
        ViewTreeObserver viewTreeObserver;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        AppCompatTextView appCompatTextView;
        Subject subject;
        MovieDetailActivity.a aVar = MovieDetailActivity.f55825t;
        aVar.a("movie_detail get movie detail data --> it = " + fragment);
        if (pair == null || (subject = (Subject) pair.getSecond()) == null) {
            list = null;
        } else {
            list = subject.getStaffList();
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return Unit.f74408a;
        }
        n nVar = (n) starringFragment.getMViewBinding();
        if (!(nVar == null || (appCompatTextView = nVar.f50843c) == null)) {
            int size = list.size();
            appCompatTextView.setText("(" + size + ")");
        }
        n nVar2 = (n) starringFragment.getMViewBinding();
        if (!(nVar2 == null || (recyclerView4 = nVar2.f50842b) == null)) {
            recyclerView4.setLayoutManager(new NpaGridLayoutManager(starringFragment.getContext(), 4));
        }
        n nVar3 = (n) starringFragment.getMViewBinding();
        if (!(nVar3 == null || (recyclerView3 = nVar3.f50842b) == null)) {
            recyclerView3.addItemDecoration(new ig.b(a0.a(4.0f), a0.a(4.0f), a0.a(12.0f), a0.a(12.0f)));
        }
        com.transsion.moviedetail.adapter.a aVar2 = new com.transsion.moviedetail.adapter.a(list);
        aVar2.w1(new m1());
        n nVar4 = (n) starringFragment.getMViewBinding();
        if (!(nVar4 == null || (recyclerView2 = nVar4.f50842b) == null)) {
            recyclerView2.setAdapter(aVar2);
        }
        n nVar5 = (n) starringFragment.getMViewBinding();
        if (!(nVar5 == null || (recyclerView = nVar5.f50842b) == null || (viewTreeObserver = recyclerView.getViewTreeObserver()) == null)) {
            viewTreeObserver.addOnGlobalLayoutListener(new a(starringFragment));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void f0(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "v");
        Navigator c11 = TheRouter.c("/movie/staff");
        Object item = baseQuickAdapter.getItem(i11);
        Intrinsics.f(item, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.Staff");
        Navigator.x(c11.J("staff", (Staff) item), view.getContext(), (c) null, 2, (Object) null);
    }

    /* renamed from: d0 */
    public n getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        n c11 = n.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
    }

    public void lazyLoadData() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            c0().F().j(this, new b(new l1(parentFragment, this)));
        }
    }
}
