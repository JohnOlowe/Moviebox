/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.transsnet.login.phone.LoginPwdActivity;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import kotlin.jvm.functions.Function1;

public final class j0
implements Function1 {
    public final /* synthetic */ LoginPwdActivity a;

    public /* synthetic */ j0(LoginPwdActivity loginPwdActivity) {
        this.a = loginPwdActivity;
    }

    public final Object invoke(Object object) {
        LoginPwdActivity loginPwdActivity = this.a;
        object = (LoginCheckPhoneExistResult)object;
        return LoginPwdActivity.v0(loginPwdActivity, (LoginCheckPhoneExistResult)object);
    }
}

