package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import android.text.TextUtils;
import bv.d;
import com.transsion.transfer.androidasync.AsyncSSLSocketWrapper;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.http.g;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

/* compiled from: source */
public class n extends t {

    /* renamed from: j  reason: collision with root package name */
    protected SSLContext f67524j;

    /* renamed from: k  reason: collision with root package name */
    protected TrustManager[] f67525k;

    /* renamed from: l  reason: collision with root package name */
    protected HostnameVerifier f67526l;

    /* renamed from: m  reason: collision with root package name */
    protected List f67527m = new ArrayList();

    /* compiled from: source */
    class a implements AsyncSSLSocketWrapper.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ bv.b f67528a;

        a(bv.b bVar) {
            this.f67528a = bVar;
        }

        public void a(Exception exc, com.transsion.transfer.androidasync.a aVar) {
            this.f67528a.a(exc, aVar);
        }
    }

    /* compiled from: source */
    class b implements bv.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ bv.b f67530a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f67531b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ g.a f67532c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Uri f67533d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f67534e;

        /* compiled from: source */
        class a implements bv.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ j f67536a;

            /* renamed from: com.transsion.transfer.androidasync.http.n$b$a$a  reason: collision with other inner class name */
            /* compiled from: source */
            class C0761a implements v.a {

                /* renamed from: a  reason: collision with root package name */
                String f67538a;

                C0761a() {
                }

                public void a(String str) {
                    b.this.f67532c.f67496b.u(str);
                    if (this.f67538a == null) {
                        String trim = str.trim();
                        this.f67538a = trim;
                        if (!trim.matches("HTTP/1.\\d 2\\d\\d .*")) {
                            a.this.f67536a.t((d) null);
                            a.this.f67536a.s((bv.a) null);
                            bv.b bVar = b.this.f67530a;
                            bVar.a(new IOException("non 2xx status line: " + this.f67538a), a.this.f67536a);
                        }
                    } else if (TextUtils.isEmpty(str.trim())) {
                        a.this.f67536a.t((d) null);
                        a.this.f67536a.s((bv.a) null);
                        a aVar = a.this;
                        b bVar2 = b.this;
                        n.this.E(aVar.f67536a, bVar2.f67532c, bVar2.f67533d, bVar2.f67534e, bVar2.f67530a);
                    }
                }
            }

            /* renamed from: com.transsion.transfer.androidasync.http.n$b$a$b  reason: collision with other inner class name */
            /* compiled from: source */
            class C0762b implements bv.a {
                C0762b() {
                }

                public void g(Exception exc) {
                    if (!a.this.f67536a.isOpen() && exc == null) {
                        exc = new IOException("socket closed before proxy connect response");
                    }
                    a aVar = a.this;
                    b.this.f67530a.a(exc, aVar.f67536a);
                }
            }

            a(j jVar) {
                this.f67536a = jVar;
            }

            public void g(Exception exc) {
                if (exc != null) {
                    b.this.f67530a.a(exc, this.f67536a);
                    return;
                }
                v vVar = new v();
                vVar.a(new C0761a());
                this.f67536a.t(vVar);
                this.f67536a.s(new C0762b());
            }
        }

        b(bv.b bVar, boolean z10, g.a aVar, Uri uri, int i11) {
            this.f67530a = bVar;
            this.f67531b = z10;
            this.f67532c = aVar;
            this.f67533d = uri;
            this.f67534e = i11;
        }

        public void a(Exception exc, j jVar) {
            if (exc != null) {
                this.f67530a.a(exc, jVar);
            } else if (!this.f67531b) {
                n.this.E(jVar, this.f67532c, this.f67533d, this.f67534e, this.f67530a);
            } else {
                String format = String.format(Locale.ENGLISH, "CONNECT %s:%s HTTP/1.1\r\nHost: %s\r\n\r\n", new Object[]{this.f67533d.getHost(), Integer.valueOf(this.f67534e), this.f67533d.getHost()});
                j jVar2 = this.f67532c.f67496b;
                jVar2.u("Proxying: " + format);
                a0.h(jVar, format.getBytes(), new a(jVar));
            }
        }
    }

    public n(AsyncHttpClient asyncHttpClient) {
        super(asyncHttpClient, "https", 443);
    }

    public void A(m mVar) {
        this.f67527m.add(mVar);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:1:0x000b A[LOOP:0: B:1:0x000b->B:4:0x001b, LOOP_START, PHI: r2 
      PHI: (r2v1 javax.net.ssl.SSLEngine) = (r2v0 javax.net.ssl.SSLEngine), (r2v5 javax.net.ssl.SSLEngine) binds: [B:0:0x0000, B:4:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.net.ssl.SSLEngine B(com.transsion.transfer.androidasync.http.g.a r5, java.lang.String r6, int r7) {
        /*
            r4 = this;
            javax.net.ssl.SSLContext r0 = r4.D()
            java.util.List r1 = r4.f67527m
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
        L_0x000b:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x001d
            java.lang.Object r2 = r1.next()
            com.transsion.transfer.androidasync.http.m r2 = (com.transsion.transfer.androidasync.http.m) r2
            javax.net.ssl.SSLEngine r2 = r2.a(r0, r6, r7)
            if (r2 == 0) goto L_0x000b
        L_0x001d:
            java.util.List r0 = r4.f67527m
            java.util.Iterator r0 = r0.iterator()
        L_0x0023:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0033
            java.lang.Object r1 = r0.next()
            com.transsion.transfer.androidasync.http.m r1 = (com.transsion.transfer.androidasync.http.m) r1
            r1.b(r2, r5, r6, r7)
            goto L_0x0023
        L_0x0033:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.androidasync.http.n.B(com.transsion.transfer.androidasync.http.g$a, java.lang.String, int):javax.net.ssl.SSLEngine");
    }

    /* access modifiers changed from: protected */
    public AsyncSSLSocketWrapper.g C(g.a aVar, bv.b bVar) {
        return new a(bVar);
    }

    public SSLContext D() {
        SSLContext sSLContext = this.f67524j;
        if (sSLContext != null) {
            return sSLContext;
        }
        return AsyncSSLSocketWrapper.q();
    }

    /* access modifiers changed from: protected */
    public void E(j jVar, g.a aVar, Uri uri, int i11, bv.b bVar) {
        AsyncSSLSocketWrapper.w(jVar, uri.getHost(), i11, B(aVar, uri.getHost(), i11), this.f67525k, this.f67526l, true, C(aVar, bVar));
    }

    /* access modifiers changed from: protected */
    public bv.b z(g.a aVar, Uri uri, int i11, boolean z10, bv.b bVar) {
        return new b(bVar, z10, aVar, uri, i11);
    }
}
