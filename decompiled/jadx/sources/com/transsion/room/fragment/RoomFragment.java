package com.transsion.room.fragment;

import android.content.Intent;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import bq.m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.AdvRecyclerView;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.activity.RoomDetailActivity;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsion.web.api.WebConstants;
import f.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import lg.a;
import nh.n;

@SourceDebugExtension
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J!\u0010\u000b\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J!\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\r\u0010\u001f\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u0017\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0004J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\t8\u0002XD¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0016\u0010@\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010+R\u001e\u0010E\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006G"}, d2 = {"Lcom/transsion/room/fragment/RoomFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lbq/m;", "<init>", "()V", "", "m0", "", "item", "", "position", "p0", "(Ljava/lang/Object;I)V", "i0", "initViewModel", "Lcom/transsion/moviedetailapi/bean/RoomBean;", "roomBean", "u0", "(Lcom/transsion/moviedetailapi/bean/RoomBean;)V", "loadMore", "loadData", "t0", "s0", "q0", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "r0", "startLoading", "Landroid/view/LayoutInflater;", "inflater", "h0", "(Landroid/view/LayoutInflater;)Lbq/m;", "onResume", "onDestroyView", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "a", "I", "requestCode", "", "b", "Z", "isRefresh", "Lcom/transsion/room/adapter/d;", "c", "Lcom/transsion/room/adapter/d;", "mHotAdapter", "Lcom/transsion/room/viewmodel/RoomViewModel;", "d", "Lcom/transsion/room/viewmodel/RoomViewModel;", "mRoomViewModel", "", "e", "Ljava/lang/String;", "mPersonalRoomPage", "f", "mHotRoomPage", "g", "mPerPage", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "h", "Landroidx/activity/result/b;", "requestRoomDetailLaunch", "i", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RoomFragment extends BaseFragment<m> {

    /* renamed from: i  reason: collision with root package name */
    public static final a f60312i = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final int f60313a = 100;

    /* renamed from: b  reason: collision with root package name */
    private boolean f60314b = true;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public com.transsion.room.adapter.d f60315c;

    /* renamed from: d  reason: collision with root package name */
    private RoomViewModel f60316d;

    /* renamed from: e  reason: collision with root package name */
    private String f60317e = "";

    /* renamed from: f  reason: collision with root package name */
    private String f60318f = "";

    /* renamed from: g  reason: collision with root package name */
    private int f60319g = 20;

    /* renamed from: h  reason: collision with root package name */
    private androidx.activity.result.b f60320h;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends DiffUtil.e {
        b() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(RoomItem roomItem, RoomItem roomItem2) {
            Intrinsics.h(roomItem, "oldItem");
            Intrinsics.h(roomItem2, "newItem");
            if (!Intrinsics.c(roomItem.getCreatorId(), roomItem2.getCreatorId()) || !Intrinsics.c(roomItem.getName(), roomItem2.getName())) {
                return false;
            }
            return true;
        }

        /* renamed from: b */
        public boolean areItemsTheSame(RoomItem roomItem, RoomItem roomItem2) {
            Intrinsics.h(roomItem, "oldItem");
            Intrinsics.h(roomItem2, "newItem");
            return Intrinsics.c(roomItem.getGroupId(), roomItem2.getGroupId());
        }
    }

    /* compiled from: source */
    public static final class c implements AdvRecyclerView.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomFragment f60321a;

        c(RoomFragment roomFragment) {
            this.f60321a = roomFragment;
        }

        public void a() {
            this.f60321a.loadData();
        }

        public void b() {
            this.f60321a.loadData();
        }
    }

    /* compiled from: source */
    public static final class d extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        private int[] f60322a;

        /* renamed from: b  reason: collision with root package name */
        private int f60323b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ RoomFragment f60324c;

        d(RoomFragment roomFragment) {
            this.f60324c = roomFragment;
        }

        private final void d(RecyclerView recyclerView) {
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                if (this.f60322a == null) {
                    this.f60322a = new int[((StaggeredGridLayoutManager) layoutManager).Q()];
                }
                ((StaggeredGridLayoutManager) layoutManager).E(this.f60322a);
                this.f60323b = e(this.f60322a);
            } else if (layoutManager instanceof GridLayoutManager) {
                this.f60323b = ((GridLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
            } else if (layoutManager instanceof LinearLayoutManager) {
                this.f60323b = ((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
            } else {
                throw new RuntimeException("Unsupported layoutManager.");
            }
        }

        private final int e(int[] iArr) {
            if (iArr == null) {
                return 0;
            }
            int i11 = 0;
            for (int i12 : iArr) {
                if (i12 > i11) {
                    i11 = i12;
                }
            }
            return i11;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            int i12;
            LoadMoreStatus loadMoreStatus;
            com.transsion.room.adapter.d f02;
            r6.f h02;
            r6.f h03;
            Intrinsics.h(recyclerView, "recyclerView");
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            int i13 = 0;
            if (layoutManager != null) {
                i12 = layoutManager.getChildCount();
            } else {
                i12 = 0;
            }
            if (layoutManager != null) {
                i13 = layoutManager.getItemCount();
            }
            if (i11 == 0 && i12 > 0 && this.f60323b >= i13 - 1) {
                com.transsion.room.adapter.d f03 = this.f60324c.f60315c;
                if (f03 == null || (h03 = f03.h0()) == null) {
                    loadMoreStatus = null;
                } else {
                    loadMoreStatus = h03.i();
                }
                if (loadMoreStatus == LoadMoreStatus.Fail && (f02 = this.f60324c.f60315c) != null && (h02 = f02.h0()) != null) {
                    h02.w();
                }
            }
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            d(recyclerView);
        }
    }

    /* compiled from: source */
    public static final class e implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomFragment f60325a;

        e(RoomFragment roomFragment) {
            this.f60325a = roomFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            r6.f h02;
            List<Object> data;
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            com.transsion.room.adapter.d f02 = this.f60325a.f60315c;
            if (f02 == null || (data = f02.getData()) == null || !data.isEmpty()) {
                com.transsion.room.adapter.d f03 = this.f60325a.f60315c;
                if (f03 != null && (h02 = f03.h0()) != null) {
                    h02.w();
                    return;
                }
                return;
            }
            this.f60325a.loadData();
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60326a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60326a = function1;
        }

        public final Function a() {
            return this.f60326a;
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
            this.f60326a.invoke(obj);
        }
    }

    private final void i0() {
        RecyclerView recyclerView;
        AdvRecyclerView advRecyclerView;
        AdvRecyclerView advRecyclerView2;
        SwipeRefreshLayout swipeRefreshLayout;
        AdvRecyclerView advRecyclerView3;
        AdvRecyclerView advRecyclerView4;
        m mVar = (m) getMViewBinding();
        if (mVar == null || (advRecyclerView4 = mVar.f50529b) == null) {
            recyclerView = null;
        } else {
            recyclerView = advRecyclerView4.getRecyclerView();
        }
        m mVar2 = (m) getMViewBinding();
        if (!(mVar2 == null || (advRecyclerView3 = mVar2.f50529b) == null)) {
            advRecyclerView3.setPageName("rooms");
        }
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        }
        com.transsion.room.adapter.d dVar = new com.transsion.room.adapter.d(new ArrayList());
        dVar.h0().z(true);
        dVar.h0().y(true);
        dVar.h0().E(4);
        dVar.h0().D(new k0(this));
        dVar.R0(new b());
        dVar.w1(new l0(this));
        this.f60315c = dVar;
        if (recyclerView != null) {
            recyclerView.setAdapter(dVar);
        }
        m mVar3 = (m) getMViewBinding();
        if (!(mVar3 == null || (swipeRefreshLayout = mVar3.f50530c) == null)) {
            swipeRefreshLayout.setOnRefreshListener(new m0(this));
        }
        m mVar4 = (m) getMViewBinding();
        if (!(mVar4 == null || (advRecyclerView2 = mVar4.f50529b) == null)) {
            advRecyclerView2.setOnStateClickListener(new c(this));
        }
        m mVar5 = (m) getMViewBinding();
        if (mVar5 != null && (advRecyclerView = mVar5.f50529b) != null) {
            advRecyclerView.addOnScrollListener(new d(this));
        }
    }

    private final void initViewModel() {
        RoomViewModel roomViewModel = (RoomViewModel) new v0((y0) this).a(RoomViewModel.class);
        roomViewModel.x().j(this, new f(new n0(this)));
        this.f60316d = roomViewModel;
    }

    /* access modifiers changed from: private */
    public static final void j0(RoomFragment roomFragment) {
        roomFragment.loadMore();
    }

    /* access modifiers changed from: private */
    public static final void k0(RoomFragment roomFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        roomFragment.p0(baseQuickAdapter.getItem(i11), i11);
    }

    /* access modifiers changed from: private */
    public static final void l0(RoomFragment roomFragment) {
        roomFragment.loadData();
    }

    /* access modifiers changed from: private */
    public final void loadData() {
        List<Object> data;
        SwipeRefreshLayout swipeRefreshLayout;
        m mVar;
        SwipeRefreshLayout swipeRefreshLayout2;
        this.f60314b = true;
        this.f60318f = "";
        this.f60317e = "";
        if (nh.m.f34545a.e()) {
            RoomViewModel roomViewModel = this.f60316d;
            if (roomViewModel != null) {
                roomViewModel.w(this.f60318f, this.f60319g);
                return;
            }
            return;
        }
        uh.b.f35468a.d(R$string.no_network_tips);
        m mVar2 = (m) getMViewBinding();
        if (!(mVar2 == null || (swipeRefreshLayout = mVar2.f50530c) == null || !swipeRefreshLayout.isRefreshing() || (mVar = (m) getMViewBinding()) == null || (swipeRefreshLayout2 = mVar.f50530c) == null)) {
            swipeRefreshLayout2.setRefreshing(false);
        }
        com.transsion.room.adapter.d dVar = this.f60315c;
        if (dVar != null && (data = dVar.getData()) != null && data.isEmpty()) {
            s0();
        }
    }

    private final void loadMore() {
        r6.f h02;
        if (nh.m.f34545a.e()) {
            RoomViewModel roomViewModel = this.f60316d;
            if (roomViewModel != null) {
                roomViewModel.w(this.f60318f, this.f60319g);
                return;
            }
            return;
        }
        uh.b.f35468a.d(R$string.no_network_tips);
        com.transsion.room.adapter.d dVar = this.f60315c;
        if (dVar != null && (h02 = dVar.h0()) != null) {
            h02.v();
        }
    }

    private final void m0() {
        TitleLayout titleLayout;
        m mVar = (m) getMViewBinding();
        if (mVar != null && (titleLayout = mVar.f50531d) != null) {
            titleLayout.setTitleText(com.transsion.room.R$string.str_hot_room);
        }
    }

    /* access modifiers changed from: private */
    public static final void n0(ActivityResult activityResult) {
        Intrinsics.h(activityResult, "it");
        activityResult.getResultCode();
    }

    /* access modifiers changed from: private */
    public static final Unit o0(RoomFragment roomFragment, RoomBean roomBean) {
        r6.f h02;
        roomFragment.hideLoading();
        if (roomBean == null) {
            com.transsion.room.adapter.d dVar = roomFragment.f60315c;
            if (!(dVar == null || (h02 = dVar.h0()) == null)) {
                h02.v();
            }
        } else {
            roomFragment.u0(roomBean);
        }
        return Unit.f74408a;
    }

    private final void p0(Object obj, int i11) {
        if (obj instanceof RoomItem) {
            Intent intent = new Intent(requireActivity(), RoomDetailActivity.class);
            intent.putExtra(WebConstants.FIELD_ITEM, (Parcelable) obj);
            androidx.activity.result.b bVar = this.f60320h;
            if (bVar != null) {
                bVar.a(intent);
            }
            HashMap hashMap = new HashMap();
            String groupId = ((RoomItem) obj).getGroupId();
            if (groupId == null) {
                groupId = "";
            }
            hashMap.put("group_id", groupId);
            hashMap.put("sequence", String.valueOf(i11));
            com.transsion.baselib.helper.a.f52514a.b("rooms", hashMap);
        }
    }

    private final void q0() {
        t1 unused = k.d(o0.a(kotlinx.coroutines.y0.c()), (CoroutineContext) null, (CoroutineStart) null, new RoomFragment$observerPublishEvent$1(this, (Continuation<? super RoomFragment$observerPublishEvent$1>) null), 3, (Object) null);
    }

    private final void s0() {
        AdvRecyclerView advRecyclerView;
        m mVar = (m) getMViewBinding();
        if (mVar != null && (advRecyclerView = mVar.f50529b) != null) {
            advRecyclerView.showError();
        }
    }

    private final void t0() {
        AdvRecyclerView advRecyclerView;
        m mVar = (m) getMViewBinding();
        if (mVar != null && (advRecyclerView = mVar.f50529b) != null) {
            advRecyclerView.showEmpty();
        }
    }

    private final void u0(RoomBean roomBean) {
        String str;
        boolean z10;
        com.transsion.room.adapter.d dVar;
        r6.f h02;
        r6.f h03;
        com.transsion.room.adapter.d dVar2;
        r6.f h04;
        List<Object> list;
        com.transsion.room.adapter.d dVar3;
        SwipeRefreshLayout swipeRefreshLayout;
        m mVar;
        SwipeRefreshLayout swipeRefreshLayout2;
        Pager pager = roomBean.getPager();
        if (pager == null || (str = pager.getNextPage()) == null) {
            str = "";
        }
        this.f60318f = str;
        r0();
        if (this.f60314b) {
            this.f60314b = false;
            m mVar2 = (m) getMViewBinding();
            if (!(mVar2 == null || (swipeRefreshLayout = mVar2.f50530c) == null || !swipeRefreshLayout.isRefreshing() || (mVar = (m) getMViewBinding()) == null || (swipeRefreshLayout2 = mVar.f50530c) == null)) {
                swipeRefreshLayout2.setRefreshing(false);
            }
            List<RoomItem> items = roomBean.getItems();
            if (!(items == null || (dVar3 = this.f60315c) == null)) {
                dVar3.n1(items);
            }
            List<RoomItem> items2 = roomBean.getItems();
            if (items2 != null && items2.isEmpty()) {
                t0();
                return;
            }
            return;
        }
        List<RoomItem> items3 = roomBean.getItems();
        if (items3 != null) {
            com.transsion.room.adapter.d dVar4 = this.f60315c;
            if (dVar4 != null) {
                list = dVar4.getData();
            } else {
                list = null;
            }
            ArrayList arrayList = new ArrayList();
            if (list == null || !(!list.isEmpty())) {
                arrayList.addAll(items3);
            } else {
                for (RoomItem next : items3) {
                    if (list.contains(next)) {
                        a.C0299a.f(lg.a.f27369a, PlaceTypes.ROOM, "find same item name..." + next.getName(), false, 4, (Object) null);
                    } else {
                        arrayList.add(next);
                    }
                }
            }
            com.transsion.room.adapter.d dVar5 = this.f60315c;
            if (dVar5 != null) {
                dVar5.q(arrayList);
            }
        }
        com.transsion.room.adapter.d dVar6 = this.f60315c;
        if (!(dVar6 == null || (h03 = dVar6.h0()) == null || !h03.r() || (dVar2 = this.f60315c) == null || (h04 = dVar2.h0()) == null)) {
            h04.s();
        }
        Pager pager2 = roomBean.getPager();
        if (pager2 != null) {
            z10 = Intrinsics.c(pager2.getHasMore(), Boolean.FALSE);
        } else {
            z10 = false;
        }
        if (z10 && (dVar = this.f60315c) != null && (h02 = dVar.h0()) != null) {
            r6.f.u(h02, false, 1, (Object) null);
        }
    }

    /* renamed from: h0 */
    public m getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        m c11 = m.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        jg.c.e(view);
        m0();
        i0();
        initViewModel();
        setNetListener(new e(this));
        this.f60320h = registerForActivityResult(new j(), new j0());
        q0();
    }

    public void lazyLoadData() {
        startLoading();
        loadData();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("rooms", false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroyView() {
        super.onDestroyView();
        androidx.activity.result.b bVar = this.f60320h;
        if (bVar != null) {
            bVar.c();
        }
    }

    public void onResume() {
        super.onResume();
    }

    public final void r0() {
        AdvRecyclerView advRecyclerView;
        m mVar = (m) getMViewBinding();
        if (!(mVar == null || (advRecyclerView = mVar.f50529b) == null)) {
            advRecyclerView.showData();
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
    }

    public void startLoading() {
        AdvRecyclerView advRecyclerView;
        m mVar = (m) getMViewBinding();
        if (mVar != null && (advRecyclerView = mVar.f50529b) != null) {
            advRecyclerView.showProgress();
        }
    }
}
