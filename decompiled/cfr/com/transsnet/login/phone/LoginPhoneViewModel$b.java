/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import az.a$a;
import com.transsnet.login.phone.LoginPhoneViewModel;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import io.reactivex.rxjava3.core.m;
import kotlin.jvm.internal.Intrinsics;
import lz.h;
import okhttp3.RequestBody;
import vg.a;

final class LoginPhoneViewModel$b
implements h {
    final /* synthetic */ LoginSmsCodeRequest a;
    final /* synthetic */ LoginPhoneViewModel b;

    LoginPhoneViewModel$b(LoginSmsCodeRequest loginSmsCodeRequest, LoginPhoneViewModel loginPhoneViewModel) {
        this.a = loginSmsCodeRequest;
        this.b = loginPhoneViewModel;
    }

    public final m a(RequestBody object) {
        Intrinsics.h(object, "it");
        Object object2 = this.a;
        int n8 = ((LoginSmsCodeRequest)object2).getAuthType();
        if (n8 == 0) {
            object2 = LoginPhoneViewModel.j(this.b);
            String string2 = vg.a.a.a();
            object = object2.k(string2, (RequestBody)object);
        } else {
            object2 = LoginPhoneViewModel.j(this.b);
            int n9 = 2;
            object = a$a.a((az.a)object2, (RequestBody)object, null, n9, null);
        }
        return object;
    }
}

