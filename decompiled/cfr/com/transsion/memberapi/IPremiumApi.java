/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.PremiumConsumeRequestBean;
import com.transsion.memberapi.PremiumV2CheckAccessRequestBean;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import zm.b;
import zm.f;
import zm.j;

public interface IPremiumApi {
    public void a(Activity var1, MemberSource var2, b var3, boolean var4, String var5);

    public MemberDetail b();

    public boolean c();

    public void d(Context var1, String var2, Function0 var3, Function0 var4, Function0 var5, Function1 var6);

    public void e(Context var1, Function1 var2, Function1 var3);

    public int f();

    public void g(j var1);

    public void h(Context var1, f var2, Function0 var3, String var4, String var5, String var6, String var7);

    public int i();

    public void j(String var1, String var2, String var3, String var4);

    public boolean k();

    public void l(Context var1, Function1 var2, Function0 var3, Function1 var4);

    public String m();

    public void n();

    public Integer o();

    public void p(String var1);

    public Object q(PremiumV2CheckAccessRequestBean var1, Function1 var2, Continuation var3);

    public View r(Context var1, int var2, Function0 var3, Function0 var4, MemberSource var5, Function2 var6, String var7, String var8, String var9, String var10);

    public void s(PremiumConsumeRequestBean var1);

    public int t();

    public boolean u();

    public void v();

    public int w();

    public int x();
}

