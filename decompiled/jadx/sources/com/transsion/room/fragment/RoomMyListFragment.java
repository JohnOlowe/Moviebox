package com.transsion.room.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$string;
import com.transsion.room.adapter.RoomListAdapter;
import com.transsion.room.adapter.RoomListFrom;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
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
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u000eR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/transsion/room/fragment/RoomMyListFragment;", "Lcom/transsion/room/fragment/RoomListBaseFragment;", "<init>", "()V", "", "N0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initViewModel", "initListener", "", "getEmptyDescText", "()Ljava/lang/String;", "Lcom/transsion/room/adapter/RoomListFrom;", "w0", "()Lcom/transsion/room/adapter/RoomListFrom;", "", "isRefresh", "E0", "(Z)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "pageName", "n", "Ljava/lang/String;", "userId", "o", "a", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class RoomMyListFragment extends RoomListBaseFragment {

    /* renamed from: o  reason: collision with root package name */
    public static final a f60378o = new a((DefaultConstructorMarker) null);

    /* renamed from: n  reason: collision with root package name */
    private String f60379n;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RoomMyListFragment a(boolean z10, String str) {
            RoomMyListFragment roomMyListFragment = new RoomMyListFragment();
            roomMyListFragment.setArguments(d.b(TuplesKt.a("is_select_room", Boolean.valueOf(z10)), TuplesKt.a("user_id", str)));
            return roomMyListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60380a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60380a = function1;
        }

        public final Function a() {
            return this.f60380a;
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
            this.f60380a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit M0(RoomMyListFragment roomMyListFragment, RoomBean roomBean) {
        roomMyListFragment.J0(roomBean);
        return Unit.f74408a;
    }

    private final void N0() {
        y1 y1Var = new y1(this);
        String name = JoinRoomEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, y1Var);
    }

    /* access modifiers changed from: private */
    public static final Unit O0(RoomMyListFragment roomMyListFragment, JoinRoomEvent joinRoomEvent) {
        List<Object> list;
        List<Object> data;
        Intrinsics.h(joinRoomEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            Result.Companion companion = Result.Companion;
            if (joinRoomEvent.getJoin()) {
                roomMyListFragment.t0();
            } else {
                RoomListAdapter u02 = roomMyListFragment.u0();
                int i11 = -1;
                if (u02 != null && (data = u02.getData()) != null) {
                    Iterator<Object> it = data.iterator();
                    int i12 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (Intrinsics.c(((RoomItem) it.next()).getGroupId(), joinRoomEvent.getGroupId())) {
                            i11 = i12;
                            break;
                        } else {
                            i12++;
                        }
                    }
                }
                if (i11 < 0) {
                    return Unit.f74408a;
                }
                RoomListAdapter u03 = roomMyListFragment.u0();
                if (u03 != null) {
                    u03.G0(i11);
                }
                RoomListAdapter u04 = roomMyListFragment.u0();
                if (u04 != null) {
                    list = u04.getData();
                } else {
                    list = null;
                }
                Collection collection = list;
                if (collection == null || collection.isEmpty()) {
                    roomMyListFragment.checkToShowEmptyView();
                }
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        return Unit.f74408a;
    }

    public void E0(boolean z10) {
        RoomViewModel v02 = v0();
        if (v02 != null) {
            v02.z(z10, getMPage(), getMPerPage(), this.f60379n);
        }
    }

    public String getEmptyDescText() {
        String string = getString(R$string.my_room_empty_tips);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public void initListener() {
        N0();
    }

    public void initViewModel() {
        b0 A;
        super.initViewModel();
        RoomViewModel v02 = v0();
        if (v02 != null && (A = v02.A()) != null) {
            A.j(this, new b(new z1(this)));
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b("my_room_list", false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("user_id")) == null) {
            str = null;
        }
        this.f60379n = str;
    }

    public String pageName() {
        return "my_room_list";
    }

    public RoomListFrom w0() {
        return RoomListFrom.MY_ROOM;
    }
}
