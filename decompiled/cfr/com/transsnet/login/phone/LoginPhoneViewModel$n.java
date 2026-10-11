/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import androidx.lifecycle.b0;
import com.tencent.mmkv.MMKV;
import com.transsnet.login.phone.LoginPhoneViewModel;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import com.transsnet.loginapi.bean.UserInfo;
import sg.a;
import vy.d;

public final class LoginPhoneViewModel$n
extends a {
    final /* synthetic */ LoginPhoneViewModel d;
    final /* synthetic */ LoginSmsCodeRequest e;

    LoginPhoneViewModel$n(LoginPhoneViewModel loginPhoneViewModel, LoginSmsCodeRequest loginSmsCodeRequest) {
        this.d = loginPhoneViewModel;
        this.e = loginSmsCodeRequest;
    }

    public void a(String string2, String string3) {
        LoginPhoneViewModel.k(this.d).q(string3);
        LoginPhoneViewModel.n(this.d).q(null);
    }

    public void e(UserInfo userInfo) {
        int n8;
        Object object = vy.d.a.b();
        Object object2 = this.e;
        int n9 = ((LoginSmsCodeRequest)object2).getAuthType();
        object2 = n9 == (n8 = 1) ? "EMAIL" : "PHONE";
        ((MMKV)object).putString("login_last_login_type", (String)object2);
        object = this.d;
        object2 = LoginPhoneViewModel.n((LoginPhoneViewModel)object);
        LoginPhoneViewModel.p((LoginPhoneViewModel)object, userInfo, (b0)object2);
    }
}

