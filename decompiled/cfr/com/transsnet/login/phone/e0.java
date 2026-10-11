/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.transsnet.login.phone.LoginPwdActivity;
import com.transsnet.loginapi.bean.Country;
import kotlin.jvm.functions.Function1;

public final class e0
implements Function1 {
    public final /* synthetic */ LoginPwdActivity a;

    public /* synthetic */ e0(LoginPwdActivity loginPwdActivity) {
        this.a = loginPwdActivity;
    }

    public final Object invoke(Object object) {
        LoginPwdActivity loginPwdActivity = this.a;
        object = (Country)object;
        return LoginPwdActivity.k0(loginPwdActivity, (Country)object);
    }
}

