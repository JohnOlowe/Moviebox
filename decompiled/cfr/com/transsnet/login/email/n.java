/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import com.transsnet.login.email.LoginEmailPwdActivity;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.jvm.functions.Function1;

public final class n
implements Function1 {
    public final /* synthetic */ LoginEmailPwdActivity a;

    public /* synthetic */ n(LoginEmailPwdActivity loginEmailPwdActivity) {
        this.a = loginEmailPwdActivity;
    }

    public final Object invoke(Object object) {
        LoginEmailPwdActivity loginEmailPwdActivity = this.a;
        object = (UserInfo)object;
        return LoginEmailPwdActivity.r0(loginEmailPwdActivity, (UserInfo)object);
    }
}

