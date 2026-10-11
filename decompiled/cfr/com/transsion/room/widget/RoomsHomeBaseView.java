/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.RoomJoinAnimationView;
import com.tn.lib.view.RoomJoinStatus;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.util.c;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.room.R$id;
import com.transsion.room.adapter.CommunityRoomsAdapter;
import com.transsion.room.viewmodel.RoomDetailViewModel;
import com.transsion.room.widget.RoomsHomeBaseView$a;
import com.transsion.room.widget.RoomsHomeBaseView$b;
import com.transsion.room.widget.k;
import com.transsion.room.widget.l;
import com.transsion.room.widget.m;
import com.transsion.room.widget.n;
import com.transsion.room.widget.o;
import com.transsion.room.widget.p;
import com.transsion.room.widget.q;
import com.transsion.room.widget.r;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import dz.a$a;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import p6.d;
import uh.b;
import uh.b$a;

public abstract class RoomsHomeBaseView
extends ConstraintLayout
implements aq.c,
a {
    private g4.a a;
    private Integer b;
    private RoomJoinAnimationView c;
    private String d;
    private String e;
    private final Set f;
    private final Lazy g;
    private final Lazy h;
    private CommunityRoomsAdapter i;

    public RoomsHomeBaseView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public RoomsHomeBaseView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public RoomsHomeBaseView(Context context, AttributeSet object, int n8) {
        Intrinsics.h(context, "context");
        super(context, (AttributeSet)object, n8);
        object = new LinkedHashSet();
        this.f = object;
        object = new l();
        this.g = object = LazyKt.b((Function0)object);
        object = new m(context);
        this.h = object = LazyKt.b((Function0)object);
        object = new CommunityRoomsAdapter();
        n8 = R$id.v_join;
        Object object2 = new int[]{n8};
        ((BaseQuickAdapter)object).l((int)object2);
        object2 = new n;
        super(this);
        ((BaseQuickAdapter)object).s1((p6.b)object2);
        object2 = new o;
        super(this);
        ((BaseQuickAdapter)object).w1((d)object2);
        object2 = new p;
        super(this);
        ((CommunityRoomsAdapter)object).E1(context, (View.OnClickListener)object2);
        this.i = object;
        context = (FragmentActivity)context;
        object = this.getMDetailViewModel().s();
        object2 = new q;
        super(this);
        RoomsHomeBaseView$b roomsHomeBaseView$b = new RoomsHomeBaseView$b((Function1)object2);
        ((LiveData)object).j((u)((Object)context), roomsHomeBaseView$b);
        this.z((FragmentActivity)context);
        this.s();
    }

    public /* synthetic */ RoomsHomeBaseView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    private static final Unit A(RoomsHomeBaseView object, JoinRoomEvent serializable) {
        Object object2;
        boolean bl;
        int n8;
        Object object3;
        block4: {
            Intrinsics.h(serializable, "value");
            object3 = ((RoomsHomeBaseView)object).i.getData().iterator();
            n8 = 0;
            while (bl = object3.hasNext()) {
                object2 = (RoomItem)object3.next();
                String string2 = serializable.getGroupId();
                bl = Intrinsics.c(string2, object2 = ((RoomItem)object2).getGroupId());
                if (!bl) {
                    ++n8;
                    continue;
                }
                break block4;
            }
            n8 = -1;
        }
        if (n8 >= 0) {
            object3 = (RoomItem)((RoomsHomeBaseView)object).i.f0(n8);
            if (object3 != null) {
                bl = serializable.getJoin();
                object2 = bl;
                ((RoomItem)object3).setHasJoin((Boolean)object2);
            }
            object = ((RoomsHomeBaseView)object).i;
            boolean bl2 = serializable.getJoin();
            serializable = Boolean.valueOf(bl2);
            ((RecyclerView$Adapter)object).notifyItemChanged(n8, serializable);
        }
        return Unit.a;
    }

    private final void D(int n8) {
        Object object = this.f;
        Object object2 = n8;
        boolean bl = object.contains(object2);
        if (!bl) {
            object = this.f;
            object2 = n8;
            object.add(object2);
            object = this.i;
            RoomItem roomItem = (RoomItem)((BaseQuickAdapter)object).f0(n8);
            if (roomItem == null) {
                return;
            }
            object = this.d;
            if (object != null && (object2 = this.e) != null) {
                com.transsion.room.helper.l l8 = com.transsion.room.helper.l.a;
                l8.e((String)object, (String)object2, roomItem);
            }
        }
    }

    public static final /* synthetic */ void access$handleExposureEvent(RoomsHomeBaseView roomsHomeBaseView) {
        roomsHomeBaseView.r();
    }

    private final RoomDetailViewModel getMDetailViewModel() {
        return (RoomDetailViewModel)this.h.getValue();
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.g.getValue();
    }

    public static /* synthetic */ RoomDetailViewModel h(Context context) {
        return RoomsHomeBaseView.x(context);
    }

    public static /* synthetic */ void i(RoomsHomeBaseView roomsHomeBaseView) {
        RoomsHomeBaseView.setList$lambda$10(roomsHomeBaseView);
    }

    public static /* synthetic */ void j(RoomsHomeBaseView roomsHomeBaseView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        RoomsHomeBaseView.u(roomsHomeBaseView, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit k(RoomsHomeBaseView roomsHomeBaseView, JoinRoomEvent joinRoomEvent) {
        return RoomsHomeBaseView.A(roomsHomeBaseView, joinRoomEvent);
    }

    public static /* synthetic */ ILoginApi l() {
        return RoomsHomeBaseView.y();
    }

    public static /* synthetic */ void m(RoomsHomeBaseView roomsHomeBaseView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        RoomsHomeBaseView.v(roomsHomeBaseView, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit n(RoomsHomeBaseView roomsHomeBaseView, RoomNet roomNet) {
        return RoomsHomeBaseView.p(roomsHomeBaseView, roomNet);
    }

    public static /* synthetic */ void o(RoomsHomeBaseView roomsHomeBaseView, View view) {
        RoomsHomeBaseView.w(roomsHomeBaseView, view);
    }

    private static final Unit p(RoomsHomeBaseView roomsHomeBaseView, RoomNet object) {
        if (object == null) {
            object = roomsHomeBaseView.c;
            if (object != null) {
                RoomJoinStatus roomJoinStatus = RoomJoinStatus.JOIN;
                ((RoomJoinAnimationView)object).setStatus(roomJoinStatus);
            }
        } else {
            object = roomsHomeBaseView.c;
            if (object != null) {
                RoomJoinStatus roomJoinStatus = RoomJoinStatus.JOINED;
                ((RoomJoinAnimationView)object).setStatus(roomJoinStatus);
            }
        }
        roomsHomeBaseView.c = null;
        roomsHomeBaseView.b = null;
        return Unit.a;
    }

    private final boolean q() {
        boolean bl;
        boolean bl2;
        ILoginApi iLoginApi = this.getMLoginApi();
        if (iLoginApi != null && (bl2 = iLoginApi.a()) == (bl = true)) {
            return bl;
        }
        iLoginApi = this.getMLoginApi();
        if (iLoginApi != null) {
            Context context = this.getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(context, string2);
            iLoginApi.j(context);
        }
        return false;
    }

    private final void r() {
        block9: {
            int n8;
            int n9;
            block11: {
                Object object;
                block10: {
                    Object object2;
                    block8: {
                        Object object3;
                        block7: {
                            object2 = this.getRecyclerView();
                            if (object2 != null) {
                                object2 = ((RecyclerView)object2).getLayoutManager();
                            } else {
                                n9 = 0;
                                object2 = null;
                            }
                            n8 = object2 instanceof GridLayoutManager;
                            if (n8 == 0) break block7;
                            object3 = object2;
                            object3 = (GridLayoutManager)object2;
                            n8 = ((LinearLayoutManager)object3).findFirstVisibleItemPosition();
                            break block8;
                        }
                        n8 = object2 instanceof LinearLayoutManager;
                        if (n8 == 0) break block9;
                        object3 = object2;
                        object3 = (LinearLayoutManager)object2;
                        n8 = ((LinearLayoutManager)object3).findFirstVisibleItemPosition();
                    }
                    object = object2;
                    object = (LinearLayoutManager)object2;
                    boolean bl = object instanceof GridLayoutManager;
                    if (!bl) break block10;
                    object2 = (GridLayoutManager)object2;
                    n9 = ((LinearLayoutManager)object2).findLastVisibleItemPosition();
                    break block11;
                }
                n9 = object instanceof LinearLayoutManager;
                if (n9 == 0) break block9;
                n9 = ((LinearLayoutManager)object).findLastVisibleItemPosition();
            }
            int n10 = -1;
            if (n8 != n10 && n9 != n10 && n8 <= (n9 += -1)) {
                while (true) {
                    this.D(n8);
                    if (n8 == n9) break;
                    ++n8;
                }
            }
        }
    }

    private final void s() {
        RecyclerView recyclerView = this.getRecyclerView();
        if (recyclerView != null) {
            RoomsHomeBaseView$a roomsHomeBaseView$a = new RoomsHomeBaseView$a(this);
            recyclerView.addOnScrollListener(roomsHomeBaseView$a);
        }
    }

    private static final void setList$lambda$10(RoomsHomeBaseView roomsHomeBaseView) {
        roomsHomeBaseView.s();
        roomsHomeBaseView.r();
    }

    private final void t() {
        int n8;
        int n9;
        Object object = this.c;
        if (object != null && (n9 = ((RoomJoinAnimationView)object).isLoading()) == (n8 = 1) || (object = this.b) == null) {
            return;
        }
        n9 = this.q();
        if (n9 == 0) {
            return;
        }
        object = this.b;
        if (object != null) {
            Intrinsics.e(object);
            n9 = (Integer)object;
            if (n9 >= 0) {
                object = this.i;
                Object object2 = this.b;
                Intrinsics.e(object2);
                n8 = (Integer)object2;
                object = (RoomItem)((BaseQuickAdapter)object).getItem(n8);
                object2 = com.transsion.baseui.util.c.a;
                int n10 = 1001;
                long l8 = 2000L;
                n8 = ((c)object2).a(n10, l8) ? 1 : 0;
                if (n8 != 0) {
                    return;
                }
                object2 = nh.m.a;
                n8 = ((nh.m)object2).e() ? 1 : 0;
                if (n8 == 0) {
                    object = uh.b.a;
                    n8 = R$string.no_network_toast;
                    ((b$a)object).d(n8);
                    return;
                }
                String string2 = ((RoomItem)object).getGroupId();
                if (string2 != null) {
                    object = this.c;
                    if (object != null) {
                        object2 = RoomJoinStatus.LOADING;
                        ((RoomJoinAnimationView)object).setStatus((RoomJoinStatus)((Object)object2));
                    }
                    object = this.getMDetailViewModel();
                    ((RoomDetailViewModel)object).w(string2);
                    String string3 = this.d;
                    if (string3 != null) {
                        com.transsion.baselib.helper.a a9 = com.transsion.baselib.helper.a.a;
                        int n11 = 56;
                        String string4 = "join";
                        com.transsion.baselib.helper.a.j(a9, string3, string4, string2, null, null, null, n11, null);
                    }
                }
            }
        }
    }

    private static final void u(RoomsHomeBaseView roomsHomeBaseView, BaseQuickAdapter object, View view, int n8) {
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
            roomsHomeBaseView.B((RoomItem)object, n8);
        } else {
            roomsHomeBaseView.b = object = Integer.valueOf(n8);
            view = (RoomJoinAnimationView)view;
            roomsHomeBaseView.c = view;
            roomsHomeBaseView.t();
        }
    }

    private static final void v(RoomsHomeBaseView roomsHomeBaseView, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        c c9 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 500L;
        n9 = c9.a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        n9 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof RoomItem;
        if ((object = n9 != 0 ? (RoomItem)object : null) == null) {
            return;
        }
        roomsHomeBaseView.B((RoomItem)object, n8);
    }

    private static final void w(RoomsHomeBaseView object, View object2) {
        ((RoomsHomeBaseView)object).C();
        object = ((RoomsHomeBaseView)object).d;
        if (object != null) {
            object2 = com.transsion.room.helper.l.a;
            ((com.transsion.room.helper.l)object2).h((String)object);
        }
    }

    private static final RoomDetailViewModel x(Context context) {
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        context = (FragmentActivity)context;
        v0 v02 = new v0((androidx.lifecycle.y0)((Object)context));
        return (RoomDetailViewModel)v02.a(RoomDetailViewModel.class);
    }

    private static final ILoginApi y() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private final void z(FragmentActivity fragmentActivity) {
        r r8 = new r(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = JoinRoomEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(fragmentActivity, string2, lifecycle$State, a22, false, r8);
    }

    protected final void B(RoomItem object, int n8) {
        Intrinsics.h(object, "item");
        long l8 = 0L;
        Object object2 = l8;
        ((RoomItem)object).setNewPostCount((Long)object2);
        Object object3 = this.i;
        ((RecyclerView$Adapter)object3).notifyItemChanged(n8, object2);
        Object object4 = this.d;
        if (object4 != null) {
            object2 = com.transsion.room.helper.l.a;
            object3 = this.e;
            ((com.transsion.room.helper.l)object2).g((String)object4, (String)object3, (RoomItem)object);
        }
        object4 = TheRouter.c("/room/detail");
        object = ((RoomItem)object).getGroupId();
        object = ((Navigator)object4).K("id", (String)object);
        object4 = this.getContext();
        Navigator.x((Navigator)object, (Context)object4, null, 2, null);
    }

    protected final void C() {
        Object object;
        Object object2 = this.d;
        if (object2 != null) {
            object = com.transsion.room.helper.l.a;
            String string2 = this.e;
            ((com.transsion.room.helper.l)object).d((String)object2, string2);
        }
        object2 = TheRouter.c("/room/list").F("index", 1);
        object = this.getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    protected final CommunityRoomsAdapter getMAdapter() {
        return this.i;
    }

    protected final g4.a getMViewBinding() {
        return this.a;
    }

    public abstract RecyclerView getRecyclerView();

    public abstract TextView getTitleView();

    public RoomsHomeBaseView getView() {
        return this;
    }

    public abstract void initRecyclerView();

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ILoginApi iLoginApi = this.getMLoginApi();
        if (iLoginApi != null) {
            iLoginApi.g(this);
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ILoginApi iLoginApi = this.getMLoginApi();
        if (iLoginApi != null) {
            iLoginApi.p(this);
        }
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        a$a.a(this, userInfo);
        this.t();
    }

    public void onLogout() {
        a$a.b(this);
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a$a.c(this, userInfo);
    }

    public void setList(List object) {
        Object object2 = "dataList";
        Intrinsics.h(object, (String)object2);
        int n8 = object.size();
        int n9 = 4;
        if (n8 > n9) {
            n8 = 0;
            object2 = null;
            object = object.subList(0, n9);
        }
        object2 = this.i;
        object = (Collection)object;
        ((BaseQuickAdapter)object2).n1((Collection)object);
        object = this.getRecyclerView();
        if (object != null) {
            object2 = new k(this);
            ((View)object).post((Runnable)object2);
        }
    }

    protected final void setMAdapter(CommunityRoomsAdapter communityRoomsAdapter) {
        Intrinsics.h(communityRoomsAdapter, "<set-?>");
        this.i = communityRoomsAdapter;
    }

    protected final void setMViewBinding(g4.a a9) {
        this.a = a9;
    }

    public void setReportName(String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(string3, "moduleName");
        this.d = string2;
        this.e = string3;
    }

    public void updateTitle(String string2) {
        Intrinsics.h(string2, "title");
        TextView textView = this.getTitleView();
        if (textView != null) {
            textView.setText(string2);
        }
    }
}

