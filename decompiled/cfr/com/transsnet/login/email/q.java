/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import com.transsnet.login.email.LoginEmailPwdActivity;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import kotlin.jvm.functions.Function1;

public final class q
implements Function1 {
    public final /* synthetic */ LoginEmailPwdActivity a;

    public /* synthetic */ q(LoginEmailPwdActivity loginEmailPwdActivity) {
        this.a = loginEmailPwdActivity;
    }

    public final Object invoke(Object object) {
        LoginEmailPwdActivity loginEmailPwdActivity = this.a;
        object = (LoginCheckPhoneExistResult)object;
        return LoginEmailPwdActivity.g0(loginEmailPwdActivity, (LoginCheckPhoneExistResult)object);
    }
}

