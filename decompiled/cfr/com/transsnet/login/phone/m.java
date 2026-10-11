/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.transsnet.login.phone.LoginPhoneFragment;
import com.transsnet.login.phone.LoginPhoneViewModel;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ LoginPhoneFragment a;
    public final /* synthetic */ LoginPhoneViewModel b;

    public /* synthetic */ m(LoginPhoneFragment loginPhoneFragment, LoginPhoneViewModel loginPhoneViewModel) {
        this.a = loginPhoneFragment;
        this.b = loginPhoneViewModel;
    }

    public final Object invoke(Object object) {
        LoginPhoneFragment loginPhoneFragment = this.a;
        LoginPhoneViewModel loginPhoneViewModel = this.b;
        object = (LoginCheckPhoneExistResult)object;
        return LoginPhoneFragment.f0(loginPhoneFragment, loginPhoneViewModel, (LoginCheckPhoneExistResult)object);
    }
}

