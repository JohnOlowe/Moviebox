/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberRemindData;
import com.transsion.memberapi.MemberSceneType;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.MemberTaskItem;
import com.transsion.memberapi.OpType;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.i1;
import zm.a;
import zm.b;
import zm.c;
import zm.e;
import zm.k;

public interface IMemberApi {
    public void A(Function2 var1, Function0 var2);

    public boolean B();

    public void C(Function0 var1);

    public int D();

    public void E(e var1);

    public boolean F(MemberRemindData var1);

    public void G();

    public void a(Activity var1, MemberSource var2, b var3, boolean var4, String var5);

    public MemberDetail b();

    public boolean c();

    public i1 d();

    public Object e(MemberSceneType var1, Integer var2, Function1 var3, Continuation var4);

    public boolean f();

    public boolean g();

    public void h();

    public void i();

    public boolean j(Fragment var1);

    public void k(MemberDetail var1);

    public void l(MemberTaskItem var1, Function2 var2, Function1 var3);

    public void m(Function1 var1);

    public void n(OpType var1, Function1 var2);

    public void o(Integer var1, a var2);

    public void p();

    public void q();

    public Fragment r();

    public void s(c var1);

    public void t(e var1);

    public void u(c var1);

    public void v();

    public void w(Activity var1, MemberSource var2, MemberCheckResult var3, b var4);

    public void x(float var1);

    public void y(Activity var1, String var2, String var3, k var4);

    public void z(MemberSceneType var1, Integer var2, a var3);
}

