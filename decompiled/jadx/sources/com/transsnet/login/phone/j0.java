package com.transsnet.login.phone;

import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class j0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoginPwdActivity f72456a;

    public /* synthetic */ j0(LoginPwdActivity loginPwdActivity) {
        this.f72456a = loginPwdActivity;
    }

    public final Object invoke(Object obj) {
        return LoginPwdActivity.h1(this.f72456a, (LoginCheckPhoneExistResult) obj);
    }
}
