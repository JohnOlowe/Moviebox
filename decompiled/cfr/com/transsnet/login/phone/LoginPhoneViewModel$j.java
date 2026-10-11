/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.transsnet.login.phone.LoginPhoneViewModel;
import io.reactivex.rxjava3.core.m;
import kotlin.jvm.internal.Intrinsics;
import lz.h;
import okhttp3.RequestBody;
import vg.a;

final class LoginPhoneViewModel$j
implements h {
    final /* synthetic */ LoginPhoneViewModel a;

    LoginPhoneViewModel$j(LoginPhoneViewModel loginPhoneViewModel) {
        this.a = loginPhoneViewModel;
    }

    public final m a(RequestBody requestBody) {
        Intrinsics.h(requestBody, "it");
        az.a a9 = LoginPhoneViewModel.j(this.a);
        String string2 = vg.a.a.a();
        return a9.b(string2, requestBody);
    }
}

