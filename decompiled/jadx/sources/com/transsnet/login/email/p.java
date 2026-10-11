package com.transsnet.login.email;

import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class p implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoginEmailPwdActivity f72303a;

    public /* synthetic */ p(LoginEmailPwdActivity loginEmailPwdActivity) {
        this.f72303a = loginEmailPwdActivity;
    }

    public final Object invoke(Object obj) {
        return LoginEmailPwdActivity.V0(this.f72303a, (LoginSmsCodeRequest) obj);
    }
}
