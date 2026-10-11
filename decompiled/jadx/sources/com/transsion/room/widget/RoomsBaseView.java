package com.transsion.room.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import aq.c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.RoomJoinAnimationView;
import com.tn.lib.view.RoomJoinStatus;
import com.tn.lib.widget.R$string;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.room.R$id;
import com.transsion.room.adapter.RecommendRoomsAdapter;
import com.transsion.room.helper.l;
import com.transsion.room.viewmodel.RoomDetailViewModel;
import com.transsion.web.api.WebConstants;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import g4.a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005B'\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000eH\u0014¢\u0006\u0004\b!\u0010\u0010J\u000f\u0010\"\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\"\u0010\u0010J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b#\u0010$J\u001d\u0010(\u001a\u00020\u000e2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020*H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u000eH\u0004¢\u0006\u0004\b2\u0010\u0010J\u000f\u00103\u001a\u00020\u000eH\u0004¢\u0006\u0004\b3\u0010\u0010J\u001f\u00106\u001a\u00020\u000e2\u0006\u00104\u001a\u00020&2\u0006\u00105\u001a\u00020\nH\u0004¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u000eH&¢\u0006\u0004\b8\u0010\u0010J\u0011\u0010:\u001a\u0004\u0018\u000109H&¢\u0006\u0004\b:\u0010;J\u0011\u0010=\u001a\u0004\u0018\u00010<H&¢\u0006\u0004\b=\u0010>R$\u0010E\u001a\u0004\u0018\u00018\u00008\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010NR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\n0R8\u0002X\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001d\u0010[\u001a\u0004\u0018\u00010V8BX\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020\\8BX\u0002¢\u0006\f\n\u0004\b]\u0010X\u001a\u0004\b^\u0010_R\"\u0010h\u001a\u00020a8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010g¨\u0006i"}, d2 = {"Lcom/transsion/room/widget/RoomsBaseView;", "Lg4/a;", "T", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Laq/c;", "Ldz/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "r", "()V", "q", "position", "C", "(I)V", "s", "", "p", "()Z", "Landroidx/fragment/app/FragmentActivity;", "activity", "x", "(Landroidx/fragment/app/FragmentActivity;)V", "Lcom/transsnet/loginapi/bean/UserInfo;", "user", "onLogin", "(Lcom/transsnet/loginapi/bean/UserInfo;)V", "onAttachedToWindow", "onDetachedFromWindow", "getView", "()Lcom/transsion/room/widget/RoomsBaseView;", "", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "dataList", "setList", "(Ljava/util/List;)V", "", "pageName", "moduleName", "setReportName", "(Ljava/lang/String;Ljava/lang/String;)V", "title", "updateTitle", "(Ljava/lang/String;)V", "B", "A", "item", "index", "z", "(Lcom/transsion/moviedetailapi/bean/RoomItem;I)V", "initRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/TextView;", "getTitleView", "()Landroid/widget/TextView;", "a", "Lg4/a;", "getMViewBinding", "()Lg4/a;", "setMViewBinding", "(Lg4/a;)V", "mViewBinding", "b", "Ljava/lang/Integer;", "mCurJoinPosition", "Lcom/tn/lib/view/RoomJoinAnimationView;", "c", "Lcom/tn/lib/view/RoomJoinAnimationView;", "mCurJoinView", "d", "Ljava/lang/String;", "mPageName", "e", "mModuleName", "", "f", "Ljava/util/Set;", "mExposedItems", "Lcom/transsnet/loginapi/ILoginApi;", "g", "Lkotlin/Lazy;", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "Lcom/transsion/room/viewmodel/RoomDetailViewModel;", "h", "getMDetailViewModel", "()Lcom/transsion/room/viewmodel/RoomDetailViewModel;", "mDetailViewModel", "Lcom/transsion/room/adapter/RecommendRoomsAdapter;", "i", "Lcom/transsion/room/adapter/RecommendRoomsAdapter;", "getMAdapter", "()Lcom/transsion/room/adapter/RecommendRoomsAdapter;", "setMAdapter", "(Lcom/transsion/room/adapter/RecommendRoomsAdapter;)V", "mAdapter", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public abstract class RoomsBaseView<T extends g4.a> extends ConstraintLayout implements c, dz.a {

    /* renamed from: a  reason: collision with root package name */
    private g4.a f60721a;

    /* renamed from: b  reason: collision with root package name */
    private Integer f60722b;

    /* renamed from: c  reason: collision with root package name */
    private RoomJoinAnimationView f60723c;

    /* renamed from: d  reason: collision with root package name */
    private String f60724d;

    /* renamed from: e  reason: collision with root package name */
    private String f60725e;

    /* renamed from: f  reason: collision with root package name */
    private final Set f60726f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f60727g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f60728h;

    /* renamed from: i  reason: collision with root package name */
    private RecommendRoomsAdapter f60729i;

    /* compiled from: source */
    public static final class a extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomsBaseView f60730a;

        a(RoomsBaseView roomsBaseView) {
            this.f60730a = roomsBaseView;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i11);
            if (i11 == 0) {
                this.f60730a.q();
            }
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i11, i12);
            this.f60730a.q();
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60731a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60731a = function1;
        }

        public final Function a() {
            return this.f60731a;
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
            this.f60731a.invoke(obj);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoomsBaseView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void C(int i11) {
        String str;
        if (!this.f60726f.contains(Integer.valueOf(i11))) {
            this.f60726f.add(Integer.valueOf(i11));
            RoomItem roomItem = (RoomItem) this.f60729i.getItem(i11);
            String str2 = this.f60724d;
            if (str2 != null && (str = this.f60725e) != null) {
                l.f60486a.e(str2, str, roomItem);
            }
        }
    }

    private final RoomDetailViewModel getMDetailViewModel() {
        return (RoomDetailViewModel) this.f60728h.getValue();
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi) this.f60727g.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit o(RoomsBaseView roomsBaseView, RoomNet roomNet) {
        if (roomNet == null) {
            RoomJoinAnimationView roomJoinAnimationView = roomsBaseView.f60723c;
            if (roomJoinAnimationView != null) {
                roomJoinAnimationView.setStatus(RoomJoinStatus.JOIN);
            }
        } else {
            RoomJoinAnimationView roomJoinAnimationView2 = roomsBaseView.f60723c;
            if (roomJoinAnimationView2 != null) {
                roomJoinAnimationView2.setStatus(RoomJoinStatus.JOINED);
            }
        }
        roomsBaseView.f60723c = null;
        roomsBaseView.f60722b = null;
        return Unit.f74408a;
    }

    private final boolean p() {
        ILoginApi mLoginApi = getMLoginApi();
        if (mLoginApi != null && mLoginApi.a()) {
            return true;
        }
        ILoginApi mLoginApi2 = getMLoginApi();
        if (mLoginApi2 == null) {
            return false;
        }
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        mLoginApi2.j(context);
        return false;
    }

    /* JADX WARNING: type inference failed for: r0v8, types: [androidx.recyclerview.widget.RecyclerView$m] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q() {
        /*
            r4 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r4.getRecyclerView()
            if (r0 == 0) goto L_0x000b
            androidx.recyclerview.widget.RecyclerView$m r0 = r0.getLayoutManager()
            goto L_0x000c
        L_0x000b:
            r0 = 0
        L_0x000c:
            boolean r1 = r0 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r1 == 0) goto L_0x0018
            r1 = r0
            androidx.recyclerview.widget.GridLayoutManager r1 = (androidx.recyclerview.widget.GridLayoutManager) r1
            int r1 = r1.findFirstVisibleItemPosition()
            goto L_0x0023
        L_0x0018:
            boolean r1 = r0 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r1 == 0) goto L_0x0048
            r1 = r0
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            int r1 = r1.findFirstVisibleItemPosition()
        L_0x0023:
            r2 = r0
            androidx.recyclerview.widget.LinearLayoutManager r2 = (androidx.recyclerview.widget.LinearLayoutManager) r2
            boolean r3 = r2 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r3 == 0) goto L_0x0031
            androidx.recyclerview.widget.GridLayoutManager r0 = (androidx.recyclerview.widget.GridLayoutManager) r0
            int r0 = r0.findLastVisibleItemPosition()
            goto L_0x0039
        L_0x0031:
            boolean r0 = r2 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L_0x0048
            int r0 = r2.findLastVisibleItemPosition()
        L_0x0039:
            r2 = -1
            if (r1 == r2) goto L_0x0048
            if (r0 == r2) goto L_0x0048
            if (r1 > r0) goto L_0x0048
        L_0x0040:
            r4.C(r1)
            if (r1 == r0) goto L_0x0048
            int r1 = r1 + 1
            goto L_0x0040
        L_0x0048:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.widget.RoomsBaseView.q():void");
    }

    private final void r() {
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new a(this));
        }
    }

    private final void s() {
        Integer num;
        RoomJoinAnimationView roomJoinAnimationView = this.f60723c;
        if ((roomJoinAnimationView == null || !roomJoinAnimationView.isLoading()) && p() && (num = this.f60722b) != null) {
            Intrinsics.e(num);
            if (num.intValue() >= 0) {
                RecommendRoomsAdapter recommendRoomsAdapter = this.f60729i;
                Integer num2 = this.f60722b;
                Intrinsics.e(num2);
                RoomItem roomItem = (RoomItem) recommendRoomsAdapter.getItem(num2.intValue());
                if (!com.transsion.baseui.util.c.f52699a.a(1001, 2000)) {
                    if (!m.f34545a.e()) {
                        uh.b.f35468a.d(R$string.no_network_toast);
                        return;
                    }
                    String groupId = roomItem.getGroupId();
                    if (groupId != null) {
                        RoomJoinAnimationView roomJoinAnimationView2 = this.f60723c;
                        if (roomJoinAnimationView2 != null) {
                            roomJoinAnimationView2.setStatus(RoomJoinStatus.LOADING);
                        }
                        getMDetailViewModel().w(groupId);
                        String str = this.f60724d;
                        if (str != null) {
                            com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, str, "join", groupId, (String) null, (String) null, (String) null, 56, (Object) null);
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void setList$lambda$8(RoomsBaseView roomsBaseView) {
        roomsBaseView.q();
    }

    /* access modifiers changed from: private */
    public static final void t(RoomsBaseView roomsBaseView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        RoomItem roomItem;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof RoomItem) {
                roomItem = (RoomItem) item;
            } else {
                roomItem = null;
            }
            if (roomItem != null) {
                if (Intrinsics.c(roomItem.getHasJoin(), Boolean.TRUE)) {
                    roomsBaseView.z(roomItem, i11);
                    return;
                }
                roomsBaseView.f60722b = Integer.valueOf(i11);
                roomsBaseView.f60723c = (RoomJoinAnimationView) view;
                roomsBaseView.s();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void u(RoomsBaseView roomsBaseView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        RoomItem roomItem;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof RoomItem) {
                roomItem = (RoomItem) item;
            } else {
                roomItem = null;
            }
            if (roomItem != null) {
                roomsBaseView.z(roomItem, i11);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final RoomDetailViewModel v(Context context) {
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (RoomDetailViewModel) new v0((y0) (FragmentActivity) context).a(RoomDetailViewModel.class);
    }

    /* access modifiers changed from: private */
    public static final ILoginApi w() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    private final void x(FragmentActivity fragmentActivity) {
        j jVar = new j(this);
        String name = JoinRoomEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(fragmentActivity, name, Lifecycle.State.CREATED, kotlinx.coroutines.y0.c().d(), false, jVar);
    }

    /* access modifiers changed from: private */
    public static final Unit y(RoomsBaseView roomsBaseView, JoinRoomEvent joinRoomEvent) {
        Intrinsics.h(joinRoomEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        Iterator<Object> it = roomsBaseView.f60729i.getData().iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (Intrinsics.c(joinRoomEvent.getGroupId(), ((RoomItem) it.next()).getGroupId())) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            RoomItem roomItem = (RoomItem) roomsBaseView.f60729i.f0(i11);
            if (roomItem != null) {
                roomItem.setHasJoin(Boolean.valueOf(joinRoomEvent.getJoin()));
            }
            roomsBaseView.f60729i.notifyItemChanged(i11, Boolean.valueOf(joinRoomEvent.getJoin()));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: protected */
    public final void A() {
        String str = this.f60724d;
        if (str != null) {
            l.f60486a.f(str, this.f60725e);
        }
        Navigator.x(TheRouter.c("/room/home"), getContext(), (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final void B() {
        String str = this.f60724d;
        if (str != null) {
            l.f60486a.d(str, this.f60725e);
        }
        Navigator.x(TheRouter.c("/room/list").F("index", 1), getContext(), (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final RecommendRoomsAdapter getMAdapter() {
        return this.f60729i;
    }

    /* access modifiers changed from: protected */
    public final T getMViewBinding() {
        return this.f60721a;
    }

    public abstract RecyclerView getRecyclerView();

    public abstract TextView getTitleView();

    public RoomsBaseView<T> getView() {
        return this;
    }

    public abstract void initRecyclerView();

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ILoginApi mLoginApi = getMLoginApi();
        if (mLoginApi != null) {
            mLoginApi.g(this);
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ILoginApi mLoginApi = getMLoginApi();
        if (mLoginApi != null) {
            mLoginApi.p(this);
        }
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        a.C0800a.a(this, userInfo);
        s();
    }

    public void onLogout() {
        a.C0800a.b(this);
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a.C0800a.c(this, userInfo);
    }

    public void setList(List<RoomItem> list) {
        Intrinsics.h(list, "dataList");
        this.f60729i.n1(list);
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.post(new i(this));
        }
    }

    /* access modifiers changed from: protected */
    public final void setMAdapter(RecommendRoomsAdapter recommendRoomsAdapter) {
        Intrinsics.h(recommendRoomsAdapter, "<set-?>");
        this.f60729i = recommendRoomsAdapter;
    }

    /* access modifiers changed from: protected */
    public final void setMViewBinding(T t11) {
        this.f60721a = t11;
    }

    public void setReportName(String str, String str2) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str2, "moduleName");
        this.f60724d = str;
        this.f60725e = str2;
    }

    public void updateTitle(String str) {
        Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
        TextView titleView = getTitleView();
        if (titleView != null) {
            titleView.setText(str);
        }
    }

    /* access modifiers changed from: protected */
    public final void z(RoomItem roomItem, int i11) {
        Intrinsics.h(roomItem, WebConstants.FIELD_ITEM);
        roomItem.setNewPostCount(0L);
        this.f60729i.notifyItemChanged(i11, 0L);
        String str = this.f60724d;
        if (str != null) {
            l.f60486a.g(str, this.f60725e, roomItem);
        }
        Navigator.x(TheRouter.c("/room/detail").K("id", roomItem.getGroupId()).z("need_start_room_home", this instanceof TrendingRoomsView), getContext(), (bg.c) null, 2, (Object) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoomsBaseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RoomsBaseView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoomsBaseView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f60726f = new LinkedHashSet();
        this.f60727g = LazyKt.b(new d());
        this.f60728h = LazyKt.b(new e(context));
        RecommendRoomsAdapter recommendRoomsAdapter = new RecommendRoomsAdapter();
        recommendRoomsAdapter.l(R$id.v_join);
        recommendRoomsAdapter.s1(new f(this));
        recommendRoomsAdapter.w1(new g(this));
        this.f60729i = recommendRoomsAdapter;
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        getMDetailViewModel().s().j(fragmentActivity, new b(new h(this)));
        x(fragmentActivity);
        r();
    }
}
