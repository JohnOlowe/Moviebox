/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.interest;

import com.transsnet.login.interest.LoginInterestActivity;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ LoginInterestActivity a;

    public /* synthetic */ b(LoginInterestActivity loginInterestActivity) {
        this.a = loginInterestActivity;
    }

    public final Object invoke(Object object) {
        LoginInterestActivity loginInterestActivity = this.a;
        object = (List)object;
        return LoginInterestActivity.g0(loginInterestActivity, (List)object);
    }
}

