/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import androidx.lifecycle.b0;
import com.transsnet.login.phone.LoginPhoneViewModel;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.text.StringsKt;
import sg.a;
import vy.d;

public final class LoginPhoneViewModel$k
extends a {
    final /* synthetic */ LoginPhoneViewModel d;
    final /* synthetic */ String e;

    LoginPhoneViewModel$k(LoginPhoneViewModel loginPhoneViewModel, String string2) {
        this.d = loginPhoneViewModel;
        this.e = string2;
    }

    public void a(String object, String string2) {
        int n8;
        LoginPhoneViewModel.k(this.d).q(string2);
        Object object2 = LoginPhoneViewModel.l(this.d);
        ((b0)object2).q(null);
        if (string2 != null && object != null && (n8 = object.length()) != 0) {
            int n9;
            if ((object = StringsKt.v((String)object)) != null) {
                n9 = (Integer)object;
            } else {
                n9 = 0;
                object = null;
            }
            n8 = 200000;
            if (n9 >= n8) {
                object = LoginPhoneViewModel.i(this.d);
                object2 = this.e;
                object.put(object2, string2);
            }
        }
    }

    public void e(UserInfo userInfo) {
        vy.d.a.b().putString("login_last_login_type", "PHONE");
        LoginPhoneViewModel loginPhoneViewModel = this.d;
        b0 b02 = LoginPhoneViewModel.l(loginPhoneViewModel);
        LoginPhoneViewModel.p(loginPhoneViewModel, userInfo, b02);
    }
}

