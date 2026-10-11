/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import androidx.lifecycle.b0;
import com.transsnet.login.phone.LoginPhoneViewModel;
import sg.a;

public final class LoginPhoneViewModel$o
extends a {
    final /* synthetic */ LoginPhoneViewModel d;
    final /* synthetic */ String e;

    LoginPhoneViewModel$o(LoginPhoneViewModel loginPhoneViewModel, String string2) {
        this.d = loginPhoneViewModel;
        this.e = string2;
    }

    public void a(String object, String string2) {
        int n8;
        int n9;
        LoginPhoneViewModel.k(this.d).q(string2);
        Object object2 = LoginPhoneViewModel.f(this.d);
        Boolean bl = Boolean.FALSE;
        ((b0)object2).q(bl);
        if (string2 != null && object != null && (n9 = Integer.parseInt((String)object)) >= (n8 = 200000)) {
            object = LoginPhoneViewModel.i(this.d);
            object2 = this.e;
            object.put(object2, string2);
        }
    }

    public void e(String object) {
        object = LoginPhoneViewModel.f(this.d);
        Boolean bl = Boolean.TRUE;
        ((b0)object).q(bl);
    }
}

