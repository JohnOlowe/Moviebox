/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.transsnet.login.phone.LoginPwdActivity;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.jvm.functions.Function1;

public final class g0
implements Function1 {
    public final /* synthetic */ LoginPwdActivity a;

    public /* synthetic */ g0(LoginPwdActivity loginPwdActivity) {
        this.a = loginPwdActivity;
    }

    public final Object invoke(Object object) {
        LoginPwdActivity loginPwdActivity = this.a;
        object = (UserInfo)object;
        return LoginPwdActivity.p0(loginPwdActivity, (UserInfo)object);
    }
}

