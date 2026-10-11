/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.message.UserMessageFragment;
import fw.f1;
import kotlin.jvm.internal.Intrinsics;

public final class UserMessageActivity
extends BaseNewActivity {
    public f1 F0() {
        f1 f12 = f1.c(this.getLayoutInflater());
        Intrinsics.g(f12, "inflate(...)");
        return f12;
    }

    public String i0() {
        return "";
    }

    public boolean isChangeStatusBar() {
        return true;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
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
        UserMessageFragment userMessageFragment = UserMessageFragment.k.a();
        int n8 = R$id.container;
        ((w)object).s(n8, userMessageFragment);
        ((w)object).j();
    }
}

