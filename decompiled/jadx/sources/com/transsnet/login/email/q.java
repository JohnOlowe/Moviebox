package com.transsnet.login.email;

import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class q implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoginEmailPwdActivity f72304a;

    public /* synthetic */ q(LoginEmailPwdActivity loginEmailPwdActivity) {
        this.f72304a = loginEmailPwdActivity;
    }

    public final Object invoke(Object obj) {
        return LoginEmailPwdActivity.W0(this.f72304a, (LoginCheckPhoneExistResult) obj);
    }
}
