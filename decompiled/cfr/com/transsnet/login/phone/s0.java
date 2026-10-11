/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import android.view.View;
import com.transsnet.login.phone.LoginPwdActivity;
import zy.g;

public final class s0
implements View.OnClickListener {
    public final /* synthetic */ g a;
    public final /* synthetic */ LoginPwdActivity b;

    public /* synthetic */ s0(g g9, LoginPwdActivity loginPwdActivity) {
        this.a = g9;
        this.b = loginPwdActivity;
    }

    public final void onClick(View view) {
        g g9 = this.a;
        LoginPwdActivity loginPwdActivity = this.b;
        LoginPwdActivity.g0(g9, loginPwdActivity, view);
    }
}

