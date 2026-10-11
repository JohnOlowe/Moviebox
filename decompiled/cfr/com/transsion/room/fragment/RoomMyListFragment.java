/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.os.BaseBundle;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$string;
import com.transsion.room.adapter.RoomListFrom;
import com.transsion.room.fragment.RoomListBaseFragment;
import com.transsion.room.fragment.RoomMyListFragment$a;
import com.transsion.room.fragment.RoomMyListFragment$b;
import com.transsion.room.fragment.y1;
import com.transsion.room.fragment.z1;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import hj.b;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;

public final class RoomMyListFragment
extends RoomListBaseFragment {
    public static final RoomMyListFragment$a o;
    private String n;

    static {
        RoomMyListFragment$a roomMyListFragment$a;
        o = roomMyListFragment$a = new RoomMyListFragment$a(null);
    }

    public static /* synthetic */ Unit K0(RoomMyListFragment roomMyListFragment, RoomBean roomBean) {
        return RoomMyListFragment.M0(roomMyListFragment, roomBean);
    }

    public static /* synthetic */ Unit L0(RoomMyListFragment roomMyListFragment, JoinRoomEvent joinRoomEvent) {
        return RoomMyListFragment.O0(roomMyListFragment, joinRoomEvent);
    }

    private static final Unit M0(RoomMyListFragment roomMyListFragment, RoomBean roomBean) {
        roomMyListFragment.J0(roomBean);
        return Unit.a;
    }

    private final void N0() {
        y1 y12 = new y1(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = JoinRoomEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, y12);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit O0(RoomMyListFragment object, JoinRoomEvent object2) {
        block10: {
            boolean bl;
            int n8;
            block12: {
                boolean bl2;
                int n9;
                Iterator iterator;
                block13: {
                    Throwable throwable2;
                    block11: {
                        block9: {
                            iterator = "value";
                            Intrinsics.h(object2, (String)((Object)iterator));
                            try {
                                iterator = Result.Companion;
                                boolean bl3 = ((JoinRoomEvent)object2).getJoin();
                                if (!bl3) break block9;
                                ((RoomListBaseFragment)object).t0();
                                break block10;
                            }
                            catch (Throwable throwable2) {
                                break block11;
                            }
                        }
                        iterator = ((RoomListBaseFragment)object).u0();
                        n8 = -1;
                        if (iterator == null || (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) == null) break block12;
                        iterator = iterator.iterator();
                        n9 = 0;
                        break block13;
                    }
                    object2 = Result.Companion;
                    Object object3 = ResultKt.a(throwable2);
                    Result.constructor-impl(object3);
                    return Unit.a;
                }
                while (bl2 = iterator.hasNext()) {
                    String string2;
                    Object object4 = iterator.next();
                    object4 = (RoomItem)object4;
                    bl2 = Intrinsics.c(object4 = ((RoomItem)object4).getGroupId(), string2 = ((JoinRoomEvent)object2).getGroupId());
                    if (bl2) {
                        n8 = n9;
                        break;
                    }
                    ++n9;
                }
            }
            if (n8 < 0) {
                return Unit.a;
            }
            object2 = ((RoomListBaseFragment)object).u0();
            if (object2 != null) {
                ((BaseQuickAdapter)object2).G0(n8);
            }
            if ((object2 = ((RoomListBaseFragment)object).u0()) != null) {
                object2 = ((BaseQuickAdapter)object2).getData();
            } else {
                bl = false;
                object2 = null;
            }
            object2 = (Collection)object2;
            if (object2 == null || (bl = object2.isEmpty())) {
                ((RoomListBaseFragment)object).checkToShowEmptyView();
            }
        }
        object = Unit.a;
        Result.constructor-impl(object);
        return Unit.a;
    }

    public void E0(boolean bl) {
        RoomViewModel roomViewModel = this.v0();
        if (roomViewModel != null) {
            String string2 = this.getMPage();
            int n8 = this.getMPerPage();
            String string3 = this.n;
            roomViewModel.z(bl, string2, n8, string3);
        }
    }

    public String getEmptyDescText() {
        int n8 = R$string.my_room_empty_tips;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public void initListener() {
        this.N0();
    }

    public void initViewModel() {
        super.initViewModel();
        Object object = this.v0();
        if (object != null && (object = ((RoomViewModel)object).A()) != null) {
            z1 z12 = new z1(this);
            RoomMyListFragment$b roomMyListFragment$b = new RoomMyListFragment$b(z12);
            ((LiveData)object).j(this, roomMyListFragment$b);
        }
    }

    public b newLogViewConfig() {
        b b9 = new b("my_room_list", false, 2, null);
        return b9;
    }

    public void onCreate(Bundle object) {
        String string2;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "user_id")) == null) {
            object = null;
        }
        this.n = object;
    }

    public String pageName() {
        return "my_room_list";
    }

    public RoomListFrom w0() {
        return RoomListFrom.MY_ROOM;
    }
}

