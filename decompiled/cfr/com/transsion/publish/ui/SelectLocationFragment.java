/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import ak.s;
import android.app.Activity;
import android.content.Context;
import android.location.Address;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.publish.R$layout;
import com.transsion.publish.R$string;
import com.transsion.publish.adapter.SelectLocationAdapter;
import com.transsion.publish.ui.SelectLocationFragment$a;
import com.transsion.publish.ui.SelectLocationFragment$b;
import com.transsion.publish.ui.r0;
import com.transsion.publish.ui.s0;
import com.transsion.publish.ui.t0;
import com.transsion.publish.ui.u0;
import com.transsion.publish.ui.v0;
import com.transsion.publish.ui.w0;
import com.transsion.publish.ui.x0;
import com.transsion.publish.ui.y0;
import com.transsion.publish.viewmodel.LocationPlaceViewModel;
import com.transsion.room.api.IRoomApi;
import com.transsion.room.api.bean.LocationPlace;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import fp.a;
import hp.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import p6.d;
import sm.f;

public final class SelectLocationFragment
extends PageStatusFragment {
    public static final SelectLocationFragment$a k;
    private SelectLocationAdapter a;
    private LocationPlaceViewModel b;
    private Double c;
    private Double d;
    private String e;
    private LocationPlace f;
    private View g;
    private int h;
    private aq.a i;
    private final Lazy j;

    static {
        SelectLocationFragment$a selectLocationFragment$a;
        k = selectLocationFragment$a = new SelectLocationFragment$a(null);
    }

    public SelectLocationFragment() {
        Object object = new r0();
        this.j = object = LazyKt.b((Function0)object);
    }

    private final void A0() {
        Object object;
        Object object2;
        Object object3 = this.a;
        if (object3 != null) {
            object2 = this.c;
            object = this.d;
            ((SelectLocationAdapter)object3).D1((Double)object2, (Double)object);
        }
        Object object4 = lg.a.a;
        int n8 = this.h;
        object2 = new StringBuilder();
        object = "Select--- get location success, placeType:";
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(n8);
        object3 = ", do next";
        ((StringBuilder)object2).append((String)object3);
        String string2 = ((StringBuilder)object2).toString();
        int n9 = 4;
        String string3 = "LocationS";
        a$a.f((a$a)object4, string3, string2, false, n9, null);
        n8 = this.h;
        if (n8 != 0) {
            int n10 = 1;
            if (n8 != n10) {
                n10 = 2;
                if (n8 == n10) {
                    this.z0(n10);
                }
            } else {
                this.F0();
            }
        } else {
            this.r0();
        }
        object3 = this.c;
        if (object3 != null && (object3 = this.d) != null) {
            object3 = com.transsion.baselib.report.launch.b.a.b();
            object2 = this.c;
            object = this.d;
            object4 = new StringBuilder();
            ((StringBuilder)object4).append(object2);
            ((StringBuilder)object4).append(",");
            ((StringBuilder)object4).append(object);
            object2 = ((StringBuilder)object4).toString();
            object = "key_lo_last_lat_lon";
            ((MMKV)object3).putString((String)object, (String)object2);
        }
    }

    private final void B0(LocationPlace object) {
        a a9 = new a();
        Object object2 = 8;
        a9.o((Integer)object2);
        int n8 = 1;
        object2 = n8;
        a9.n((Integer)object2);
        a9.q((LocationPlace)object);
        object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = a.class.getName();
        String string2 = "getName(...)";
        Intrinsics.g(object2, string2);
        long l8 = 0L;
        ((FlowEventBus)object).postEvent((String)object2, a9, l8);
        object = this.getActivity();
        if (object != null) {
            ((Activity)object).finish();
        }
    }

    private static final Unit C0(SelectLocationFragment object, LocationPlace object2) {
        if (object2 == null) {
            a$a a$a = lg.a.a;
            int n8 = 4;
            String string2 = "LocationS";
            String string3 = "Select--- get location fail";
            a$a.f(a$a, string2, string3, false, n8, null);
            ((PageStatusFragment)object).showContentView();
            object2 = ((SelectLocationFragment)object).a;
            if (object2 != null) {
                a$a = null;
                object = ((PageStatusFragment)object).getErrorView(false);
                ((BaseQuickAdapter)object2).Y0((View)object);
            }
            return Unit.a;
        }
        Object object3 = ((LocationPlace)object2).getLat();
        ((SelectLocationFragment)object).c = object3;
        object3 = ((LocationPlace)object2).getLon();
        ((SelectLocationFragment)object).d = object3;
        object3 = ((LocationPlace)object2).getLocationAddress();
        object3 = object3 != null ? ((Address)object3).getCountryCode() : null;
        ((SelectLocationFragment)object).e = object3;
        ((SelectLocationFragment)object).f = object2;
        ((SelectLocationFragment)object).A0();
        return Unit.a;
    }

    private final void D0() {
        Double d9 = this.c;
        if (d9 != null) {
            double d10 = d9;
            d9 = this.d;
            if (d9 != null) {
                double d11 = d9;
                IRoomApi iRoomApi = this.getMRoomApi();
                if (iRoomApi != null) {
                    y0 y02 = new y0(this);
                    iRoomApi.e(d10, d11, y02);
                }
            }
        }
    }

    private static final Unit E0(SelectLocationFragment selectLocationFragment, List arrayList) {
        int n8;
        Object object = arrayList;
        object = arrayList;
        if (object != null && (n8 = object.isEmpty()) == 0) {
            boolean bl;
            Object object2 = arrayList;
            object2 = ((Iterable)arrayList).iterator();
            while (bl = object2.hasNext()) {
                LocationPlace locationPlace = (LocationPlace)object2.next();
                String string2 = selectLocationFragment.e;
                locationPlace.setCountryCode(string2);
            }
            object2 = selectLocationFragment.b;
            if (object2 != null) {
                ((LocationPlaceViewModel)object2).o(arrayList);
            }
            arrayList = new ArrayList<Object>();
            arrayList.addAll((Collection<Object>)object);
            object = selectLocationFragment.f;
            if (object != null && (object2 = ((LocationPlace)object).getName()) != null && (n8 = object2.length()) != 0 && (object2 = ((LocationPlace)object).getDistance()) != null && (n8 = object2.length()) != 0) {
                arrayList.add(object);
            }
            selectLocationFragment.G0(arrayList);
        } else {
            arrayList = null;
            selectLocationFragment.z0(0);
        }
        return Unit.a;
    }

    private final void F0() {
        LocationPlaceViewModel locationPlaceViewModel = this.b;
        if (locationPlaceViewModel != null) {
            Double d9 = this.c;
            double d10 = 0.0;
            double d11 = d9 != null ? d9 : d10;
            d9 = d11;
            Double d12 = this.d;
            if (d12 != null) {
                d10 = d12;
            }
            Double d13 = d10;
            locationPlaceViewModel.k(d9, d13);
        }
    }

    private final void G0(List collection) {
        this.showContentView();
        boolean bl = collection.isEmpty();
        if (bl) {
            this.showEmptyView(false);
            return;
        }
        SelectLocationAdapter selectLocationAdapter = this.a;
        if (selectLocationAdapter != null) {
            collection = CollectionsKt.U0(collection);
            selectLocationAdapter.n1(collection);
        }
    }

    private final void checkGPS() {
        boolean bl;
        boolean bl2;
        Object object = this.i;
        if (object != null && (bl2 = object.b()) == (bl = true)) {
            object = this.d;
            if (object != null && (object = this.c) != null) {
                a$a a$a = lg.a.a;
                object = "Select---GPS is open, location not null";
                String[] stringArray = new String[]{object};
                int n8 = 4;
                String string2 = "LocationS";
                a$a.r(a$a, string2, stringArray, false, n8, null);
                this.A0();
            } else {
                a$a a$a = lg.a.a;
                object = "Select---GPS is open, location null, get location----";
                String[] stringArray = new String[]{object};
                int n9 = 4;
                String string3 = "LocationS";
                a$a.r(a$a, string3, stringArray, false, n9, null);
                this.requestCurrentLocation();
            }
        } else {
            object = (i)this.getMViewBinding();
            if (object != null && (object = ((i)object).b) != null) {
                jg.c.k((View)object);
            }
        }
    }

    private final IRoomApi getMRoomApi() {
        return (IRoomApi)this.j.getValue();
    }

    public static /* synthetic */ Unit j0(SelectLocationFragment selectLocationFragment, List list2) {
        return SelectLocationFragment.x0(selectLocationFragment, list2);
    }

    public static /* synthetic */ void k0(SelectLocationFragment selectLocationFragment, View view) {
        SelectLocationFragment.u0(selectLocationFragment, view);
    }

    public static /* synthetic */ Unit l0(SelectLocationFragment selectLocationFragment, List list2) {
        return SelectLocationFragment.E0(selectLocationFragment, list2);
    }

    public static /* synthetic */ Unit m0(SelectLocationFragment selectLocationFragment, boolean bl) {
        return SelectLocationFragment.v0(selectLocationFragment, bl);
    }

    private static final IRoomApi mRoomApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (IRoomApi)TheRouter.d(IRoomApi.class, objectArray);
    }

    public static /* synthetic */ Unit n0(SelectLocationFragment selectLocationFragment, LocationPlace locationPlace) {
        return SelectLocationFragment.C0(selectLocationFragment, locationPlace);
    }

    public static /* synthetic */ void o0(SelectLocationFragment selectLocationFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SelectLocationFragment.w0(selectLocationFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ IRoomApi p0() {
        return SelectLocationFragment.mRoomApi_delegate$lambda$0();
    }

    public static /* synthetic */ Unit q0(SelectLocationFragment selectLocationFragment, List list2) {
        return SelectLocationFragment.y0(selectLocationFragment, list2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void r0() {
        Object object = lg.a.a;
        int n8 = 4;
        Double d9 = null;
        float f9 = 0.0f;
        a$a.f((a$a)object, "LocationS", "Select--- client, getCache", false, n8, null);
        object = com.transsion.baselib.report.launch.b.a.b();
        Object object2 = "key_lo_last_lat_lon";
        int n9 = 0;
        String string2 = null;
        Object object3 = ((MMKV)object).getString((String)object2, null);
        int n10 = 1;
        if (object3 != null) {
            block12: {
                block11: {
                    block10: {
                        try {
                            object2 = Result.Companion;
                            object2 = ",";
                            Object object4 = new String[]{object2};
                            int n11 = 6;
                            d9 = null;
                            s s8 = null;
                            object2 = StringsKt.S0((CharSequence)object3, (String[])object4, false, 0, n11, null);
                            n9 = object2.isEmpty();
                            if (n9 == 0) {
                                n9 = 0;
                                string2 = null;
                                object3 = object2.get(0);
                                object3 = (String)object3;
                                object3 = StringsKt.s((String)object3);
                                object2 = object2.get(n10);
                                object2 = (String)object2;
                                object2 = StringsKt.s((String)object2);
                                object4 = this.c;
                                if (object4 != null && (d9 = this.d) != null && object3 != null && object2 != null) {
                                    double d10;
                                    double d11;
                                    s8 = s.a;
                                    Intrinsics.e(object4);
                                    double d12 = (Double)object4;
                                    object4 = this.d;
                                    Intrinsics.e(object4);
                                    double d13 = (Double)object4;
                                    float f10 = s8.b(d12, d13, d11 = ((Double)object3).doubleValue(), d10 = ((Double)object2).doubleValue());
                                    float f11 = f10 - (f9 = 30000.0f);
                                    float f12 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
                                    if (f12 > 0) break block10;
                                }
                            }
                            n9 = n10;
                        }
                        catch (Throwable throwable) {
                            n9 = n10;
                            break block11;
                        }
                    }
                    try {
                        object2 = Unit.a;
                        object2 = Result.constructor-impl(object2);
                        break block12;
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
                object3 = Result.Companion;
                object2 = Result.constructor-impl(ResultKt.a((Throwable)object2));
            }
            Result.box-impl(object2);
        } else {
            n9 = n10;
        }
        if (n9 != 0) {
            object = this.b;
            if (object == null) return;
            ((LocationPlaceViewModel)object).i();
            return;
        }
        object2 = lg.a.a;
        string2 = "LocationS";
        object3 = "Select--- client \u5df2\u8d85\u8ddd\u79bb\uff0c\u6e05\u9664\u7f13\u5b58\uff0c\u4f7f\u7528 getNearbyPlaces";
        ((a$a)object2).c(string2, (String)object3, n10 != 0);
        object = this.b;
        if (object != null) {
            ((LocationPlaceViewModel)object).h();
        }
        this.D0();
    }

    private final void requestCurrentLocation() {
        this.showLoadingView();
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null) {
            return;
        }
        IRoomApi iRoomApi = this.getMRoomApi();
        if (iRoomApi != null) {
            w0 w02 = new w0(this);
            iRoomApi.b(fragmentActivity, w02);
        }
    }

    private final void t0() {
        Object object = sm.f.c.a();
        String string2 = "sa_use_server_place";
        int n8 = 1;
        object = (object = ((f)object).c(string2, n8 != 0)) != null ? ((ConfigBean)object).getValue() : null;
        int n9 = 0;
        string2 = null;
        if (object != null && (n8 = object.length()) != 0 && (object = StringsKt.v((String)object)) != null) {
            n9 = (Integer)object;
        }
        this.h = n9;
    }

    private static final void u0(SelectLocationFragment selectLocationFragment, View object) {
        Object object2 = lg.a.a;
        int n8 = 4;
        String string2 = "LocationS";
        String string3 = "Select--- openGPS click";
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        object = selectLocationFragment.getActivity();
        if (object != null && (object = selectLocationFragment.i) != null) {
            object2 = new x0(selectLocationFragment);
            object.a((Function1)object2);
        }
    }

    private static final Unit v0(SelectLocationFragment object, boolean bl) {
        Object object2;
        if (bl) {
            object2 = (i)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((i)object2).b) != null) {
                jg.c.g((View)object2);
            }
            super.requestCurrentLocation();
        } else if ((object = (i)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((i)object).b) != null) {
            jg.c.k((View)object);
        }
        object2 = lg.a.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("Select--- openGPS result:");
        ((StringBuilder)object).append(bl);
        String string2 = ((StringBuilder)object).toString();
        a$a.f((a$a)object2, "LocationS", string2, false, 4, null);
        return Unit.a;
    }

    private static final void w0(SelectLocationFragment selectLocationFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 500L;
        n9 = c9.a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        n9 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof LocationPlace;
        if ((object = n9 != 0 ? (LocationPlace)object : null) == null) {
            return;
        }
        selectLocationFragment.B0((LocationPlace)object);
    }

    private static final Unit x0(SelectLocationFragment selectLocationFragment, List object) {
        boolean bl;
        Object object2 = object;
        object2 = (Collection)object;
        String string2 = "LocationS";
        boolean bl2 = true;
        if (object2 != null && !(bl = object2.isEmpty())) {
            int n8;
            object2 = CollectionsKt.U0((Collection)object2);
            a$a a$a = lg.a.a;
            int n9 = object.size();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "Select--- server,\u6709\u6570\u636e\u5c55\u793a\uff0ccount:";
            stringBuilder.append(string3);
            stringBuilder.append(n9);
            object = stringBuilder.toString();
            a$a.c(string2, (String)object, bl2);
            object = selectLocationFragment.f;
            if (object != null && (string2 = ((LocationPlace)object).getName()) != null && (n8 = string2.length()) != 0 && (string2 = ((LocationPlace)object).getDistance()) != null && (n8 = string2.length()) != 0) {
                n8 = 0;
                string2 = null;
                object2.add(0, object);
            }
            selectLocationFragment.G0((List)object2);
        } else {
            object = lg.a.a;
            object2 = "Select--- server, \u65e0\u6570\u636e";
            ((a$a)object).c(string2, (String)object2, bl2);
            selectLocationFragment.z0(bl2 ? 1 : 0);
        }
        return Unit.a;
    }

    private static final Unit y0(SelectLocationFragment selectLocationFragment, List object) {
        boolean bl;
        Object object2 = object;
        object2 = (Collection)object;
        int n8 = 1;
        String string2 = "LocationS";
        if (object2 != null && !(bl = object2.isEmpty())) {
            String string3;
            object2 = CollectionsKt.U0((Collection)object2);
            a$a a$a = lg.a.a;
            int n9 = object.size();
            StringBuilder stringBuilder = new StringBuilder();
            String string4 = "Select--- client, \u6709\u7f13\u5b58\uff0c\u4f7f\u7528\u7f13\u5b58\u6570\u636e\uff0ccount:";
            stringBuilder.append(string4);
            stringBuilder.append(n9);
            object = stringBuilder.toString();
            a$a.c(string2, (String)object, n8 != 0);
            object = selectLocationFragment.f;
            if (object != null && (string3 = ((LocationPlace)object).getName()) != null && (n8 = string3.length()) != 0 && (string3 = ((LocationPlace)object).getDistance()) != null && (n8 = string3.length()) != 0) {
                n8 = 0;
                string3 = null;
                object2.add(0, object);
            }
            selectLocationFragment.G0((List)object2);
        } else {
            object = lg.a.a;
            object2 = "Select--- client \u65e0\u7f13\u5b58 getNearbyPlaces";
            ((a$a)object).c(string2, (String)object2, n8 != 0);
            selectLocationFragment.D0();
        }
        return Unit.a;
    }

    private final void z0(int n8) {
        int n9;
        String string2;
        ArrayList<LocationPlace> arrayList = new ArrayList<LocationPlace>();
        LocationPlace locationPlace = this.f;
        if (locationPlace != null && (string2 = locationPlace.getName()) != null && (n9 = string2.length()) != 0 && (string2 = locationPlace.getDistance()) != null && (n9 = string2.length()) != 0) {
            arrayList.add(locationPlace);
        }
        this.G0(arrayList);
    }

    public String getEmptyDescText() {
        Object object = Utils.a();
        int n8 = R$string.location_fail_tips;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        return object;
    }

    public View getLoadingView() {
        Object object = this.g;
        if (object == null) {
            object = LayoutInflater.from(this.requireContext());
            int n8 = R$layout.layout_select_location_loading;
            FrameLayout frameLayout = this.getFlStateView();
            this.g = object = ((LayoutInflater)object).inflate(n8, (ViewGroup)frameLayout, false);
        }
        return this.g;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        Object object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).d) != null) {
            t0 t02 = new t0(this);
            ((View)object).setOnClickListener(t02);
        }
    }

    public void initViewData() {
        this.t0();
        Object object = new SelectLocationAdapter();
        Object object2 = new s0(this);
        ((BaseQuickAdapter)object).w1((d)object2);
        this.a = object;
        object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).c) != null) {
            Context context = ((View)object).getContext();
            object2 = new NpaLinearLayoutManager(context);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = this.a;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
    }

    public void initViewModel() {
        Object object = new androidx.lifecycle.v0(this);
        object = (LocationPlaceViewModel)((androidx.lifecycle.v0)object).a(LocationPlaceViewModel.class);
        b0 b02 = ((LocationPlaceViewModel)object).l();
        Function1 function1 = new u0(this);
        SelectLocationFragment$b selectLocationFragment$b = new SelectLocationFragment$b(function1);
        b02.j(this, selectLocationFragment$b);
        b02 = ((LocationPlaceViewModel)object).j();
        function1 = new v0(this);
        selectLocationFragment$b = new SelectLocationFragment$b(function1);
        b02.j(this, selectLocationFragment$b);
        this.b = object;
        this.checkGPS();
    }

    public void onCreate(Bundle object) {
        int n8;
        Object object2;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        aq.a a9 = null;
        if (object != null) {
            object2 = "location_data";
            object = ((Bundle)object).getSerializable((String)object2);
        } else {
            n8 = 0;
            object = null;
        }
        boolean bl = object instanceof LocationPlace;
        if (bl) {
            object = (LocationPlace)object;
        } else {
            n8 = 0;
            object = null;
        }
        this.f = object;
        object2 = lg.a.a;
        if (object != null) {
            object = ((LocationPlace)object).getLat();
        } else {
            n8 = 0;
            object = null;
        }
        Object object3 = this.f;
        object3 = object3 != null ? ((LocationPlace)object3).getLon() : null;
        Object object4 = this.f;
        object4 = object4 != null ? ((LocationPlace)object4).getName() : null;
        Object object5 = this.f;
        object5 = object5 != null ? ((LocationPlace)object5).getDistance() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Select--- onCreate, lat:");
        stringBuilder.append(object);
        stringBuilder.append(", lon\uff1a");
        stringBuilder.append(object3);
        stringBuilder.append(" name:");
        stringBuilder.append((String)object4);
        stringBuilder.append(",distance:");
        stringBuilder.append((String)object5);
        object4 = stringBuilder.toString();
        int n9 = 4;
        object3 = "LocationS";
        object5 = null;
        a$a.v((a$a)object2, (String)object3, (String)object4, false, n9, null);
        object = this.f;
        if (object != null) {
            if (object != null) {
                object = ((LocationPlace)object).getDistance();
            } else {
                n8 = 0;
                object = null;
            }
            if ((object == null || (n8 = ((CharSequence)object).length()) == 0) && (object = this.f) != null) {
                object2 = "<1m";
                ((LocationPlace)object).setDistance((String)object2);
            }
            if ((object = this.f) != null) {
                object = ((LocationPlace)object).getLat();
            } else {
                n8 = 0;
                object = null;
            }
            this.c = (Double)object;
            object = this.f;
            if (object != null) {
                object = ((LocationPlace)object).getLon();
            } else {
                n8 = 0;
                object = null;
            }
            this.d = (Double)object;
            object = this.f;
            if (object != null) {
                object = ((LocationPlace)object).getCountryCode();
            } else {
                n8 = 0;
                object = null;
            }
            this.e = (String)object;
        }
        if ((object = this.getMRoomApi()) != null) {
            a9 = object.f(this);
        }
        this.i = a9;
    }

    public void retryLoadData() {
        this.requestCurrentLocation();
    }

    public i s0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = hp.i.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

