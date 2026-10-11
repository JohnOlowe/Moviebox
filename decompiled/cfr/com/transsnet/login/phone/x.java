/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.transsnet.login.phone.LoginPhoneFragment;
import com.transsnet.loginapi.bean.Country;
import kotlin.jvm.functions.Function1;

public final class x
implements Function1 {
    public final /* synthetic */ LoginPhoneFragment a;

    public /* synthetic */ x(LoginPhoneFragment loginPhoneFragment) {
        this.a = loginPhoneFragment;
    }

    public final Object invoke(Object object) {
        LoginPhoneFragment loginPhoneFragment = this.a;
        object = (Country)object;
        return LoginPhoneFragment.h0(loginPhoneFragment, (Country)object);
    }
}

