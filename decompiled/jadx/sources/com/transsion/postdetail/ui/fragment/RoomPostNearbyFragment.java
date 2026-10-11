package com.transsion.postdetail.ui.fragment;

import android.location.Address;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.os.d;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.ui.adapter.PostAdapterFrom;
import com.transsion.postdetail.ui.adapter.i;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import com.transsion.room.api.IRoomApi;
import com.transsion.room.api.bean.LocationPlace;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import nh.m;
import so.s;
import ye.c;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 G2\u00020\u0001:\u0001HB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001fH\u0016¢\u0006\u0004\b&\u0010!J\u000f\u0010'\u001a\u00020\u001fH\u0016¢\u0006\u0004\b'\u0010!J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010)J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010)R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00104R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u00109\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00101R\u0018\u0010:\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u00101R\u0016\u0010;\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001d\u0010F\u001a\u0004\u0018\u00010A8BX\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E¨\u0006I"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/RoomPostNearbyFragment;", "Lcom/transsion/postdetail/ui/fragment/RoomPostBaseFragment;", "<init>", "()V", "", "checkGPS", "", "forceRequest", "checkPermission", "(Z)V", "requestLocationPermission", "addLocationHeaderView", "getCurrentLocation", "removeLocationHeaderView", "removeEmptyView", "loadRecommendRooms", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initViewData", "initViewModel", "lazyLoadData", "checkToShowEmptyView", "Lcom/transsion/postdetail/ui/adapter/PostAdapterFrom;", "postAdapterFrom", "()Lcom/transsion/postdetail/ui/adapter/PostAdapterFrom;", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "item", "onItemHeaderClick", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "", "onItemHeaderModuleName", "()Ljava/lang/String;", "isFirstLoad", "isRefresh", "loadData", "(ZZ)V", "pageName", "subpageName", "isSwipeRefreshEnable", "()Z", "isNeedInsertPublishPost", "", "tabIndex", "()I", "isStaggeredPost", "Landroid/view/View;", "locationPermissionHeaderView", "Landroid/view/View;", "", "lat", "Ljava/lang/Double;", "lon", "Landroid/location/Address;", "address", "Landroid/location/Address;", "mEmptyView", "mNoNetView", "isRoomListRequested", "Z", "isInsertRoom", "Laq/a;", "mGpsServiceHelper", "Laq/a;", "Lcom/transsion/room/api/IRoomApi;", "mRoomApi$delegate", "Lkotlin/Lazy;", "getMRoomApi", "()Lcom/transsion/room/api/IRoomApi;", "mRoomApi", "Companion", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class RoomPostNearbyFragment extends RoomPostBaseFragment {
    public static final a Companion = new a((DefaultConstructorMarker) null);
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
    private aq.a mGpsServiceHelper;
    private View mNoNetView;
    private final Lazy mRoomApi$delegate = LazyKt.b(new v4());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RoomPostNearbyFragment a(String str) {
            RoomPostNearbyFragment roomPostNearbyFragment = new RoomPostNearbyFragment();
            roomPostNearbyFragment.setArguments(d.b(TuplesKt.a("parent_type", str)));
            return roomPostNearbyFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58499a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58499a = function1;
        }

        public final Function a() {
            return this.f58499a;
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
            this.f58499a.invoke(obj);
        }
    }

    private final void addLocationHeaderView() {
        RecyclerView recyclerView;
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isDestroyed() && !activity.isFinishing() && this.locationPermissionHeaderView == null) {
            View inflate = LayoutInflater.from(activity).inflate(R$layout.layout_location_permission_header, (ViewGroup) null);
            ((TextView) inflate.findViewById(R$id.tv_allow)).setOnClickListener(new t4(this));
            i mAdapter = getMAdapter();
            if (mAdapter != null) {
                Intrinsics.e(inflate);
                BaseQuickAdapter.y(mAdapter, inflate, 0, 0, 6, (Object) null);
            }
            s sVar = (s) getMViewBinding();
            if (!(sVar == null || (recyclerView = sVar.f63541b) == null)) {
                recyclerView.post(new u4(inflate, this));
            }
            this.locationPermissionHeaderView = inflate;
        }
    }

    /* access modifiers changed from: private */
    public static final void addLocationHeaderView$lambda$11$lambda$10(View view, RoomPostNearbyFragment roomPostNearbyFragment) {
        Unit unit;
        RecyclerView recyclerView;
        try {
            Result.Companion companion = Result.Companion;
            s sVar = (s) roomPostNearbyFragment.getMViewBinding();
            if (sVar == null || (recyclerView = sVar.f63541b) == null) {
                unit = null;
            } else {
                recyclerView.scrollToPosition(0);
                unit = Unit.f74408a;
            }
            Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public static final void addLocationHeaderView$lambda$11$lambda$8(RoomPostNearbyFragment roomPostNearbyFragment, View view) {
        roomPostNearbyFragment.requestLocationPermission();
    }

    private final void checkGPS() {
        FrameLayout b11;
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
            aq.a aVar = this.mGpsServiceHelper;
            if (aVar == null || !aVar.b()) {
                com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
                if (!bVar.b().getBoolean(KEY_PERMISSION_REQUESTED, false)) {
                    bVar.b().putBoolean(KEY_PERMISSION_REQUESTED, true);
                    aq.a aVar2 = this.mGpsServiceHelper;
                    if (aVar2 != null) {
                        aVar2.a(new s4(this));
                        return;
                    }
                    return;
                }
                addLocationHeaderView();
                showLoadingView();
                RoomPostBaseFragment.loadData$default(this, true, false, 2, (Object) null);
                return;
            }
            a.C0299a.f(lg.a.f27369a, "NearbyLocation", "GPS is open, checkPermission", false, 4, (Object) null);
            s sVar = (s) getMViewBinding();
            if (sVar != null && (b11 = sVar.getRoot()) != null) {
                b11.post(new q4(this));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void checkGPS$lambda$4(RoomPostNearbyFragment roomPostNearbyFragment) {
        roomPostNearbyFragment.checkPermission(false);
    }

    /* access modifiers changed from: private */
    public static final Unit checkGPS$lambda$6(RoomPostNearbyFragment roomPostNearbyFragment, boolean z10) {
        FrameLayout b11;
        if (!roomPostNearbyFragment.isAdded() || roomPostNearbyFragment.isDetached() || roomPostNearbyFragment.isRemoving()) {
            return Unit.f74408a;
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "NearbyLocation", "openGPS result:" + z10, false, 4, (Object) null);
        s sVar = (s) roomPostNearbyFragment.getMViewBinding();
        if (!(sVar == null || (b11 = sVar.getRoot()) == null)) {
            b11.post(new y4(roomPostNearbyFragment));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void checkGPS$lambda$6$lambda$5(RoomPostNearbyFragment roomPostNearbyFragment) {
        roomPostNearbyFragment.checkPermission(true);
    }

    private final void checkPermission(boolean z10) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (c.f50041a.f(activity, "android.permission.ACCESS_FINE_LOCATION")) {
                getCurrentLocation();
                return;
            }
            if (z10) {
                a.C0299a.f(lg.a.f27369a, "NearbyLocation", "checkPermission forceRequest permission", false, 4, (Object) null);
                requestLocationPermission();
            } else {
                com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
                if (!bVar.b().getBoolean(KEY_PERMISSION_REQUESTED, false)) {
                    a.C0299a.f(lg.a.f27369a, "NearbyLocation", "checkPermission first", false, 4, (Object) null);
                    bVar.b().putBoolean(KEY_PERMISSION_REQUESTED, true);
                    requestLocationPermission();
                } else {
                    a.C0299a.f(lg.a.f27369a, "NearbyLocation", "checkPermission other,show header", false, 4, (Object) null);
                    addLocationHeaderView();
                }
            }
            showLoadingView();
            RoomPostBaseFragment.loadData$default(this, false, false, 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void checkToShowEmptyView$lambda$16(RoomPostNearbyFragment roomPostNearbyFragment, View view) {
        i mAdapter = roomPostNearbyFragment.getMAdapter();
        if (mAdapter != null) {
            BaseQuickAdapter.y(mAdapter, view, 1, 0, 4, (Object) null);
        }
    }

    private final void getCurrentLocation() {
        IRoomApi mRoomApi;
        FragmentActivity activity = getActivity();
        if (activity != null && (mRoomApi = getMRoomApi()) != null) {
            mRoomApi.b(activity, new r4(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit getCurrentLocation$lambda$12(RoomPostNearbyFragment roomPostNearbyFragment, LocationPlace locationPlace) {
        Double d11;
        Double d12;
        Address address2;
        if (!roomPostNearbyFragment.isAdded() || roomPostNearbyFragment.isDetached() || roomPostNearbyFragment.isRemoving()) {
            return Unit.f74408a;
        }
        if (locationPlace != null) {
            d11 = locationPlace.getLat();
        } else {
            d11 = null;
        }
        roomPostNearbyFragment.lat = d11;
        if (locationPlace != null) {
            d12 = locationPlace.getLon();
        } else {
            d12 = null;
        }
        roomPostNearbyFragment.lon = d12;
        if (locationPlace != null) {
            address2 = locationPlace.getLocationAddress();
        } else {
            address2 = null;
        }
        roomPostNearbyFragment.address = address2;
        a.C0299a.f(lg.a.f27369a, roomPostNearbyFragment.getTAG(), "get location success load data again", false, 4, (Object) null);
        roomPostNearbyFragment.loadRecommendRooms();
        roomPostNearbyFragment.showLoadingView();
        RoomPostBaseFragment.loadData$default(roomPostNearbyFragment, false, false, 3, (Object) null);
        return Unit.f74408a;
    }

    private final IRoomApi getMRoomApi() {
        return (IRoomApi) this.mRoomApi$delegate.getValue();
    }

    /* access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x003c: MOVE  (r1v7 java.util.Collection) = 
          (r29v0 java.util.List<com.transsion.moviedetailapi.bean.RoomItem>)
        
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    public static final kotlin.Unit initViewModel$lambda$1(com.transsion.postdetail.ui.fragment.RoomPostNearbyFragment r40, com.transsion.moviedetailapi.bean.PostSubjectBean r41) {
        /*
            r0 = r40
            com.transsion.postdetail.viewmodel.RoomPostViewModel r1 = r40.getMViewModel()
            r2 = 0
            if (r1 == 0) goto L_0x001e
            androidx.lifecycle.b0 r1 = r1.R()
            if (r1 == 0) goto L_0x001e
            java.lang.Object r1 = r1.f()
            com.transsion.moviedetailapi.bean.RoomBean r1 = (com.transsion.moviedetailapi.bean.RoomBean) r1
            if (r1 == 0) goto L_0x001e
            java.util.List r1 = r1.getItems()
            r29 = r1
            goto L_0x0020
        L_0x001e:
            r29 = r2
        L_0x0020:
            boolean r1 = r0.isRoomListRequested
            if (r1 == 0) goto L_0x00c6
            boolean r1 = r0.isInsertRoom
            if (r1 != 0) goto L_0x00c6
            if (r41 == 0) goto L_0x002e
            java.util.List r2 = r41.getItems()
        L_0x002e:
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L_0x00c6
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L_0x003a
            goto L_0x00c6
        L_0x003a:
            r1 = r29
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L_0x00c6
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0048
            goto L_0x00c6
        L_0x0048:
            r1 = 0
            if (r29 == 0) goto L_0x0050
            int r2 = r29.size()
            goto L_0x0051
        L_0x0050:
            r2 = r1
        L_0x0051:
            r3 = 3
            if (r2 < r3) goto L_0x00c6
            lg.a$a r4 = lg.a.f27369a
            java.lang.String r5 = r40.getTAG()
            r8 = 4
            r9 = 0
            java.lang.String r6 = "帖子列表成功，room推荐已成功，插入数据"
            r7 = 0
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = new com.transsion.moviedetailapi.bean.PostSubjectItem
            r3 = r2
            r38 = 1
            r39 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 1
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = -50331649(0xfffffffffcffffff, float:-1.06338233E37)
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39)
            java.util.List r3 = r41.getItems()
            if (r3 == 0) goto L_0x00ac
            int r1 = r3.size()
        L_0x00ac:
            r3 = 2
            if (r1 <= r3) goto L_0x00b9
            java.util.List r1 = r41.getItems()
            if (r1 == 0) goto L_0x00c2
            r1.add(r3, r2)
            goto L_0x00c2
        L_0x00b9:
            java.util.List r1 = r41.getItems()
            if (r1 == 0) goto L_0x00c2
            r1.add(r2)
        L_0x00c2:
            r1 = 1
            r0.isInsertRoom = r1
            goto L_0x00ea
        L_0x00c6:
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r3 = r40.getTAG()
            boolean r1 = r0.isRoomListRequested
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "帖子列表成功，room推荐:"
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = "，不插入数据"
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            r6 = 4
            r7 = 0
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)
        L_0x00ea:
            r40.removeEmptyView()
            r40.updateData(r41)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.RoomPostNearbyFragment.initViewModel$lambda$1(com.transsion.postdetail.ui.fragment.RoomPostNearbyFragment, com.transsion.moviedetailapi.bean.PostSubjectBean):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$3(RoomPostNearbyFragment roomPostNearbyFragment, RoomBean roomBean) {
        List<RoomItem> list;
        int i11;
        Unit unit;
        List<Object> data;
        roomPostNearbyFragment.isRoomListRequested = true;
        if (roomBean != null) {
            list = roomBean.getItems();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            a.C0299a.f(lg.a.f27369a, roomPostNearbyFragment.getTAG(), "room 推荐列表成功，属于为空，不处理", false, 4, (Object) null);
            return Unit.f74408a;
        } else if (list.size() < 3) {
            a.C0299a.f(lg.a.f27369a, roomPostNearbyFragment.getTAG(), "room 推荐列表成功，少于3个，直接隐藏", false, 4, (Object) null);
            return Unit.f74408a;
        } else {
            PostSubjectItem postSubjectItem = r3;
            PostSubjectItem postSubjectItem2 = new PostSubjectItem((String) null, (String) null, (Group) null, (Boolean) null, (Boolean) null, (Link) null, (Media) null, (String) null, (Stat) null, (Integer) null, (Subject) null, (Integer) null, (String) null, (String) null, (User) null, (String) null, (String) null, (Integer) null, (String) null, false, (Float) null, (Float) null, (String) null, (String) null, true, list, false, (BiddingNativeManager) null, false, false, false, false, (CommentBean) null, -50331649, 1, (DefaultConstructorMarker) null);
            i mAdapter = roomPostNearbyFragment.getMAdapter();
            if (mAdapter != null) {
                i11 = mAdapter.getItemCount();
            } else {
                i11 = 0;
            }
            if (i11 > 0) {
                a.C0299a.f(lg.a.f27369a, roomPostNearbyFragment.getTAG(), "room 推荐列表成功，帖子列表已返回，直接插入， " + list.size(), false, 4, (Object) null);
                if (i11 > 2) {
                    i11 = 2;
                }
                try {
                    Result.Companion companion = Result.Companion;
                    i mAdapter2 = roomPostNearbyFragment.getMAdapter();
                    if (!(mAdapter2 == null || (data = mAdapter2.getData()) == null)) {
                        data.add(i11, postSubjectItem);
                    }
                    i mAdapter3 = roomPostNearbyFragment.getMAdapter();
                    if (mAdapter3 != null) {
                        mAdapter3.notifyItemInserted(i11);
                        unit = Unit.f74408a;
                    } else {
                        unit = null;
                    }
                    Result.m1constructorimpl(unit);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    Result.m1constructorimpl(ResultKt.a(th2));
                }
            }
            return Unit.f74408a;
        }
    }

    private final void loadRecommendRooms() {
        RoomPostViewModel mViewModel;
        if (this.lat != null && this.lon != null && (mViewModel = getMViewModel()) != null) {
            Double d11 = this.lat;
            Intrinsics.e(d11);
            double doubleValue = d11.doubleValue();
            Double d12 = this.lon;
            Intrinsics.e(d12);
            mViewModel.Q(doubleValue, d12.doubleValue(), this.address);
        }
    }

    /* access modifiers changed from: private */
    public static final IRoomApi mRoomApi_delegate$lambda$0() {
        return (IRoomApi) TheRouter.d(IRoomApi.class, new Object[0]);
    }

    private final void removeEmptyView() {
        View view = this.mNoNetView;
        if (view != null) {
            i mAdapter = getMAdapter();
            if (mAdapter != null) {
                mAdapter.J0(view);
            }
            this.mNoNetView = null;
        }
        View view2 = this.mEmptyView;
        if (view2 != null) {
            i mAdapter2 = getMAdapter();
            if (mAdapter2 != null) {
                mAdapter2.J0(view2);
            }
            this.mEmptyView = null;
        }
    }

    private final void removeLocationHeaderView() {
        View view = this.locationPermissionHeaderView;
        if (view != null) {
            i mAdapter = getMAdapter();
            if (mAdapter != null) {
                mAdapter.J0(view);
            }
            this.locationPermissionHeaderView = null;
        }
    }

    private final void requestLocationPermission() {
        IRoomApi mRoomApi;
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded() && !isDetached() && !isRemoving() && (mRoomApi = getMRoomApi()) != null) {
            mRoomApi.a(activity, false, new x4(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit requestLocationPermission$lambda$7(RoomPostNearbyFragment roomPostNearbyFragment, boolean z10) {
        if (z10) {
            a.C0299a.f(lg.a.f27369a, "NearbyLocation", "checkPermission permission Granted， get location", false, 4, (Object) null);
            roomPostNearbyFragment.removeLocationHeaderView();
            roomPostNearbyFragment.getCurrentLocation();
        } else {
            a.C0299a.f(lg.a.f27369a, "NearbyLocation", "checkPermission permission denied, show header", false, 4, (Object) null);
            roomPostNearbyFragment.addLocationHeaderView();
        }
        return Unit.f74408a;
    }

    public void checkToShowEmptyView() {
        View view;
        FrameLayout b11;
        if (this.locationPermissionHeaderView != null) {
            if (!m.f34545a.e()) {
                view = getLocalNoNetworkView(false);
                this.mNoNetView = view;
            } else {
                view = getEmptyView(false);
                this.mEmptyView = view;
            }
            s sVar = (s) getMViewBinding();
            if (sVar != null && (b11 = sVar.getRoot()) != null) {
                b11.post(new w4(this, view));
                return;
            }
            return;
        }
        super.checkToShowEmptyView();
    }

    public void initViewData() {
        super.initViewData();
    }

    public void initViewModel() {
        b0 R;
        b0 G;
        RoomPostViewModel mViewModel = getMViewModel();
        if (!(mViewModel == null || (G = mViewModel.G()) == null)) {
            G.j(this, new b(new z4(this)));
        }
        RoomPostViewModel mViewModel2 = getMViewModel();
        if (mViewModel2 != null && (R = mViewModel2.R()) != null) {
            R.j(this, new b(new a5(this)));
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
        if (isAdded() && !isDetached() && !isRemoving()) {
            checkGPS();
        }
    }

    public void loadData(boolean z10, boolean z11) {
        double d11;
        if (z11) {
            this.isInsertRoom = false;
            loadRecommendRooms();
        }
        RoomPostViewModel mViewModel = getMViewModel();
        if (mViewModel != null) {
            String mPage = getMPage();
            int mPerPage = getMPerPage();
            Double d12 = this.lat;
            double d13 = 0.0d;
            if (d12 != null) {
                d11 = d12.doubleValue();
            } else {
                d11 = 0.0d;
            }
            Double d14 = this.lon;
            if (d14 != null) {
                d13 = d14.doubleValue();
            }
            mViewModel.L(z11, mPage, mPerPage, d11, d13);
        }
    }

    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        aq.a aVar = null;
        if (arguments != null) {
            str = arguments.getString("parent_type");
        } else {
            str = null;
        }
        setMParentTypeName(str);
        IRoomApi mRoomApi = getMRoomApi();
        if (mRoomApi != null) {
            aVar = mRoomApi.f(this);
        }
        this.mGpsServiceHelper = aVar;
    }

    public void onItemHeaderClick(PostSubjectItem postSubjectItem) {
        openUserCenter(postSubjectItem);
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
