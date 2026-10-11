package com.transsion.room.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import bq.r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.RoomJoinAnimationView;
import com.tn.lib.view.RoomJoinStatus;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.publish.api.GroupBean;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.adapter.RoomListAdapter;
import com.transsion.room.adapter.RoomListFrom;
import com.transsion.room.helper.l;
import com.transsion.room.viewmodel.RoomDetailViewModel;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsion.web.api.WebConstants;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import f.j;
import hj.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import nh.m;
import r6.f;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J!\u0010\u000b\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0011H\u0016¢\u0006\u0004\b \u0010\u0013J\u000f\u0010!\u001a\u00020\u0011H\u0016¢\u0006\u0004\b!\u0010\u0013J\u000f\u0010\"\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\"\u0010\u001fJ\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0004J\u0019\u0010)\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\u0004J\u0011\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H&¢\u0006\u0004\b0\u00101J\u0019\u00103\u001a\u00020\u00052\b\b\u0002\u00102\u001a\u00020\u0011H&¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u001dH&¢\u0006\u0004\b5\u0010\u001fR$\u0010=\u001a\u0004\u0018\u0001068\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R$\u0010I\u001a\u0004\u0018\u00010B8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010P\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010S\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR$\u0010X\u001a\u0004\u0018\u00010\u001d8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bT\u0010R\u001a\u0004\bU\u0010\u001f\"\u0004\bV\u0010WR\"\u0010_\u001a\u00020\t8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010i\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u001d\u0010o\u001a\u0004\u0018\u00010j8BX\u0002¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\"\u0010u\u001a\u0010\u0012\f\u0012\n r*\u0004\u0018\u00010q0q0p8\u0002X\u0004¢\u0006\u0006\n\u0004\bs\u0010t¨\u0006v"}, d2 = {"Lcom/transsion/room/fragment/RoomListBaseFragment;", "Lcom/transsion/baseui/fragment/LazyFragment;", "Lbq/r;", "<init>", "()V", "", "initExposureHelper", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "item", "", "position", "I0", "(Lcom/transsion/moviedetailapi/bean/RoomItem;I)V", "s0", "D0", "H0", "(Lcom/transsion/moviedetailapi/bean/RoomItem;)V", "", "checkLogin", "()Z", "Landroid/view/LayoutInflater;", "inflater", "x0", "(Landroid/view/LayoutInflater;)Lbq/r;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "lazyLoadData", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isShowPageStateLayoutTitle", "isAudioShowNoNetworkLayout", "getEmptyDescText", "initViewData", "initViewModel", "retryLoadData", "t0", "Lcom/transsion/moviedetailapi/bean/RoomBean;", "bean", "J0", "(Lcom/transsion/moviedetailapi/bean/RoomBean;)V", "checkToShowEmptyView", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "Lcom/transsion/room/adapter/RoomListFrom;", "w0", "()Lcom/transsion/room/adapter/RoomListFrom;", "isRefresh", "E0", "(Z)V", "pageName", "Lcom/transsion/room/adapter/RoomListAdapter;", "a", "Lcom/transsion/room/adapter/RoomListAdapter;", "u0", "()Lcom/transsion/room/adapter/RoomListAdapter;", "setMAdapter", "(Lcom/transsion/room/adapter/RoomListAdapter;)V", "mAdapter", "Lsj/b;", "b", "Lsj/b;", "mExposureHelper", "Lcom/transsion/room/viewmodel/RoomViewModel;", "c", "Lcom/transsion/room/viewmodel/RoomViewModel;", "v0", "()Lcom/transsion/room/viewmodel/RoomViewModel;", "setMViewModel", "(Lcom/transsion/room/viewmodel/RoomViewModel;)V", "mViewModel", "Lcom/transsion/room/viewmodel/RoomDetailViewModel;", "d", "Lcom/transsion/room/viewmodel/RoomDetailViewModel;", "mDetailViewModel", "e", "Z", "isSelectRoom", "f", "Ljava/lang/String;", "mPageFrom", "g", "getMPage", "setMPage", "(Ljava/lang/String;)V", "mPage", "h", "I", "getMPerPage", "()I", "setMPerPage", "(I)V", "mPerPage", "i", "Ljava/lang/Integer;", "mCurJoinPosition", "Lcom/tn/lib/view/RoomJoinAnimationView;", "j", "Lcom/tn/lib/view/RoomJoinAnimationView;", "mCurJoinView", "k", "Landroid/view/View;", "mLoadingView", "Lcom/transsnet/loginapi/ILoginApi;", "l", "Lkotlin/Lazy;", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "m", "Landroidx/activity/result/b;", "mLoginLaunch", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public abstract class RoomListBaseFragment extends LazyFragment<r> {

    /* renamed from: a  reason: collision with root package name */
    private RoomListAdapter f60344a;

    /* renamed from: b  reason: collision with root package name */
    private sj.b f60345b;

    /* renamed from: c  reason: collision with root package name */
    private RoomViewModel f60346c;

    /* renamed from: d  reason: collision with root package name */
    private RoomDetailViewModel f60347d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f60348e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public String f60349f;

    /* renamed from: g  reason: collision with root package name */
    private String f60350g;

    /* renamed from: h  reason: collision with root package name */
    private int f60351h = 12;

    /* renamed from: i  reason: collision with root package name */
    private Integer f60352i;

    /* renamed from: j  reason: collision with root package name */
    private RoomJoinAnimationView f60353j;

    /* renamed from: k  reason: collision with root package name */
    private View f60354k;

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f60355l = LazyKt.b(new h1());

    /* renamed from: m  reason: collision with root package name */
    private final androidx.activity.result.b f60356m;

    /* compiled from: source */
    public static final class a implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomListBaseFragment f60357a;

        a(RoomListBaseFragment roomListBaseFragment) {
            this.f60357a = roomListBaseFragment;
        }

        public void a(int i11, long j11, View view) {
            RoomListBaseFragment roomListBaseFragment = this.f60357a;
            try {
                Result.Companion companion = Result.Companion;
                RoomListAdapter u02 = roomListBaseFragment.u0();
                if (u02 != null) {
                    RoomItem roomItem = (RoomItem) u02.getItem(i11);
                    if (roomItem != null) {
                        l.f60486a.i(roomListBaseFragment.f60349f, roomListBaseFragment.pageName(), i11, j11, roomItem);
                    }
                }
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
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
            return Intrinsics.c(roomItem.getGroupId(), roomItem2.getGroupId());
        }

        /* renamed from: b */
        public boolean areItemsTheSame(RoomItem roomItem, RoomItem roomItem2) {
            Intrinsics.h(roomItem, "oldItem");
            Intrinsics.h(roomItem2, "newItem");
            return Intrinsics.c(roomItem.getGroupId(), roomItem2.getGroupId());
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60358a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60358a = function1;
        }

        public final Function a() {
            return this.f60358a;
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
            this.f60358a.invoke(obj);
        }
    }

    public RoomListBaseFragment() {
        androidx.activity.result.b registerForActivityResult = registerForActivityResult(new j(), new i1(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f60356m = registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void A0(RoomListBaseFragment roomListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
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
                    roomListBaseFragment.I0(roomItem, i11);
                    return;
                }
                roomListBaseFragment.f60352i = Integer.valueOf(i11);
                roomListBaseFragment.f60353j = (RoomJoinAnimationView) view;
                roomListBaseFragment.D0();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void B0(RoomListBaseFragment roomListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        RoomItem roomItem;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof RoomItem) {
                roomItem = (RoomItem) item;
            } else {
                roomItem = null;
            }
            if (roomItem != null) {
                if (roomListBaseFragment.f60348e) {
                    roomListBaseFragment.H0(roomItem);
                } else {
                    roomListBaseFragment.I0(roomItem, i11);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit C0(RoomListBaseFragment roomListBaseFragment, RoomNet roomNet) {
        if (roomNet == null) {
            RoomJoinAnimationView roomJoinAnimationView = roomListBaseFragment.f60353j;
            if (roomJoinAnimationView != null) {
                roomJoinAnimationView.setStatus(RoomJoinStatus.JOIN);
            }
        } else {
            RoomJoinAnimationView roomJoinAnimationView2 = roomListBaseFragment.f60353j;
            if (roomJoinAnimationView2 != null) {
                roomJoinAnimationView2.setStatus(RoomJoinStatus.JOINED);
            }
        }
        roomListBaseFragment.f60353j = null;
        roomListBaseFragment.f60352i = null;
        return Unit.f74408a;
    }

    private final void D0() {
        Integer num;
        RoomItem roomItem;
        String groupId;
        RoomJoinAnimationView roomJoinAnimationView = this.f60353j;
        if ((roomJoinAnimationView == null || !roomJoinAnimationView.isLoading()) && checkLogin() && (num = this.f60352i) != null) {
            Intrinsics.e(num);
            if (num.intValue() >= 0) {
                RoomListAdapter roomListAdapter = this.f60344a;
                if (roomListAdapter != null) {
                    Integer num2 = this.f60352i;
                    Intrinsics.e(num2);
                    roomItem = (RoomItem) roomListAdapter.getItem(num2.intValue());
                } else {
                    roomItem = null;
                }
                if (!com.transsion.baseui.util.c.f52699a.a(1001, 2000)) {
                    if (!m.f34545a.e()) {
                        uh.b.f35468a.d(R$string.no_network_toast);
                    } else if (roomItem != null && (groupId = roomItem.getGroupId()) != null) {
                        RoomJoinAnimationView roomJoinAnimationView2 = this.f60353j;
                        if (roomJoinAnimationView2 != null) {
                            roomJoinAnimationView2.setStatus(RoomJoinStatus.LOADING);
                        }
                        RoomDetailViewModel roomDetailViewModel = this.f60347d;
                        if (roomDetailViewModel != null) {
                            roomDetailViewModel.w(groupId);
                        }
                        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, pageName(), "join", groupId, (String) null, (String) null, (String) null, 56, (Object) null);
                    }
                }
            }
        }
    }

    public static /* synthetic */ void F0(RoomListBaseFragment roomListBaseFragment, boolean z10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                z10 = true;
            }
            roomListBaseFragment.E0(z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadData");
    }

    /* access modifiers changed from: private */
    public static final void G0(RoomListBaseFragment roomListBaseFragment, ActivityResult activityResult) {
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            roomListBaseFragment.D0();
            return;
        }
        RoomJoinAnimationView roomJoinAnimationView = roomListBaseFragment.f60353j;
        if (roomJoinAnimationView != null) {
            roomJoinAnimationView.setStatus(RoomJoinStatus.JOIN);
        }
        roomListBaseFragment.f60353j = null;
        roomListBaseFragment.f60352i = null;
    }

    private final void H0(RoomItem roomItem) {
        a.C0299a aVar = lg.a.f27369a;
        String name = roomItem.getName();
        String groupId = roomItem.getGroupId();
        a.C0299a.f(aVar, "RoomList", "onSelectRoom, name:" + name + ",id:" + groupId, false, 4, (Object) null);
        GroupBean groupBean = new GroupBean();
        groupBean.setGroupId(roomItem.getGroupId());
        groupBean.setName(roomItem.getName());
        groupBean.setDes(roomItem.getDescription());
        groupBean.setDescription(roomItem.getDescription());
        groupBean.setPostCount(String.valueOf(roomItem.getPostCount()));
        groupBean.setAvatar(roomItem.getAvatar());
        groupBean.setNewPostCount(String.valueOf(roomItem.getNewPostCount()));
        groupBean.setOps(roomItem.getOps());
        fp.a aVar2 = new fp.a();
        aVar2.o(6);
        aVar2.n(1);
        aVar2.m(groupBean);
        String name2 = fp.a.class.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name2, aVar2, 0);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void I0(RoomItem roomItem, int i11) {
        String str;
        if (roomItem != null) {
            l.f60486a.j(this.f60349f, pageName(), i11, roomItem);
        }
        Navigator I = TheRouter.c("/room/detail").I(WebConstants.FIELD_ITEM, roomItem);
        if (roomItem != null) {
            str = roomItem.getGroupId();
        } else {
            str = null;
        }
        Navigator.x(I.K("id", str), requireContext(), (bg.c) null, 2, (Object) null);
        s0(roomItem, i11);
    }

    private final boolean checkLogin() {
        ILoginApi mLoginApi;
        ILoginApi mLoginApi2 = getMLoginApi();
        if (mLoginApi2 != null && mLoginApi2.a()) {
            return true;
        }
        androidx.activity.result.b bVar = this.f60356m;
        Context context = getContext();
        Intent intent = null;
        if (!(context == null || (mLoginApi = getMLoginApi()) == null)) {
            intent = mLoginApi.o(context);
        }
        bVar.a(intent);
        return false;
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi) this.f60355l.getValue();
    }

    private final void initExposureHelper() {
        RecyclerView recyclerView;
        sj.b bVar = new sj.b(0.6f, new a(this), false, 4, (DefaultConstructorMarker) null);
        bVar.n(2);
        r rVar = (r) getMViewBinding();
        if (!(rVar == null || (recyclerView = rVar.f50593b) == null)) {
            recyclerView.addOnScrollListener(bVar);
        }
        this.f60345b = bVar;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi mLoginApi_delegate$lambda$0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    private final void s0(RoomItem roomItem, int i11) {
        if (roomItem != null) {
            roomItem.setNewPostCount(0L);
        }
        RoomListAdapter roomListAdapter = this.f60344a;
        if (roomListAdapter != null) {
            roomListAdapter.notifyItemChanged(i11, 0L);
        }
    }

    /* access modifiers changed from: private */
    public static final void y0(RoomListBaseFragment roomListBaseFragment) {
        roomListBaseFragment.t0();
    }

    /* access modifiers changed from: private */
    public static final void z0(RoomListBaseFragment roomListBaseFragment) {
        roomListBaseFragment.E0(false);
    }

    public abstract void E0(boolean z10);

    public void J0(RoomBean roomBean) {
        List list;
        boolean z10;
        boolean z11;
        f h02;
        f h03;
        Pager pager;
        f h04;
        Collection items;
        String str;
        boolean z12;
        RoomListAdapter roomListAdapter;
        f h05;
        f h06;
        RoomListAdapter roomListAdapter2;
        f h07;
        f h08;
        SwipeRefreshLayout swipeRefreshLayout;
        r rVar;
        SwipeRefreshLayout swipeRefreshLayout2;
        r rVar2 = (r) getMViewBinding();
        if (!(rVar2 == null || (swipeRefreshLayout = rVar2.f50594c) == null || !swipeRefreshLayout.isRefreshing() || (rVar = (r) getMViewBinding()) == null || (swipeRefreshLayout2 = rVar.f50594c) == null)) {
            swipeRefreshLayout2.setRefreshing(false);
        }
        showContentView();
        RoomListAdapter roomListAdapter3 = this.f60344a;
        if (roomListAdapter3 == null || (list = roomListAdapter3.getData()) == null) {
            list = new ArrayList();
        }
        if (roomBean != null && (items = roomBean.getItems()) != null && !items.isEmpty()) {
            Pager pager2 = roomBean.getPager();
            if (pager2 != null) {
                str = pager2.getNextPage();
            } else {
                str = null;
            }
            this.f60350g = str;
            if (roomBean.isRefresh()) {
                hj.b logViewConfig = getLogViewConfig();
                if (logViewConfig != null) {
                    logViewConfig.k(true);
                }
                RoomListAdapter roomListAdapter4 = this.f60344a;
                if (roomListAdapter4 != null) {
                    roomListAdapter4.n1(roomBean.getItems());
                }
            } else {
                List<RoomItem> items2 = roomBean.getItems();
                if (items2 != null) {
                    ArrayList arrayList = new ArrayList();
                    if (!list.isEmpty()) {
                        for (RoomItem next : items2) {
                            if (!list.contains(next)) {
                                arrayList.add(next);
                            }
                        }
                    } else {
                        arrayList.addAll(items2);
                    }
                    if (arrayList.isEmpty()) {
                        RoomListAdapter roomListAdapter5 = this.f60344a;
                        if (!(roomListAdapter5 == null || (h08 = roomListAdapter5.h0()) == null)) {
                            f.u(h08, false, 1, (Object) null);
                        }
                        if (list.isEmpty()) {
                            checkToShowEmptyView();
                        }
                    } else {
                        RoomListAdapter roomListAdapter6 = this.f60344a;
                        if (roomListAdapter6 != null) {
                            roomListAdapter6.q(arrayList);
                        }
                    }
                }
            }
            RoomListAdapter roomListAdapter7 = this.f60344a;
            if (!(roomListAdapter7 == null || (h06 = roomListAdapter7.h0()) == null || !h06.r() || (roomListAdapter2 = this.f60344a) == null || (h07 = roomListAdapter2.h0()) == null)) {
                h07.s();
            }
            Pager pager3 = roomBean.getPager();
            if (pager3 != null) {
                z12 = Intrinsics.c(pager3.getHasMore(), Boolean.TRUE);
            } else {
                z12 = false;
            }
            if (!z12 && (roomListAdapter = this.f60344a) != null && (h05 = roomListAdapter.h0()) != null) {
                f.u(h05, false, 1, (Object) null);
            }
        } else if (list.isEmpty()) {
            checkToShowEmptyView();
        } else {
            RoomListAdapter roomListAdapter8 = this.f60344a;
            if (roomListAdapter8 == null || (h04 = roomListAdapter8.h0()) == null || !h04.r()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                if (roomBean == null || (pager = roomBean.getPager()) == null) {
                    z11 = false;
                } else {
                    z11 = Intrinsics.c(pager.getHasMore(), Boolean.TRUE);
                }
                if (!z11) {
                    RoomListAdapter roomListAdapter9 = this.f60344a;
                    if (roomListAdapter9 != null && (h03 = roomListAdapter9.h0()) != null) {
                        f.u(h03, false, 1, (Object) null);
                        return;
                    }
                    return;
                }
                RoomListAdapter roomListAdapter10 = this.f60344a;
                if (roomListAdapter10 != null && (h02 = roomListAdapter10.h0()) != null) {
                    h02.v();
                }
            }
        }
    }

    public void checkToShowEmptyView() {
        if (!m.f34545a.e()) {
            RoomListAdapter roomListAdapter = this.f60344a;
            if (roomListAdapter != null) {
                roomListAdapter.Y0(getLocalNoNetworkView(false));
                return;
            }
            return;
        }
        RoomListAdapter roomListAdapter2 = this.f60344a;
        if (roomListAdapter2 != null) {
            roomListAdapter2.Y0(getEmptyView(false));
        }
    }

    public String getEmptyDescText() {
        String string = getString(com.transsion.usercenter.R$string.profile_not_content);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public View getLoadingView() {
        if (this.f60354k == null) {
            this.f60354k = LayoutInflater.from(requireContext()).inflate(R$layout.layout_room_list_loading, getFlStateView(), false);
        }
        return this.f60354k;
    }

    /* access modifiers changed from: protected */
    public final String getMPage() {
        return this.f60350g;
    }

    /* access modifiers changed from: protected */
    public final int getMPerPage() {
        return this.f60351h;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        RecyclerView recyclerView;
        SwipeRefreshLayout swipeRefreshLayout;
        initExposureHelper();
        r rVar = (r) getMViewBinding();
        if (!(rVar == null || (swipeRefreshLayout = rVar.f50594c) == null)) {
            swipeRefreshLayout.setProgressBackgroundColorSchemeColor(androidx.core.content.b.getColor(swipeRefreshLayout.getContext(), R$color.bg_01));
            swipeRefreshLayout.setColorSchemeColors(androidx.core.content.b.getColor(swipeRefreshLayout.getContext(), R$color.main_gradient_center), androidx.core.content.b.getColor(swipeRefreshLayout.getContext(), R$color.main_gradient_start));
            swipeRefreshLayout.setOnRefreshListener(new j1(this));
        }
        RoomListAdapter roomListAdapter = new RoomListAdapter(w0(), this.f60348e);
        roomListAdapter.h0().z(true);
        roomListAdapter.h0().y(true);
        roomListAdapter.h0().E(3);
        roomListAdapter.h0().D(new k1(this));
        roomListAdapter.R0(new b());
        roomListAdapter.l(R$id.v_join);
        roomListAdapter.s1(new l1(this));
        roomListAdapter.w1(new m1(this));
        this.f60344a = roomListAdapter;
        r rVar2 = (r) getMViewBinding();
        if (rVar2 != null && (recyclerView = rVar2.f50593b) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.f60344a);
        }
    }

    public void initViewModel() {
        RoomListAdapter roomListAdapter;
        LiveData s11;
        RoomDetailViewModel roomDetailViewModel = this.f60347d;
        if (!(roomDetailViewModel == null || (s11 = roomDetailViewModel.s()) == null)) {
            s11.j(this, new c(new g1(this)));
        }
        if (!m.f34545a.e() && (roomListAdapter = this.f60344a) != null) {
            roomListAdapter.Y0(getLocalNoNetworkView(false));
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void lazyLoadData() {
        showLoadingView();
        F0(this, false, 1, (Object) null);
    }

    public void onCreate(Bundle bundle) {
        boolean z10;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            z10 = arguments.getBoolean("is_select_room");
        } else {
            z10 = false;
        }
        this.f60348e = z10;
        this.f60346c = (RoomViewModel) new v0((y0) this).a(RoomViewModel.class);
        this.f60347d = (RoomDetailViewModel) new v0((y0) this).a(RoomDetailViewModel.class);
        this.f60349f = i.f61672a.i();
    }

    public abstract String pageName();

    public void retryLoadData() {
        showLoadingView();
        F0(this, false, 1, (Object) null);
    }

    public void t0() {
        this.f60350g = null;
        F0(this, false, 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final RoomListAdapter u0() {
        return this.f60344a;
    }

    /* access modifiers changed from: protected */
    public final RoomViewModel v0() {
        return this.f60346c;
    }

    public abstract RoomListFrom w0();

    /* renamed from: x0 */
    public r getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        r c11 = r.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }
}
