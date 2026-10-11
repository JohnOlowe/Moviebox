package com.transsion.postdetail.comment.ui;

import android.os.Bundle;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baseui.R$string;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.moviedetailapi.bean.CommentBean;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;
import r6.f;

@SourceDebugExtension
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\tJ\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/transsion/postdetail/comment/ui/CommentListFragment;", "Lcom/transsion/baseui/fragment/BaseListFragment;", "Lcom/transsion/moviedetailapi/bean/CommentBean;", "<init>", "()V", "", "R0", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "Lcom/transsion/postdetail/comment/ui/a;", "P0", "()Lcom/transsion/postdetail/comment/ui/a;", "G0", "s0", "loadMore", "retryLoadData", "lazyLoadData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsion/postdetail/comment/ui/CommentListViewModel;", "b", "Lkotlin/Lazy;", "Q0", "()Lcom/transsion/postdetail/comment/ui/CommentListViewModel;", "mViewModel", "c", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CommentListFragment extends BaseListFragment<CommentBean> {

    /* renamed from: c  reason: collision with root package name */
    public static final a f57672c = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f57673b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ CommentListFragment b(a aVar, boolean z10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z10 = false;
            }
            return aVar.a(z10);
        }

        public final CommentListFragment a(boolean z10) {
            CommentListFragment commentListFragment = new CommentListFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("arg_embed_in_parent", z10);
            commentListFragment.setArguments(bundle);
            return commentListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f57674a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f57674a = function1;
        }

        public final Function a() {
            return this.f57674a;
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
            this.f57674a.invoke(obj);
        }
    }

    public CommentListFragment() {
        CommentListFragment$special$$inlined$viewModels$default$1 commentListFragment$special$$inlined$viewModels$default$1 = new CommentListFragment$special$$inlined$viewModels$default$1(this);
        this.f57673b = FragmentViewModelLazyKt.a(this, Reflection.b(CommentListViewModel.class), new CommentListFragment$special$$inlined$viewModels$default$2(commentListFragment$special$$inlined$viewModels$default$1), new CommentListFragment$special$$inlined$viewModels$default$3(commentListFragment$special$$inlined$viewModels$default$1, this));
    }

    private final CommentListViewModel Q0() {
        return (CommentListViewModel) this.f57673b.getValue();
    }

    private final void R0() {
        Q0().m().j(this, new b(new b(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit S0(CommentListFragment commentListFragment, List list) {
        f h02;
        List<Object> data;
        BaseQuickAdapter p02;
        commentListFragment.showContentView();
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            BaseQuickAdapter p03 = commentListFragment.p0();
            if (!(p03 == null || (data = p03.getData()) == null || !data.isEmpty() || (p02 = commentListFragment.p0()) == null)) {
                p02.Y0(commentListFragment.getEmptyView(false));
            }
        } else {
            hj.b logViewConfig = commentListFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            BaseQuickAdapter p04 = commentListFragment.p0();
            if (p04 != null) {
                p04.n1(collection);
            }
        }
        commentListFragment.I0(false);
        BaseQuickAdapter p05 = commentListFragment.p0();
        if (!(p05 == null || (h02 = p05.h0()) == null || !h02.r())) {
            commentListFragment.B0();
        }
        if (!commentListFragment.Q0().n()) {
            commentListFragment.C0(false);
        }
        return Unit.f74408a;
    }

    public void G0() {
        Q0().k(true);
    }

    /* renamed from: P0 */
    public a m0() {
        return new a();
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        super.initViewData();
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("arg_embed_in_parent")) {
            u0();
        }
        I0(true);
    }

    public void initViewModel() {
        R0();
    }

    public void lazyLoadData() {
        if (m.f34545a.e()) {
            I0(false);
            BaseQuickAdapter p02 = p0();
            if (p02 != null && p02.getItemCount() == 0) {
                showLoadingView();
            }
            Q0().k(false);
            return;
        }
        BaseQuickAdapter p03 = p0();
        if (p03 != null) {
            p03.Y0(getLocalNoNetworkView(false));
        }
    }

    public void loadMore() {
        Q0().k(false);
    }

    public hj.b newLogViewConfig() {
        return new hj.b("comments", false, 2, (DefaultConstructorMarker) null);
    }

    public void retryLoadData() {
        F0();
    }

    public String s0() {
        String string = getString(R$string.my_comments);
        Intrinsics.g(string, "getString(...)");
        return string;
    }
}
