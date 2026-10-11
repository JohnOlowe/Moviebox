/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.memberapi.IMemberApi;
import com.transsion.videodetail.a;

public abstract class BaseDetailActivity
extends BaseNewActivity {
    public String i;
    public String j;
    public boolean k;
    public boolean l;
    public String m;
    public String n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;
    private Fragment t;

    public static /* synthetic */ void F0() {
        BaseDetailActivity.I0();
    }

    private static final void I0() {
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
            clazz = null;
            object.x(0.0f);
        }
    }

    protected final Fragment G0() {
        return this.t;
    }

    protected final void H0(Fragment fragment) {
        this.t = fragment;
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

    public boolean isMusicFloatingAttach() {
        return false;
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
        this.v0();
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void p0() {
    }

    public boolean q0() {
        return true;
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
    }

    public void s0() {
    }

    protected void setView() {
        super.setView();
        View view = this.getMViewBinding().getRoot();
        a a9 = new a();
        view.post(a9);
    }

    public int statusColor() {
        return R$color.black;
    }
}

