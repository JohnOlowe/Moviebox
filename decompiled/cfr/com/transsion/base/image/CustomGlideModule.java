/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.image;

import android.app.ActivityManager;
import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.Registry;
import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader$Factory;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.MemorySizeCalculator$Builder;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.module.AppGlideModule;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.google.net.cronet.okhttptransport.a;
import com.google.net.cronet.okhttptransport.h;
import fj.b;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import okhttp3.Call$Factory;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient$Builder;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetEngine$Builder;

public final class CustomGlideModule
extends AppGlideModule {
    private final RequestOptions a;
    private OkHttpClient b;

    public CustomGlideModule() {
        RequestOptions requestOptions;
        this.a = requestOptions = new RequestOptions();
    }

    private final Interceptor a() {
        Object object;
        try {
            object = Utils.a();
        }
        catch (Throwable throwable) {
            return null;
        }
        Object object2 = new CronetEngine$Builder((Context)object);
        boolean bl = true;
        Object object3 = ((CronetEngine$Builder)object2).enableQuic(bl);
        object = ((CronetEngine$Builder)object3).enableBrotli(bl);
        object3 = "pacdn.aoneroom.com";
        int n8 = 443;
        ((CronetEngine$Builder)object).addQuicHint((String)object3, n8, n8);
        object2 = ((CronetEngine$Builder)object2).build();
        object = "build(...)";
        Intrinsics.g(object2, (String)object);
        object2 = com.google.net.cronet.okhttptransport.a.i((CronetEngine)object2);
        object2 = ((h)object2).a();
        return (Interceptor)object2;
    }

    private final OkHttpClient b() {
        Object object = this.b;
        if (object != null) {
            return object;
        }
        object = new OkHttpClient$Builder();
        Object object2 = fj.a.a.a();
        Object object3 = new fj.a();
        object2 = ((OkHttpClient$Builder)object).sslSocketFactory((SSLSocketFactory)object2, (X509TrustManager)object3);
        object3 = new b();
        ((OkHttpClient$Builder)object2).hostnameVerifier((HostnameVerifier)object3);
        object2 = TimeUnit.SECONDS;
        object = ((OkHttpClient$Builder)object).connectTimeout(40, (TimeUnit)((Object)object2));
        long l8 = 20;
        object = ((OkHttpClient$Builder)object).writeTimeout(l8, (TimeUnit)((Object)object2)).readTimeout(l8, (TimeUnit)((Object)object2));
        object2 = this.a();
        if (object2 != null) {
            ((OkHttpClient$Builder)object).addInterceptor((Interceptor)object2);
        }
        this.b = object = ((OkHttpClient$Builder)object).build();
        return object;
    }

    public void applyOptions(Context object, GlideBuilder glideBuilder) {
        Intrinsics.h(object, "context");
        Intrinsics.h(glideBuilder, "builder");
        Object object2 = ((Context)object).getSystemService("activity");
        Intrinsics.f(object2, "null cannot be cast to non-null type android.app.ActivityManager");
        object2 = (ActivityManager)object2;
        Object object3 = new ActivityManager.MemoryInfo();
        ((ActivityManager)object2).getMemoryInfo((ActivityManager.MemoryInfo)object3);
        long l8 = object3.totalMem;
        float f9 = (float)l8 / 1.0737418E9f;
        float f10 = 4.0f;
        float f11 = f9 == f10 ? 0 : (f9 < f10 ? -1 : 1);
        if (f11 < 0) {
            object2 = this.a;
            object3 = DecodeFormat.PREFER_RGB_565;
            object2 = (RequestOptions)((BaseRequestOptions)object2).format((DecodeFormat)((Object)object3));
            glideBuilder.setDefaultRequestOptions((RequestOptions)object2);
        }
        object2 = new MemorySizeCalculator$Builder((Context)object);
        l8 = ((MemorySizeCalculator$Builder)object2).build().getBitmapPoolSize();
        object = new ek.a(l8);
        glideBuilder.setBitmapPool((BitmapPool)object);
    }

    public void registerComponents(Context clazz, Glide object, Registry registry) {
        Intrinsics.h(clazz, "context");
        Intrinsics.h(object, "glide");
        Intrinsics.h(registry, "registry");
        Object object2 = lg.a.a;
        int n8 = 4;
        String string2 = "CustomGlideModule";
        String string3 = "glide http replace okhttp client with cronet";
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        clazz = this.b();
        if (clazz != null) {
            object = new OkHttpUrlLoader$Factory((Call$Factory)((Object)clazz));
            clazz = GlideUrl.class;
            object2 = InputStream.class;
            registry.replace(clazz, (Class)object2, (ModelLoaderFactory)object);
        }
    }
}

