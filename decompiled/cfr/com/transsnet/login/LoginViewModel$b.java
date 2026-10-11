/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import az.a$a;
import com.transsnet.login.LoginViewModel;
import io.reactivex.rxjava3.core.m;
import kotlin.jvm.internal.Intrinsics;
import lz.h;
import okhttp3.RequestBody;

final class LoginViewModel$b
implements h {
    final /* synthetic */ LoginViewModel a;

    LoginViewModel$b(LoginViewModel loginViewModel) {
        this.a = loginViewModel;
    }

    public final m a(RequestBody requestBody) {
        Intrinsics.h(requestBody, "it");
        return a$a.d(LoginViewModel.d(this.a), requestBody, null, 2, null);
    }
}

