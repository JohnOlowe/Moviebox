/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import android.view.View;
import com.transsion.fissionapi.IFissionProvider;
import com.transsnet.login.phone.LoginSetPwdActivity;

public final class h1
implements View.OnClickListener {
    public final /* synthetic */ IFissionProvider a;
    public final /* synthetic */ LoginSetPwdActivity b;

    public /* synthetic */ h1(IFissionProvider iFissionProvider, LoginSetPwdActivity loginSetPwdActivity) {
        this.a = iFissionProvider;
        this.b = loginSetPwdActivity;
    }

    public final void onClick(View view) {
        IFissionProvider iFissionProvider = this.a;
        LoginSetPwdActivity loginSetPwdActivity = this.b;
        LoginSetPwdActivity.e0(iFissionProvider, loginSetPwdActivity, view);
    }
}

