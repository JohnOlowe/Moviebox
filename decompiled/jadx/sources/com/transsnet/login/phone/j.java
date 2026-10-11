package com.transsnet.login.phone;

import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class j implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoginPhoneCodeActivity f72455a;

    public /* synthetic */ j(LoginPhoneCodeActivity loginPhoneCodeActivity) {
        this.f72455a = loginPhoneCodeActivity;
    }

    public final Object invoke(Object obj) {
        return LoginPhoneCodeActivity.D0(this.f72455a, (LoginSmsCodeRequest) obj);
    }
}
