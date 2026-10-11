package com.transsnet.login.phone;

import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class z implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoginPhoneFragment f72496a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LoginPhoneViewModel f72497b;

    public /* synthetic */ z(LoginPhoneFragment loginPhoneFragment, LoginPhoneViewModel loginPhoneViewModel) {
        this.f72496a = loginPhoneFragment;
        this.f72497b = loginPhoneViewModel;
    }

    public final Object invoke(Object obj) {
        return LoginPhoneFragment.x0(this.f72496a, this.f72497b, (LoginSmsCodeRequest) obj);
    }
}
