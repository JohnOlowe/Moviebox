/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import aq.d;
import aq.h;
import bq.q;
import com.blankj.utilcode.util.Utils;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.AppBarLayout$g;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.view.RoomCacheAnimationView;
import com.tn.lib.view.RoomCacheStatus;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.RoomTabBean;
import com.transsion.moviedetailapi.bean.RoomTabItem;
import com.transsion.moviedetailapi.bean.RoomTabType;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.publish.api.IPublishApi;
import com.transsion.publish.bean.PublishResult;
import com.transsion.publish.view.UploadView;
import com.transsion.room.activity.RoomHomeActivity;
import com.transsion.room.api.RoomHomeCacheEvent;
import com.transsion.room.api.RoomHomeRefreshCacheEvent;
import com.transsion.room.api.RoomTabId;
import com.transsion.room.dialog.RequestCacheRoomDialog;
import com.transsion.room.fragment.RoomBaseFragment;
import com.transsion.room.fragment.RoomHomeFragment$a;
import com.transsion.room.fragment.RoomHomeFragment$b;
import com.transsion.room.fragment.RoomHomeFragment$c;
import com.transsion.room.fragment.RoomHomeFragment$d;
import com.transsion.room.fragment.RoomHomeFragment$e;
import com.transsion.room.fragment.RoomHomeFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.room.fragment.RoomHomeFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.room.fragment.a1;
import com.transsion.room.fragment.b1;
import com.transsion.room.fragment.c1;
import com.transsion.room.fragment.d1;
import com.transsion.room.fragment.e1;
import com.transsion.room.fragment.f1;
import com.transsion.room.fragment.p0;
import com.transsion.room.fragment.q0;
import com.transsion.room.fragment.r0;
import com.transsion.room.fragment.s0;
import com.transsion.room.fragment.t0;
import com.transsion.room.fragment.u0;
import com.transsion.room.fragment.v0;
import com.transsion.room.fragment.w0;
import com.transsion.room.fragment.x0;
import com.transsion.room.fragment.y0;
import com.transsion.room.fragment.z0;
import com.transsion.room.view.RoomHomeTabTitleView;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsion.room.widget.CommunityRoomsView;
import com.transsion.room.widget.RoomsHomeBaseView;
import com.transsion.usercenter.setting.labelsfeedback.a;
import com.transsion.web.fragment.WebFragmentV2;
import com.transsion.web.fragment.WebFragmentV2$a;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import hj.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a2;
import net.lucode.hackware.magicindicator.MagicIndicator;
import nh.m;
import sm.f;
import uh.b$a;

public final class RoomHomeFragment
extends RoomBaseFragment
implements d {
    public static final RoomHomeFragment$a r;
    private static final String s;
    private final Lazy g;
    private PublishResult h;
    private Fragment i;
    private Map j;
    private int k;
    private String l;
    private String m;
    private String n;
    private String o;
    private final ConfigBean p;
    private final Lazy q;

    static {
        RoomHomeFragment$a roomHomeFragment$a;
        r = roomHomeFragment$a = new RoomHomeFragment$a(null);
        s = "net_without_wifi_image_tab";
    }

    public RoomHomeFragment() {
        Object object = Reflection.b(RoomViewModel.class);
        RoomHomeFragment$special$$inlined$activityViewModels$default$1 roomHomeFragment$special$$inlined$activityViewModels$default$1 = new RoomHomeFragment$special$$inlined$activityViewModels$default$1(this);
        RoomHomeFragment$special$$inlined$activityViewModels$default$2 roomHomeFragment$special$$inlined$activityViewModels$default$2 = new RoomHomeFragment$special$$inlined$activityViewModels$default$2(this);
        this.g = object = FragmentViewModelLazyKt.a(this, (KClass)object, roomHomeFragment$special$$inlined$activityViewModels$default$1, roomHomeFragment$special$$inlined$activityViewModels$default$2);
        object = new LinkedHashMap();
        this.j = object;
        this.o = object = b.a.b().getString("room_cache_data", "");
        this.p = object = f.c.a().c("room_cache_open", true);
        object = new z0();
        this.q = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ Unit A0(RoomHomeFragment roomHomeFragment) {
        return RoomHomeFragment.s1(roomHomeFragment);
    }

    private final void A1(Context object) {
        UploadView uploadView = new UploadView((Context)object);
        object = "room_home";
        uploadView.setPageName((String)object);
        int n8 = uploadView.isShow();
        if (n8 == 0) {
            boolean bl;
            uploadView.setVisibility(0);
            n8 = 1065353216;
            float f9 = 1.0f;
            uploadView.setAlpha(f9);
            object = com.blankj.utilcode.util.a.b();
            if (object == null || (bl = ((Activity)object).isFinishing()) || (bl = ((Activity)object).isDestroyed())) {
                object = com.blankj.utilcode.util.a.b();
            }
            if (object != null && !(bl = ((Activity)object).isFinishing()) && !(bl = ((Activity)object).isDestroyed())) {
                uploadView.show((Activity)object);
            } else {
                return;
            }
        }
        object = this.h;
        uploadView.showFloatView((PublishResult)object);
    }

    public static /* synthetic */ void B0(RoomHomeFragment roomHomeFragment, View view) {
        RoomHomeFragment.a1(roomHomeFragment, view);
    }

    public static /* synthetic */ void C0(RoomHomeFragment roomHomeFragment, View view) {
        RoomHomeFragment.Y0(roomHomeFragment, view);
    }

    public static /* synthetic */ void D0(RoomHomeFragment roomHomeFragment) {
        RoomHomeFragment.d1(roomHomeFragment);
    }

    public static /* synthetic */ Unit E0(RoomHomeFragment roomHomeFragment, RoomTabBean roomTabBean) {
        return RoomHomeFragment.f1(roomHomeFragment, roomTabBean);
    }

    public static /* synthetic */ void F0(RoomHomeFragment roomHomeFragment) {
        RoomHomeFragment.v1(roomHomeFragment);
    }

    public static /* synthetic */ Unit G0(RoomHomeRefreshCacheEvent roomHomeRefreshCacheEvent) {
        return RoomHomeFragment.o1(roomHomeRefreshCacheEvent);
    }

    public static /* synthetic */ void H0(RoomHomeFragment roomHomeFragment) {
        RoomHomeFragment.p1(roomHomeFragment);
    }

    public static /* synthetic */ void I0(RoomHomeFragment roomHomeFragment, View view) {
        RoomHomeFragment.Z0(roomHomeFragment, view);
    }

    public static /* synthetic */ void J0(DialogInterface dialogInterface) {
        RoomHomeFragment.y1(dialogInterface);
    }

    public static /* synthetic */ void K0(RoomHomeFragment roomHomeFragment, AppBarLayout appBarLayout, int n8) {
        RoomHomeFragment.e1(roomHomeFragment, appBarLayout, n8);
    }

    public static /* synthetic */ Unit L0(RoomHomeFragment roomHomeFragment, PublishResult publishResult) {
        return RoomHomeFragment.j1(roomHomeFragment, publishResult);
    }

    public static /* synthetic */ Unit M0(RoomHomeFragment roomHomeFragment, RoomHomeCacheEvent roomHomeCacheEvent) {
        return RoomHomeFragment.n1(roomHomeFragment, roomHomeCacheEvent);
    }

    public static /* synthetic */ Unit N0(RoomHomeFragment roomHomeFragment, JoinRoomEvent joinRoomEvent) {
        return RoomHomeFragment.l1(roomHomeFragment, joinRoomEvent);
    }

    public static /* synthetic */ Unit O0(RoomHomeFragment roomHomeFragment, RoomBean roomBean) {
        return RoomHomeFragment.g1(roomHomeFragment, roomBean);
    }

    public static /* synthetic */ Unit P0(RoomHomeFragment roomHomeFragment) {
        return RoomHomeFragment.x1(roomHomeFragment);
    }

    public static /* synthetic */ IPublishApi Q0() {
        return RoomHomeFragment.h1();
    }

    public static final /* synthetic */ int R0(RoomHomeFragment roomHomeFragment) {
        return roomHomeFragment.k;
    }

    public static final /* synthetic */ boolean S0(RoomHomeFragment roomHomeFragment) {
        return roomHomeFragment.W0();
    }

    private final void T0() {
        int n8;
        Object object = b.a.b();
        Object object2 = "room_cache_data";
        String string2 = "";
        this.o = object = ((MMKV)object).getString((String)object2, string2);
        if (object != null && (n8 = object.length()) != 0) {
            object = (q)this.getMViewBinding();
            if (object != null && (object = ((q)object).d) != null) {
                object2 = RoomCacheStatus.END;
                ((RoomCacheAnimationView)object).setStatus((RoomCacheStatus)((Object)object2));
            }
        } else {
            object = (q)this.getMViewBinding();
            if (object != null && (object = ((q)object).d) != null) {
                object2 = RoomCacheStatus.START;
                ((RoomCacheAnimationView)object).setStatus((RoomCacheStatus)((Object)object2));
            }
        }
    }

    private final IPublishApi U0() {
        return (IPublishApi)this.q.getValue();
    }

    private final RoomViewModel V0() {
        return (RoomViewModel)this.g.getValue();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean W0() {
        Object object = this.p;
        String string2 = null;
        if (object == null) return 0 != 0;
        object = ((ConfigBean)object).getValue();
        if (object == null) return 0 != 0;
        int n8 = object.length();
        if (!n8) return 0 != 0;
        object = this.p;
        if (object != null) {
            string2 = ((ConfigBean)object).getValue();
        }
        if ((n8 = Intrinsics.c(string2, object = "true")) == 0) return 0 != 0;
        return 1 != 0;
    }

    private static final void Y0(RoomHomeFragment roomHomeFragment, View view) {
        roomHomeFragment.q1();
    }

    private static final void Z0(RoomHomeFragment roomHomeFragment, View view) {
        roomHomeFragment.q1();
    }

    private static final void a1(RoomHomeFragment fragment, View object) {
        int n8;
        object = b.a.b();
        String string2 = "room_cache_data";
        String string3 = "";
        if ((object = ((MMKV)object).getString(string2, string3)) != null && (n8 = object.length()) != 0) {
            object = fragment.q0();
            if (object != null) {
                fragment = fragment.i;
                object.n(fragment);
            }
        } else {
            fragment.w1();
        }
    }

    private final void b1() {
        int n8;
        this.c1();
        Object object = this.o;
        if (object != null && (n8 = object.length()) != 0) {
            object = (q)this.getMViewBinding();
            if (object != null && (object = ((q)object).d) != null) {
                RoomCacheStatus roomCacheStatus = RoomCacheStatus.END;
                ((RoomCacheAnimationView)object).setStatus(roomCacheStatus);
            }
        } else {
            object = (q)this.getMViewBinding();
            if (object != null && (object = ((q)object).d) != null) {
                RoomCacheStatus roomCacheStatus = RoomCacheStatus.START;
                ((RoomCacheAnimationView)object).setStatus(roomCacheStatus);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void c1() {
        int n8;
        Object object = this.p;
        String string2 = null;
        if (object != null) {
            object = ((ConfigBean)object).getValue();
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null && (n8 = object.length()) != 0) {
            object = this.p;
            if (object != null) {
                string2 = ((ConfigBean)object).getValue();
            }
            if ((n8 = (int)(Intrinsics.c(string2, object = "true") ? 1 : 0)) != 0) {
                object = (q)this.getMViewBinding();
                if (object == null) return;
                object = ((q)object).d;
                if (object == null) return;
                c.k((View)object);
                return;
            }
        }
        if ((object = (q)this.getMViewBinding()) == null) return;
        object = ((q)object).d;
        if (object == null) return;
        c.g((View)object);
    }

    private static final void d1(RoomHomeFragment roomHomeFragment) {
        roomHomeFragment.r1();
    }

    private static final void e1(RoomHomeFragment object, AppBarLayout appBarLayout, int n8) {
        if ((object = (q)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((q)object).g) != null) {
            boolean bl = n8 >= 0;
            ((SwipeRefreshLayout)object).setEnabled(bl);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static final Unit f1(RoomHomeFragment var0, RoomTabBean var1_1) {
        block14: {
            block15: {
                block16: {
                    block13: {
                        var2_2 = nh.m.a.c();
                        var3_3 = -1;
                        if (var2_2 == null) {
                            var4_4 = var3_3;
                        } else {
                            var5_5 /* !! */  = RoomHomeFragment$b.a;
                            var4_4 = var2_2.ordinal();
                            var4_4 = var5_5 /* !! */ [var4_4];
                        }
                        var6_6 = 2;
                        var7_7 = 1;
                        var8_8 = 0;
                        if (var4_4 == var7_7 || var4_4 == var6_6 || var4_4 == (var7_7 = 3) || var4_4 == (var7_7 = 4)) break block13;
                        if (var1_1 != null && (var2_2 = var1_1.getItems()) != null) {
                            var2_2 = var2_2.iterator();
                            block0: while ((var6_6 = (int)var2_2.hasNext()) != 0) {
                                var5_5 /* !! */  = (int[])((RoomTabItem)var2_2.next()).getTabId();
                                var6_6 = (int)Intrinsics.c(var5_5 /* !! */ , var9_9 = var1_1.getDefTabId());
                                if (var6_6 != 0) lbl-1000:
                                // 4 sources

                                {
                                    while (true) {
                                        var3_3 = var8_8;
                                        break block0;
                                        break;
                                    }
                                }
                                ++var8_8;
                            }
lbl24:
                            // 5 sources

                            while (true) {
                                var8_8 = var3_3;
                                ** GOTO lbl68
                                break;
                            }
                        }
                        break block14;
                    }
                    var2_2 = f.c.a();
                    var9_10 = RoomHomeFragment.s;
                    if ((var2_2 = f.d((f)var2_2, var9_10, false, var6_6, null)) != null && (var2_2 = var2_2.getValue()) != null) {
                        var4_4 = (int)Boolean.parseBoolean((String)var2_2);
                    } else {
                        var4_4 = 0;
                        var2_2 = null;
                    }
                    if (var4_4 == 0) break block15;
                    if (var1_1 == null || (var2_2 = var1_1.getItems()) == null) break block16;
                    var1_1 = var2_2.iterator();
                    while (true) {
                        if ((var4_4 = (int)var1_1.hasNext()) == 0) ** GOTO lbl24
                        var2_2 = ((RoomTabItem)var1_1.next()).getTabId();
                        var4_4 = (int)Intrinsics.c(var2_2, var5_5 /* !! */  = (int[])"images");
                        if (var4_4 != 0) ** GOTO lbl-1000
                        ++var8_8;
                    }
                }
                if (var1_1 == null || (var2_2 = var1_1.getItems()) == null) break block14;
                var2_2 = var2_2.iterator();
                while (true) {
                    if ((var6_6 = (int)var2_2.hasNext()) == 0) ** GOTO lbl24
                    var5_5 /* !! */  = (int[])((RoomTabItem)var2_2.next()).getTabId();
                    var6_6 = (int)Intrinsics.c(var5_5 /* !! */ , var9_10 = var1_1.getDefTabId());
                    if (var6_6 != 0) ** GOTO lbl-1000
                    ++var8_8;
                }
            }
            if (var1_1 != null && (var2_2 = var1_1.getItems()) != null) {
                var2_2 = var2_2.iterator();
                while (true) {
                    if ((var6_6 = (int)var2_2.hasNext()) != 0) ** break;
                    ** continue;
                    var5_5 /* !! */  = (int[])((RoomTabItem)var2_2.next()).getTabId();
                    var6_6 = (int)Intrinsics.c(var5_5 /* !! */ , var9_10 = var1_1.getDefTabId());
                    if (var6_6 == 0) ** break;
                    ** continue;
                    ++var8_8;
                }
            }
        }
        var0.w0(var8_8);
        var0.initViewPager();
        var0.s0();
        return Unit.a;
    }

    private static final Unit g1(RoomHomeFragment object, RoomBean object2) {
        int n8;
        Object object3;
        Object object4 = null;
        if (object2 != null) {
            object3 = ((RoomBean)object2).getItems();
        } else {
            n8 = 0;
            object3 = null;
        }
        object3 = (Collection)object3;
        if (object3 != null && (n8 = object3.isEmpty()) == 0) {
            object3 = (q)((PageStatusFragment)object).getMViewBinding();
            if ((object3 == null || (object3 = ((q)object3).j) == null || (n8 = ((View)object3).getVisibility()) != 0) && (object3 = (q)((PageStatusFragment)object).getMViewBinding()) != null && (object3 = ((q)object3).j) != null) {
                c.k((View)object3);
            }
            if ((object3 = (q)((PageStatusFragment)object).getMViewBinding()) != null && (object3 = ((q)object3).j) != null) {
                if (object2 != null) {
                    object4 = ((RoomBean)object2).getItems();
                }
                Intrinsics.e(object4);
                ((CommunityRoomsView)object3).setList((List)object4);
            }
            if ((object = (q)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((q)object).j) != null) {
                object2 = "room_home";
                object4 = "room_home_community";
                ((RoomsHomeBaseView)object).setReportName((String)object2, (String)object4);
            }
        }
        return Unit.a;
    }

    private static final IPublishApi h1() {
        Object[] objectArray = new Object[]{};
        return (IPublishApi)TheRouter.d(IPublishApi.class, objectArray);
    }

    private final void i1() {
        q0 q02 = new q0(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = PublishResult.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = kotlinx.coroutines.y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, q02);
    }

    private static final Unit j1(RoomHomeFragment roomHomeFragment, PublishResult publishResult) {
        Intrinsics.h(publishResult, "it");
        roomHomeFragment.u1(publishResult);
        return Unit.a;
    }

    private final void k1() {
        t0 t02 = new t0(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = JoinRoomEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = kotlinx.coroutines.y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, t02);
    }

    private static final Unit l1(RoomHomeFragment roomHomeFragment, JoinRoomEvent joinRoomEvent) {
        Object object = "value";
        Intrinsics.h(joinRoomEvent, (String)object);
        boolean bl = joinRoomEvent.getJoin();
        if (bl) {
            Context context = roomHomeFragment.getContext();
            if (context != null) {
                RoomViewModel roomViewModel = roomHomeFragment.V0();
                int n8 = 6;
                boolean bl2 = false;
                Object var8_12 = null;
                RoomViewModel.u(roomViewModel, context, null, 0, n8, null);
            }
        } else {
            object = (q)roomHomeFragment.getMViewBinding();
            if (object != null && (object = ((q)object).j) != null && (object = ((CommunityRoomsView)object).getDataList()) != null) {
                Object object2;
                Object object3;
                Object object4;
                block6: {
                    boolean bl3;
                    object = ((Iterable)object).iterator();
                    while (bl3 = object.hasNext()) {
                        object3 = object4 = object.next();
                        object3 = ((RoomItem)object4).getGroupId();
                        boolean bl4 = Intrinsics.c(object3, object2 = joinRoomEvent.getGroupId());
                        if (!bl4) continue;
                        break block6;
                    }
                    bl3 = false;
                    object4 = null;
                }
                object4 = (RoomItem)object4;
                if (object4 != null && (object2 = roomHomeFragment.getContext()) != null) {
                    object3 = roomHomeFragment.V0();
                    int n9 = 6;
                    boolean bl5 = false;
                    RoomViewModel.u(object3, (Context)object2, null, 0, n9, null);
                }
            }
        }
        return Unit.a;
    }

    private final void loadData() {
        Context context = this.getContext();
        if (context != null) {
            RoomViewModel roomViewModel = this.V0();
            int n8 = 6;
            RoomViewModel.u(roomViewModel, context, null, 0, n8, null);
        }
    }

    private final void m1() {
        r0 r02 = new r0(this);
        Object object = AppScopeVMlProvider.INSTANCE;
        Object object2 = FlowEventBus.class;
        Object object3 = (FlowEventBus)((AppScopeVMlProvider)object).getApplicationScopeViewModel((Class)object2);
        String string2 = RoomHomeCacheEvent.class.getName();
        Object object4 = "getName(...)";
        Intrinsics.g(string2, (String)object4);
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = kotlinx.coroutines.y0.c().d();
        ((FlowEventBus)object3).observeEvent(this, string2, lifecycle$State, a22, false, r02);
        s0 s02 = new s0();
        object = object3 = ((AppScopeVMlProvider)object).getApplicationScopeViewModel((Class)object2);
        object = object3;
        object3 = RoomHomeRefreshCacheEvent.class.getName();
        Intrinsics.g(object3, (String)object4);
        a2 a23 = kotlinx.coroutines.y0.c().d();
        object2 = this;
        object4 = object3;
        ((FlowEventBus)object).observeEvent(this, (String)object3, lifecycle$State, a23, false, s02);
    }

    private static final Unit n1(RoomHomeFragment roomHomeFragment, RoomHomeCacheEvent object) {
        Object object2 = "it";
        Intrinsics.h(object, object2);
        object = (q)roomHomeFragment.getMViewBinding();
        if (object != null && (object = ((q)object).d) != null) {
            object2 = RoomCacheStatus.END;
            ((RoomCacheAnimationView)object).setStatus((RoomCacheStatus)((Object)object2));
        }
        roomHomeFragment.o = object = b.a.b().getString("room_cache_data", "");
        return Unit.a;
    }

    private static final Unit o1(RoomHomeRefreshCacheEvent roomHomeRefreshCacheEvent) {
        Intrinsics.h(roomHomeRefreshCacheEvent, "it");
        return Unit.a;
    }

    private static final void p1(RoomHomeFragment roomHomeFragment) {
        ViewPager2 viewPager2 = roomHomeFragment.z0();
        if (viewPager2 != null) {
            int n8 = roomHomeFragment.o0();
            viewPager2.setCurrentItem(n8, false);
        }
        aq.h.a.q(false);
    }

    private final void r1() {
        this.loadData();
        this.T0();
        Object object = this.j;
        int n8 = this.r0();
        Object object2 = n8;
        object = (Fragment)object.get(object2);
        if (object != null && (object = (n8 = object instanceof ep.b) != 0 ? (ep.b)object : null) != null) {
            object2 = new e1(this);
            object.doRefresh((Function0)object2);
        }
    }

    private static final Unit s1(RoomHomeFragment object) {
        boolean bl;
        boolean bl2;
        Object object2 = (q)((PageStatusFragment)object).getMViewBinding();
        if (object2 != null && (object2 = ((q)object2).g) != null && (bl2 = ((SwipeRefreshLayout)object2).isRefreshing()) == (bl = true) && (object = (q)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((q)object).g) != null) {
            bl2 = false;
            object2 = null;
            ((SwipeRefreshLayout)object).setRefreshing(false);
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void t1(boolean bl) {
        Object object;
        block5: {
            Throwable throwable2;
            Object object2;
            block4: {
                Object object3;
                block3: {
                    int n8;
                    block2: {
                        object = bl ? "tab_refresh" : "feed_error";
                        object = TuplesKt.a("opt_type", object);
                        n8 = 1;
                        object3 = new Pair[n8];
                        int n9 = 0;
                        object2 = null;
                        object3[0] = object;
                        object = MapsKt.m((Pair[])object3);
                        try {
                            object3 = Result.Companion;
                            object3 = this.V0();
                            object3 = ((RoomViewModel)object3).G();
                            object3 = ((LiveData)object3).f();
                            object3 = (RoomTabBean)object3;
                            if (object3 == null || (object3 = ((RoomTabBean)object3).getItems()) == null) break block2;
                            n9 = this.r0();
                            object3 = object3.get(n9);
                            if ((object3 = (RoomTabItem)object3) == null || (object3 = ((RoomTabItem)object3).getTabId()) == null) break block2;
                            object2 = "subpage_name";
                            StringBuilder stringBuilder = new StringBuilder();
                            String string2 = "room_home_";
                            stringBuilder.append(string2);
                            stringBuilder.append((String)object3);
                            object3 = stringBuilder.toString();
                            object3 = object.put(object2, object3);
                            object3 = (String)object3;
                            break block3;
                        }
                        catch (Throwable throwable2) {
                            break block4;
                        }
                    }
                    n8 = 0;
                    object3 = null;
                }
                Result.constructor-impl(object3);
                break block5;
            }
            object2 = Result.Companion;
            Object object4 = ResultKt.a(throwable2);
            Result.constructor-impl(object4);
        }
        hj.i.a.p("room_home", (Map)object);
    }

    private static final void v1(RoomHomeFragment roomHomeFragment) {
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        roomHomeFragment.A1(application);
    }

    private final void w1() {
        RequestCacheRoomDialog requestCacheRoomDialog = RequestCacheRoomDialog.g.a();
        Object object = new u0(this);
        requestCacheRoomDialog.t0((Function0)object);
        object = requestCacheRoomDialog.getDialog();
        if (object != null) {
            boolean bl = true;
            ((Dialog)object).setCanceledOnTouchOutside(bl);
        }
        object = new v0();
        requestCacheRoomDialog.j0((DialogInterface.OnDismissListener)object);
        object = this.getContext();
        requestCacheRoomDialog.k0((Context)object, "room_cache_dialog");
    }

    private static final Unit x1(RoomHomeFragment object) {
        int n8;
        Object object2 = nh.m.a;
        boolean n82 = ((m)object2).e();
        if (!n82) {
            object = uh.b.a;
            int n9 = R$string.no_network_toast;
            ((b$a)object).d(n9);
            return Unit.a;
        }
        object2 = ((RoomBaseFragment)object).q0();
        if (object2 != null) {
            Fragment fragment = ((RoomHomeFragment)object).i;
            object2.g(fragment, false);
        }
        if (((object2 = ((RoomHomeFragment)object).o) == null || (n8 = object2.length()) == 0) && (object = (q)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((q)object).d) != null) {
            object2 = RoomCacheStatus.LOADING;
            ((RoomCacheAnimationView)object).setStatus((RoomCacheStatus)((Object)object2));
        }
        return Unit.a;
    }

    private static final void y1(DialogInterface dialogInterface) {
    }

    private final void z1() {
        Object object = b.a;
        Object object2 = ((b)object).b();
        Object object3 = null;
        String string2 = "show_room_cache_guide";
        boolean bl = ((MMKV)object2).getBoolean(string2, false);
        if (!bl && (bl = this.W0())) {
            object2 = new RoomHomeFragment$e(this);
            object3 = (q)this.getMViewBinding();
            if (object3 != null && (object3 = ((q)object3).b) != null) {
                c.k((View)object3);
            }
            if ((object3 = (q)this.getMViewBinding()) != null && (object3 = ((q)object3).b) != null) {
                ((CountDownTimer)object2).start();
                object = ((b)object).b();
                bl = true;
                ((MMKV)object).putBoolean(string2, bl);
            }
        }
    }

    public int A() {
        return this.r0();
    }

    public void F() {
        this.T0();
    }

    public void O() {
        hj.b b9 = this.getLogViewConfig();
        if (b9 != null) {
            boolean bl = true;
            b9.k(bl);
        }
    }

    public q X0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = bq.q.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void e(boolean bl) {
        m m8 = nh.m.a;
        boolean bl2 = m8.e();
        if (!bl2) {
            b$a b$a = uh.b.a;
            int n8 = R$string.no_network_toast;
            b$a.d(n8);
            return;
        }
        this.t1(bl);
        Object object = (q)this.getMViewBinding();
        boolean bl3 = true;
        if (object != null && (object = ((q)object).c) != null) {
            ((AppBarLayout)object).setExpanded(bl3);
        }
        if ((object = (q)this.getMViewBinding()) != null && (object = ((q)object).g) != null) {
            ((SwipeRefreshLayout)object).setRefreshing(bl3);
        }
        this.r1();
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        Object object;
        Object object2 = (q)this.getMViewBinding();
        if (object2 != null && (object2 = ((q)object2).e) != null) {
            object = new p0(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = (q)this.getMViewBinding()) != null && (object2 = ((q)object2).i) != null) {
            object = new x0(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = (q)this.getMViewBinding()) != null && (object2 = ((q)object2).d) != null) {
            object = new y0(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = (q)this.getMViewBinding()) != null && (object2 = ((q)object2).k) != null) {
            object = new RoomHomeFragment$c(this);
            ((ViewPager2)object2).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
        }
    }

    public void initViewData() {
        Object object;
        int n8;
        int n9;
        Object object2;
        Object object3 = (q)this.getMViewBinding();
        if (object3 != null && (object3 = ((q)object3).g) != null) {
            object2 = ((View)object3).getContext();
            n9 = R$color.bg_01;
            n8 = androidx.core.content.b.getColor((Context)object2, n9);
            ((SwipeRefreshLayout)object3).setProgressBackgroundColorSchemeColor(n8);
            object2 = ((View)object3).getContext();
            n9 = R$color.main_gradient_center;
            n8 = androidx.core.content.b.getColor((Context)object2, n9);
            object = ((View)object3).getContext();
            int n10 = R$color.main_gradient_start;
            n9 = androidx.core.content.b.getColor((Context)object, n10);
            object2 = new int[]{n8, n9};
            ((SwipeRefreshLayout)object3).setColorSchemeColors((int[])object2);
            object2 = new a1(this);
            ((SwipeRefreshLayout)object3).setOnRefreshListener((SwipeRefreshLayout$j)object2);
        }
        if ((object3 = (q)this.getMViewBinding()) != null && (object3 = ((q)object3).c) != null) {
            object2 = new b1(this);
            ((AppBarLayout)object3).addOnOffsetChangedListener((AppBarLayout$g)object2);
        }
        if ((object3 = (q)this.getMViewBinding()) != null && (object3 = ((q)object3).e) != null && (n8 = (object2 = this.getActivity()) instanceof RoomHomeActivity) == 0) {
            object2 = ((View)object3).getLayoutParams();
            object = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams";
            Intrinsics.f(object2, (String)object);
            object2 = (ViewGroup.MarginLayoutParams)object2;
            ((ViewGroup.MarginLayoutParams)object2).bottomMargin = n9 = a.b(104);
            ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object2);
        }
        this.b1();
    }

    public void initViewModel() {
        super.initViewModel();
        b0 b02 = this.V0().v();
        Function1 function1 = new c1(this);
        RoomHomeFragment$d roomHomeFragment$d = new RoomHomeFragment$d(function1);
        b02.j(this, roomHomeFragment$d);
        b02 = this.V0().G();
        function1 = new d1(this);
        roomHomeFragment$d = new RoomHomeFragment$d(function1);
        b02.j(this, roomHomeFragment$d);
        this.i1();
        this.k1();
        this.m1();
    }

    public void lazyLoadData() {
        this.V0().H();
        this.loadData();
    }

    public void lazyLoadWithoutNet() {
        this.V0().H();
        this.loadData();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Fragment m0(int n8) {
        Object object;
        Object object2 = null;
        try {
            Object object3;
            int n9;
            Object object4;
            Object object5;
            object = this.V0();
            object = ((RoomViewModel)object).G();
            object = ((LiveData)object).f();
            object = (RoomTabBean)object;
            if (object != null && (object = ((RoomTabBean)object).getItems()) != null) {
                object = object.get(n8);
                if ((object = (RoomTabItem)object) != null) {
                    object5 = ((RoomTabItem)object).getTabId();
                    object4 = RoomTabId.EXPLORE;
                    boolean bl = Intrinsics.c(object5, object4 = ((RoomTabId)((Object)object4)).getValue());
                    if (bl) {
                        object = this.q0();
                        if (object != null) {
                            object5 = this.n;
                            object4 = this.l;
                            String string2 = this.m;
                            object = object.d((String)object5, (String)object4, string2);
                        } else {
                            n9 = 0;
                            object = null;
                        }
                        this.k = n8;
                        int n10 = this.r0();
                        if (n10 == n8) {
                            object5 = this.getMViewBinding();
                            if (((object5 = (q)object5) == null || (object5 = ((q)object5).d) == null || (n10 = ((View)object5).getVisibility()) != 0) && (n10 = (int)(this.W0() ? 1 : 0)) != 0) {
                                object5 = this.getMViewBinding();
                                if ((object5 = (q)object5) != null && (object5 = ((q)object5).d) != null) {
                                    c.k((View)object5);
                                }
                            }
                        }
                        this.i = object;
                        object3 = n8;
                        object5 = this.j;
                        object5.put(object3, object);
                    } else {
                        object4 = RoomTabId.NEARBY;
                        bl = Intrinsics.c(object5, object4 = ((RoomTabId)((Object)object4)).getValue());
                        if (bl) {
                            object = this.q0();
                            if (object != null) {
                                object5 = this.n;
                                object = object.l((String)object5);
                            } else {
                                n9 = 0;
                                object = null;
                            }
                            object3 = n8;
                            object5 = this.j;
                            object5.put(object3, object);
                        } else {
                            object4 = RoomTabId.DISCOVER;
                            boolean bl2 = Intrinsics.c(object5, object4 = ((RoomTabId)((Object)object4)).getValue());
                            if (bl2) {
                                object5 = this.q0();
                                if (object5 != null) {
                                    object4 = this.n;
                                    object = object5.b((String)object4, (RoomTabItem)object, n8);
                                } else {
                                    n9 = 0;
                                    object = null;
                                }
                                object3 = n8;
                                object5 = this.j;
                                object5.put(object3, object);
                            } else {
                                object5 = ((RoomTabItem)object).getType();
                                object4 = RoomTabType.H5;
                                bl2 = Intrinsics.c(object5, object4 = ((RoomTabType)((Object)object4)).getValue());
                                if (bl2) {
                                    object3 = WebFragmentV2.A;
                                    object3 = ((WebFragmentV2$a)object3).b();
                                    object5 = "url";
                                    object = ((RoomTabItem)object).getUrl();
                                    object = TuplesKt.a(object5, object);
                                    object5 = "tool_status_bar_hidden";
                                    object4 = Boolean.TRUE;
                                    object5 = TuplesKt.a(object5, object4);
                                    Pair[] pairArray = "tool_bar_hidden";
                                    object4 = TuplesKt.a(pairArray, object4);
                                    int n11 = 3;
                                    pairArray = new Pair[n11];
                                    pairArray[0] = object;
                                    n9 = 1;
                                    pairArray[n9] = object5;
                                    n9 = 2;
                                    pairArray[n9] = object4;
                                    object = androidx.core.os.d.b(pairArray);
                                    ((Fragment)object3).setArguments((Bundle)object);
                                    object = object3;
                                } else {
                                    object5 = this.q0();
                                    if (object5 != null) {
                                        object4 = this.n;
                                        object = object5.c((String)object4, (RoomTabItem)object, n8);
                                    } else {
                                        n9 = 0;
                                        object = null;
                                    }
                                    object3 = n8;
                                    object5 = this.j;
                                    object5.put(object3, object);
                                }
                            }
                        }
                    }
                    if (object != null) return object;
                }
            }
            if ((object3 = this.q0()) != null) {
                object = this.n;
                object5 = this.l;
                object4 = this.m;
                object = object3 = object3.d((String)object, (String)object5, (String)object4);
            } else {
                n9 = 0;
                object = null;
            }
            this.i = object;
            return object;
        }
        catch (Throwable throwable) {
            IPostDetailApi iPostDetailApi = this.q0();
            if (iPostDetailApi != null) {
                object2 = this.n;
                object = this.l;
                String string3 = this.m;
                object2 = iPostDetailApi.d((String)object2, (String)object, string3);
            }
            this.i = object2;
            return object2;
        }
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("room_home", false, 2, null);
        return b9;
    }

    public void onCreate(Bundle object) {
        String string2;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        String string3 = null;
        if (object != null) {
            string2 = "post_id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            object = null;
        }
        this.l = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "ops";
            object = ((BaseBundle)object).getString(string2);
        } else {
            object = null;
        }
        this.m = object;
        object = this.getArguments();
        if (object != null) {
            string3 = ((BaseBundle)object).getString("parent_type");
        }
        this.n = string3;
    }

    public void onResume() {
        super.onResume();
        this.z1();
        this.c1();
        Object object = aq.h.a;
        boolean bl = ((h)object).f();
        if (bl && (object = this.z0()) != null) {
            f1 f12 = new f1(this);
            long l8 = 200L;
            ((View)object).postDelayed(f12, l8);
        }
    }

    public void onStart() {
        super.onStart();
    }

    public void q1() {
        Context context = this.getContext();
        if (context == null) {
            return;
        }
        IPublishApi iPublishApi = this.U0();
        if (iPublishApi != null) {
            iPublishApi.b(context);
        }
    }

    public void retryLoadData() {
        this.loadData();
    }

    public void t() {
        Object object;
        Object object2 = nh.m.a;
        boolean bl = ((m)object2).e();
        if (!bl) {
            object2 = uh.b.a;
            int n8 = R$string.no_network_toast;
            ((b$a)object2).d(n8);
            return;
        }
        object2 = (q)this.getMViewBinding();
        if (object2 != null && (object2 = ((q)object2).d) != null) {
            object = RoomCacheStatus.LOADING;
            ((RoomCacheAnimationView)object2).setStatus((RoomCacheStatus)((Object)object));
        }
        if ((object2 = this.q0()) != null) {
            object = this.i;
            boolean bl2 = true;
            object2.g((Fragment)object, bl2);
        }
    }

    public MagicIndicator u0() {
        Object object = (q)this.getMViewBinding();
        object = object != null ? ((q)object).f : null;
        return object;
    }

    public final void u1(PublishResult object) {
        int n8;
        this.h = object;
        if (object != null) {
            n8 = ((PublishResult)object).getState();
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null && (n8 = ((Integer)object).intValue()) == 0 && (object = (q)this.getMViewBinding()) != null && (object = ((q)object).e) != null) {
            w0 w02 = new w0(this);
            long l8 = 1500L;
            ((View)object).postDelayed(w02, l8);
        }
    }

    public void v0(int n8) {
        Object object = (q)this.getMViewBinding();
        if (object != null && (object = ((q)object).g) != null) {
            Map map2 = this.j;
            Integer n9 = n8;
            n8 = map2.containsKey(n9) ? 1 : 0;
            ((SwipeRefreshLayout)object).setEnabled(n8 != 0);
        }
    }

    public void x0(RoomHomeTabTitleView roomHomeTabTitleView, int n8, List object) {
        Intrinsics.h(roomHomeTabTitleView, "tabView");
        Intrinsics.h(object, "tabList");
        RoomTabItem roomTabItem = (RoomTabItem)object.get(n8);
        object = roomTabItem.getName();
        roomHomeTabTitleView.setTitle((String)object);
        roomHomeTabTitleView.setBadge(roomTabItem);
    }

    public void y(String object) {
        int n8;
        if (object != null && (n8 = object.length()) != 0) {
            boolean bl;
            String string2;
            Object object2 = this.getLogViewConfig();
            if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
                string2 = "page_from";
                object = (String)((HashMap)object2).put(string2, object);
            }
            object = (bl = (object = this.getActivity()) instanceof RoomHomeActivity) ? "sub_page" : "main";
            object2 = this.getLogViewConfig();
            if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
                string2 = "container_name";
                object = (String)((HashMap)object2).put(string2, object);
            }
        }
        if ((object = (q)this.getMViewBinding()) != null && (object = ((q)object).k) != null) {
            n8 = this.n0();
            ((ViewPager2)object).setCurrentItem(n8);
        }
    }

    public List y0() {
        ArrayList<RoomTabItem> arrayList = new ArrayList<RoomTabItem>();
        Object object = (RoomTabBean)this.V0().G().f();
        if (object != null && (object = ((RoomTabBean)object).getItems()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                RoomTabItem roomTabItem = (RoomTabItem)object.next();
                arrayList.add(roomTabItem);
            }
        }
        return arrayList;
    }

    public ViewPager2 z0() {
        Object object = (q)this.getMViewBinding();
        object = object != null ? ((q)object).k : null;
        return object;
    }
}

