/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.transsnet.login.phone.LoginPhoneCodeActivity;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import kotlin.jvm.functions.Function1;

public final class j
implements Function1 {
    public final /* synthetic */ LoginPhoneCodeActivity a;

    public /* synthetic */ j(LoginPhoneCodeActivity loginPhoneCodeActivity) {
        this.a = loginPhoneCodeActivity;
    }

    public final Object invoke(Object object) {
        LoginPhoneCodeActivity loginPhoneCodeActivity = this.a;
        object = (LoginSmsCodeRequest)object;
        return LoginPhoneCodeActivity.n0(loginPhoneCodeActivity, (LoginSmsCodeRequest)object);
    }
}

