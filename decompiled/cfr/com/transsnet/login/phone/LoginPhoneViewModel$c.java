/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import androidx.lifecycle.b0;
import com.transsnet.login.phone.LoginPhoneViewModel;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import sg.a;

public final class LoginPhoneViewModel$c
extends a {
    final /* synthetic */ LoginPhoneViewModel d;
    final /* synthetic */ String e;

    LoginPhoneViewModel$c(LoginPhoneViewModel loginPhoneViewModel, String string2) {
        this.d = loginPhoneViewModel;
        this.e = string2;
    }

    public void a(String object, String string2) {
        int n8;
        int n9;
        if (string2 != null && object != null && (n9 = Integer.parseInt((String)object)) >= (n8 = 200000)) {
            object = LoginPhoneViewModel.i(this.d);
            String string3 = this.e;
            object.put(string3, string2);
        }
        if (string2 != null) {
            object = LoginPhoneViewModel.d(this.d);
            ((b0)object).q(string2);
        }
        LoginPhoneViewModel.e(this.d).q(null);
    }

    public void e(LoginCheckPhoneExistResult loginCheckPhoneExistResult) {
        LoginPhoneViewModel.e(this.d).q(loginCheckPhoneExistResult);
    }
}

