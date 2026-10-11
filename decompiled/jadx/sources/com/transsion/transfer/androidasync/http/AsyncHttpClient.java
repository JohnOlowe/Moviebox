package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import android.text.TextUtils;
import bv.a;
import bv.d;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.transsion.transfer.androidasync.AsyncSSLException;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.http.g;
import com.transsion.transfer.androidasync.p;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URL;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: source */
public class AsyncHttpClient {

    /* renamed from: f  reason: collision with root package name */
    private static AsyncHttpClient f67373f;

    /* renamed from: a  reason: collision with root package name */
    final List f67374a = new CopyOnWriteArrayList();

    /* renamed from: b  reason: collision with root package name */
    n f67375b;

    /* renamed from: c  reason: collision with root package name */
    t f67376c;

    /* renamed from: d  reason: collision with root package name */
    v f67377d;

    /* renamed from: e  reason: collision with root package name */
    AsyncServer f67378e;

    /* compiled from: source */
    class a implements bv.b {

        /* renamed from: a  reason: collision with root package name */
        boolean f67379a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ j f67380b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ h f67381c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ dv.a f67382d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ g.C0760g f67383e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f67384f;

        a(j jVar, h hVar, dv.a aVar, g.C0760g gVar, int i11) {
            this.f67380b = jVar;
            this.f67381c = hVar;
            this.f67382d = aVar;
            this.f67383e = gVar;
            this.f67384f = i11;
        }

        public void a(Exception exc, com.transsion.transfer.androidasync.j jVar) {
            if (!this.f67379a || jVar == null) {
                this.f67379a = true;
                this.f67380b.u("socket connected");
                if (!this.f67381c.isCancelled()) {
                    h hVar = this.f67381c;
                    if (hVar.f67413h != null) {
                        hVar.f67412g.cancel();
                    }
                    if (exc != null) {
                        AsyncHttpClient.this.H(this.f67381c, exc, (l) null, this.f67380b, this.f67382d);
                        return;
                    }
                    g.C0760g gVar = this.f67383e;
                    gVar.f67491f = jVar;
                    h hVar2 = this.f67381c;
                    hVar2.f67411f = jVar;
                    AsyncHttpClient.this.u(this.f67380b, this.f67384f, hVar2, this.f67382d, gVar);
                } else if (jVar != null) {
                    jVar.close();
                }
            } else {
                jVar.t(new d.a());
                jVar.s(new a.C0738a());
                jVar.close();
                throw new AssertionError("double connect callback");
            }
        }
    }

    /* compiled from: source */
    class b extends l {

        /* renamed from: q  reason: collision with root package name */
        final /* synthetic */ h f67386q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ j f67387r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ dv.a f67388s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ g.C0760g f67389t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ int f67390u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(j jVar, h hVar, j jVar2, dv.a aVar, g.C0760g gVar, int i11) {
            super(jVar);
            this.f67386q = hVar;
            this.f67387r = jVar2;
            this.f67388s = aVar;
            this.f67389t = gVar;
            this.f67390u = i11;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void W(j jVar, int i11, h hVar, dv.a aVar) {
            AsyncHttpClient.this.r(jVar, i11, hVar, aVar);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void X(j jVar, int i11, h hVar, dv.a aVar) {
            AsyncHttpClient.this.r(jVar, i11 + 1, hVar, aVar);
        }

        /* access modifiers changed from: protected */
        public void M(Exception exc) {
            if (exc != null) {
                this.f67387r.s("exception during response", exc);
            }
            if (!this.f67386q.isCancelled()) {
                if (exc instanceof AsyncSSLException) {
                    this.f67387r.s("SSL Exception", exc);
                    AsyncSSLException asyncSSLException = (AsyncSSLException) exc;
                    this.f67387r.v(asyncSSLException);
                    if (asyncSSLException.getIgnore()) {
                        return;
                    }
                }
                com.transsion.transfer.androidasync.j socket = socket();
                if (socket != null) {
                    super.M(exc);
                    if ((!socket.isOpen() || exc != null) && e() == null && exc != null) {
                        AsyncHttpClient.this.H(this.f67386q, exc, (l) null, this.f67387r, this.f67388s);
                    }
                    this.f67389t.f67497k = exc;
                    for (g b11 : AsyncHttpClient.this.f67374a) {
                        b11.b(this.f67389t);
                    }
                }
            }
        }

        public void N(p pVar) {
            this.f67389t.f67490j = pVar;
            for (g d11 : AsyncHttpClient.this.f67374a) {
                d11.d(this.f67389t);
            }
            super.N(this.f67389t.f67490j);
            for (g h11 : AsyncHttpClient.this.f67374a) {
                j h12 = h11.h(this.f67389t);
                if (h12 != null) {
                    j jVar = this.f67387r;
                    h12.f67509l = jVar.f67509l;
                    h12.f67508k = jVar.f67508k;
                    h12.f67507j = jVar.f67507j;
                    h12.f67505h = jVar.f67505h;
                    h12.f67506i = jVar.f67506i;
                    AsyncHttpClient.I(h12);
                    this.f67387r.t("Response intercepted by middleware");
                    h12.t("Request initiated by middleware intercept by middleware");
                    AsyncHttpClient.this.f67378e.D(new d(this, h12, this.f67390u, this.f67386q, this.f67388s));
                    t(new d.a());
                    return;
                }
            }
            Headers headers = this.f67514j;
            int b11 = b();
            if ((b11 == 301 || b11 == 302 || b11 == 307) && this.f67387r.g()) {
                String c11 = headers.c(HttpHeaders.LOCATION);
                try {
                    Uri parse = Uri.parse(c11);
                    if (parse.getScheme() == null) {
                        parse = Uri.parse(new URL(new URL(this.f67387r.p().toString()), c11).toString());
                    }
                    String str = "HEAD";
                    if (!this.f67387r.j().equals(str)) {
                        str = "GET";
                    }
                    j jVar2 = new j(parse, str);
                    j jVar3 = this.f67387r;
                    jVar2.f67509l = jVar3.f67509l;
                    jVar2.f67508k = jVar3.f67508k;
                    jVar2.f67507j = jVar3.f67507j;
                    jVar2.f67505h = jVar3.f67505h;
                    jVar2.f67506i = jVar3.f67506i;
                    AsyncHttpClient.I(jVar2);
                    AsyncHttpClient.o(this.f67387r, jVar2, "User-Agent");
                    AsyncHttpClient.o(this.f67387r, jVar2, "Range");
                    this.f67387r.t("Redirecting");
                    jVar2.t("Redirected");
                    AsyncHttpClient.this.f67378e.D(new e(this, jVar2, this.f67390u, this.f67386q, this.f67388s));
                    t(new d.a());
                } catch (Exception e11) {
                    AsyncHttpClient.this.H(this.f67386q, e11, this, this.f67387r, this.f67388s);
                }
            } else {
                j jVar4 = this.f67387r;
                jVar4.u("Final (post cache response) headers:\n" + toString());
                AsyncHttpClient.this.H(this.f67386q, (Exception) null, this, this.f67387r, this.f67388s);
            }
        }

        /* access modifiers changed from: protected */
        public void P() {
            super.P();
            if (!this.f67386q.isCancelled()) {
                h hVar = this.f67386q;
                if (hVar.f67413h != null) {
                    hVar.f67412g.cancel();
                }
                j jVar = this.f67387r;
                jVar.u("Received headers:\n" + toString());
                for (g g11 : AsyncHttpClient.this.f67374a) {
                    g11.g(this.f67389t);
                }
            }
        }

        /* access modifiers changed from: protected */
        public void R(Exception exc) {
            if (exc != null) {
                AsyncHttpClient.this.H(this.f67386q, exc, (l) null, this.f67387r, this.f67388s);
                return;
            }
            this.f67387r.u("request completed");
            if (!this.f67386q.isCancelled()) {
                h hVar = this.f67386q;
                if (hVar.f67413h != null && this.f67514j == null) {
                    hVar.f67412g.cancel();
                    h hVar2 = this.f67386q;
                    hVar2.f67412g = AsyncHttpClient.this.f67378e.E(hVar2.f67413h, AsyncHttpClient.y(this.f67387r));
                }
                for (g c11 : AsyncHttpClient.this.f67374a) {
                    c11.c(this.f67389t);
                }
            }
        }

        public com.transsion.transfer.androidasync.j z() {
            this.f67387r.r("Detaching socket");
            com.transsion.transfer.androidasync.j socket = socket();
            if (socket == null) {
                return null;
            }
            socket.o((bv.j) null);
            socket.p((bv.a) null);
            socket.s((bv.a) null);
            socket.t((bv.d) null);
            S((com.transsion.transfer.androidasync.j) null);
            return socket;
        }
    }

    /* compiled from: source */
    class c implements bv.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f67392a;

        c(l lVar) {
            this.f67392a = lVar;
        }

        public void g(Exception exc) {
            if (exc != null) {
                this.f67392a.M(exc);
            } else {
                this.f67392a.Q();
            }
        }
    }

    /* compiled from: source */
    class d implements bv.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f67394a;

        d(l lVar) {
            this.f67394a = lVar;
        }

        public void g(Exception exc) {
            if (exc != null) {
                this.f67394a.M(exc);
            } else {
                this.f67394a.P();
            }
        }
    }

    /* compiled from: source */
    class e extends w {

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ h f67396f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ OutputStream f67397g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ File f67398h;

        e(h hVar, OutputStream outputStream, File file) {
            this.f67396f = hVar;
            this.f67397g = outputStream;
            this.f67398h = file;
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:2:0x001b */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void cancelCleanup() {
            /*
                r2 = this;
                com.transsion.transfer.androidasync.http.AsyncHttpClient$h r0 = r2.f67396f     // Catch:{ Exception -> 0x001b }
                java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x001b }
                com.transsion.transfer.androidasync.http.k r0 = (com.transsion.transfer.androidasync.http.k) r0     // Catch:{ Exception -> 0x001b }
                bv.d$a r1 = new bv.d$a     // Catch:{ Exception -> 0x001b }
                r1.<init>()     // Catch:{ Exception -> 0x001b }
                r0.t(r1)     // Catch:{ Exception -> 0x001b }
                com.transsion.transfer.androidasync.http.AsyncHttpClient$h r0 = r2.f67396f     // Catch:{ Exception -> 0x001b }
                java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x001b }
                com.transsion.transfer.androidasync.http.k r0 = (com.transsion.transfer.androidasync.http.k) r0     // Catch:{ Exception -> 0x001b }
                r0.close()     // Catch:{ Exception -> 0x001b }
            L_0x001b:
                java.io.OutputStream r0 = r2.f67397g     // Catch:{ Exception -> 0x0020 }
                r0.close()     // Catch:{ Exception -> 0x0020 }
            L_0x0020:
                java.io.File r0 = r2.f67398h
                r0.delete()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.androidasync.http.AsyncHttpClient.e.cancelCleanup():void");
        }
    }

    /* compiled from: source */
    class f implements dv.a {

        /* renamed from: a  reason: collision with root package name */
        long f67400a = 0;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ OutputStream f67401b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ File f67402c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ g f67403d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ w f67404e;

        /* compiled from: source */
        class a extends com.transsion.transfer.androidasync.stream.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ k f67406b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ long f67407c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(OutputStream outputStream, k kVar, long j11) {
                super(outputStream);
                this.f67406b = kVar;
                this.f67407c = j11;
            }

            public void F(p pVar, ByteBufferList byteBufferList) {
                f.this.f67400a += (long) byteBufferList.C();
                super.F(pVar, byteBufferList);
                f fVar = f.this;
                AsyncHttpClient.this.C(fVar.f67403d, this.f67406b, fVar.f67400a, this.f67407c);
            }
        }

        /* compiled from: source */
        class b implements bv.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ k f67409a;

            b(k kVar) {
                this.f67409a = kVar;
            }

            public void g(Exception e11) {
                try {
                    f.this.f67401b.close();
                } catch (IOException e12) {
                    e11 = e12;
                }
                Exception exc = e11;
                if (exc != null) {
                    f.this.f67402c.delete();
                    f fVar = f.this;
                    AsyncHttpClient.this.E(fVar.f67403d, fVar.f67404e, this.f67409a, exc, (Object) null);
                    return;
                }
                f fVar2 = f.this;
                AsyncHttpClient.this.E(fVar2.f67403d, fVar2.f67404e, this.f67409a, (Exception) null, fVar2.f67402c);
            }
        }

        f(OutputStream outputStream, File file, g gVar, w wVar) {
            this.f67401b = outputStream;
            this.f67402c = file;
            this.f67403d = gVar;
            this.f67404e = wVar;
        }

        public void a(Exception exc, k kVar) {
            if (exc != null) {
                try {
                    this.f67401b.close();
                } catch (IOException unused) {
                }
                this.f67402c.delete();
                AsyncHttpClient.this.E(this.f67403d, this.f67404e, kVar, exc, (Object) null);
                return;
            }
            AsyncHttpClient.this.B(this.f67403d, kVar);
            kVar.t(new a(this.f67401b, kVar, HttpUtil.a(kVar.e())));
            kVar.s(new b(kVar));
        }
    }

    /* compiled from: source */
    public static abstract class g extends i {
    }

    /* compiled from: source */
    private class h extends w {

        /* renamed from: f  reason: collision with root package name */
        public com.transsion.transfer.androidasync.j f67411f;

        /* renamed from: g  reason: collision with root package name */
        public com.transsion.transfer.androidasync.future.a f67412g;

        /* renamed from: h  reason: collision with root package name */
        public Runnable f67413h;

        public boolean cancel() {
            if (!super.cancel()) {
                return false;
            }
            com.transsion.transfer.androidasync.j jVar = this.f67411f;
            if (jVar != null) {
                jVar.t(new d.a());
                this.f67411f.close();
            }
            com.transsion.transfer.androidasync.future.a aVar = this.f67412g;
            if (aVar == null) {
                return true;
            }
            aVar.cancel();
            return true;
        }

        private h() {
        }
    }

    /* compiled from: source */
    public static abstract class j extends i {
    }

    /* compiled from: source */
    public interface k {
        void a(Exception exc, b0 b0Var);
    }

    public AsyncHttpClient(AsyncServer asyncServer) {
        this.f67378e = asyncServer;
        t tVar = new t(this);
        this.f67376c = tVar;
        z(tVar);
        n nVar = new n(this);
        this.f67375b = nVar;
        z(nVar);
        v vVar = new v();
        this.f67377d = vVar;
        z(vVar);
        this.f67375b.A(new z());
    }

    /* access modifiers changed from: private */
    /* renamed from: A */
    public void E(dv.b bVar, w wVar, k kVar, Exception exc, Object obj) {
        final dv.b bVar2 = bVar;
        final w wVar2 = wVar;
        final k kVar2 = kVar;
        final Exception exc2 = exc;
        final Object obj2 = obj;
        this.f67378e.D(new Runnable() {
            public void run() {
                AsyncHttpClient.this.D(bVar2, wVar2, kVar2, exc2, obj2);
            }
        });
    }

    /* access modifiers changed from: private */
    public void B(dv.b bVar, k kVar) {
        if (bVar != null) {
            bVar.b(kVar);
        }
    }

    /* access modifiers changed from: private */
    public void C(dv.b bVar, k kVar, long j11, long j12) {
        if (bVar != null) {
            bVar.a(kVar, j11, j12);
        }
    }

    /* access modifiers changed from: private */
    public void D(dv.b bVar, w wVar, k kVar, Exception exc, Object obj) {
        boolean z10;
        if (exc != null) {
            z10 = wVar.G(exc);
        } else {
            z10 = wVar.J(obj);
        }
        if (z10 && bVar != null) {
            bVar.c(exc, kVar, obj);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(dv.b bVar, w wVar, fv.a aVar, Exception exc, k kVar) {
        if (exc != null) {
            E(bVar, wVar, kVar, exc, (Object) null);
            return;
        }
        B(bVar, kVar);
        com.transsion.transfer.androidasync.future.f a11 = aVar.a(kVar);
        a11.f(new b(this, bVar, wVar, kVar));
        wVar.setParent(a11);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void G(w wVar, k kVar, j jVar, Exception exc, k kVar2) {
        if (exc == null) {
            b0 F = f0.F(jVar.h(), kVar2);
            if (F == null) {
                exc = new WebSocketHandshakeException("Unable to complete websocket handshake");
                kVar2.close();
                if (!wVar.G(exc)) {
                    return;
                }
            } else if (!wVar.J(F)) {
                return;
            }
            if (kVar != null) {
                kVar.a(exc, F);
            }
        } else if (wVar.G(exc) && kVar != null) {
            kVar.a(exc, (b0) null);
        }
    }

    /* access modifiers changed from: private */
    public void H(h hVar, Exception exc, l lVar, j jVar, dv.a aVar) {
        boolean z10;
        hVar.f67412g.cancel();
        if (exc != null) {
            jVar.s("Connection error", exc);
            z10 = hVar.G(exc);
        } else {
            jVar.r("Connection successful");
            z10 = hVar.J(lVar);
        }
        if (z10) {
            aVar.a(exc, lVar);
        } else if (lVar != null) {
            lVar.t(new d.a());
            lVar.close();
        }
    }

    /* access modifiers changed from: private */
    public static void I(j jVar) {
        if (jVar.f67505h == null) {
            try {
                List<Proxy> select = ProxySelector.getDefault().select(URI.create(jVar.p().toString()));
                if (!select.isEmpty()) {
                    Proxy proxy = select.get(0);
                    if (proxy.type() == Proxy.Type.HTTP && (proxy.address() instanceof InetSocketAddress)) {
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) proxy.address();
                        jVar.d(inetSocketAddress.getHostString(), inetSocketAddress.getPort());
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* access modifiers changed from: private */
    public static void o(j jVar, j jVar2, String str) {
        String c11 = jVar.h().c(str);
        if (!TextUtils.isEmpty(c11)) {
            jVar2.h().f(str, c11);
        }
    }

    /* access modifiers changed from: private */
    public void r(j jVar, int i11, h hVar, dv.a aVar) {
        if (this.f67378e.t()) {
            s(jVar, i11, hVar, aVar);
            return;
        }
        final j jVar2 = jVar;
        final int i12 = i11;
        final h hVar2 = hVar;
        final dv.a aVar2 = aVar;
        this.f67378e.D(new Runnable() {
            public void run() {
                AsyncHttpClient.this.s(jVar2, i12, hVar2, aVar2);
            }
        });
    }

    /* access modifiers changed from: private */
    public void s(j jVar, int i11, h hVar, dv.a aVar) {
        j jVar2 = jVar;
        h hVar2 = hVar;
        if (i11 > 15) {
            H(hVar, new RedirectLimitExceededException("too many redirects"), (l) null, jVar, aVar);
            return;
        }
        jVar.p();
        g.C0760g gVar = new g.C0760g();
        jVar2.f67509l = System.currentTimeMillis();
        gVar.f67496b = jVar2;
        jVar.r("Executing request.");
        for (g a11 : this.f67374a) {
            a11.a(gVar);
        }
        if (jVar.o() > 0) {
            final g.C0760g gVar2 = gVar;
            final h hVar3 = hVar;
            final j jVar3 = jVar;
            final dv.a aVar2 = aVar;
            AnonymousClass2 r02 = new Runnable() {
                public void run() {
                    com.transsion.transfer.androidasync.future.a aVar = gVar2.f67488d;
                    if (aVar != null) {
                        aVar.cancel();
                        com.transsion.transfer.androidasync.j jVar = gVar2.f67491f;
                        if (jVar != null) {
                            jVar.close();
                        }
                    }
                    AsyncHttpClient.this.H(hVar3, new TimeoutException(), (l) null, jVar3, aVar2);
                }
            };
            hVar2.f67413h = r02;
            hVar2.f67412g = this.f67378e.E(r02, y(jVar));
        }
        gVar.f67487c = new a(jVar, hVar, aVar, gVar, i11);
        I(jVar);
        if (jVar.e() != null && jVar.h().c(HttpHeaders.CONTENT_TYPE) == null) {
            jVar.h().f(HttpHeaders.CONTENT_TYPE, jVar.e().j());
        }
        for (g e11 : this.f67374a) {
            com.transsion.transfer.androidasync.future.a e12 = e11.e(gVar);
            if (e12 != null) {
                gVar.f67488d = e12;
                hVar.setParent(e12);
                return;
            }
        }
        H(hVar, new IllegalArgumentException("invalid uri=" + jVar.p() + " middlewares=" + this.f67374a), (l) null, jVar, aVar);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:1:0x0028 A[LOOP:0: B:1:0x0028->B:4:0x0038, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u(com.transsion.transfer.androidasync.http.j r10, int r11, com.transsion.transfer.androidasync.http.AsyncHttpClient.h r12, dv.a r13, com.transsion.transfer.androidasync.http.g.C0760g r14) {
        /*
            r9 = this;
            com.transsion.transfer.androidasync.http.AsyncHttpClient$b r8 = new com.transsion.transfer.androidasync.http.AsyncHttpClient$b
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r12
            r4 = r10
            r5 = r13
            r6 = r14
            r7 = r11
            r0.<init>(r2, r3, r4, r5, r6, r7)
            com.transsion.transfer.androidasync.http.AsyncHttpClient$c r10 = new com.transsion.transfer.androidasync.http.AsyncHttpClient$c
            r10.<init>(r8)
            r14.f67493h = r10
            com.transsion.transfer.androidasync.http.AsyncHttpClient$d r10 = new com.transsion.transfer.androidasync.http.AsyncHttpClient$d
            r10.<init>(r8)
            r14.f67494i = r10
            r14.f67492g = r8
            com.transsion.transfer.androidasync.j r10 = r14.f67491f
            r8.S(r10)
            java.util.List r10 = r9.f67374a
            java.util.Iterator r10 = r10.iterator()
        L_0x0028:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x003a
            java.lang.Object r11 = r10.next()
            com.transsion.transfer.androidasync.http.g r11 = (com.transsion.transfer.androidasync.http.g) r11
            boolean r11 = r11.f(r14)
            if (r11 == 0) goto L_0x0028
        L_0x003a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.androidasync.http.AsyncHttpClient.u(com.transsion.transfer.androidasync.http.j, int, com.transsion.transfer.androidasync.http.AsyncHttpClient$h, dv.a, com.transsion.transfer.androidasync.http.g$g):void");
    }

    public static AsyncHttpClient w() {
        if (f67373f == null) {
            f67373f = new AsyncHttpClient(AsyncServer.r());
        }
        return f67373f;
    }

    /* access modifiers changed from: private */
    public static long y(j jVar) {
        return (long) jVar.o();
    }

    public com.transsion.transfer.androidasync.future.f J(j jVar, String str, k kVar) {
        return K(jVar, str != null ? new String[]{str} : null, kVar);
    }

    public com.transsion.transfer.androidasync.future.f K(j jVar, String[] strArr, k kVar) {
        f0.C(jVar, strArr);
        w wVar = new w();
        wVar.setParent(p(jVar, new c(wVar, kVar, jVar)));
        return wVar;
    }

    public com.transsion.transfer.androidasync.future.f L(String str, String str2, k kVar) {
        return J(new h(str.replace("ws://", "http://").replace("wss://", "https://")), str2, kVar);
    }

    public com.transsion.transfer.androidasync.future.f p(j jVar, dv.a aVar) {
        h hVar = new h();
        r(jVar, 0, hVar, aVar);
        return hVar;
    }

    public w q(j jVar, fv.a aVar, dv.b bVar) {
        h hVar = new h();
        w wVar = new w();
        r(jVar, 0, hVar, new a(this, bVar, wVar, aVar));
        wVar.setParent(hVar);
        return wVar;
    }

    public com.transsion.transfer.androidasync.future.f t(j jVar, String str, g gVar) {
        File file = new File(str);
        file.getParentFile().mkdirs();
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file), 8192);
            h hVar = new h();
            e eVar = new e(hVar, bufferedOutputStream, file);
            eVar.setParent(hVar);
            r(jVar, 0, hVar, new f(bufferedOutputStream, file, gVar, eVar));
            return eVar;
        } catch (FileNotFoundException e11) {
            w wVar = new w();
            wVar.G(e11);
            return wVar;
        }
    }

    public com.transsion.transfer.androidasync.future.f v(j jVar, j jVar2) {
        return q(jVar, new fv.f(), jVar2);
    }

    public AsyncServer x() {
        return this.f67378e;
    }

    public void z(g gVar) {
        this.f67374a.add(0, gVar);
    }

    /* compiled from: source */
    public static abstract class i implements dv.b {
        public void b(k kVar) {
        }

        public void a(k kVar, long j11, long j12) {
        }
    }
}
