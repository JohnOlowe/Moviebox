/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import com.transsnet.login.r;
import com.transsnet.loginapi.bean.UserInfo;
import lg.a$a;
import sg.a;

public final class r$c
extends a {
    final /* synthetic */ String d;
    final /* synthetic */ r e;

    r$c(String string2, r r8) {
        this.d = string2;
        this.e = r8;
    }

    public void a(String string2, String string3) {
        a$a a$a = lg.a.a;
        String string4 = this.d;
        int n8 = r.y(this.e);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fetchUserInfo failed code=");
        stringBuilder.append(string2);
        stringBuilder.append(", message=");
        stringBuilder.append(string3);
        stringBuilder.append(", requestUserId=");
        stringBuilder.append(string4);
        stringBuilder.append(", instance=");
        stringBuilder.append(n8);
        string2 = stringBuilder.toString();
        a$a.i("LoginProvider", string2, true);
    }

    public void e(UserInfo object) {
        if (object == null) {
            object = lg.a.a;
            String string2 = this.d;
            int n8 = r.y(this.e);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("fetchUserInfo returned null, keep current user, requestUserId=");
            stringBuilder.append(string2);
            stringBuilder.append(", instance=");
            stringBuilder.append(n8);
            string2 = stringBuilder.toString();
            ((a$a)object).x("LoginProvider", string2, true);
            return;
        }
        r.B(this.e, (UserInfo)object);
    }
}

