package com.transsion.lib_web.zip.loader;

import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import okhttp3.Cache;
import okhttp3.OkHttpClient;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f55157a = new b();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f55158b = LazyKt.b(new a());

    private b() {
    }

    /* access modifiers changed from: private */
    public static final OkHttpClient b() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return builder.connectTimeout(30, timeUnit).writeTimeout(30, timeUnit).readTimeout(30, timeUnit).cache((Cache) null).build();
    }

    private final OkHttpClient c() {
        return (OkHttpClient) f55158b.getValue();
    }

    public final OkHttpClient d() {
        return c();
    }
}
