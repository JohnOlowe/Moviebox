/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.transsnet.login.phone.LoginPhoneCodeActivity;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ LoginPhoneCodeActivity a;

    public /* synthetic */ k(LoginPhoneCodeActivity loginPhoneCodeActivity) {
        this.a = loginPhoneCodeActivity;
    }

    public final Object invoke(Object object) {
        LoginPhoneCodeActivity loginPhoneCodeActivity = this.a;
        object = (String)object;
        return LoginPhoneCodeActivity.j0(loginPhoneCodeActivity, (String)object);
    }
}

