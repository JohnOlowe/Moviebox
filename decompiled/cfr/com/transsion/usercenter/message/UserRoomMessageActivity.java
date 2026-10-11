/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message;

import ak.x;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.message.UserRoomMessageFragment;
import com.transsion.usercenter.message.UserRoomMessageFragment$a;
import fw.f1;
import kotlin.jvm.internal.Intrinsics;

public final class UserRoomMessageActivity
extends BaseNewActivity {
    public String i = "like";

    public f1 F0() {
        f1 f12 = f1.c(this.getLayoutInflater());
        Intrinsics.g(f12, "inflate(...)");
        return f12;
    }

    public String i0() {
        return "";
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
        TheRouter.l(this);
    }

    public void p0() {
    }

    public boolean q0() {
        return false;
    }

    public void retryLoadData() {
    }

    public void s0() {
    }

    public void t0() {
        Object object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        Object object2 = UserRoomMessageFragment.f;
        String string2 = this.i;
        object2 = ((UserRoomMessageFragment$a)object2).a(string2);
        int n8 = R$id.container;
        ((w)object).s(n8, (Fragment)object2);
        ((w)object).j();
    }
}

