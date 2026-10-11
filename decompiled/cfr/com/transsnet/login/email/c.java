/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import com.transsnet.login.email.LoginEmailFragment;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ LoginEmailFragment a;

    public /* synthetic */ c(LoginEmailFragment loginEmailFragment) {
        this.a = loginEmailFragment;
    }

    public final Object invoke(Object object) {
        LoginEmailFragment loginEmailFragment = this.a;
        object = (String)object;
        return LoginEmailFragment.d0(loginEmailFragment, (String)object);
    }
}

