/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import com.transsnet.login.email.LoginEmailFragment;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ LoginEmailFragment a;

    public /* synthetic */ b(LoginEmailFragment loginEmailFragment) {
        this.a = loginEmailFragment;
    }

    public final Object invoke(Object object) {
        LoginEmailFragment loginEmailFragment = this.a;
        object = (LoginCheckPhoneExistResult)object;
        return LoginEmailFragment.g0(loginEmailFragment, (LoginCheckPhoneExistResult)object);
    }
}

