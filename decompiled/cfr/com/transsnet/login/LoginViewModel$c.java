/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import androidx.lifecycle.b0;
import com.transsnet.login.LoginViewModel;
import com.transsnet.login.R$string;
import com.transsnet.login.b;
import com.transsnet.login.b$a;
import com.transsnet.login.bean.LoginThirdUserInfo;
import com.transsnet.loginapi.bean.UserInfo;
import hj.i;
import java.util.HashMap;
import sg.a;

public final class LoginViewModel$c
extends a {
    final /* synthetic */ LoginViewModel d;
    final /* synthetic */ String e;
    final /* synthetic */ String f;

    LoginViewModel$c(LoginViewModel loginViewModel, String string2, String string3) {
        this.d = loginViewModel;
        this.e = string2;
        this.f = string3;
    }

    public void a(String object, String string2) {
        object = LoginViewModel.f(this.d);
        ((b0)object).q(null);
        if (string2 != null) {
            object = uh.b.a;
            ((uh.b$a)object).e(string2);
        }
    }

    public void e(LoginThirdUserInfo object) {
        Object object2;
        int n8;
        super.c(object);
        HashMap<Object, String> hashMap = this.e;
        if (hashMap != null && (n8 = hashMap.length()) != 0 && (hashMap = LoginViewModel.e(this.d)) != null) {
            object2 = this.e;
            hashMap.p((String)object2);
        }
        hashMap = this.d;
        object2 = LoginViewModel.f((LoginViewModel)((Object)hashMap));
        LoginViewModel.g((LoginViewModel)((Object)hashMap), (UserInfo)object, (b0)object2);
        if (object == null) {
            return;
        }
        hashMap = new HashMap<Object, String>();
        object2 = "module_name";
        String string2 = this.f;
        hashMap.put(object2, string2);
        boolean bl = ((LoginThirdUserInfo)object).getReg();
        object2 = bl ? "1" : "0";
        hashMap.put("sign_up", (String)object2);
        object2 = i.a;
        string2 = "sign_up_dialog";
        String string3 = "login";
        ((i)object2).s(string2, string3, hashMap);
        boolean bl2 = ((LoginThirdUserInfo)object).getReg();
        if (bl2) {
            object = com.transsnet.login.b.a;
            n8 = R$string.login_sign_up_success;
            ((b$a)object).b(n8);
        } else {
            object = com.transsnet.login.b.a;
            n8 = R$string.login_success;
            ((b$a)object).b(n8);
        }
    }
}

