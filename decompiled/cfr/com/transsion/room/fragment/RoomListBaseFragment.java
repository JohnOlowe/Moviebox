/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import bq.r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.RoomJoinAnimationView;
import com.tn.lib.view.RoomJoinStatus;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.baseui.util.c;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.publish.api.GroupBean;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.adapter.RoomListAdapter;
import com.transsion.room.adapter.RoomListFrom;
import com.transsion.room.fragment.RoomListBaseFragment$a;
import com.transsion.room.fragment.RoomListBaseFragment$b;
import com.transsion.room.fragment.RoomListBaseFragment$c;
import com.transsion.room.fragment.g1;
import com.transsion.room.fragment.h1;
import com.transsion.room.fragment.i1;
import com.transsion.room.fragment.j1;
import com.transsion.room.fragment.k1;
import com.transsion.room.fragment.l1;
import com.transsion.room.fragment.m1;
import com.transsion.room.helper.l;
import com.transsion.room.viewmodel.RoomDetailViewModel;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsion.usercenter.R$string;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import f.j;
import hj.i;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import nh.m;
import p6.d;
import r6.f;
import sj.b;
import uh.b$a;

public abstract class RoomListBaseFragment
extends LazyFragment {
    private RoomListAdapter a;
    private b b;
    private RoomViewModel c;
    private RoomDetailViewModel d;
    private boolean e;
    private String f;
    private String g;
    private int h = 12;
    private Integer i;
    private RoomJoinAnimationView j;
    private View k;
    private final Lazy l;
    private final androidx.activity.result.b m;

    public RoomListBaseFragment() {
        Object object = new h1();
        this.l = object = LazyKt.b((Function0)object);
        object = new j();
        i1 i12 = new i1(this);
        object = this.registerForActivityResult((f.a)object, i12);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.m = object;
    }

    private static final void A0(RoomListBaseFragment roomListBaseFragment, BaseQuickAdapter object, View view, int n8) {
        Boolean bl;
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        Object object2 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 500L;
        boolean bl2 = ((c)object2).a(n9, l8);
        if (bl2) {
            return;
        }
        bl2 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof RoomItem;
        if ((object = bl2 ? (RoomItem)object : null) == null) {
            return;
        }
        object2 = ((RoomItem)object).getHasJoin();
        bl2 = Intrinsics.c(object2, bl = Boolean.TRUE);
        if (bl2) {
            roomListBaseFragment.I0((RoomItem)object, n8);
        } else {
            roomListBaseFragment.i = object = Integer.valueOf(n8);
            view = (RoomJoinAnimationView)view;
            roomListBaseFragment.j = view;
            roomListBaseFragment.D0();
        }
    }

    private static final void B0(RoomListBaseFragment roomListBaseFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        c c9 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 2000L;
        n9 = c9.a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        n9 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof RoomItem;
        if ((object = n9 != 0 ? (RoomItem)object : null) == null) {
            return;
        }
        n9 = roomListBaseFragment.e ? 1 : 0;
        if (n9 != 0) {
            roomListBaseFragment.H0((RoomItem)object);
        } else {
            roomListBaseFragment.I0((RoomItem)object, n8);
        }
    }

    private static final Unit C0(RoomListBaseFragment roomListBaseFragment, RoomNet object) {
        if (object == null) {
            object = roomListBaseFragment.j;
            if (object != null) {
                RoomJoinStatus roomJoinStatus = RoomJoinStatus.JOIN;
                ((RoomJoinAnimationView)object).setStatus(roomJoinStatus);
            }
        } else {
            object = roomListBaseFragment.j;
            if (object != null) {
                RoomJoinStatus roomJoinStatus = RoomJoinStatus.JOINED;
                ((RoomJoinAnimationView)object).setStatus(roomJoinStatus);
            }
        }
        roomListBaseFragment.j = null;
        roomListBaseFragment.i = null;
        return Unit.a;
    }

    private final void D0() {
        int n8;
        int n9;
        Object object = this.j;
        if (object != null && (n9 = ((RoomJoinAnimationView)object).isLoading()) == (n8 = 1)) {
            return;
        }
        n9 = this.checkLogin();
        if (n9 == 0) {
            return;
        }
        object = this.i;
        if (object != null) {
            Intrinsics.e(object);
            n9 = (Integer)object;
            if (n9 >= 0) {
                String string2;
                Object object2;
                object = this.a;
                if (object != null) {
                    object2 = this.i;
                    Intrinsics.e(object2);
                    n8 = (Integer)object2;
                    object = (RoomItem)((BaseQuickAdapter)object).getItem(n8);
                } else {
                    n9 = 0;
                    object = null;
                }
                object2 = com.transsion.baseui.util.c.a;
                int n10 = 1001;
                long l8 = 2000L;
                n8 = ((c)object2).a(n10, l8) ? 1 : 0;
                if (n8 != 0) {
                    return;
                }
                object2 = nh.m.a;
                n8 = ((m)object2).e() ? 1 : 0;
                if (n8 == 0) {
                    object = uh.b.a;
                    n8 = com.tn.lib.widget.R$string.no_network_toast;
                    ((b$a)object).d(n8);
                    return;
                }
                if (object != null && (string2 = ((RoomItem)object).getGroupId()) != null) {
                    object = this.j;
                    if (object != null) {
                        object2 = RoomJoinStatus.LOADING;
                        ((RoomJoinAnimationView)object).setStatus((RoomJoinStatus)((Object)object2));
                    }
                    if ((object = this.d) != null) {
                        ((RoomDetailViewModel)object).w(string2);
                    }
                    a a9 = com.transsion.baselib.helper.a.a;
                    String string3 = this.pageName();
                    int n11 = 56;
                    String string4 = "join";
                    com.transsion.baselib.helper.a.j(a9, string3, string4, string2, null, null, null, n11, null);
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ void F0(RoomListBaseFragment object, boolean bl, int n8, Object object2) {
        void var3_4;
        if (var3_4 == null) {
            int n9;
            int n10 = 1;
            if ((var2_3 &= n10) != 0) {
                n9 = n10;
            }
            ((RoomListBaseFragment)object).E0(n9 != 0);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadData");
        throw object;
    }

    private static final void G0(RoomListBaseFragment roomListBaseFragment, ActivityResult object) {
        Object object2 = "it";
        Intrinsics.h(object, object2);
        int n8 = ((ActivityResult)object).getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            roomListBaseFragment.D0();
        } else {
            object = roomListBaseFragment.j;
            if (object != null) {
                object2 = RoomJoinStatus.JOIN;
                ((RoomJoinAnimationView)object).setStatus((RoomJoinStatus)((Object)object2));
            }
            n8 = 0;
            object = null;
            roomListBaseFragment.j = null;
            roomListBaseFragment.i = null;
        }
    }

    private final void H0(RoomItem object) {
        Object object2 = lg.a.a;
        Object object3 = ((RoomItem)object).getName();
        String string2 = ((RoomItem)object).getGroupId();
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "onSelectRoom, name:";
        stringBuilder.append(string3);
        stringBuilder.append((String)object3);
        stringBuilder.append(",id:");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        int n8 = 4;
        stringBuilder = null;
        a$a.f((a$a)object2, "RoomList", string2, false, n8, null);
        object2 = new GroupBean();
        object3 = ((RoomItem)object).getGroupId();
        ((GroupBean)object2).setGroupId((String)object3);
        object3 = ((RoomItem)object).getName();
        ((GroupBean)object2).setName((String)object3);
        object3 = ((RoomItem)object).getDescription();
        ((GroupBean)object2).setDes((String)object3);
        object3 = ((RoomItem)object).getDescription();
        ((GroupBean)object2).setDescription((String)object3);
        object3 = String.valueOf(((RoomItem)object).getPostCount());
        ((GroupBean)object2).setPostCount((String)object3);
        object3 = ((RoomItem)object).getAvatar();
        ((GroupBean)object2).setAvatar((String)object3);
        object3 = String.valueOf(((RoomItem)object).getNewPostCount());
        ((GroupBean)object2).setNewPostCount((String)object3);
        object = ((RoomItem)object).getOps();
        ((GroupBean)object2).setOps((String)object);
        object = new fp.a();
        object3 = 6;
        ((fp.a)object).o((Integer)object3);
        int n9 = 1;
        object3 = n9;
        ((fp.a)object).n((Integer)object3);
        ((fp.a)object).m((GroupBean)object2);
        object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object3 = fp.a.class.getName();
        string2 = "getName(...)";
        Intrinsics.g(object3, string2);
        long l8 = 0L;
        ((FlowEventBus)object2).postEvent((String)object3, object, l8);
        object = this.getActivity();
        if (object != null) {
            ((Activity)object).finish();
        }
    }

    private final void I0(RoomItem roomItem, int n8) {
        Object object;
        String string2;
        Object object2;
        if (roomItem != null) {
            object2 = com.transsion.room.helper.l.a;
            string2 = this.f;
            object = this.pageName();
            ((l)object2).j(string2, (String)object, n8, roomItem);
        }
        object2 = TheRouter.c("/room/detail").I("item", roomItem);
        string2 = null;
        object = roomItem != null ? roomItem.getGroupId() : null;
        object2 = ((Navigator)object2).K("id", (String)object);
        object = this.requireContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
        this.s0(roomItem, n8);
    }

    private final boolean checkLogin() {
        ILoginApi iLoginApi;
        boolean bl;
        boolean bl2;
        Object object = this.getMLoginApi();
        if (object != null && (bl2 = object.a()) == (bl = true)) {
            return bl;
        }
        object = this.m;
        Context context = this.getContext();
        Intent intent = null;
        if (context != null && (iLoginApi = this.getMLoginApi()) != null) {
            intent = iLoginApi.o(context);
        }
        ((androidx.activity.result.b)object).a(intent);
        return false;
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.l.getValue();
    }

    private final void initExposureHelper() {
        b b9;
        RoomListBaseFragment$a roomListBaseFragment$a = new RoomListBaseFragment$a(this);
        int n8 = 4;
        float f9 = 0.6f;
        Object object = b9;
        b9 = new b(f9, roomListBaseFragment$a, false, n8, null);
        int n9 = 2;
        b9.n(n9);
        object = (r)this.getMViewBinding();
        if (object != null && (object = ((r)object).b) != null) {
            ((RecyclerView)object).addOnScrollListener(b9);
        }
        this.b = b9;
    }

    public static /* synthetic */ Unit k0(RoomListBaseFragment roomListBaseFragment, RoomNet roomNet) {
        return RoomListBaseFragment.C0(roomListBaseFragment, roomNet);
    }

    public static /* synthetic */ void l0(RoomListBaseFragment roomListBaseFragment) {
        RoomListBaseFragment.z0(roomListBaseFragment);
    }

    public static /* synthetic */ void m0(RoomListBaseFragment roomListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        RoomListBaseFragment.A0(roomListBaseFragment, baseQuickAdapter, view, n8);
    }

    private static final ILoginApi mLoginApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public static /* synthetic */ ILoginApi n0() {
        return RoomListBaseFragment.mLoginApi_delegate$lambda$0();
    }

    public static /* synthetic */ void o0(RoomListBaseFragment roomListBaseFragment) {
        RoomListBaseFragment.y0(roomListBaseFragment);
    }

    public static /* synthetic */ void p0(RoomListBaseFragment roomListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        RoomListBaseFragment.B0(roomListBaseFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void q0(RoomListBaseFragment roomListBaseFragment, ActivityResult activityResult) {
        RoomListBaseFragment.G0(roomListBaseFragment, activityResult);
    }

    public static final /* synthetic */ String r0(RoomListBaseFragment roomListBaseFragment) {
        return roomListBaseFragment.f;
    }

    private final void s0(RoomItem object, int n8) {
        long l8 = 0L;
        Long l9 = l8;
        if (object != null) {
            ((RoomItem)object).setNewPostCount(l9);
        }
        if ((object = this.a) != null) {
            ((RecyclerView$Adapter)object).notifyItemChanged(n8, l9);
        }
    }

    private static final void y0(RoomListBaseFragment roomListBaseFragment) {
        roomListBaseFragment.t0();
    }

    private static final void z0(RoomListBaseFragment roomListBaseFragment) {
        roomListBaseFragment.E0(false);
    }

    public abstract void E0(boolean var1);

    public void J0(RoomBean object) {
        boolean bl;
        Object object2;
        int n8;
        Object object3 = (r)this.getMViewBinding();
        int n9 = 1;
        if (object3 != null && (object3 = ((r)object3).c) != null && (n8 = ((SwipeRefreshLayout)object3).isRefreshing()) == n9 && (object3 = (r)this.getMViewBinding()) != null && (object3 = ((r)object3).c) != null) {
            ((SwipeRefreshLayout)object3).setRefreshing(false);
        }
        this.showContentView();
        object3 = this.a;
        if (object3 == null || (object3 = ((BaseQuickAdapter)object3).getData()) == null) {
            object3 = new ArrayList();
        }
        if (object != null && (object2 = (Collection)((RoomBean)object).getItems()) != null && !(bl = object2.isEmpty())) {
            boolean bl2;
            object2 = ((RoomBean)object).getPager();
            if (object2 != null) {
                object2 = ((Pager)object2).getNextPage();
            } else {
                bl = false;
                object2 = null;
            }
            this.g = object2;
            bl = ((RoomBean)object).isRefresh();
            if (bl) {
                object3 = this.getLogViewConfig();
                if (object3 != null) {
                    ((hj.b)object3).k(n9 != 0);
                }
                if ((object3 = this.a) != null) {
                    object2 = ((RoomBean)object).getItems();
                    ((BaseQuickAdapter)object3).n1((Collection)object2);
                }
            } else {
                object2 = ((RoomBean)object).getItems();
                if (object2 != null) {
                    ArrayList<Object> arrayList = new ArrayList<Object>();
                    Object object4 = object3;
                    object4 = (Collection)object3;
                    boolean bl3 = object4.isEmpty();
                    if (!bl3) {
                        object2 = object2.iterator();
                        while (bl3 = object2.hasNext()) {
                            object4 = (RoomItem)object2.next();
                            boolean bl4 = object3.contains(object4);
                            if (bl4) continue;
                            arrayList.add(object4);
                        }
                    } else {
                        object2 = (Collection)object2;
                        arrayList.addAll((Collection<Object>)object2);
                    }
                    if (bl = arrayList.isEmpty()) {
                        object2 = this.a;
                        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                            r6.f.u((f)object2, false, n9, null);
                        }
                        if ((n8 = (int)(object3.isEmpty() ? 1 : 0)) != 0) {
                            this.checkToShowEmptyView();
                        }
                    } else {
                        object3 = this.a;
                        if (object3 != null) {
                            ((BaseQuickAdapter)object3).q(arrayList);
                        }
                    }
                }
            }
            if ((object3 = this.a) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null && (n8 = (int)(((f)object3).r() ? 1 : 0)) == n9 && (object3 = this.a) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
                ((f)object3).s();
            }
            if ((object = ((RoomBean)object).getPager()) != null) {
                object = ((Pager)object).getHasMore();
                object3 = Boolean.TRUE;
                bl2 = Intrinsics.c(object, object3);
            } else {
                bl2 = false;
                object = null;
            }
            if (!bl2 && (object = this.a) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                r6.f.u((f)object, false, n9, null);
            }
            return;
        }
        n8 = object3.isEmpty();
        if (n8 != 0) {
            this.checkToShowEmptyView();
        } else {
            object3 = this.a;
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null && (n8 = ((f)object3).r()) == n9) {
                n8 = n9;
            } else {
                n8 = 0;
                object3 = null;
            }
            if (n8 != 0) {
                boolean bl5;
                if (object != null && (object = ((RoomBean)object).getPager()) != null) {
                    object = ((Pager)object).getHasMore();
                    object3 = Boolean.TRUE;
                    bl5 = Intrinsics.c(object, object3);
                } else {
                    bl5 = false;
                    object = null;
                }
                if (!bl5) {
                    object = this.a;
                    if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                        r6.f.u((f)object, false, n9, null);
                    }
                } else {
                    object = this.a;
                    if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                        ((f)object).v();
                    }
                }
            }
        }
    }

    public void checkToShowEmptyView() {
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        View view = null;
        if (!bl) {
            object = this.a;
            if (object != null) {
                view = this.getLocalNoNetworkView(false);
                ((BaseQuickAdapter)object).Y0(view);
            }
        } else {
            object = this.a;
            if (object != null) {
                view = this.getEmptyView(false);
                ((BaseQuickAdapter)object).Y0(view);
            }
        }
    }

    public String getEmptyDescText() {
        int n8 = R$string.profile_not_content;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public View getLoadingView() {
        Object object = this.k;
        if (object == null) {
            object = LayoutInflater.from(this.requireContext());
            int n8 = R$layout.layout_room_list_loading;
            FrameLayout frameLayout = this.getFlStateView();
            this.k = object = ((LayoutInflater)object).inflate(n8, (ViewGroup)frameLayout, false);
        }
        return this.k;
    }

    protected final String getMPage() {
        return this.g;
    }

    protected final int getMPerPage() {
        return this.h;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        Object object;
        int n8;
        int n9;
        Object object2;
        this.initExposureHelper();
        Object object3 = (r)this.getMViewBinding();
        if (object3 != null && (object3 = ((r)object3).c) != null) {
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
            object2 = new j1(this);
            ((SwipeRefreshLayout)object3).setOnRefreshListener((SwipeRefreshLayout$j)object2);
        }
        object2 = this.w0();
        n9 = this.e;
        object3 = new RoomListAdapter((RoomListFrom)((Object)object2), n9 != 0);
        object2 = ((BaseQuickAdapter)object3).h0();
        n9 = 1;
        ((f)object2).z(n9 != 0);
        ((BaseQuickAdapter)object3).h0().y(n9 != 0);
        object2 = ((BaseQuickAdapter)object3).h0();
        n9 = 3;
        ((f)object2).E(n9);
        object2 = ((BaseQuickAdapter)object3).h0();
        object = new k1(this);
        ((f)object2).D((p6.f)object);
        object2 = new RoomListBaseFragment$b();
        ((BaseQuickAdapter)object3).R0((DiffUtil$e)object2);
        n8 = R$id.v_join;
        object2 = new int[]{n8};
        ((BaseQuickAdapter)object3).l((int[])object2);
        object2 = new l1(this);
        ((BaseQuickAdapter)object3).s1((p6.b)object2);
        object2 = new m1(this);
        ((BaseQuickAdapter)object3).w1((d)object2);
        this.a = object3;
        object3 = (r)this.getMViewBinding();
        if (object3 != null && (object3 = ((r)object3).b) != null) {
            object = ((View)object3).getContext();
            object2 = new NpaLinearLayoutManager((Context)object);
            ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object2);
            object2 = this.a;
            ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object2);
        }
    }

    public void initViewModel() {
        boolean bl;
        Object object;
        Object object2 = this.d;
        if (object2 != null && (object2 = ((RoomDetailViewModel)object2).s()) != null) {
            object = new g1(this);
            RoomListBaseFragment$c roomListBaseFragment$c = new RoomListBaseFragment$c((Function1)object);
            ((LiveData)object2).j(this, roomListBaseFragment$c);
        }
        if (!(bl = ((m)(object2 = nh.m.a)).e()) && (object2 = this.a) != null) {
            object = this.getLocalNoNetworkView(false);
            ((BaseQuickAdapter)object2).Y0((View)object);
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void lazyLoadData() {
        this.showLoadingView();
        RoomListBaseFragment.F0(this, false, 1, null);
    }

    public void onCreate(Bundle object) {
        boolean bl;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            String string2 = "is_select_room";
            bl = ((BaseBundle)object).getBoolean(string2);
        } else {
            bl = false;
            object = null;
        }
        this.e = bl;
        object = new v0(this);
        this.c = object = (RoomViewModel)((v0)object).a(RoomViewModel.class);
        object = new v0(this);
        this.d = object = (RoomDetailViewModel)((v0)object).a(RoomDetailViewModel.class);
        this.f = object = hj.i.a.i();
    }

    public abstract String pageName();

    public void retryLoadData() {
        this.showLoadingView();
        RoomListBaseFragment.F0(this, false, 1, null);
    }

    public void t0() {
        this.g = null;
        RoomListBaseFragment.F0(this, false, 1, null);
    }

    protected final RoomListAdapter u0() {
        return this.a;
    }

    protected final RoomViewModel v0() {
        return this.c;
    }

    public abstract RoomListFrom w0();

    public r x0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = r.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

