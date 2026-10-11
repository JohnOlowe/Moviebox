/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import com.transsnet.login.r;
import com.transsnet.login.s;
import com.transsnet.loginapi.ILoginApi;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import lg.a;
import lg.a$a;

public abstract class t {
    private static final Lazy a;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        s s8 = new s();
        a = LazyKt.a(lazyThreadSafetyMode, s8);
    }

    public static /* synthetic */ r a() {
        return t.c();
    }

    private static final ILoginApi b() {
        return (ILoginApi)a.getValue();
    }

    private static final r c() {
        r r8 = new r();
        return r8;
    }

    public static final ILoginApi d() {
        ILoginApi iLoginApi = t.b();
        a$a a$a = lg.a.a;
        int n8 = System.identityHashCode(iLoginApi);
        String string2 = Thread.currentThread().getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("provide instance=");
        stringBuilder.append(n8);
        stringBuilder.append(", thread=");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        a$a.c("LoginProvider", string3, true);
        return iLoginApi;
    }
}

