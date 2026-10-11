/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.transsnet.login.phone.LoginPhoneFragment;
import kotlin.jvm.functions.Function1;

public final class y
implements Function1 {
    public final /* synthetic */ LoginPhoneFragment a;

    public /* synthetic */ y(LoginPhoneFragment loginPhoneFragment) {
        this.a = loginPhoneFragment;
    }

    public final Object invoke(Object object) {
        LoginPhoneFragment loginPhoneFragment = this.a;
        object = (String)object;
        return LoginPhoneFragment.n0(loginPhoneFragment, (String)object);
    }
}

