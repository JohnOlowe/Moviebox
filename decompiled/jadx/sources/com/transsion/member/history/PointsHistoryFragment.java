package com.transsion.member.history;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import bg.c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.member.R$string;
import com.transsion.member.adapter.f;
import com.transsion.member.bean.Pager;
import com.transsion.member.bean.PointsHistoryData;
import com.transsion.member.bean.PointsHistoryItem;
import com.transsion.member.view.HistoryStateView;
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

@SourceDebugExtension
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0007J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/transsion/member/history/PointsHistoryFragment;", "Lcom/transsion/baseui/fragment/BaseListFragment;", "Lcom/transsion/member/bean/PointsHistoryItem;", "<init>", "()V", "", "s0", "()Ljava/lang/String;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "m0", "()Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "initViewData", "G0", "loadMore", "lazyLoadData", "getPageStateLayoutTitle", "initViewModel", "retryLoadData", "Landroid/view/View;", "q0", "()Landroid/view/View;", "Lcom/transsion/member/history/PointsHistoryViewModel;", "b", "Lkotlin/Lazy;", "Q0", "()Lcom/transsion/member/history/PointsHistoryViewModel;", "mViewModel", "c", "Ljava/lang/String;", "mPageNum", "", "d", "Z", "hasMoreData", "e", "a", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PointsHistoryFragment extends BaseListFragment<PointsHistoryItem> {

    /* renamed from: e  reason: collision with root package name */
    public static final a f55482e = new a((DefaultConstructorMarker) null);

    /* renamed from: f  reason: collision with root package name */
    public static final int f55483f = 8;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f55484b = FragmentViewModelLazyKt.a(this, Reflection.b(PointsHistoryViewModel.class), new PointsHistoryFragment$special$$inlined$activityViewModels$default$1(this), new PointsHistoryFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: c  reason: collision with root package name */
    private String f55485c = "1";

    /* renamed from: d  reason: collision with root package name */
    private boolean f55486d = true;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PointsHistoryFragment a() {
            return new PointsHistoryFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f55487a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f55487a = function1;
        }

        public final Function a() {
            return this.f55487a;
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
            this.f55487a.invoke(obj);
        }
    }

    private final PointsHistoryViewModel Q0() {
        return (PointsHistoryViewModel) this.f55484b.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit R0(PointsHistoryFragment pointsHistoryFragment) {
        Navigator.x(TheRouter.c("/rewards/center"), pointsHistoryFragment.requireContext(), (c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit S0(PointsHistoryFragment pointsHistoryFragment, PointsHistoryData pointsHistoryData) {
        Pager page;
        List<PointsHistoryItem> list;
        if (pointsHistoryData == null || (list = pointsHistoryData.getList()) == null) {
            pointsHistoryFragment.N0();
        } else if (pointsHistoryFragment.A0() || Intrinsics.c(pointsHistoryFragment.f55485c, "1")) {
            pointsHistoryFragment.I0(false);
            if (list.isEmpty()) {
                BaseListFragment.K0(pointsHistoryFragment, (View) null, 1, (Object) null);
            } else {
                BaseQuickAdapter p02 = pointsHistoryFragment.p0();
                if (p02 != null) {
                    p02.n1(list);
                }
            }
        } else {
            BaseQuickAdapter p03 = pointsHistoryFragment.p0();
            if (p03 != null) {
                p03.q(list);
            }
        }
        if (!(pointsHistoryData == null || (page = pointsHistoryData.getPage()) == null)) {
            if (!page.getHasMore() || Intrinsics.c(pointsHistoryFragment.f55485c, page.getNextPage())) {
                pointsHistoryFragment.f55486d = false;
                BaseListFragment.D0(pointsHistoryFragment, false, 1, (Object) null);
            } else {
                pointsHistoryFragment.f55486d = true;
                pointsHistoryFragment.f55485c = page.getNextPage();
                pointsHistoryFragment.B0();
            }
        }
        return Unit.f74408a;
    }

    public void G0() {
        I0(true);
        this.f55485c = "1";
        this.f55486d = true;
        lazyLoadData();
    }

    public String getPageStateLayoutTitle() {
        String string = getString(R$string.points_history_title);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public void initViewData() {
        super.initViewData();
        I0(true);
    }

    public void initViewModel() {
        u0();
        Q0().e().j(this, new b(new d(this)));
    }

    public void lazyLoadData() {
        if (this.f55486d) {
            PointsHistoryViewModel Q0 = Q0();
            String str = this.f55485c;
            if (str == null) {
                str = "1";
            }
            Q0.d(str);
        }
    }

    public void loadMore() {
        String str = this.f55485c;
        if (str == null || str.length() == 0 || Intrinsics.c(this.f55485c, "0")) {
            BaseListFragment.D0(this, false, 1, (Object) null);
        } else {
            lazyLoadData();
        }
    }

    public BaseQuickAdapter m0() {
        return new f(0, 1, (DefaultConstructorMarker) null);
    }

    public View q0() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        HistoryStateView historyStateView = new HistoryStateView(requireContext);
        String string = getString(R$string.points_history_empty);
        Intrinsics.g(string, "getString(...)");
        historyStateView.showData(4, 1, false, "", string);
        String string2 = getString(R$string.points_history_earn);
        Intrinsics.g(string2, "getString(...)");
        historyStateView.setReTryTxt(string2);
        historyStateView.retry(new c(this));
        return historyStateView;
    }

    public void retryLoadData() {
        lazyLoadData();
    }

    public String s0() {
        String string = getString(R$string.points_history_title);
        Intrinsics.g(string, "getString(...)");
        return string;
    }
}
