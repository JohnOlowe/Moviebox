package com.transsnet.login.email;

import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class b implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoginEmailFragment f72278a;

    public /* synthetic */ b(LoginEmailFragment loginEmailFragment) {
        this.f72278a = loginEmailFragment;
    }

    public final Object invoke(Object obj) {
        return LoginEmailFragment.l0(this.f72278a, (LoginCheckPhoneExistResult) obj);
    }
}
