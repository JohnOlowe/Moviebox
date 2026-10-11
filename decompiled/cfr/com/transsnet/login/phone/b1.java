/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.transsnet.login.phone.LoginSetPwdActivity;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.jvm.functions.Function1;

public final class b1
implements Function1 {
    public final /* synthetic */ LoginSetPwdActivity a;

    public /* synthetic */ b1(LoginSetPwdActivity loginSetPwdActivity) {
        this.a = loginSetPwdActivity;
    }

    public final Object invoke(Object object) {
        LoginSetPwdActivity loginSetPwdActivity = this.a;
        object = (UserInfo)object;
        return LoginSetPwdActivity.i0(loginSetPwdActivity, (UserInfo)object);
    }
}

