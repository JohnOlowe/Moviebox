package com.transsnet.downloader.core;

import ah.a;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.cons.PrefetchDnsUrls;
import com.transsion.mb.config.manager.ConfigBean;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import sm.f;

/* compiled from: source */
public final class b {

    /* renamed from: c  reason: collision with root package name */
    public static final a f70696c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final Lazy f70697d = LazyKt.b(new a());

    /* renamed from: a  reason: collision with root package name */
    private volatile OkHttpClient f70698a;

    /* renamed from: b  reason: collision with root package name */
    private List f70699b = CollectionsKt.q("vcdn.hakunaymatata.com", "v2cdn.hakunaymatata.com");

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a() {
            return (b) b.f70697d.getValue();
        }

        private a() {
        }
    }

    public b() {
        String str;
        PrefetchDnsUrls prefetchDnsUrls;
        ConfigBean c11 = f.f2508c.a().c("prefetch_dns_hosts", false);
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        if (str != null) {
            try {
                if (str.length() > 0 && (prefetchDnsUrls = (PrefetchDnsUrls) o.d(str, PrefetchDnsUrls.class)) != null && !prefetchDnsUrls.getHosts().isEmpty()) {
                    this.f70699b.clear();
                    this.f70699b.addAll(prefetchDnsUrls.getHosts());
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* access modifiers changed from: private */
    public static final b d() {
        return new b();
    }

    private final OkHttpClient e() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        SSLSocketFactory a11 = ah.a.a();
        Intrinsics.g(a11, "createSSLSocketFactory(...)");
        OkHttpClient.Builder hostnameVerifier = builder.sslSocketFactory(a11, new ah.a()).hostnameVerifier(new a.C0193a());
        TimeUnit timeUnit = TimeUnit.MINUTES;
        OkHttpClient.Builder readTimeout = hostnameVerifier.connectionPool(new ConnectionPool(16, 5, timeUnit)).connectTimeout(1, timeUnit).retryOnConnectionFailure(true).writeTimeout(1, timeUnit).readTimeout(1, timeUnit);
        List singletonList = Collections.singletonList(Protocol.HTTP_1_1);
        Intrinsics.g(singletonList, "singletonList(...)");
        return readTimeout.protocols(singletonList).build();
    }

    public final OkHttpClient c() {
        OkHttpClient okHttpClient = this.f70698a;
        if (okHttpClient == null) {
            synchronized (this) {
                okHttpClient = this.f70698a;
                if (okHttpClient == null) {
                    okHttpClient = e();
                    this.f70698a = okHttpClient;
                }
            }
        }
        return okHttpClient;
    }
}
