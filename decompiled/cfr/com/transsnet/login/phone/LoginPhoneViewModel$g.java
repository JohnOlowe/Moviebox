/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import android.os.SystemClock;
import androidx.lifecycle.b0;
import com.tencent.mmkv.MMKV;
import com.transsnet.login.phone.LoginPhoneViewModel;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import sg.a;
import uh.b;
import uh.b$a;
import vy.f;

public final class LoginPhoneViewModel$g
extends a {
    final /* synthetic */ LoginPhoneViewModel d;
    final /* synthetic */ String e;
    final /* synthetic */ LoginSmsCodeRequest f;

    LoginPhoneViewModel$g(LoginPhoneViewModel loginPhoneViewModel, String string2, LoginSmsCodeRequest loginSmsCodeRequest) {
        this.d = loginPhoneViewModel;
        this.e = string2;
        this.f = loginSmsCodeRequest;
    }

    public void a(String object, String string2) {
        if (string2 != null) {
            object = uh.b.a;
            ((b$a)object).e(string2);
        }
        LoginPhoneViewModel.o(this.d).q(null);
    }

    public void e(String object) {
        object = vy.f.a.b();
        Object object2 = this.e;
        long l8 = SystemClock.elapsedRealtime();
        ((MMKV)object).putLong((String)object2, l8);
        object = LoginPhoneViewModel.o(this.d);
        object2 = this.f;
        ((b0)object).q(object2);
    }
}

