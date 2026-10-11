/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import com.transsnet.login.email.LoginEmailPwdActivity;
import kotlin.jvm.functions.Function2;

public final class x
implements Function2 {
    public final /* synthetic */ LoginEmailPwdActivity a;

    public /* synthetic */ x(LoginEmailPwdActivity loginEmailPwdActivity) {
        this.a = loginEmailPwdActivity;
    }

    public final Object invoke(Object object, Object object2) {
        LoginEmailPwdActivity loginEmailPwdActivity = this.a;
        boolean bl = (Boolean)object;
        object2 = (String)object2;
        return LoginEmailPwdActivity.l0(loginEmailPwdActivity, bl, (String)object2);
    }
}

