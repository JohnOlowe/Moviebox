/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.country;

import com.transsnet.login.country.LoginSelectCountryActivity;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ LoginSelectCountryActivity a;

    public /* synthetic */ c(LoginSelectCountryActivity loginSelectCountryActivity) {
        this.a = loginSelectCountryActivity;
    }

    public final Object invoke(Object object) {
        LoginSelectCountryActivity loginSelectCountryActivity = this.a;
        object = (List)object;
        return LoginSelectCountryActivity.i0(loginSelectCountryActivity, (List)object);
    }
}

