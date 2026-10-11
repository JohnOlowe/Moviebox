package com.transsion.room.sub.fragment.subscription;

import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import bg.c;
import bq.u;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.room.sub.adapter.subscription.s;
import com.transsion.room.sub.bean.subscription.SubscriptionFollowingsData;
import com.transsion.room.sub.bean.subscription.UserInfoFollowings;
import com.transsion.room.sub.viewmodel.subscription.SubFollowingsViewModel;
import hj.i;
import iq.n;
import iq.o;
import iq.p;
import iq.q;
import iq.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import nh.m;
import r6.f;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\u0018\u0000 @2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001%B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u0005J\u0019\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u0002088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0014\u0010?\u001a\u00020\u00158\u0002XD¢\u0006\u0006\n\u0004\b>\u0010/¨\u0006A"}, d2 = {"Lcom/transsion/room/sub/fragment/subscription/SubscriptionListFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lbq/u;", "Lcom/transsion/room/sub/adapter/subscription/b;", "<init>", "()V", "", "Lcom/transsion/room/sub/bean/subscription/UserInfoFollowings;", "userItem", "", "z0", "(Ljava/util/List;)V", "x0", "Lcom/transsion/room/sub/adapter/subscription/s;", "q0", "()Lcom/transsion/room/sub/adapter/subscription/s;", "t0", "Landroid/view/LayoutInflater;", "inflater", "p0", "(Landroid/view/LayoutInflater;)Lbq/u;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "retryLoadData", "loadDefaultData", "userId", "b", "(Ljava/lang/String;)V", "onDestroy", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "", "a", "Z", "isLoadingFollowings", "Lcom/transsion/room/sub/viewmodel/subscription/SubFollowingsViewModel;", "Lcom/transsion/room/sub/viewmodel/subscription/SubFollowingsViewModel;", "followingsViewModel", "c", "Ljava/lang/Boolean;", "hasMoreFollowings", "d", "Ljava/lang/String;", "cursorFollowings", "e", "Lcom/transsion/room/sub/adapter/subscription/s;", "sFollowingsAdapter", "Lsj/b;", "f", "Lsj/b;", "mExposureHelper", "", "g", "J", "firstLoadStartTimeMillis", "h", "durationMySubscriptionList", "i", "PAGE_NAME", "j", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubscriptionListFragment extends PageStatusFragment<u> implements com.transsion.room.sub.adapter.subscription.b {

    /* renamed from: j  reason: collision with root package name */
    public static final a f60609j = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private boolean f60610a;

    /* renamed from: b  reason: collision with root package name */
    private SubFollowingsViewModel f60611b;

    /* renamed from: c  reason: collision with root package name */
    private Boolean f60612c = Boolean.FALSE;

    /* renamed from: d  reason: collision with root package name */
    private String f60613d;

    /* renamed from: e  reason: collision with root package name */
    private s f60614e;

    /* renamed from: f  reason: collision with root package name */
    private sj.b f60615f;

    /* renamed from: g  reason: collision with root package name */
    private long f60616g;

    /* renamed from: h  reason: collision with root package name */
    private long f60617h;

    /* renamed from: i  reason: collision with root package name */
    private final String f60618i = "/subscription/my_subscription";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60619a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60619a = function1;
        }

        public final Function a() {
            return this.f60619a;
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
            this.f60619a.invoke(obj);
        }
    }

    private final s q0() {
        s sVar = new s(new ArrayList(), this.f60615f, false);
        sVar.h0().z(true);
        sVar.h0().y(true);
        sVar.h0().E(2);
        sVar.h0().D(new q(this));
        this.f60614e = sVar;
        Intrinsics.e(sVar);
        return sVar;
    }

    /* access modifiers changed from: private */
    public static final void r0(SubscriptionListFragment subscriptionListFragment) {
        RecyclerView recyclerView;
        if (!m.f34545a.e() || subscriptionListFragment.f60612c == null) {
            a.C0299a.z(lg.a.f27369a, "SubscriptionListFragment", "initSubscriptionListAdapter: no network, load more failed", false, 4, (Object) null);
            u uVar = (u) subscriptionListFragment.getMViewBinding();
            if (uVar != null && (recyclerView = uVar.f50607c) != null) {
                recyclerView.postDelayed(new r(subscriptionListFragment), 300);
                return;
            }
            return;
        }
        a.C0299a.f(lg.a.f27369a, "SubscriptionListFragment", "initSubscriptionListAdapter: trigger load more", false, 4, (Object) null);
        SubFollowingsViewModel subFollowingsViewModel = subscriptionListFragment.f60611b;
        if (subFollowingsViewModel != null) {
            subFollowingsViewModel.h(subscriptionListFragment.f60613d);
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(SubscriptionListFragment subscriptionListFragment) {
        f h02;
        s sVar = subscriptionListFragment.f60614e;
        if (sVar != null && (h02 = sVar.h0()) != null) {
            h02.v();
        }
    }

    private final void t0() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        SwipeRefreshLayout swipeRefreshLayout;
        u uVar = (u) getMViewBinding();
        if (!(uVar == null || (swipeRefreshLayout = uVar.f50610f) == null)) {
            swipeRefreshLayout.setEnabled(true);
            swipeRefreshLayout.setOnRefreshListener(new p(this));
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        linearLayoutManager.setItemPrefetchEnabled(false);
        u uVar2 = (u) getMViewBinding();
        if (!(uVar2 == null || (recyclerView3 = uVar2.f50607c) == null)) {
            recyclerView3.setLayoutManager(linearLayoutManager);
        }
        u uVar3 = (u) getMViewBinding();
        if (!(uVar3 == null || (recyclerView2 = uVar3.f50607c) == null)) {
            recyclerView2.setHasFixedSize(true);
        }
        s q02 = q0();
        this.f60614e = q02;
        if (q02 != null) {
            q02.Q1(this);
        }
        u uVar4 = (u) getMViewBinding();
        if (uVar4 != null && (recyclerView = uVar4.f50607c) != null) {
            recyclerView.setAdapter(this.f60614e);
        }
    }

    /* access modifiers changed from: private */
    public static final void u0(SubscriptionListFragment subscriptionListFragment) {
        a.C0299a.f(lg.a.f27369a, "SubscriptionListFragment", "initRecyclerView: user pull to refresh", false, 4, (Object) null);
        SubFollowingsViewModel subFollowingsViewModel = subscriptionListFragment.f60611b;
        if (subFollowingsViewModel != null) {
            subFollowingsViewModel.i();
        }
    }

    /* access modifiers changed from: private */
    public static final void v0(SubscriptionListFragment subscriptionListFragment, View view) {
        FragmentActivity activity = subscriptionListFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit w0(SubscriptionListFragment subscriptionListFragment, SubscriptionFollowingsData subscriptionFollowingsData) {
        Boolean bool;
        String str;
        Boolean bool2;
        List<UserInfoFollowings> list;
        SwipeRefreshLayout swipeRefreshLayout;
        Integer num;
        s sVar;
        List<Object> data;
        f h02;
        f h03;
        f h04;
        f h05;
        f h06;
        if (subscriptionFollowingsData != null) {
            bool = Boolean.valueOf(subscriptionFollowingsData.getHasMore());
        } else {
            bool = null;
        }
        subscriptionListFragment.f60612c = bool;
        if (subscriptionFollowingsData != null) {
            str = subscriptionFollowingsData.getNextCursor();
        } else {
            str = null;
        }
        subscriptionListFragment.f60613d = str;
        SubFollowingsViewModel subFollowingsViewModel = subscriptionListFragment.f60611b;
        if (subFollowingsViewModel != null) {
            bool2 = Boolean.valueOf(subFollowingsViewModel.g());
        } else {
            bool2 = null;
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "SubscriptionListFragment", "Followings observe start", false, 4, (Object) null);
        subscriptionListFragment.showContentView();
        s sVar2 = subscriptionListFragment.f60614e;
        if (!(sVar2 == null || (h05 = sVar2.h0()) == null || !h05.r())) {
            s sVar3 = subscriptionListFragment.f60614e;
            if (!(sVar3 == null || (h06 = sVar3.h0()) == null)) {
                h06.s();
            }
            a.C0299a.f(aVar, "SubscriptionListFragment", "Followings observe loadMoreComplete", false, 4, (Object) null);
        }
        if (subscriptionFollowingsData != null) {
            list = subscriptionFollowingsData.getUsers();
        } else {
            list = null;
        }
        if (list != null) {
            List<UserInfoFollowings> users = subscriptionFollowingsData.getUsers();
            if (users != null) {
                num = Integer.valueOf(users.size());
            } else {
                num = null;
            }
            a.C0299a.f(aVar, "SubscriptionListFragment", "subscriptionFollowingsBean: received " + num + " items, currentListSize=" + subscriptionListFragment.f60614e + "?.data?.size}, hasMore=" + subscriptionFollowingsData.getHasMore(), false, 4, (Object) null);
            Boolean bool3 = subscriptionListFragment.f60612c;
            Boolean bool4 = Boolean.TRUE;
            if (!Intrinsics.c(bool3, bool4) || subscriptionListFragment.f60612c == null) {
                a.C0299a.f(aVar, "SubscriptionListFragment", "ugcVideoFavoriteBean: no more data, load more end", false, 4, (Object) null);
                s sVar4 = subscriptionListFragment.f60614e;
                if (!(sVar4 == null || (h04 = sVar4.h0()) == null)) {
                    f.u(h04, false, 1, (Object) null);
                }
                s sVar5 = subscriptionListFragment.f60614e;
                if (!(sVar5 == null || (h03 = sVar5.h0()) == null)) {
                    h03.z(false);
                }
                s sVar6 = subscriptionListFragment.f60614e;
                if (!(sVar6 == null || (h02 = sVar6.h0()) == null)) {
                    h02.y(false);
                }
                a.C0299a.f(aVar, "SubscriptionListFragment", "Followings observe loadMoreEnd", false, 4, (Object) null);
            }
            s sVar7 = subscriptionListFragment.f60614e;
            if (sVar7 == null || (data = sVar7.getData()) == null || !data.isEmpty() || num == null || num.intValue() != 0) {
                List<UserInfoFollowings> users2 = subscriptionFollowingsData.getUsers();
                Intrinsics.e(users2);
                subscriptionListFragment.z0(users2);
                if (num != null && num.intValue() == 0 && Intrinsics.c(bool2, bool4) && (sVar = subscriptionListFragment.f60614e) != null) {
                    sVar.Y0(subscriptionListFragment.getEmptyView(false));
                }
                a.C0299a.f(aVar, "SubscriptionListFragment", "Followings observe updateFollowingsData", false, 4, (Object) null);
            } else {
                a.C0299a aVar2 = aVar;
                a.C0299a.f(aVar2, "SubscriptionListFragment", "subscriptionFollowingsBean: empty data", false, 4, (Object) null);
                a.C0299a.f(aVar2, "SubscriptionListFragment", "Followings observe setEmptyView", false, 4, (Object) null);
                s sVar8 = subscriptionListFragment.f60614e;
                if (sVar8 != null) {
                    sVar8.Y0(subscriptionListFragment.getEmptyView(false));
                }
            }
            hj.b logViewConfig = subscriptionListFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
        }
        u uVar = (u) subscriptionListFragment.getMViewBinding();
        if (!(uVar == null || (swipeRefreshLayout = uVar.f50610f) == null)) {
            swipeRefreshLayout.setRefreshing(false);
        }
        return Unit.f74408a;
    }

    private final void x0() {
        ConstraintLayout b11;
        showLoadingView();
        if (!this.f60610a) {
            this.f60610a = true;
            SubFollowingsViewModel subFollowingsViewModel = this.f60611b;
            if (subFollowingsViewModel != null) {
                subFollowingsViewModel.f("");
            }
            u uVar = (u) getMViewBinding();
            if (uVar != null && (b11 = uVar.getRoot()) != null) {
                b11.postDelayed(new o(this), 2000);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void y0(SubscriptionListFragment subscriptionListFragment) {
        SwipeRefreshLayout swipeRefreshLayout;
        u uVar = (u) subscriptionListFragment.getMViewBinding();
        if (uVar != null && (swipeRefreshLayout = uVar.f50610f) != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    private final void z0(List list) {
        int i11;
        Boolean bool;
        List<Object> data;
        List<Object> data2;
        s sVar = this.f60614e;
        int i12 = 0;
        if (sVar == null || (data2 = sVar.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data2.size();
        }
        SubFollowingsViewModel subFollowingsViewModel = this.f60611b;
        if (subFollowingsViewModel != null) {
            bool = Boolean.valueOf(subFollowingsViewModel.g());
        } else {
            bool = null;
        }
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.c(bool, bool2) || i11 == 0) {
            s sVar2 = this.f60614e;
            if (sVar2 != null) {
                sVar2.n1(list);
            }
            a.C0299a.f(lg.a.f27369a, "SubscriptionListFragment", "updateData: refresh or first load, replace data. size: " + i11 + " -> " + list.size(), false, 4, (Object) null);
        } else {
            s sVar3 = this.f60614e;
            if (sVar3 != null) {
                sVar3.q(list);
            }
            s sVar4 = this.f60614e;
            if (!(sVar4 == null || (data = sVar4.getData()) == null)) {
                i12 = data.size();
            }
            a.C0299a.f(lg.a.f27369a, "SubscriptionListFragment", "updateData: load more, add " + list.size() + " items, list size: " + i11 + " -> " + i12, false, 4, (Object) null);
        }
        if ((Intrinsics.c(bool, bool2) || i11 == 0) && !list.isEmpty()) {
            UserInfoFollowings userInfoFollowings = (UserInfoFollowings) CollectionsKt.k0(list);
        }
    }

    public void b(String str) {
        Navigator.x(TheRouter.c("/profile/user_profile").K("userId", str), getContext(), (c) null, 2, (Object) null);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        ImageView imageView;
        this.f60616g = SystemClock.elapsedRealtime();
        t0();
        u uVar = (u) getMViewBinding();
        if (uVar != null && (imageView = uVar.f50608d) != null) {
            imageView.setOnClickListener(new n(this));
        }
    }

    public void initViewModel() {
        b0 e11;
        SubFollowingsViewModel subFollowingsViewModel = this.f60611b;
        if (subFollowingsViewModel != null && (e11 = subFollowingsViewModel.e()) != null) {
            e11.j(this, new b(new iq.m(this)));
        }
    }

    public void loadDefaultData() {
        x0();
    }

    public hj.b newLogViewConfig() {
        return new hj.b(this.f60618i, false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        super.onDestroy();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f60616g;
        this.f60617h = elapsedRealtime;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("页面停留时长为: ");
        sb2.append(elapsedRealtime);
        sb2.append(" ");
        com.transsion.baselib.helper.a.f52514a.k(this.f60618i, i.f61672a.i(), String.valueOf(this.f60617h));
    }

    /* renamed from: p0 */
    public u getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.f60611b = (SubFollowingsViewModel) new v0((y0) activity).a(SubFollowingsViewModel.class);
        }
        u c11 = u.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void retryLoadData() {
        x0();
    }

    public void initListener() {
    }
}
