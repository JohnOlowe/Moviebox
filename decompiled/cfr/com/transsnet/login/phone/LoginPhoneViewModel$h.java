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

public final class LoginPhoneViewModel$h
extends a {
    final /* synthetic */ LoginPhoneViewModel d;
    final /* synthetic */ String e;
    final /* synthetic */ LoginSmsCodeRequest f;

    LoginPhoneViewModel$h(LoginPhoneViewModel loginPhoneViewModel, String string2, LoginSmsCodeRequest loginSmsCodeRequest) {
        this.d = loginPhoneViewModel;
        this.e = string2;
        this.f = loginSmsCodeRequest;
    }

    public void a(String object, String string2) {
        int n8;
        int n9;
        LoginPhoneViewModel.k(this.d).q(string2);
        Object object2 = LoginPhoneViewModel.l(this.d);
        ((b0)object2).q(null);
        if (string2 != null && object != null && (n9 = Integer.parseInt((String)object)) >= (n8 = 200000)) {
            object = LoginPhoneViewModel.i(this.d);
            object2 = this.e;
            object.put(object2, string2);
        }
    }

    public void e(UserInfo userInfo) {
        int n8;
        Object object = vy.d.a.b();
        Object object2 = this.f;
        int n9 = ((LoginSmsCodeRequest)object2).getAuthType();
        object2 = n9 == (n8 = 1) ? "EMAIL" : "PHONE";
        ((MMKV)object).putString("login_last_login_type", (String)object2);
        object = this.d;
        object2 = LoginPhoneViewModel.l((LoginPhoneViewModel)object);
        LoginPhoneViewModel.p((LoginPhoneViewModel)object, userInfo, (b0)object2);
    }
}

