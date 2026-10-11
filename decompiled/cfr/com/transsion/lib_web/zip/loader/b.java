/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.zip.loader;

import com.transsion.lib_web.zip.loader.a;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient$Builder;

public final class b {
    public static final b a;
    private static final Lazy b;

    static {
        Object object = new b();
        a = object;
        object = new a();
        b = LazyKt.b((Function0)object);
    }

    private b() {
    }

    public static /* synthetic */ OkHttpClient a() {
        return com.transsion.lib_web.zip.loader.b.b();
    }

    private static final OkHttpClient b() {
        OkHttpClient$Builder okHttpClient$Builder = new OkHttpClient$Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long l8 = 30;
        return okHttpClient$Builder.connectTimeout(l8, timeUnit).writeTimeout(l8, timeUnit).readTimeout(l8, timeUnit).cache(null).build();
    }

    private final OkHttpClient c() {
        return (OkHttpClient)b.getValue();
    }

    public final OkHttpClient d() {
        return this.c();
    }
}

