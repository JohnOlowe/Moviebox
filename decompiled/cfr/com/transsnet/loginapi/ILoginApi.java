/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.loginapi;

import android.content.Context;
import android.content.Intent;
import com.transsnet.loginapi.bean.Country;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import kotlin.coroutines.Continuation;
import okhttp3.Response;

public interface ILoginApi {
    public boolean a();

    public String b();

    public void c(UserInfo var1);

    public void d();

    public Country e();

    public void f(String var1);

    public void g(a var1);

    public void h(Response var1);

    public UserInfo i();

    public void j(Context var1);

    public void k(Context var1);

    public Object l(UserInfo var1, Continuation var2);

    public void m(long var1);

    public long n();

    public Intent o(Context var1);

    public void p(a var1);
}

