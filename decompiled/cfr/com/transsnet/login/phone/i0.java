/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.transsnet.login.phone.LoginPwdActivity;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import kotlin.jvm.functions.Function1;

public final class i0
implements Function1 {
    public final /* synthetic */ LoginPwdActivity a;

    public /* synthetic */ i0(LoginPwdActivity loginPwdActivity) {
        this.a = loginPwdActivity;
    }

    public final Object invoke(Object object) {
        LoginPwdActivity loginPwdActivity = this.a;
        object = (LoginSmsCodeRequest)object;
        return LoginPwdActivity.y0(loginPwdActivity, (LoginSmsCodeRequest)object);
    }
}

