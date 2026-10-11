/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.blankj.utilcode.util.o;
import com.tn.lib.net.cons.PrefetchDnsUrls;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsnet.downloader.core.a;
import com.transsnet.downloader.core.b$a;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient$Builder;
import okhttp3.Protocol;
import sm.f;

public final class b {
    public static final b$a c;
    private static final Lazy d;
    private volatile OkHttpClient a;
    private List b;

    static {
        Object object = new b$a(null);
        c = object;
        object = new a();
        d = LazyKt.b((Function0)object);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public b() {
        int n8;
        Object object = CollectionsKt.q("vcdn.hakunaymatata.com", "v2cdn.hakunaymatata.com");
        this.b = object;
        object = f.c.a();
        Object object2 = "prefetch_dns_hosts";
        object = ((f)object).c((String)object2, false);
        if (object == null) return;
        object = ((ConfigBean)object).getValue();
        if (object == null) return;
        try {
            n8 = object.length();
            if (n8 <= 0) return;
            object2 = PrefetchDnsUrls.class;
        }
        catch (Throwable throwable) {
            return;
        }
        object = o.d((String)object, (Class)object2);
        object = (PrefetchDnsUrls)object;
        if (object == null) return;
        object2 = ((PrefetchDnsUrls)object).getHosts();
        object2 = (Collection)object2;
        n8 = object2.isEmpty() ? 1 : 0;
        if (n8 != 0) return;
        object2 = this.b;
        object2.clear();
        object2 = this.b;
        object = ((PrefetchDnsUrls)object).getHosts();
        object = (Collection)object;
        object2.addAll(object);
    }

    public static /* synthetic */ b a() {
        return com.transsnet.downloader.core.b.d();
    }

    public static final /* synthetic */ Lazy b() {
        return d;
    }

    private static final b d() {
        b b9 = new b();
        return b9;
    }

    private final OkHttpClient e() {
        OkHttpClient$Builder okHttpClient$Builder = new OkHttpClient$Builder();
        List<Protocol> list2 = ah.a.a();
        Intrinsics.g(list2, "createSSLSocketFactory(...)");
        Object object = new ah.a();
        okHttpClient$Builder = okHttpClient$Builder.sslSocketFactory((SSLSocketFactory)((Object)list2), (X509TrustManager)object);
        list2 = new List<Protocol>();
        okHttpClient$Builder = okHttpClient$Builder.hostnameVerifier((HostnameVerifier)((Object)list2));
        object = TimeUnit.MINUTES;
        list2 = new List<Protocol>(16, (long)5, (TimeUnit)((Object)object));
        okHttpClient$Builder = okHttpClient$Builder.connectionPool((ConnectionPool)((Object)list2));
        long l8 = 1L;
        okHttpClient$Builder = okHttpClient$Builder.connectTimeout(l8, (TimeUnit)((Object)object)).retryOnConnectionFailure(true).writeTimeout(l8, (TimeUnit)((Object)object)).readTimeout(l8, (TimeUnit)((Object)object));
        list2 = Collections.singletonList(Protocol.HTTP_1_1);
        Intrinsics.g(list2, "singletonList(...)");
        return okHttpClient$Builder.protocols(list2).build();
    }

    public final OkHttpClient c() {
        OkHttpClient okHttpClient;
        block8: {
            okHttpClient = this.a;
            if (okHttpClient == null) {
                synchronized (this) {
                    Throwable throwable2;
                    block7: {
                        block6: {
                            try {
                                okHttpClient = this.a;
                                if (okHttpClient != null) break block6;
                            }
                            catch (Throwable throwable2) {
                                break block7;
                            }
                            okHttpClient = this.e();
                            this.a = okHttpClient;
                        }
                        break block8;
                    }
                    throw throwable2;
                }
            }
        }
        return okHttpClient;
    }
}

