/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.dev;

import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.setting.dev.DevFragment;
import fw.a;
import kotlin.jvm.internal.Intrinsics;
import uh.b;

public class DevActivity
extends BaseNewActivity {
    private final boolean i;

    private final void G0() {
        boolean bl = this.i;
        if (bl) {
            this.y0();
            return;
        }
        Object object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        DevFragment devFragment = new DevFragment();
        int n8 = R$id.flComments;
        ((w)object).s(n8, devFragment);
        ((w)object).i();
    }

    public a F0() {
        a a9 = a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public String i0() {
        boolean bl = this.i;
        String string2 = bl ? "\u65e0\u6570\u636e\u7684\u65f6\u5019\u5c55\u793a\u7684\u6807\u9898" : "\u65e0\u7f51\u7edc\u7684\u65f6\u5019\u5c55\u793a\u7684\u6807\u9898";
        return string2;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
        FrameLayout frameLayout = this.f0();
        if (frameLayout != null) {
            frameLayout.getFitsSystemWindows();
        }
    }

    public void p0() {
    }

    public boolean q0() {
        return false;
    }

    public void retryLoadData() {
        b.a.e("\u8054\u7f51\u91cd\u8bd5");
        this.s0();
    }

    public void s0() {
        boolean bl = this.q0();
        if (bl) {
            this.G0();
        }
    }

    public void t0() {
        boolean bl = this.q0();
        if (!bl) {
            this.G0();
        }
    }
}

