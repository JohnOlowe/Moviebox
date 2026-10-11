package com.transsion.base.image;

import android.app.ActivityManager;
import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.Registry;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.cache.MemorySizeCalculator;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.module.AppGlideModule;
import com.bumptech.glide.request.RequestOptions;
import com.google.net.cronet.okhttptransport.a;
import fj.b;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.chromium.net.CronetEngine;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/transsion/base/image/CustomGlideModule;", "Lcom/bumptech/glide/module/AppGlideModule;", "<init>", "()V", "Lokhttp3/OkHttpClient;", "b", "()Lokhttp3/OkHttpClient;", "Lokhttp3/Interceptor;", "a", "()Lokhttp3/Interceptor;", "Landroid/content/Context;", "context", "Lcom/bumptech/glide/Glide;", "glide", "Lcom/bumptech/glide/Registry;", "registry", "", "registerComponents", "(Landroid/content/Context;Lcom/bumptech/glide/Glide;Lcom/bumptech/glide/Registry;)V", "Lcom/bumptech/glide/GlideBuilder;", "builder", "applyOptions", "(Landroid/content/Context;Lcom/bumptech/glide/GlideBuilder;)V", "Lcom/bumptech/glide/request/RequestOptions;", "Lcom/bumptech/glide/request/RequestOptions;", "requestOptions", "Lokhttp3/OkHttpClient;", "okHttpClientForGlide", "image_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@GlideModule
/* compiled from: source */
public final class CustomGlideModule extends AppGlideModule {

    /* renamed from: a  reason: collision with root package name */
    private final RequestOptions f52278a = new RequestOptions();

    /* renamed from: b  reason: collision with root package name */
    private OkHttpClient f52279b;

    private final Interceptor a() {
        try {
            CronetEngine.Builder builder = new CronetEngine.Builder((Context) Utils.a());
            builder.enableQuic(true).enableBrotli(true).addQuicHint("pacdn.aoneroom.com", 443, 443);
            CronetEngine build = builder.build();
            Intrinsics.g(build, "build(...)");
            return (Interceptor) a.i(build).a();
        } catch (Throwable unused) {
            return null;
        }
    }

    private final OkHttpClient b() {
        OkHttpClient okHttpClient = this.f52279b;
        if (okHttpClient != null) {
            return okHttpClient;
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.sslSocketFactory(fj.a.f61279a.a(), new fj.a()).hostnameVerifier(new b());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder readTimeout = builder.connectTimeout(40, timeUnit).writeTimeout(20, timeUnit).readTimeout(20, timeUnit);
        Interceptor a11 = a();
        if (a11 != null) {
            readTimeout.addInterceptor(a11);
        }
        OkHttpClient build = readTimeout.build();
        this.f52279b = build;
        return build;
    }

    public void applyOptions(Context context, GlideBuilder glideBuilder) {
        Intrinsics.h(context, "context");
        Intrinsics.h(glideBuilder, "builder");
        Object systemService = context.getSystemService("activity");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        if (((float) memoryInfo.totalMem) / 1.0737418E9f < 4.0f) {
            glideBuilder.setDefaultRequestOptions((RequestOptions) this.f52278a.format(DecodeFormat.PREFER_RGB_565));
        }
        glideBuilder.setBitmapPool(new ek.a((long) new MemorySizeCalculator.Builder(context).build().getBitmapPoolSize()));
    }

    public void registerComponents(Context context, Glide glide, Registry registry) {
        Intrinsics.h(context, "context");
        Intrinsics.h(glide, "glide");
        Intrinsics.h(registry, "registry");
        a.C0299a.f(lg.a.f27369a, "CustomGlideModule", "glide http replace okhttp client with cronet", false, 4, (Object) null);
        OkHttpClient b11 = b();
        if (b11 != null) {
            registry.replace(GlideUrl.class, InputStream.class, new OkHttpUrlLoader.Factory(b11));
        }
    }
}
