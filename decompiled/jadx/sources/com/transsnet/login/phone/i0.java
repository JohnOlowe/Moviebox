package com.transsnet.login.phone;

import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class i0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoginPwdActivity f72454a;

    public /* synthetic */ i0(LoginPwdActivity loginPwdActivity) {
        this.f72454a = loginPwdActivity;
    }

    public final Object invoke(Object obj) {
        return LoginPwdActivity.g1(this.f72454a, (LoginSmsCodeRequest) obj);
    }
}
