/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import com.transsnet.login.email.LoginEmailPwdActivity;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import kotlin.jvm.functions.Function1;

public final class p
implements Function1 {
    public final /* synthetic */ LoginEmailPwdActivity a;

    public /* synthetic */ p(LoginEmailPwdActivity loginEmailPwdActivity) {
        this.a = loginEmailPwdActivity;
    }

    public final Object invoke(Object object) {
        LoginEmailPwdActivity loginEmailPwdActivity = this.a;
        object = (LoginSmsCodeRequest)object;
        return LoginEmailPwdActivity.q0(loginEmailPwdActivity, (LoginSmsCodeRequest)object);
    }
}

