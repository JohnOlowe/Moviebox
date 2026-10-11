/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import com.transsnet.login.r;
import com.transsnet.loginapi.bean.UserInfo;
import sg.a;

public final class r$f
extends a {
    final /* synthetic */ r d;

    r$f(r r8) {
        this.d = r8;
    }

    public void a(String string2, String object) {
        object = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("logout_request_failed code=");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        r.z((r)object, string2);
    }

    public void e(UserInfo userInfo) {
        r r8 = this.d;
        String string2 = "logout_request_success";
        r.z(r8, string2);
        if (userInfo != null) {
            r8 = this.d;
            r.A(r8, userInfo);
        }
    }
}

