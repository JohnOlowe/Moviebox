package com.transsnet.login.phone;

import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class m implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoginPhoneFragment f72461a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LoginPhoneViewModel f72462b;

    public /* synthetic */ m(LoginPhoneFragment loginPhoneFragment, LoginPhoneViewModel loginPhoneViewModel) {
        this.f72461a = loginPhoneFragment;
        this.f72462b = loginPhoneViewModel;
    }

    public final Object invoke(Object obj) {
        return LoginPhoneFragment.y0(this.f72461a, this.f72462b, (LoginCheckPhoneExistResult) obj);
    }
}
