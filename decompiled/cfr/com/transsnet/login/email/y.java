/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import android.view.View;
import com.transsnet.login.email.LoginEmailPwdActivity;
import zy.c;

public final class y
implements View.OnClickListener {
    public final /* synthetic */ c a;
    public final /* synthetic */ LoginEmailPwdActivity b;

    public /* synthetic */ y(c c9, LoginEmailPwdActivity loginEmailPwdActivity) {
        this.a = c9;
        this.b = loginEmailPwdActivity;
    }

    public final void onClick(View view) {
        c c9 = this.a;
        LoginEmailPwdActivity loginEmailPwdActivity = this.b;
        LoginEmailPwdActivity.o0(c9, loginEmailPwdActivity, view);
    }
}

