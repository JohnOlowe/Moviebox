/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.activity;

import ak.x;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import bq.f;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.room.R$id;
import com.transsion.room.R$string;
import com.transsion.room.activity.MyRoomActivity$a;
import com.transsion.room.fragment.RoomsFragment;
import com.transsion.room.fragment.RoomsFragment$a;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import dz.a$a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import nh.m;
import zp.i;

public final class MyRoomActivity
extends BaseNewActivity
implements a {
    public static final MyRoomActivity$a l;
    private RoomsFragment i;
    private String j = "";
    private boolean k;

    static {
        MyRoomActivity$a myRoomActivity$a;
        l = myRoomActivity$a = new MyRoomActivity$a(null);
    }

    public static /* synthetic */ Unit F0(MyRoomActivity myRoomActivity, JoinRoomEvent joinRoomEvent) {
        return MyRoomActivity.H0(myRoomActivity, joinRoomEvent);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit H0(MyRoomActivity object, JoinRoomEvent object2) {
        Throwable throwable2;
        block3: {
            block2: {
                Object object3 = "value";
                Intrinsics.h(object2, (String)object3);
                try {
                    object3 = Result.Companion;
                    boolean bl = ((JoinRoomEvent)object2).getJoin();
                    if (bl || (object = ((MyRoomActivity)object).i) == null) break block2;
                    ((RoomsFragment)object).G0();
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return Unit.a;
        }
        object2 = Result.Companion;
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
        return Unit.a;
    }

    public f G0() {
        f f9 = f.c(this.getLayoutInflater());
        Intrinsics.g(f9, "inflate(...)");
        return f9;
    }

    public String getPageName() {
        return "myrooms";
    }

    public String i0() {
        int n8 = R$string.str_room_title;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public boolean isChangeStatusBar() {
        return true;
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
        i i8 = new i(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = JoinRoomEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, i8);
    }

    public void o0() {
    }

    protected void onActivityResult(int n8, int n9, Intent intent) {
        RoomsFragment roomsFragment;
        super.onActivityResult(n8, n9, intent);
        int n10 = 10086;
        if (n8 == n10 && n9 == (n8 = -1) && (roomsFragment = this.i) != null) {
            roomsFragment.G0();
        }
    }

    protected void onCreate(Bundle bundle) {
        Intent intent = this.getIntent();
        if (intent != null) {
            boolean bl;
            String string2;
            this.j = string2 = intent.getStringExtra("userId");
            string2 = "isSelf";
            this.k = bl = intent.getBooleanExtra(string2, false);
        }
        super.onCreate(bundle);
    }

    public void onLogin(UserInfo userInfo) {
        a$a.a(this, userInfo);
    }

    public void onLogout() {
        a$a.b(this);
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a$a.c(this, userInfo);
    }

    public void p0() {
    }

    public void retryLoadData() {
        this.z0();
        m m8 = m.a;
        boolean bl = m8.e();
        if (bl) {
            this.x0();
            this.s0();
        } else {
            this.B0();
        }
    }

    public void s0() {
        Object object = this.i;
        if (object == null) {
            object = this.getSupportFragmentManager();
            Intrinsics.g(object, "getSupportFragmentManager(...)");
            object = ((FragmentManager)object).p();
            Intrinsics.g(object, "beginTransaction()");
            Object object2 = RoomsFragment.h;
            String string2 = this.j;
            boolean bl = this.k;
            object2 = ((RoomsFragment$a)object2).a(string2, bl);
            int n8 = R$id.flContent;
            ((w)object).s(n8, (Fragment)object2);
            this.i = object2;
            ((w)object).j();
        }
    }
}

