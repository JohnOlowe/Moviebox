/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import az.a;
import com.google.gson.JsonObject;
import com.therouter.TheRouter;
import com.transsion.memberapi.IPremiumApi;
import com.transsnet.login.LoginViewModel$a;
import com.transsnet.login.LoginViewModel$b;
import com.transsnet.login.LoginViewModel$c;
import com.transsnet.login.LoginViewModel$handleLoginSuccess$1;
import com.transsnet.login.u;
import com.transsnet.login.v;
import com.transsnet.loginapi.bean.UserInfo;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lz.h;
import sg.d;
import zg.c;

public final class LoginViewModel
extends t0 {
    private final b0 a;
    private final Lazy b;
    private final LiveData c;
    private final Lazy d;

    public LoginViewModel() {
        Object object = new b0();
        this.a = object;
        Object object2 = new u();
        this.b = object2 = LazyKt.b((Function0)object2);
        this.c = object;
        object = new v();
        this.d = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ IPremiumApi b() {
        return LoginViewModel.n();
    }

    public static /* synthetic */ a c() {
        return LoginViewModel.m();
    }

    public static final /* synthetic */ a d(LoginViewModel loginViewModel) {
        return loginViewModel.h();
    }

    public static final /* synthetic */ IPremiumApi e(LoginViewModel loginViewModel) {
        return loginViewModel.i();
    }

    public static final /* synthetic */ b0 f(LoginViewModel loginViewModel) {
        return loginViewModel.a;
    }

    public static final /* synthetic */ void g(LoginViewModel loginViewModel, UserInfo userInfo, b0 b02) {
        loginViewModel.l(userInfo, b02);
    }

    private final a h() {
        return (a)this.b.getValue();
    }

    private final IPremiumApi i() {
        return (IPremiumApi)this.d.getValue();
    }

    private final void l(UserInfo userInfo, b0 b02) {
        n0 n02 = u0.a(this);
        LoginViewModel$handleLoginSuccess$1 loginViewModel$handleLoginSuccess$1 = new LoginViewModel$handleLoginSuccess$1(userInfo, b02, null);
        i.d(n02, null, null, loginViewModel$handleLoginSuccess$1, 3, null);
    }

    private static final a m() {
        return (a)zg.c.e.a().h(a.class);
    }

    private static final IPremiumApi n() {
        Object[] objectArray = new Object[]{};
        return (IPremiumApi)TheRouter.d(IPremiumApi.class, objectArray);
    }

    private final void o(JsonObject object, String string2, String string3) {
        object = j.t(object);
        Object object2 = LoginViewModel$a.a;
        object = ((j)object).u((h)object2);
        object2 = new LoginViewModel$b(this);
        object = ((j)object).n((h)object2);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new LoginViewModel$c(this, string3, string2);
        ((j)object).subscribe((o)object2);
    }

    public final LiveData j() {
        return this.c;
    }

    public final void k(String string2, String string3) {
        String string4 = "idToken";
        Intrinsics.h(string2, string4);
        JsonObject jsonObject = new JsonObject();
        String string5 = "GOOGLE";
        jsonObject.addProperty("channel", string5);
        jsonObject.addProperty(string4, string2);
        this.o(jsonObject, string5, string3);
    }
}

