/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import com.transsnet.login.email.c0;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import sg.a;
import uh.b;
import uh.b$a;

public final class c0$c
extends a {
    final /* synthetic */ c0 d;

    c0$c(c0 c02) {
        this.d = c02;
    }

    public void a(String object, String string2) {
        if (string2 != null) {
            object = uh.b.a;
            ((b$a)object).e(string2);
        }
        c0.c(this.d).q(null);
    }

    public void e(LoginCheckPhoneExistResult loginCheckPhoneExistResult) {
        super.c(loginCheckPhoneExistResult);
        c0.c(this.d).q(loginCheckPhoneExistResult);
    }
}

