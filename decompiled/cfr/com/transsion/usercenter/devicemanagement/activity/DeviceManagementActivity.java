/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.activity;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.devicemanagement.fragment.DeviceManagementFragment;
import fw.b;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class DeviceManagementActivity
extends BaseNewActivity {
    public b F0() {
        b b9 = b.c(this.getLayoutInflater());
        Intrinsics.g(b9, "inflate(...)");
        return b9;
    }

    public String i0() {
        int n8 = R$string.user_center_device_management_title;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
        FragmentContainerView fragmentContainerView = ((b)this.getMViewBinding()).b;
        Intrinsics.g(fragmentContainerView, "fragmentContainer");
        c.e(fragmentContainerView);
        this.v0();
    }

    public void p0() {
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
        this.s0();
    }

    public void s0() {
        Object object = this.getSupportFragmentManager();
        int n8 = R$id.fragmentContainer;
        if ((object = (n8 = (object = ((FragmentManager)object).j0(n8)) instanceof DeviceManagementFragment) != 0 ? (DeviceManagementFragment)object : null) != null) {
            ((DeviceManagementFragment)object).refresh();
            return;
        }
        object = new DeviceManagementFragment();
        Object object2 = this.getSupportFragmentManager();
        Intrinsics.g(object2, "getSupportFragmentManager(...)");
        object2 = ((FragmentManager)object2).p();
        Intrinsics.g(object2, "beginTransaction()");
        int n9 = R$id.fragmentContainer;
        ((w)object2).s(n9, (Fragment)object);
        ((w)object2).j();
    }
}

