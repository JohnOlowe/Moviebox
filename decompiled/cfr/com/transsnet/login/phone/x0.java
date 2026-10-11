/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.transsnet.login.phone.LoginSetPwdActivity;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import kotlin.jvm.functions.Function1;

public final class x0
implements Function1 {
    public final /* synthetic */ LoginSetPwdActivity a;

    public /* synthetic */ x0(LoginSetPwdActivity loginSetPwdActivity) {
        this.a = loginSetPwdActivity;
    }

    public final Object invoke(Object object) {
        LoginSetPwdActivity loginSetPwdActivity = this.a;
        object = (LoginCheckPhoneExistResult)object;
        return LoginSetPwdActivity.g0(loginSetPwdActivity, (LoginCheckPhoneExistResult)object);
    }
}

