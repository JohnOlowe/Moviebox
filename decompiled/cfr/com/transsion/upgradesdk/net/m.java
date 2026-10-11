/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.net;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okhttp3.OkHttpClient;
import retrofit2.k$a;
import retrofit2.k0$b;
import w10.a;
import zv.g;

public final class m
extends Lambda
implements Function0 {
    public static final m a;

    static {
        m m8;
        a = m8 = new m();
    }

    public m() {
        super(0);
    }

    public final Object invoke() {
        k0$b k0$b = new k0$b();
        Object object = (String)g.a.getValue();
        k0$b = k0$b.c((String)object);
        object = w10.a.f();
        k0$b = k0$b.b((k$a)object);
        object = g.c;
        return k0$b.g((OkHttpClient)object).e();
    }
}

