/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.transsnet.login.phone.LoginPhoneFragment;
import com.transsnet.login.phone.LoginPhoneViewModel;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import kotlin.jvm.functions.Function1;

public final class z
implements Function1 {
    public final /* synthetic */ LoginPhoneFragment a;
    public final /* synthetic */ LoginPhoneViewModel b;

    public /* synthetic */ z(LoginPhoneFragment loginPhoneFragment, LoginPhoneViewModel loginPhoneViewModel) {
        this.a = loginPhoneFragment;
        this.b = loginPhoneViewModel;
    }

    public final Object invoke(Object object) {
        LoginPhoneFragment loginPhoneFragment = this.a;
        LoginPhoneViewModel loginPhoneViewModel = this.b;
        object = (LoginSmsCodeRequest)object;
        return LoginPhoneFragment.i0(loginPhoneFragment, loginPhoneViewModel, (LoginSmsCodeRequest)object);
    }
}

