/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.content.Context;
import android.location.Address;
import android.os.BaseBundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import bq.r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.activity.k;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.adapter.RoomListAdapter;
import com.transsion.room.adapter.RoomListFrom;
import com.transsion.room.api.bean.LocationPlace;
import com.transsion.room.fragment.RoomListBaseFragment;
import com.transsion.room.fragment.RoomListFragment$a;
import com.transsion.room.fragment.RoomListFragment$b;
import com.transsion.room.fragment.n1;
import com.transsion.room.fragment.o1;
import com.transsion.room.fragment.p1;
import com.transsion.room.fragment.q1;
import com.transsion.room.fragment.r1;
import com.transsion.room.fragment.s1;
import com.transsion.room.fragment.t1;
import com.transsion.room.fragment.u1;
import com.transsion.room.fragment.v1;
import com.transsion.room.helper.LocationPlaceHelper;
import com.transsion.room.helper.e;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import nh.m;
import ye.c;

public final class RoomListFragment
extends RoomListBaseFragment {
    public static final RoomListFragment$a v;
    private Integer n;
    private Double o;
    private Double p;
    private Address q;
    private View r;
    private View s;
    private View t;
    private final Lazy u;

    static {
        RoomListFragment$a roomListFragment$a;
        v = roomListFragment$a = new RoomListFragment$a(null);
    }

    public RoomListFragment() {
        Object object = new q1(this);
        this.u = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void K0(RoomListFragment roomListFragment, View view) {
        RoomListFragment.T0(roomListFragment, view);
    }

    public static /* synthetic */ e L0(RoomListFragment roomListFragment) {
        return RoomListFragment.b1(roomListFragment);
    }

    public static /* synthetic */ Unit M0(RoomListFragment roomListFragment, JoinRoomEvent joinRoomEvent) {
        return RoomListFragment.d1(roomListFragment, joinRoomEvent);
    }

    public static /* synthetic */ Unit N0(RoomListFragment roomListFragment, RoomBean roomBean) {
        return RoomListFragment.a1(roomListFragment, roomBean);
    }

    public static /* synthetic */ Unit O0(RoomListFragment roomListFragment, boolean bl) {
        return RoomListFragment.e1(roomListFragment, bl);
    }

    public static /* synthetic */ void P0(RoomListFragment roomListFragment) {
        RoomListFragment.V0(roomListFragment);
    }

    public static /* synthetic */ Unit Q0(RoomListFragment roomListFragment, boolean bl) {
        return RoomListFragment.U0(roomListFragment, bl);
    }

    public static /* synthetic */ void R0(RoomListFragment roomListFragment, View view) {
        RoomListFragment.X0(roomListFragment, view);
    }

    public static /* synthetic */ Unit S0(RoomListFragment roomListFragment, LocationPlace locationPlace) {
        return RoomListFragment.Y0(roomListFragment, locationPlace);
    }

    private static final void T0(RoomListFragment roomListFragment, View view) {
        roomListFragment.requestLocationPermission();
    }

    private static final Unit U0(RoomListFragment roomListFragment, boolean bl) {
        Object object = a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("openGPS result:");
        charSequence.append(bl);
        String string2 = charSequence.toString();
        int n8 = 4;
        charSequence = "RoomLocation";
        a$a.f((a$a)object, (String)charSequence, string2, false, n8, null);
        Object object2 = (r)roomListFragment.getMViewBinding();
        if (object2 != null && (object2 = ((r)object2).b()) != null) {
            object = new u1(roomListFragment);
            ((View)object2).post((Runnable)object);
        }
        roomListFragment.showLoadingView();
        RoomListBaseFragment.F0(roomListFragment, false, 1, null);
        return Unit.a;
    }

    private static final void V0(RoomListFragment roomListFragment) {
        roomListFragment.W0();
    }

    private final void W0() {
        Object object = this.getActivity();
        if (object == null) {
            return;
        }
        Object object2 = c.a;
        String string2 = "android.permission.ACCESS_FINE_LOCATION";
        boolean bl = ((c)object2).f((Context)object, string2);
        if (bl) {
            this.getCurrentLocation();
        } else {
            object = b.a;
            object2 = ((b)object).b();
            string2 = "key_list_lo_per_requested";
            boolean bl2 = ((MMKV)object2).getBoolean(string2, false);
            int n8 = 1;
            if (!bl2) {
                object = ((b)object).b();
                ((MMKV)object).putBoolean(string2, n8 != 0);
                this.requestLocationPermission();
            } else {
                this.addLocationHeaderView();
            }
            this.showLoadingView();
            bl = false;
            object = null;
            RoomListBaseFragment.F0(this, false, n8, null);
        }
    }

    private static final void X0(RoomListFragment roomListFragment, View view) {
        RoomListAdapter roomListAdapter = roomListFragment.u0();
        if (roomListAdapter != null) {
            int n8 = 4;
            int n9 = 1;
            BaseQuickAdapter.y(roomListAdapter, view, n9, 0, n8, null);
        }
    }

    private static final Unit Y0(RoomListFragment roomListFragment, LocationPlace object) {
        Double d9 = object != null ? ((LocationPlace)object).getLat() : null;
        roomListFragment.o = d9;
        d9 = object != null ? ((LocationPlace)object).getLon() : null;
        roomListFragment.p = d9;
        object = object != null ? ((LocationPlace)object).getLocationAddress() : null;
        roomListFragment.q = object;
        roomListFragment.showLoadingView();
        RoomListBaseFragment.F0(roomListFragment, false, 1, null);
        return Unit.a;
    }

    private final e Z0() {
        return (e)this.u.getValue();
    }

    private static final Unit a1(RoomListFragment roomListFragment, RoomBean roomBean) {
        roomListFragment.removeEmptyView();
        roomListFragment.J0(roomBean);
        return Unit.a;
    }

    private final void addLocationHeaderView() {
        Object object = this.r;
        if (object == null) {
            object = LayoutInflater.from(this.getContext());
            int n8 = R$layout.layout_location_permission_header;
            object = ((LayoutInflater)object).inflate(n8, null);
            n8 = R$id.tv_allow;
            TextView textView = (TextView)((View)object).findViewById(n8);
            t1 t12 = new t1(this);
            textView.setOnClickListener(t12);
            RoomListAdapter roomListAdapter = this.u0();
            if (roomListAdapter != null) {
                Intrinsics.e(object);
                int n9 = 4;
                BaseQuickAdapter.y(roomListAdapter, (View)object, 0, 0, n9, null);
            }
            this.r = object;
        }
    }

    private static final e b1(RoomListFragment roomListFragment) {
        e e9 = new e(roomListFragment);
        return e9;
    }

    private final void c1() {
        o1 o12 = new o1(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = JoinRoomEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, o12);
    }

    private final void checkGPS() {
        Object object = this.Z0();
        boolean bl = ((e)object).b();
        if (bl) {
            a$a a$a = a.a;
            int n8 = 4;
            String string2 = "RoomLocation";
            String string3 = "GPS is open, checkPermission";
            boolean bl2 = false;
            a$a.f(a$a, string2, string3, false, n8, null);
            this.W0();
        } else {
            object = this.getActivity();
            if (object != null) {
                object = b.a;
                Object object2 = ((b)object).b();
                String string4 = "key_list_lo_per_requested";
                Object var6_9 = null;
                boolean bl3 = ((MMKV)object2).getBoolean(string4, false);
                int n9 = 1;
                if (!bl3) {
                    ((b)object).b().putBoolean(string4, n9 != 0);
                    object = this.Z0();
                    object2 = new p1(this);
                    ((e)object).a((Function1)object2);
                } else {
                    this.addLocationHeaderView();
                }
                this.showLoadingView();
                bl = false;
                object = null;
                RoomListBaseFragment.F0(this, false, n9, null);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit d1(RoomListFragment object, JoinRoomEvent serializable) {
        Boolean bl;
        Intrinsics.h(serializable, "value");
        Object object2 = ((RoomListBaseFragment)object).u0();
        int n9 = -1;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            boolean bl2;
            object2 = object2.iterator();
            boolean n8 = false;
            bl = null;
            while (bl2 = object2.hasNext()) {
                void var4_5;
                Object object3 = (RoomItem)object2.next();
                String string2 = ((JoinRoomEvent)serializable).getGroupId();
                bl2 = Intrinsics.c(string2, object3 = ((RoomItem)object3).getGroupId());
                if (bl2) {
                    n9 = var4_5;
                    break;
                }
                ++var4_5;
            }
        }
        if (n9 >= 0) {
            object2 = ((RoomListBaseFragment)object).u0();
            if (object2 != null && (object2 = (RoomItem)((BaseQuickAdapter)object2).f0(n9)) != null) {
                boolean bl3 = ((JoinRoomEvent)serializable).getJoin();
                bl = bl3;
                ((RoomItem)object2).setHasJoin(bl);
            }
            if ((object = ((RoomListBaseFragment)object).u0()) != null) {
                boolean bl4 = ((JoinRoomEvent)serializable).getJoin();
                serializable = Boolean.valueOf(bl4);
                ((RecyclerView$Adapter)object).notifyItemChanged(n9, serializable);
            }
        }
        return Unit.a;
    }

    private static final Unit e1(RoomListFragment roomListFragment, boolean bl) {
        if (bl) {
            roomListFragment.removeLocationHeaderView();
            roomListFragment.getCurrentLocation();
        } else {
            roomListFragment.addLocationHeaderView();
        }
        return Unit.a;
    }

    private final void getCurrentLocation() {
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null) {
            return;
        }
        LocationPlaceHelper locationPlaceHelper = LocationPlaceHelper.a;
        s1 s12 = new s1(this);
        locationPlaceHelper.n(fragmentActivity, s12);
    }

    private final void removeEmptyView() {
        RoomListAdapter roomListAdapter;
        View view = this.t;
        if (view != null) {
            roomListAdapter = this.u0();
            if (roomListAdapter != null) {
                roomListAdapter.J0(view);
            }
            this.t = null;
        }
        if ((view = this.s) != null) {
            roomListAdapter = this.u0();
            if (roomListAdapter != null) {
                roomListAdapter.J0(view);
            }
            this.s = null;
        }
    }

    private final void removeLocationHeaderView() {
        View view = this.r;
        if (view != null) {
            RoomListAdapter roomListAdapter = this.u0();
            if (roomListAdapter != null) {
                roomListAdapter.J0(view);
            }
            view = null;
            this.r = null;
        }
    }

    private final void requestLocationPermission() {
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null) {
            return;
        }
        boolean bl = this.isAdded();
        if (bl && !(bl = this.isDetached()) && !(bl = this.isRemoving())) {
            LocationPlaceHelper locationPlaceHelper = LocationPlaceHelper.a;
            v1 v12 = new v1(this);
            locationPlaceHelper.t(fragmentActivity, false, v12);
        }
    }

    public void E0(boolean bl) {
        Object object = this.n;
        if (object != null) {
            int n8 = ((Number)object).intValue();
            RoomViewModel roomViewModel = this.v0();
            if (roomViewModel != null) {
                object = this.getMPage();
                if (object == null) {
                    object = "1";
                }
                int n9 = this.getMPerPage();
                Double d9 = this.o;
                Double d10 = this.p;
                Address address = this.q;
                roomViewModel.F(bl, n8, (String)object, n9, d9, d10, address);
            }
        }
    }

    public void checkToShowEmptyView() {
        int n8;
        int n9;
        Object object = this.n;
        if (object != null && (n9 = ((Integer)object).intValue()) == (n8 = -2)) {
            object = m.a;
            n9 = ((m)object).e() ? 1 : 0;
            n8 = 0;
            Object object2 = null;
            if (n9 == 0) {
                this.t = object = this.getLocalNoNetworkView(false);
            } else {
                this.s = object = this.getEmptyView(false);
            }
            object2 = (r)this.getMViewBinding();
            if (object2 != null && (object2 = ((r)object2).b()) != null) {
                r1 r12 = new r1(this, (View)object);
                ((View)object2).post(r12);
            }
        } else {
            super.checkToShowEmptyView();
        }
    }

    public void initListener() {
        this.c1();
    }

    public void initViewData() {
        int n8;
        int n9;
        super.initViewData();
        Object object = this.getArguments();
        if (object != null) {
            String string2 = "id";
            int n10 = -1;
            n9 = ((BaseBundle)object).getInt(string2, n10);
            object = n9;
        } else {
            n9 = 0;
            object = null;
        }
        this.n = object;
        if (object != null && (n9 = ((Integer)object).intValue()) == (n8 = -2)) {
            this.checkGPS();
        }
    }

    public void initViewModel() {
        super.initViewModel();
        Object object = this.v0();
        if (object != null && (object = ((RoomViewModel)object).J()) != null) {
            n1 n12 = new n1(this);
            RoomListFragment$b roomListFragment$b = new RoomListFragment$b(n12);
            ((LiveData)object).j(this, roomListFragment$b);
        }
    }

    public void lazyLoadData() {
        int n8;
        int n9;
        Integer n10 = this.n;
        if (n10 == null || (n9 = n10.intValue()) != (n8 = -2)) {
            super.lazyLoadData();
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
        k.h(null, this, bl, null, 9, null);
    }

    public String pageName() {
        return "room_list";
    }

    public RoomListFrom w0() {
        return RoomListFrom.ROOM_LIST;
    }
}

