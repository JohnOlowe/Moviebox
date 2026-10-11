/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.transsnet.login.phone.LoginPhoneFragment;
import kotlin.jvm.functions.Function1;

public final class n
implements Function1 {
    public final /* synthetic */ LoginPhoneFragment a;

    public /* synthetic */ n(LoginPhoneFragment loginPhoneFragment) {
        this.a = loginPhoneFragment;
    }

    public final Object invoke(Object object) {
        LoginPhoneFragment loginPhoneFragment = this.a;
        object = (String)object;
        return LoginPhoneFragment.c0(loginPhoneFragment, (String)object);
    }
}

