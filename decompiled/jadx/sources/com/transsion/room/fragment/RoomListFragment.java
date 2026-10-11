package com.transsion.room.fragment;

import android.location.Address;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.os.d;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import bq.r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.transsion.baseui.activity.k;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.adapter.RoomListAdapter;
import com.transsion.room.adapter.RoomListFrom;
import com.transsion.room.api.bean.LocationPlace;
import com.transsion.room.helper.LocationPlaceHelper;
import com.transsion.room.helper.e;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import ye.c;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 :2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0018\u00103\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010.R\u001b\u00109\u001a\u0002048BX\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/transsion/room/fragment/RoomListFragment;", "Lcom/transsion/room/fragment/RoomListBaseFragment;", "<init>", "()V", "", "checkGPS", "W0", "addLocationHeaderView", "requestLocationPermission", "getCurrentLocation", "removeLocationHeaderView", "removeEmptyView", "c1", "initListener", "initViewData", "initViewModel", "lazyLoadData", "checkToShowEmptyView", "Lcom/transsion/room/adapter/RoomListFrom;", "w0", "()Lcom/transsion/room/adapter/RoomListFrom;", "", "isRefresh", "E0", "(Z)V", "hidden", "onHiddenChanged", "", "pageName", "()Ljava/lang/String;", "", "n", "Ljava/lang/Integer;", "mCid", "", "o", "Ljava/lang/Double;", "mLat", "p", "mLon", "Landroid/location/Address;", "q", "Landroid/location/Address;", "mAddress", "Landroid/view/View;", "r", "Landroid/view/View;", "locationPermissionHeaderView", "s", "mEmptyView", "t", "mNoNetView", "Lcom/transsion/room/helper/e;", "u", "Lkotlin/Lazy;", "Z0", "()Lcom/transsion/room/helper/e;", "mGpsServiceHelper", "v", "a", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class RoomListFragment extends RoomListBaseFragment {

    /* renamed from: v  reason: collision with root package name */
    public static final a f60359v = new a((DefaultConstructorMarker) null);

    /* renamed from: n  reason: collision with root package name */
    private Integer f60360n;

    /* renamed from: o  reason: collision with root package name */
    private Double f60361o;

    /* renamed from: p  reason: collision with root package name */
    private Double f60362p;

    /* renamed from: q  reason: collision with root package name */
    private Address f60363q;

    /* renamed from: r  reason: collision with root package name */
    private View f60364r;

    /* renamed from: s  reason: collision with root package name */
    private View f60365s;

    /* renamed from: t  reason: collision with root package name */
    private View f60366t;

    /* renamed from: u  reason: collision with root package name */
    private final Lazy f60367u = LazyKt.b(new q1(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RoomListFragment a(Integer num, boolean z10) {
            RoomListFragment roomListFragment = new RoomListFragment();
            roomListFragment.setArguments(d.b(TuplesKt.a("id", num), TuplesKt.a("is_select_room", Boolean.valueOf(z10))));
            return roomListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60368a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60368a = function1;
        }

        public final Function a() {
            return this.f60368a;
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
            this.f60368a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void T0(RoomListFragment roomListFragment, View view) {
        roomListFragment.requestLocationPermission();
    }

    /* access modifiers changed from: private */
    public static final Unit U0(RoomListFragment roomListFragment, boolean z10) {
        SwipeRefreshLayout b11;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "RoomLocation", "openGPS result:" + z10, false, 4, (Object) null);
        r rVar = (r) roomListFragment.getMViewBinding();
        if (!(rVar == null || (b11 = rVar.getRoot()) == null)) {
            b11.post(new u1(roomListFragment));
        }
        roomListFragment.showLoadingView();
        RoomListBaseFragment.F0(roomListFragment, false, 1, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void V0(RoomListFragment roomListFragment) {
        roomListFragment.W0();
    }

    private final void W0() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (c.f50041a.f(activity, "android.permission.ACCESS_FINE_LOCATION")) {
                getCurrentLocation();
                return;
            }
            com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
            if (!bVar.b().getBoolean("key_list_lo_per_requested", false)) {
                bVar.b().putBoolean("key_list_lo_per_requested", true);
                requestLocationPermission();
            } else {
                addLocationHeaderView();
            }
            showLoadingView();
            RoomListBaseFragment.F0(this, false, 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void X0(RoomListFragment roomListFragment, View view) {
        RoomListAdapter u02 = roomListFragment.u0();
        if (u02 != null) {
            BaseQuickAdapter.y(u02, view, 1, 0, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit Y0(RoomListFragment roomListFragment, LocationPlace locationPlace) {
        Double d11;
        Double d12;
        Address address;
        if (locationPlace != null) {
            d11 = locationPlace.getLat();
        } else {
            d11 = null;
        }
        roomListFragment.f60361o = d11;
        if (locationPlace != null) {
            d12 = locationPlace.getLon();
        } else {
            d12 = null;
        }
        roomListFragment.f60362p = d12;
        if (locationPlace != null) {
            address = locationPlace.getLocationAddress();
        } else {
            address = null;
        }
        roomListFragment.f60363q = address;
        roomListFragment.showLoadingView();
        RoomListBaseFragment.F0(roomListFragment, false, 1, (Object) null);
        return Unit.f74408a;
    }

    private final e Z0() {
        return (e) this.f60367u.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit a1(RoomListFragment roomListFragment, RoomBean roomBean) {
        roomListFragment.removeEmptyView();
        roomListFragment.J0(roomBean);
        return Unit.f74408a;
    }

    private final void addLocationHeaderView() {
        if (this.f60364r == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(R$layout.layout_location_permission_header, (ViewGroup) null);
            ((TextView) inflate.findViewById(R$id.tv_allow)).setOnClickListener(new t1(this));
            RoomListAdapter u02 = u0();
            if (u02 != null) {
                Intrinsics.e(inflate);
                BaseQuickAdapter.y(u02, inflate, 0, 0, 4, (Object) null);
            }
            this.f60364r = inflate;
        }
    }

    /* access modifiers changed from: private */
    public static final e b1(RoomListFragment roomListFragment) {
        return new e(roomListFragment);
    }

    private final void c1() {
        o1 o1Var = new o1(this);
        String name = JoinRoomEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, o1Var);
    }

    private final void checkGPS() {
        if (Z0().b()) {
            a.C0299a.f(lg.a.f27369a, "RoomLocation", "GPS is open, checkPermission", false, 4, (Object) null);
            W0();
        } else if (getActivity() != null) {
            com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
            if (!bVar.b().getBoolean("key_list_lo_per_requested", false)) {
                bVar.b().putBoolean("key_list_lo_per_requested", true);
                Z0().a(new p1(this));
            } else {
                addLocationHeaderView();
            }
            showLoadingView();
            RoomListBaseFragment.F0(this, false, 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit d1(RoomListFragment roomListFragment, JoinRoomEvent joinRoomEvent) {
        RoomItem roomItem;
        List<Object> data;
        Intrinsics.h(joinRoomEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        RoomListAdapter u02 = roomListFragment.u0();
        int i11 = -1;
        if (u02 != null && (data = u02.getData()) != null) {
            Iterator<Object> it = data.iterator();
            int i12 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (Intrinsics.c(joinRoomEvent.getGroupId(), ((RoomItem) it.next()).getGroupId())) {
                    i11 = i12;
                    break;
                } else {
                    i12++;
                }
            }
        }
        if (i11 >= 0) {
            RoomListAdapter u03 = roomListFragment.u0();
            if (!(u03 == null || (roomItem = (RoomItem) u03.f0(i11)) == null)) {
                roomItem.setHasJoin(Boolean.valueOf(joinRoomEvent.getJoin()));
            }
            RoomListAdapter u04 = roomListFragment.u0();
            if (u04 != null) {
                u04.notifyItemChanged(i11, Boolean.valueOf(joinRoomEvent.getJoin()));
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit e1(RoomListFragment roomListFragment, boolean z10) {
        if (z10) {
            roomListFragment.removeLocationHeaderView();
            roomListFragment.getCurrentLocation();
        } else {
            roomListFragment.addLocationHeaderView();
        }
        return Unit.f74408a;
    }

    private final void getCurrentLocation() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            LocationPlaceHelper.f60465a.n(activity, new s1(this));
        }
    }

    private final void removeEmptyView() {
        View view = this.f60366t;
        if (view != null) {
            RoomListAdapter u02 = u0();
            if (u02 != null) {
                u02.J0(view);
            }
            this.f60366t = null;
        }
        View view2 = this.f60365s;
        if (view2 != null) {
            RoomListAdapter u03 = u0();
            if (u03 != null) {
                u03.J0(view2);
            }
            this.f60365s = null;
        }
    }

    private final void removeLocationHeaderView() {
        View view = this.f60364r;
        if (view != null) {
            RoomListAdapter u02 = u0();
            if (u02 != null) {
                u02.J0(view);
            }
            this.f60364r = null;
        }
    }

    private final void requestLocationPermission() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded() && !isDetached() && !isRemoving()) {
            LocationPlaceHelper.f60465a.t(activity, false, new v1(this));
        }
    }

    public void E0(boolean z10) {
        Integer num = this.f60360n;
        if (num != null) {
            int intValue = num.intValue();
            RoomViewModel v02 = v0();
            if (v02 != null) {
                String mPage = getMPage();
                if (mPage == null) {
                    mPage = "1";
                }
                v02.F(z10, intValue, mPage, getMPerPage(), this.f60361o, this.f60362p, this.f60363q);
            }
        }
    }

    public void checkToShowEmptyView() {
        View view;
        SwipeRefreshLayout b11;
        Integer num = this.f60360n;
        if (num != null && num.intValue() == -2) {
            if (!m.f34545a.e()) {
                view = getLocalNoNetworkView(false);
                this.f60366t = view;
            } else {
                view = getEmptyView(false);
                this.f60365s = view;
            }
            r rVar = (r) getMViewBinding();
            if (rVar != null && (b11 = rVar.getRoot()) != null) {
                b11.post(new r1(this, view));
                return;
            }
            return;
        }
        super.checkToShowEmptyView();
    }

    public void initListener() {
        c1();
    }

    public void initViewData() {
        Integer num;
        super.initViewData();
        Bundle arguments = getArguments();
        if (arguments != null) {
            num = Integer.valueOf(arguments.getInt("id", -1));
        } else {
            num = null;
        }
        this.f60360n = num;
        if (num != null && num.intValue() == -2) {
            checkGPS();
        }
    }

    public void initViewModel() {
        b0 J;
        super.initViewModel();
        RoomViewModel v02 = v0();
        if (v02 != null && (J = v02.J()) != null) {
            J.j(this, new b(new n1(this)));
        }
    }

    public void lazyLoadData() {
        Integer num = this.f60360n;
        if (num == null || num.intValue() != -2) {
            super.lazyLoadData();
        }
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                logPause();
            } else {
                logResume();
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public String pageName() {
        return "room_list";
    }

    public RoomListFrom w0() {
        return RoomListFrom.ROOM_LIST;
    }
}
