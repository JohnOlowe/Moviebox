/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.location.Address;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import aq.a;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.ui.adapter.PostAdapterFrom;
import com.transsion.postdetail.ui.adapter.i;
import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment;
import com.transsion.postdetail.ui.fragment.RoomPostNearbyFragment$a;
import com.transsion.postdetail.ui.fragment.RoomPostNearbyFragment$b;
import com.transsion.postdetail.ui.fragment.a5;
import com.transsion.postdetail.ui.fragment.q4;
import com.transsion.postdetail.ui.fragment.r4;
import com.transsion.postdetail.ui.fragment.s4;
import com.transsion.postdetail.ui.fragment.t4;
import com.transsion.postdetail.ui.fragment.u4;
import com.transsion.postdetail.ui.fragment.v4;
import com.transsion.postdetail.ui.fragment.w4;
import com.transsion.postdetail.ui.fragment.x4;
import com.transsion.postdetail.ui.fragment.y4;
import com.transsion.postdetail.ui.fragment.z4;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import com.transsion.room.api.IRoomApi;
import com.transsion.room.api.bean.LocationPlace;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import nh.m;
import so.s;
import ye.c;

public final class RoomPostNearbyFragment
extends RoomPostBaseFragment {
    public static final RoomPostNearbyFragment$a Companion;
    private static final String KEY_PERMISSION_REQUESTED = "key_lo_per_requested";
    public static final String SUBPAGE_NAME = "room_home_nearby";
    public static final String TAG = "RoomPostNearby";
    private Address address;
    private boolean isInsertRoom;
    private boolean isRoomListRequested;
    private Double lat;
    private View locationPermissionHeaderView;
    private Double lon;
    private View mEmptyView;
    private a mGpsServiceHelper;
    private View mNoNetView;
    private final Lazy mRoomApi$delegate;

    static {
        RoomPostNearbyFragment$a roomPostNearbyFragment$a;
        Companion = roomPostNearbyFragment$a = new RoomPostNearbyFragment$a(null);
    }

    public RoomPostNearbyFragment() {
        Object object = new v4();
        this.mRoomApi$delegate = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void C0(RoomPostNearbyFragment roomPostNearbyFragment) {
        RoomPostNearbyFragment.checkGPS$lambda$6$lambda$5(roomPostNearbyFragment);
    }

    public static /* synthetic */ Unit D0(RoomPostNearbyFragment roomPostNearbyFragment, boolean bl) {
        return RoomPostNearbyFragment.requestLocationPermission$lambda$7(roomPostNearbyFragment, bl);
    }

    public static /* synthetic */ void E0(RoomPostNearbyFragment roomPostNearbyFragment, View view) {
        RoomPostNearbyFragment.checkToShowEmptyView$lambda$16(roomPostNearbyFragment, view);
    }

    public static /* synthetic */ Unit F0(RoomPostNearbyFragment roomPostNearbyFragment, PostSubjectBean postSubjectBean) {
        return RoomPostNearbyFragment.initViewModel$lambda$1(roomPostNearbyFragment, postSubjectBean);
    }

    public static /* synthetic */ Unit G0(RoomPostNearbyFragment roomPostNearbyFragment, RoomBean roomBean) {
        return RoomPostNearbyFragment.initViewModel$lambda$3(roomPostNearbyFragment, roomBean);
    }

    public static /* synthetic */ Unit H0(RoomPostNearbyFragment roomPostNearbyFragment, LocationPlace locationPlace) {
        return RoomPostNearbyFragment.getCurrentLocation$lambda$12(roomPostNearbyFragment, locationPlace);
    }

    public static /* synthetic */ void I0(RoomPostNearbyFragment roomPostNearbyFragment) {
        RoomPostNearbyFragment.checkGPS$lambda$4(roomPostNearbyFragment);
    }

    public static /* synthetic */ IRoomApi J0() {
        return RoomPostNearbyFragment.mRoomApi_delegate$lambda$0();
    }

    public static /* synthetic */ Unit K0(RoomPostNearbyFragment roomPostNearbyFragment, boolean bl) {
        return RoomPostNearbyFragment.checkGPS$lambda$6(roomPostNearbyFragment, bl);
    }

    public static /* synthetic */ void L0(View view, RoomPostNearbyFragment roomPostNearbyFragment) {
        RoomPostNearbyFragment.addLocationHeaderView$lambda$11$lambda$10(view, roomPostNearbyFragment);
    }

    public static /* synthetic */ void M0(RoomPostNearbyFragment roomPostNearbyFragment, View view) {
        RoomPostNearbyFragment.addLocationHeaderView$lambda$11$lambda$8(roomPostNearbyFragment, view);
    }

    private final void addLocationHeaderView() {
        Object object;
        int n8;
        Object object2 = this.getActivity();
        if (object2 != null && (n8 = ((Activity)object2).isDestroyed()) == 0 && (n8 = ((Activity)object2).isFinishing()) == 0 && (object = this.locationPermissionHeaderView) == null) {
            object2 = LayoutInflater.from((Context)object2);
            n8 = R$layout.layout_location_permission_header;
            object2 = ((LayoutInflater)object2).inflate(n8, null);
            n8 = R$id.tv_allow;
            object = (TextView)((View)object2).findViewById(n8);
            Object object3 = new t4(this);
            ((View)object).setOnClickListener((View.OnClickListener)object3);
            i i8 = this.getMAdapter();
            if (i8 != null) {
                Intrinsics.e(object2);
                int n9 = 6;
                BaseQuickAdapter.y(i8, (View)object2, 0, 0, n9, null);
            }
            if ((object = (s)this.getMViewBinding()) != null && (object = ((s)object).b) != null) {
                object3 = new u4((View)object2, this);
                ((View)object).post((Runnable)object3);
            }
            this.locationPermissionHeaderView = object2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void addLocationHeaderView$lambda$11$lambda$10(View object, RoomPostNearbyFragment object2) {
        Throwable throwable2;
        block4: {
            block3: {
                block2: {
                    try {
                        object = Result.Companion;
                        object = ((PageStatusFragment)object2).getMViewBinding();
                        object = (s)object;
                        if (object == null || (object = ((s)object).b) == null) break block2;
                        object2 = null;
                        ((RecyclerView)object).scrollToPosition(0);
                        object = Unit.a;
                        break block3;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                object = null;
            }
            Result.constructor-impl(object);
            return;
        }
        object2 = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    private static final void addLocationHeaderView$lambda$11$lambda$8(RoomPostNearbyFragment roomPostNearbyFragment, View view) {
        roomPostNearbyFragment.requestLocationPermission();
    }

    private final void checkGPS() {
        int n8;
        int n9;
        Object object = this.getActivity();
        if (object != null && !(n9 = ((Activity)object).isDestroyed()) && (n8 = ((Activity)object).isFinishing()) == 0) {
            object = this.mGpsServiceHelper;
            n9 = 1;
            if (object != null && (n8 = object.b()) == n9) {
                a$a a$a = lg.a.a;
                int n10 = 4;
                String string2 = "NearbyLocation";
                String string3 = "GPS is open, checkPermission";
                a$a.f(a$a, string2, string3, false, n10, null);
                object = (s)this.getMViewBinding();
                if (object != null && (object = ((s)object).b()) != null) {
                    q4 q42 = new q4(this);
                    ((View)object).post(q42);
                }
            } else {
                object = b.a;
                MMKV mMKV = ((b)object).b();
                String string4 = KEY_PERMISSION_REQUESTED;
                Object var7_10 = null;
                boolean bl = mMKV.getBoolean(string4, false);
                if (!bl) {
                    ((b)object).b().putBoolean(string4, n9 != 0);
                    object = this.mGpsServiceHelper;
                    if (object != null) {
                        s4 s42 = new s4(this);
                        object.a(s42);
                    }
                } else {
                    this.addLocationHeaderView();
                    this.showLoadingView();
                    n8 = 2;
                    bl = false;
                    mMKV = null;
                    RoomPostBaseFragment.loadData$default(this, n9 != 0, false, n8, null);
                }
            }
        }
    }

    private static final void checkGPS$lambda$4(RoomPostNearbyFragment roomPostNearbyFragment) {
        roomPostNearbyFragment.checkPermission(false);
    }

    private static final Unit checkGPS$lambda$6(RoomPostNearbyFragment roomPostNearbyFragment, boolean bl) {
        boolean bl2 = roomPostNearbyFragment.isAdded();
        if (bl2 && !(bl2 = roomPostNearbyFragment.isDetached()) && !(bl2 = roomPostNearbyFragment.isRemoving())) {
            a$a a$a = lg.a.a;
            Object object = new StringBuilder();
            ((StringBuilder)object).append("openGPS result:");
            ((StringBuilder)object).append(bl);
            String string2 = ((StringBuilder)object).toString();
            int n8 = 4;
            String string3 = "NearbyLocation";
            a$a.f(a$a, string3, string2, false, n8, null);
            Object object2 = (s)roomPostNearbyFragment.getMViewBinding();
            if (object2 != null && (object2 = ((s)object2).b()) != null) {
                object = new y4(roomPostNearbyFragment);
                ((View)object2).post((Runnable)object);
            }
            return Unit.a;
        }
        return Unit.a;
    }

    private static final void checkGPS$lambda$6$lambda$5(RoomPostNearbyFragment roomPostNearbyFragment) {
        roomPostNearbyFragment.checkPermission(true);
    }

    private final void checkPermission(boolean bl) {
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null) {
            return;
        }
        Object object = c.a;
        String string2 = "android.permission.ACCESS_FINE_LOCATION";
        boolean bl2 = ((c)object).f(fragmentActivity, string2);
        if (bl2) {
            this.getCurrentLocation();
        } else {
            boolean bl3;
            bl2 = false;
            fragmentActivity = null;
            if (bl) {
                object = lg.a.a;
                int n8 = 4;
                string2 = "NearbyLocation";
                String a$a = "checkPermission forceRequest permission";
                Object string4 = null;
                a$a.f((a$a)object, string2, a$a, false, n8, null);
                this.requestLocationPermission();
            } else {
                Object object2 = b.a;
                object = ((b)object2).b();
                bl3 = ((MMKV)object).getBoolean(string2 = KEY_PERMISSION_REQUESTED, false);
                if (!bl3) {
                    a$a a$a = lg.a.a;
                    int n10 = 4;
                    String string6 = "NearbyLocation";
                    String string7 = "checkPermission first";
                    a$a.f(a$a, string6, string7, false, n10, null);
                    object2 = ((b)object2).b();
                    bl3 = true;
                    ((MMKV)object2).putBoolean(string2, bl3);
                    this.requestLocationPermission();
                } else {
                    a$a a$a = lg.a.a;
                    int n9 = 4;
                    String string3 = "NearbyLocation";
                    String string4 = "checkPermission other,show header";
                    a$a.f(a$a, string3, string4, false, n9, null);
                    this.addLocationHeaderView();
                }
            }
            this.showLoadingView();
            int n10 = 3;
            bl3 = false;
            object = null;
            RoomPostBaseFragment.loadData$default(this, false, false, n10, null);
        }
    }

    private static final void checkToShowEmptyView$lambda$16(RoomPostNearbyFragment roomPostNearbyFragment, View view) {
        i i8 = roomPostNearbyFragment.getMAdapter();
        if (i8 != null) {
            int n8 = 4;
            int n9 = 1;
            BaseQuickAdapter.y(i8, view, n9, 0, n8, null);
        }
    }

    private final void getCurrentLocation() {
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null) {
            return;
        }
        IRoomApi iRoomApi = this.getMRoomApi();
        if (iRoomApi != null) {
            r4 r42 = new r4(this);
            iRoomApi.b(fragmentActivity, r42);
        }
    }

    private static final Unit getCurrentLocation$lambda$12(RoomPostNearbyFragment roomPostNearbyFragment, LocationPlace object) {
        boolean bl = roomPostNearbyFragment.isAdded();
        if (bl && !(bl = roomPostNearbyFragment.isDetached()) && !(bl = roomPostNearbyFragment.isRemoving())) {
            bl = false;
            Object object2 = object != null ? ((LocationPlace)object).getLat() : null;
            roomPostNearbyFragment.lat = object2;
            object2 = object != null ? ((LocationPlace)object).getLon() : null;
            roomPostNearbyFragment.lon = object2;
            object = object != null ? ((LocationPlace)object).getLocationAddress() : null;
            roomPostNearbyFragment.address = object;
            object2 = lg.a.a;
            String string2 = roomPostNearbyFragment.getTAG();
            a$a.f((a$a)object2, string2, "get location success load data again", false, 4, null);
            roomPostNearbyFragment.loadRecommendRooms();
            roomPostNearbyFragment.showLoadingView();
            RoomPostBaseFragment.loadData$default(roomPostNearbyFragment, false, false, 3, null);
            return Unit.a;
        }
        return Unit.a;
    }

    private final IRoomApi getMRoomApi() {
        return (IRoomApi)this.mRoomApi$delegate.getValue();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static final Unit initViewModel$lambda$1(RoomPostNearbyFragment var0, PostSubjectBean var1_1) {
        var2_2 = var0;
        var3_3 = var0.getMViewModel();
        var4_4 = 0;
        var5_5 = null;
        var6_6 = var3_3 != null && (var3_3 = var3_3.R()) != null && (var3_3 = (RoomBean)var3_3.f()) != null ? (var3_3 = var3_3.getItems()) : null;
        var7_7 = var2_2.isRoomListRequested;
        if (var7_7 == 0 || (var7_7 = var2_2.isInsertRoom) != 0) ** GOTO lbl-1000
        if (var1_1 != null) {
            var5_5 = var1_1.getItems();
        }
        if ((var5_5 = (Collection)var5_5) == null || (var7_7 = var5_5.isEmpty()) != 0) ** GOTO lbl-1000
        var3_3 = var6_6;
        var3_3 = (Collection)var6_6;
        if (var3_3 == null || (var7_7 = var3_3.isEmpty()) != 0) ** GOTO lbl-1000
        var7_7 = 0;
        var3_3 = null;
        if (var6_6 != null) {
            var4_4 = var6_6.size();
        } else {
            var4_4 = 0;
            var5_5 = null;
        }
        var8_8 = 3;
        if (var4_4 >= var8_8) {
            var9_9 = lg.a.a;
            var10_11 = var0.getTAG();
            a$a.f(var9_9, var10_11, "\u5e16\u5b50\u5217\u8868\u6210\u529f\uff0croom\u63a8\u8350\u5df2\u6210\u529f\uff0c\u63d2\u5165\u6570\u636e", false, 4, null);
            var11_13 = var5_5;
            var12_15 = 1;
            var9_9 = null;
            var10_11 = null;
            var13_16 = false;
            var14_18 = true;
            var15_19 = -50331649;
            var5_5 = new PostSubjectItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, var14_18, (List)var6_6, false, null, false, false, false, false, null, var15_19, var12_15, null);
            var11_13 = var1_1.getItems();
            if (var11_13 != null) {
                var7_7 = var11_13.size();
            }
            if (var7_7 > (var8_8 = 2)) {
                var3_3 = var1_1.getItems();
                if (var3_3 != null) {
                    var3_3.add(var8_8, var5_5);
                }
            } else {
                var3_3 = var1_1.getItems();
                if (var3_3 != null) {
                    var3_3.add(var5_5);
                }
            }
            var7_7 = 1;
            var2_2.isInsertRoom = var7_7;
        } else lbl-1000:
        // 4 sources

        {
            var5_5 = lg.a.a;
            var11_14 = var0.getTAG();
            var7_7 = var2_2.isRoomListRequested;
            var9_10 /* !! */  = new StringBuilder();
            var9_10 /* !! */ .append("\u5e16\u5b50\u5217\u8868\u6210\u529f\uff0croom\u63a8\u8350:");
            var9_10 /* !! */ .append((boolean)var7_7);
            var3_3 = "\uff0c\u4e0d\u63d2\u5165\u6570\u636e";
            var9_10 /* !! */ .append((String)var3_3);
            var9_10 /* !! */  = var9_10 /* !! */ .toString();
            var13_17 = 4;
            var10_12 = null;
            a$a.f((a$a)var5_5, var11_14, (String)var9_10 /* !! */ , false, var13_17, null);
        }
        var0.removeEmptyView();
        var0.updateData(var1_1);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit initViewModel$lambda$3(RoomPostNearbyFragment roomPostNearbyFragment, RoomBean roomBean) {
        int n8;
        int n9;
        Object object;
        boolean bl;
        roomPostNearbyFragment.isRoomListRequested = bl = true;
        if (roomBean != null) {
            object = roomBean.getItems();
        } else {
            n9 = 0;
            object = null;
        }
        Object object2 = object;
        object2 = (Collection)object;
        if (object2 != null && (n8 = object2.isEmpty()) == 0) {
            Throwable throwable2;
            block12: {
                Object object3;
                block11: {
                    PostSubjectItem postSubjectItem;
                    int n10;
                    n8 = object.size();
                    if (n8 < (n10 = 3)) {
                        a$a a$a = lg.a.a;
                        String string2 = roomPostNearbyFragment.getTAG();
                        a$a.f(a$a, string2, "room \u63a8\u8350\u5217\u8868\u6210\u529f\uff0c\u5c11\u4e8e3\u4e2a\uff0c\u76f4\u63a5\u9690\u85cf", false, 4, null);
                        return Unit.a;
                    }
                    object2 = postSubjectItem;
                    int n11 = 1;
                    n10 = 0;
                    a$a a$a = null;
                    String string3 = null;
                    CharSequence charSequence = null;
                    int n12 = 0;
                    object3 = postSubjectItem;
                    postSubjectItem = null;
                    boolean bl2 = true;
                    int n13 = -50331649;
                    ((PostSubjectItem)object2)(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, bl2, (List)object, false, null, false, false, false, false, null, n13, n11, null);
                    object2 = roomPostNearbyFragment.getMAdapter();
                    if (object2 != null) {
                        n8 = ((BaseQuickAdapter)object2).getItemCount();
                    } else {
                        n8 = 0;
                        object2 = null;
                    }
                    if (n8 <= 0) return Unit.a;
                    a$a = lg.a.a;
                    string3 = roomPostNearbyFragment.getTAG();
                    n9 = object.size();
                    charSequence = new StringBuilder();
                    charSequence.append("room \u63a8\u8350\u5217\u8868\u6210\u529f\uff0c\u5e16\u5b50\u5217\u8868\u5df2\u8fd4\u56de\uff0c\u76f4\u63a5\u63d2\u5165\uff0c ");
                    charSequence.append(n9);
                    charSequence = charSequence.toString();
                    n12 = 4;
                    a$a.f(a$a, string3, (String)charSequence, false, n12, null);
                    n9 = 2;
                    if (n8 > n9) {
                        n8 = n9;
                    }
                    try {
                        object = Result.Companion;
                        object = roomPostNearbyFragment.getMAdapter();
                        if (object == null || (object = ((BaseQuickAdapter)object).getData()) == null) break block11;
                        object.add(n8, object3);
                    }
                    catch (Throwable throwable2) {
                        break block12;
                    }
                }
                if ((object3 = roomPostNearbyFragment.getMAdapter()) != null) {
                    ((RecyclerView$Adapter)object3).notifyItemInserted(n8);
                    object3 = Unit.a;
                } else {
                    bl = false;
                    object3 = null;
                }
                Result.constructor-impl(object3);
                return Unit.a;
            }
            Object object4 = ResultKt.a(throwable2);
            Result.constructor-impl(object4);
            return Unit.a;
        }
        a$a a$a = lg.a.a;
        object = roomPostNearbyFragment.getTAG();
        a$a.f(a$a, (String)object, "room \u63a8\u8350\u5217\u8868\u6210\u529f\uff0c\u5c5e\u4e8e\u4e3a\u7a7a\uff0c\u4e0d\u5904\u7406", false, 4, null);
        return Unit.a;
    }

    private final void loadRecommendRooms() {
        RoomPostViewModel roomPostViewModel;
        Double d9 = this.lat;
        if (d9 != null && (d9 = this.lon) != null && (roomPostViewModel = this.getMViewModel()) != null) {
            d9 = this.lat;
            Intrinsics.e(d9);
            double d10 = d9;
            d9 = this.lon;
            Intrinsics.e(d9);
            double d11 = d9;
            Address address = this.address;
            roomPostViewModel.Q(d10, d11, address);
        }
    }

    private static final IRoomApi mRoomApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (IRoomApi)TheRouter.d(IRoomApi.class, objectArray);
    }

    private final void removeEmptyView() {
        i i8;
        View view = this.mNoNetView;
        if (view != null) {
            i8 = this.getMAdapter();
            if (i8 != null) {
                i8.J0(view);
            }
            this.mNoNetView = null;
        }
        if ((view = this.mEmptyView) != null) {
            i8 = this.getMAdapter();
            if (i8 != null) {
                i8.J0(view);
            }
            this.mEmptyView = null;
        }
    }

    private final void removeLocationHeaderView() {
        View view = this.locationPermissionHeaderView;
        if (view != null) {
            i i8 = this.getMAdapter();
            if (i8 != null) {
                i8.J0(view);
            }
            view = null;
            this.locationPermissionHeaderView = null;
        }
    }

    private final void requestLocationPermission() {
        IRoomApi iRoomApi;
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null) {
            return;
        }
        boolean bl = this.isAdded();
        if (bl && !(bl = this.isDetached()) && !(bl = this.isRemoving()) && (iRoomApi = this.getMRoomApi()) != null) {
            x4 x42 = new x4(this);
            iRoomApi.a(fragmentActivity, false, x42);
        }
    }

    private static final Unit requestLocationPermission$lambda$7(RoomPostNearbyFragment roomPostNearbyFragment, boolean bl) {
        if (bl) {
            a$a a$a = lg.a.a;
            int n8 = 4;
            String string2 = "NearbyLocation";
            String string3 = "checkPermission permission Granted\uff0c get location";
            a$a.f(a$a, string2, string3, false, n8, null);
            roomPostNearbyFragment.removeLocationHeaderView();
            roomPostNearbyFragment.getCurrentLocation();
        } else {
            a$a a$a = lg.a.a;
            int n9 = 4;
            String string4 = "NearbyLocation";
            String string5 = "checkPermission permission denied, show header";
            a$a.f(a$a, string4, string5, false, n9, null);
            roomPostNearbyFragment.addLocationHeaderView();
        }
        return Unit.a;
    }

    public void checkToShowEmptyView() {
        Object object = this.locationPermissionHeaderView;
        if (object != null) {
            object = m.a;
            boolean bl = ((m)object).e();
            Object object2 = null;
            if (!bl) {
                this.mNoNetView = object = this.getLocalNoNetworkView(false);
            } else {
                this.mEmptyView = object = this.getEmptyView(false);
            }
            object2 = (s)this.getMViewBinding();
            if (object2 != null && (object2 = ((s)object2).b()) != null) {
                w4 w42 = new w4(this, (View)object);
                ((View)object2).post(w42);
            }
        } else {
            super.checkToShowEmptyView();
        }
    }

    public void initViewData() {
        super.initViewData();
    }

    public void initViewModel() {
        RoomPostNearbyFragment$b roomPostNearbyFragment$b;
        Function1 function1;
        Object object = this.getMViewModel();
        if (object != null && (object = ((RoomPostViewModel)object).G()) != null) {
            function1 = new z4(this);
            roomPostNearbyFragment$b = new RoomPostNearbyFragment$b(function1);
            ((LiveData)object).j(this, roomPostNearbyFragment$b);
        }
        if ((object = this.getMViewModel()) != null && (object = ((RoomPostViewModel)object).R()) != null) {
            function1 = new a5(this);
            roomPostNearbyFragment$b = new RoomPostNearbyFragment$b(function1);
            ((LiveData)object).j(this, roomPostNearbyFragment$b);
        }
    }

    public boolean isNeedInsertPublishPost() {
        return true;
    }

    public boolean isStaggeredPost() {
        return false;
    }

    public boolean isSwipeRefreshEnable() {
        return false;
    }

    public void lazyLoadData() {
        boolean bl = this.isAdded();
        if (bl && !(bl = this.isDetached()) && !(bl = this.isRemoving())) {
            this.checkGPS();
        }
    }

    public void loadData(boolean bl, boolean bl2) {
        RoomPostViewModel roomPostViewModel;
        Double d9;
        if (bl2) {
            d9 = null;
            this.isInsertRoom = false;
            this.loadRecommendRooms();
        }
        if ((roomPostViewModel = this.getMViewModel()) != null) {
            String string2 = this.getMPage();
            int n8 = this.getMPerPage();
            d9 = this.lat;
            double d10 = 0.0;
            double d11 = d9 != null ? d9 : d10;
            d9 = this.lon;
            if (d9 != null) {
                d10 = d9;
            }
            double d12 = d10;
            d10 = d11;
            d11 = d12;
            roomPostViewModel.L(bl2, string2, n8, d10, d12);
        }
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.getArguments();
        a a9 = null;
        if (object != null) {
            String string2 = "parent_type";
            object = ((BaseBundle)object).getString(string2);
        } else {
            object = null;
        }
        this.setMParentTypeName((String)object);
        object = this.getMRoomApi();
        if (object != null) {
            a9 = object.f(this);
        }
        this.mGpsServiceHelper = a9;
    }

    public void onItemHeaderClick(PostSubjectItem postSubjectItem) {
        this.openUserCenter(postSubjectItem);
    }

    public String onItemHeaderModuleName() {
        return "user_center";
    }

    public String pageName() {
        return "room_home";
    }

    public PostAdapterFrom postAdapterFrom() {
        return PostAdapterFrom.NEARBY;
    }

    public String subpageName() {
        return SUBPAGE_NAME;
    }

    public int tabIndex() {
        return 1;
    }
}

