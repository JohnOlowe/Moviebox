/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.history;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.member.R$string;
import com.transsion.member.adapter.f;
import com.transsion.member.bean.Pager;
import com.transsion.member.bean.PointsHistoryData;
import com.transsion.member.history.PointsHistoryFragment$a;
import com.transsion.member.history.PointsHistoryFragment$b;
import com.transsion.member.history.PointsHistoryFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.member.history.PointsHistoryFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.member.history.PointsHistoryViewModel;
import com.transsion.member.history.c;
import com.transsion.member.history.d;
import com.transsion.member.view.HistoryStateView;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

public final class PointsHistoryFragment
extends BaseListFragment {
    public static final PointsHistoryFragment$a e;
    public static final int f;
    private final Lazy b;
    private String c;
    private boolean d;

    static {
        PointsHistoryFragment$a pointsHistoryFragment$a;
        e = pointsHistoryFragment$a = new PointsHistoryFragment$a(null);
        f = 8;
    }

    public PointsHistoryFragment() {
        Object object = Reflection.b(PointsHistoryViewModel.class);
        PointsHistoryFragment$special$$inlined$activityViewModels$default$1 pointsHistoryFragment$special$$inlined$activityViewModels$default$1 = new PointsHistoryFragment$special$$inlined$activityViewModels$default$1(this);
        PointsHistoryFragment$special$$inlined$activityViewModels$default$2 pointsHistoryFragment$special$$inlined$activityViewModels$default$2 = new PointsHistoryFragment$special$$inlined$activityViewModels$default$2(this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, pointsHistoryFragment$special$$inlined$activityViewModels$default$1, pointsHistoryFragment$special$$inlined$activityViewModels$default$2);
        this.c = "1";
        this.d = true;
    }

    public static /* synthetic */ Unit O0(PointsHistoryFragment pointsHistoryFragment, PointsHistoryData pointsHistoryData) {
        return PointsHistoryFragment.S0(pointsHistoryFragment, pointsHistoryData);
    }

    public static /* synthetic */ Unit P0(PointsHistoryFragment pointsHistoryFragment) {
        return PointsHistoryFragment.R0(pointsHistoryFragment);
    }

    private final PointsHistoryViewModel Q0() {
        return (PointsHistoryViewModel)this.b.getValue();
    }

    private static final Unit R0(PointsHistoryFragment object) {
        Navigator navigator = TheRouter.c("/rewards/center");
        object = ((Fragment)object).requireContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
        return Unit.a;
    }

    private static final Unit S0(PointsHistoryFragment pointsHistoryFragment, PointsHistoryData object) {
        Object object2;
        Object object3;
        int n8 = 1;
        if (object != null && (object3 = ((PointsHistoryData)object).getList()) != null) {
            String string2;
            boolean bl = pointsHistoryFragment.A0();
            if (!bl && !(bl = Intrinsics.c(object2 = pointsHistoryFragment.c, string2 = "1"))) {
                object2 = pointsHistoryFragment.p0();
                if (object2 != null) {
                    object3 = (Collection)object3;
                    ((BaseQuickAdapter)object2).q((Collection)object3);
                }
            } else {
                pointsHistoryFragment.I0(false);
                bl = object3.isEmpty();
                if (bl) {
                    BaseListFragment.K0(pointsHistoryFragment, null, n8, null);
                } else {
                    object2 = pointsHistoryFragment.p0();
                    if (object2 != null) {
                        object3 = (Collection)object3;
                        ((BaseQuickAdapter)object2).n1((Collection)object3);
                    }
                }
            }
        } else {
            pointsHistoryFragment.N0();
        }
        if (object != null && (object = ((PointsHistoryData)object).getPage()) != null) {
            boolean bl = ((Pager)object).getHasMore();
            if (bl && !(bl = Intrinsics.c(object3 = pointsHistoryFragment.c, object2 = ((Pager)object).getNextPage()))) {
                pointsHistoryFragment.d = n8;
                pointsHistoryFragment.c = object = ((Pager)object).getNextPage();
                pointsHistoryFragment.B0();
            } else {
                pointsHistoryFragment.d = false;
                BaseListFragment.D0(pointsHistoryFragment, false, n8, null);
            }
        }
        return Unit.a;
    }

    public void G0() {
        boolean bl = true;
        this.I0(bl);
        this.c = "1";
        this.d = bl;
        this.lazyLoadData();
    }

    public String getPageStateLayoutTitle() {
        int n8 = R$string.points_history_title;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public void initViewData() {
        super.initViewData();
        this.I0(true);
    }

    public void initViewModel() {
        this.u0();
        b0 b02 = this.Q0().e();
        d d9 = new d(this);
        PointsHistoryFragment$b pointsHistoryFragment$b = new PointsHistoryFragment$b(d9);
        b02.j(this, pointsHistoryFragment$b);
    }

    public void lazyLoadData() {
        boolean bl = this.d;
        if (!bl) {
            return;
        }
        PointsHistoryViewModel pointsHistoryViewModel = this.Q0();
        String string2 = this.c;
        if (string2 == null) {
            string2 = "1";
        }
        pointsHistoryViewModel.d(string2);
    }

    public void loadMore() {
        String string2;
        int n8;
        String string3 = this.c;
        if (string3 != null && (n8 = string3.length()) != 0 && (n8 = (int)(Intrinsics.c(string3 = this.c, string2 = "0") ? 1 : 0)) == 0) {
            this.lazyLoadData();
        } else {
            n8 = 1;
            string2 = null;
            BaseListFragment.D0(this, false, n8, null);
        }
    }

    public BaseQuickAdapter m0() {
        f f9 = new f(0, 1, null);
        return f9;
    }

    public View q0() {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        HistoryStateView historyStateView = new HistoryStateView((Context)object);
        int n8 = R$string.points_history_empty;
        String string2 = this.getString(n8);
        String string3 = "getString(...)";
        Intrinsics.g(string2, string3);
        object = historyStateView;
        historyStateView.showData(4, 1, false, "", string2);
        n8 = R$string.points_history_earn;
        object = this.getString(n8);
        Intrinsics.g(object, string3);
        historyStateView.setReTryTxt((String)object);
        object = new c(this);
        historyStateView.retry((Function0)object);
        return historyStateView;
    }

    public void retryLoadData() {
        this.lazyLoadData();
    }

    public String s0() {
        int n8 = R$string.points_history_title;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }
}

