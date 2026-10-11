/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercializationapi;

import androidx.fragment.app.FragmentActivity;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberSceneType;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import ok.b;

public interface ITaskCenterApi {
    public Object a(String var1, String var2, boolean var3, Continuation var4);

    public void b(FragmentActivity var1, Function1 var2);

    public void c(b var1);

    public void d(String var1, MemberCheckResult var2, b var3);

    public Object e(Continuation var1);

    public void f(Integer var1, String var2, b var3, MemberSceneType var4);
}

