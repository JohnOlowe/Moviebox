package com.transsion.transfer.androidasync;

import bv.d;
import bv.j;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.AbstractVerifier;
import org.apache.http.conn.ssl.StrictHostnameVerifier;

/* compiled from: source */
public class AsyncSSLSocketWrapper implements j, p, a {

    /* renamed from: v  reason: collision with root package name */
    static SSLContext f67241v;

    /* renamed from: w  reason: collision with root package name */
    static SSLContext f67242w;

    /* renamed from: x  reason: collision with root package name */
    static TrustManager[] f67243x;

    /* renamed from: y  reason: collision with root package name */
    static HostnameVerifier f67244y;

    /* renamed from: a  reason: collision with root package name */
    j f67245a;

    /* renamed from: b  reason: collision with root package name */
    n f67246b;

    /* renamed from: c  reason: collision with root package name */
    boolean f67247c;

    /* renamed from: d  reason: collision with root package name */
    SSLEngine f67248d;

    /* renamed from: e  reason: collision with root package name */
    boolean f67249e;

    /* renamed from: f  reason: collision with root package name */
    private int f67250f;

    /* renamed from: g  reason: collision with root package name */
    private String f67251g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f67252h;

    /* renamed from: i  reason: collision with root package name */
    HostnameVerifier f67253i;

    /* renamed from: j  reason: collision with root package name */
    g f67254j;

    /* renamed from: k  reason: collision with root package name */
    X509Certificate[] f67255k;

    /* renamed from: l  reason: collision with root package name */
    j f67256l;

    /* renamed from: m  reason: collision with root package name */
    bv.d f67257m;

    /* renamed from: n  reason: collision with root package name */
    TrustManager[] f67258n;

    /* renamed from: o  reason: collision with root package name */
    boolean f67259o;

    /* renamed from: p  reason: collision with root package name */
    boolean f67260p;

    /* renamed from: q  reason: collision with root package name */
    Exception f67261q;

    /* renamed from: r  reason: collision with root package name */
    final ByteBufferList f67262r = new ByteBufferList();

    /* renamed from: s  reason: collision with root package name */
    final bv.d f67263s;

    /* renamed from: t  reason: collision with root package name */
    ByteBufferList f67264t;

    /* renamed from: u  reason: collision with root package name */
    bv.a f67265u;

    /* compiled from: source */
    class c implements bv.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f67266a;

        c(g gVar) {
            this.f67266a = gVar;
        }

        public void g(Exception exc) {
            if (exc != null) {
                this.f67266a.a(exc, (a) null);
            } else {
                this.f67266a.a(new SSLException("socket closed during handshake"), (a) null);
            }
        }
    }

    /* compiled from: source */
    class d implements j {
        d() {
        }

        public void a() {
            j jVar = AsyncSSLSocketWrapper.this.f67256l;
            if (jVar != null) {
                jVar.a();
            }
        }
    }

    /* compiled from: source */
    class e implements bv.a {
        e() {
        }

        public void g(Exception exc) {
            bv.a aVar;
            AsyncSSLSocketWrapper asyncSSLSocketWrapper = AsyncSSLSocketWrapper.this;
            if (!asyncSSLSocketWrapper.f67260p) {
                asyncSSLSocketWrapper.f67260p = true;
                asyncSSLSocketWrapper.f67261q = exc;
                if (!asyncSSLSocketWrapper.f67262r.r() && (aVar = AsyncSSLSocketWrapper.this.f67265u) != null) {
                    aVar.g(exc);
                }
            }
        }
    }

    /* compiled from: source */
    class f implements bv.d {

        /* renamed from: a  reason: collision with root package name */
        final com.transsion.transfer.androidasync.util.a f67269a = new com.transsion.transfer.androidasync.util.a().d(8192);

        /* renamed from: b  reason: collision with root package name */
        final ByteBufferList f67270b = new ByteBufferList();

        f() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:40:0x002c A[LOOP:0: B:13:0x002c->B:40:0x002c, LOOP_END, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x00c3 A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void F(com.transsion.transfer.androidasync.p r8, com.transsion.transfer.androidasync.ByteBufferList r9) {
            /*
                r7 = this;
                com.transsion.transfer.androidasync.AsyncSSLSocketWrapper r8 = com.transsion.transfer.androidasync.AsyncSSLSocketWrapper.this
                boolean r0 = r8.f67247c
                if (r0 == 0) goto L_0x0007
                return
            L_0x0007:
                r0 = 1
                r1 = 0
                r8.f67247c = r0     // Catch:{ SSLException -> 0x0027 }
                com.transsion.transfer.androidasync.ByteBufferList r8 = r7.f67270b     // Catch:{ SSLException -> 0x0027 }
                r9.f(r8)     // Catch:{ SSLException -> 0x0027 }
                com.transsion.transfer.androidasync.ByteBufferList r8 = r7.f67270b     // Catch:{ SSLException -> 0x0027 }
                boolean r8 = r8.r()     // Catch:{ SSLException -> 0x0027 }
                if (r8 == 0) goto L_0x002a
                com.transsion.transfer.androidasync.ByteBufferList r8 = r7.f67270b     // Catch:{ SSLException -> 0x0027 }
                java.nio.ByteBuffer r8 = r8.j()     // Catch:{ SSLException -> 0x0027 }
                com.transsion.transfer.androidasync.ByteBufferList r9 = r7.f67270b     // Catch:{ SSLException -> 0x0027 }
                r9.a(r8)     // Catch:{ SSLException -> 0x0027 }
                goto L_0x002a
            L_0x0024:
                r8 = move-exception
                goto L_0x00d9
            L_0x0027:
                r8 = move-exception
                goto L_0x00d2
            L_0x002a:
                java.nio.ByteBuffer r8 = com.transsion.transfer.androidasync.ByteBufferList.f67304j     // Catch:{ SSLException -> 0x0027 }
            L_0x002c:
                int r9 = r8.remaining()     // Catch:{ SSLException -> 0x0027 }
                if (r9 != 0) goto L_0x0040
                com.transsion.transfer.androidasync.ByteBufferList r9 = r7.f67270b     // Catch:{ SSLException -> 0x0027 }
                int r9 = r9.E()     // Catch:{ SSLException -> 0x0027 }
                if (r9 <= 0) goto L_0x0040
                com.transsion.transfer.androidasync.ByteBufferList r8 = r7.f67270b     // Catch:{ SSLException -> 0x0027 }
                java.nio.ByteBuffer r8 = r8.D()     // Catch:{ SSLException -> 0x0027 }
            L_0x0040:
                int r9 = r8.remaining()     // Catch:{ SSLException -> 0x0027 }
                com.transsion.transfer.androidasync.AsyncSSLSocketWrapper r2 = com.transsion.transfer.androidasync.AsyncSSLSocketWrapper.this     // Catch:{ SSLException -> 0x0027 }
                com.transsion.transfer.androidasync.ByteBufferList r2 = r2.f67262r     // Catch:{ SSLException -> 0x0027 }
                int r2 = r2.C()     // Catch:{ SSLException -> 0x0027 }
                com.transsion.transfer.androidasync.util.a r3 = r7.f67269a     // Catch:{ SSLException -> 0x0027 }
                java.nio.ByteBuffer r3 = r3.a()     // Catch:{ SSLException -> 0x0027 }
                com.transsion.transfer.androidasync.AsyncSSLSocketWrapper r4 = com.transsion.transfer.androidasync.AsyncSSLSocketWrapper.this     // Catch:{ SSLException -> 0x0027 }
                javax.net.ssl.SSLEngine r4 = r4.f67248d     // Catch:{ SSLException -> 0x0027 }
                javax.net.ssl.SSLEngineResult r4 = r4.unwrap(r8, r3)     // Catch:{ SSLException -> 0x0027 }
                com.transsion.transfer.androidasync.AsyncSSLSocketWrapper r5 = com.transsion.transfer.androidasync.AsyncSSLSocketWrapper.this     // Catch:{ SSLException -> 0x0027 }
                com.transsion.transfer.androidasync.ByteBufferList r6 = r5.f67262r     // Catch:{ SSLException -> 0x0027 }
                r5.k(r6, r3)     // Catch:{ SSLException -> 0x0027 }
                com.transsion.transfer.androidasync.util.a r3 = r7.f67269a     // Catch:{ SSLException -> 0x0027 }
                com.transsion.transfer.androidasync.AsyncSSLSocketWrapper r5 = com.transsion.transfer.androidasync.AsyncSSLSocketWrapper.this     // Catch:{ SSLException -> 0x0027 }
                com.transsion.transfer.androidasync.ByteBufferList r5 = r5.f67262r     // Catch:{ SSLException -> 0x0027 }
                int r5 = r5.C()     // Catch:{ SSLException -> 0x0027 }
                int r5 = r5 - r2
                long r5 = (long) r5     // Catch:{ SSLException -> 0x0027 }
                r3.e(r5)     // Catch:{ SSLException -> 0x0027 }
                javax.net.ssl.SSLEngineResult$Status r3 = r4.getStatus()     // Catch:{ SSLException -> 0x0027 }
                javax.net.ssl.SSLEngineResult$Status r5 = javax.net.ssl.SSLEngineResult.Status.BUFFER_OVERFLOW     // Catch:{ SSLException -> 0x0027 }
                r6 = -1
                if (r3 != r5) goto L_0x0086
                com.transsion.transfer.androidasync.util.a r9 = r7.f67269a     // Catch:{ SSLException -> 0x0027 }
                int r3 = r9.c()     // Catch:{ SSLException -> 0x0027 }
                int r3 = r3 * 2
                r9.d(r3)     // Catch:{ SSLException -> 0x0027 }
            L_0x0084:
                r9 = r6
                goto L_0x00aa
            L_0x0086:
                javax.net.ssl.SSLEngineResult$Status r3 = r4.getStatus()     // Catch:{ SSLException -> 0x0027 }
                javax.net.ssl.SSLEngineResult$Status r5 = javax.net.ssl.SSLEngineResult.Status.BUFFER_UNDERFLOW     // Catch:{ SSLException -> 0x0027 }
                if (r3 != r5) goto L_0x00aa
                com.transsion.transfer.androidasync.ByteBufferList r9 = r7.f67270b     // Catch:{ SSLException -> 0x0027 }
                r9.c(r8)     // Catch:{ SSLException -> 0x0027 }
                com.transsion.transfer.androidasync.ByteBufferList r8 = r7.f67270b     // Catch:{ SSLException -> 0x0027 }
                int r8 = r8.E()     // Catch:{ SSLException -> 0x0027 }
                if (r8 > r0) goto L_0x009c
                goto L_0x00c8
            L_0x009c:
                com.transsion.transfer.androidasync.ByteBufferList r8 = r7.f67270b     // Catch:{ SSLException -> 0x0027 }
                java.nio.ByteBuffer r8 = r8.j()     // Catch:{ SSLException -> 0x0027 }
                com.transsion.transfer.androidasync.ByteBufferList r9 = r7.f67270b     // Catch:{ SSLException -> 0x0027 }
                r9.c(r8)     // Catch:{ SSLException -> 0x0027 }
                java.nio.ByteBuffer r8 = com.transsion.transfer.androidasync.ByteBufferList.f67304j     // Catch:{ SSLException -> 0x0027 }
                goto L_0x0084
            L_0x00aa:
                com.transsion.transfer.androidasync.AsyncSSLSocketWrapper r3 = com.transsion.transfer.androidasync.AsyncSSLSocketWrapper.this     // Catch:{ SSLException -> 0x0027 }
                javax.net.ssl.SSLEngineResult$HandshakeStatus r4 = r4.getHandshakeStatus()     // Catch:{ SSLException -> 0x0027 }
                r3.u(r4)     // Catch:{ SSLException -> 0x0027 }
                int r3 = r8.remaining()     // Catch:{ SSLException -> 0x0027 }
                if (r3 != r9) goto L_0x002c
                com.transsion.transfer.androidasync.AsyncSSLSocketWrapper r9 = com.transsion.transfer.androidasync.AsyncSSLSocketWrapper.this     // Catch:{ SSLException -> 0x0027 }
                com.transsion.transfer.androidasync.ByteBufferList r9 = r9.f67262r     // Catch:{ SSLException -> 0x0027 }
                int r9 = r9.C()     // Catch:{ SSLException -> 0x0027 }
                if (r2 != r9) goto L_0x002c
                com.transsion.transfer.androidasync.ByteBufferList r9 = r7.f67270b     // Catch:{ SSLException -> 0x0027 }
                r9.c(r8)     // Catch:{ SSLException -> 0x0027 }
            L_0x00c8:
                com.transsion.transfer.androidasync.AsyncSSLSocketWrapper r8 = com.transsion.transfer.androidasync.AsyncSSLSocketWrapper.this     // Catch:{ SSLException -> 0x0027 }
                r8.C()     // Catch:{ SSLException -> 0x0027 }
            L_0x00cd:
                com.transsion.transfer.androidasync.AsyncSSLSocketWrapper r8 = com.transsion.transfer.androidasync.AsyncSSLSocketWrapper.this
                r8.f67247c = r1
                goto L_0x00d8
            L_0x00d2:
                com.transsion.transfer.androidasync.AsyncSSLSocketWrapper r9 = com.transsion.transfer.androidasync.AsyncSSLSocketWrapper.this     // Catch:{ all -> 0x0024 }
                r9.F(r8)     // Catch:{ all -> 0x0024 }
                goto L_0x00cd
            L_0x00d8:
                return
            L_0x00d9:
                com.transsion.transfer.androidasync.AsyncSSLSocketWrapper r9 = com.transsion.transfer.androidasync.AsyncSSLSocketWrapper.this
                r9.f67247c = r1
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.androidasync.AsyncSSLSocketWrapper.f.F(com.transsion.transfer.androidasync.p, com.transsion.transfer.androidasync.ByteBufferList):void");
        }
    }

    /* compiled from: source */
    public interface g {
        void a(Exception exc, a aVar);
    }

    static {
        try {
            f67241v = SSLContext.getInstance("Default");
        } catch (Exception e11) {
            try {
                f67241v = SSLContext.getInstance("TLS");
                f67241v.init((KeyManager[]) null, new TrustManager[]{new a()}, (SecureRandom) null);
            } catch (Exception e12) {
                e11.printStackTrace();
                e12.printStackTrace();
            }
        }
        try {
            f67242w = SSLContext.getInstance("TLS");
            TrustManager[] trustManagerArr = {new b()};
            f67243x = trustManagerArr;
            f67242w.init((KeyManager[]) null, trustManagerArr, (SecureRandom) null);
            f67244y = new b();
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    private AsyncSSLSocketWrapper(j jVar, String str, int i11, SSLEngine sSLEngine, TrustManager[] trustManagerArr, HostnameVerifier hostnameVerifier, boolean z10) {
        f fVar = new f();
        this.f67263s = fVar;
        this.f67264t = new ByteBufferList();
        this.f67245a = jVar;
        this.f67253i = hostnameVerifier;
        this.f67259o = z10;
        this.f67258n = trustManagerArr;
        this.f67248d = sSLEngine;
        this.f67251g = str;
        this.f67250f = i11;
        sSLEngine.setUseClientMode(z10);
        n nVar = new n(jVar);
        this.f67246b = nVar;
        nVar.o(new d());
        this.f67245a.s(new e());
        this.f67245a.t(fVar);
    }

    /* access modifiers changed from: private */
    public void F(Exception exc) {
        g gVar = this.f67254j;
        if (gVar != null) {
            this.f67254j = null;
            this.f67245a.t(new d.a());
            this.f67245a.d();
            this.f67245a.p((bv.a) null);
            this.f67245a.close();
            gVar.a(exc, (a) null);
            return;
        }
        bv.a r11 = r();
        if (r11 != null) {
            r11.g(exc);
        }
    }

    public static SSLContext q() {
        return f67241v;
    }

    /* access modifiers changed from: private */
    public void u(SSLEngineResult.HandshakeStatus handshakeStatus) {
        if (handshakeStatus == SSLEngineResult.HandshakeStatus.NEED_TASK) {
            this.f67248d.getDelegatedTask().run();
        }
        if (handshakeStatus == SSLEngineResult.HandshakeStatus.NEED_WRAP) {
            l(this.f67264t);
        }
        if (handshakeStatus == SSLEngineResult.HandshakeStatus.NEED_UNWRAP) {
            this.f67263s.F(this, new ByteBufferList());
        }
        try {
            if (!this.f67249e) {
                if (this.f67248d.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
                    if (this.f67248d.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.FINISHED) {
                        return;
                    }
                }
                if (this.f67259o) {
                    boolean z10 = false;
                    try {
                        this.f67255k = (X509Certificate[]) this.f67248d.getSession().getPeerCertificates();
                        String str = this.f67251g;
                        if (str != null) {
                            HostnameVerifier hostnameVerifier = this.f67253i;
                            if (hostnameVerifier == null) {
                                new StrictHostnameVerifier().verify(this.f67251g, AbstractVerifier.getCNs(this.f67255k[0]), AbstractVerifier.getDNSSubjectAlts(this.f67255k[0]));
                            } else if (!hostnameVerifier.verify(str, this.f67248d.getSession())) {
                                throw new SSLException("hostname <" + this.f67251g + "> has been denied");
                            }
                        }
                        z10 = true;
                        e = null;
                    } catch (SSLException e11) {
                        e = e11;
                    }
                    this.f67249e = true;
                    if (!z10) {
                        AsyncSSLException asyncSSLException = new AsyncSSLException(e);
                        F(asyncSSLException);
                        if (!asyncSSLException.getIgnore()) {
                            throw asyncSSLException;
                        }
                    }
                } else {
                    this.f67249e = true;
                }
                this.f67254j.a((Exception) null, this);
                this.f67254j = null;
                this.f67245a.p((bv.a) null);
                a().D(new Runnable() {
                    public void run() {
                        j jVar = AsyncSSLSocketWrapper.this.f67256l;
                        if (jVar != null) {
                            jVar.a();
                        }
                    }
                });
                C();
            }
        } catch (Exception e12) {
            F(e12);
        }
    }

    public static void w(j jVar, String str, int i11, SSLEngine sSLEngine, TrustManager[] trustManagerArr, HostnameVerifier hostnameVerifier, boolean z10, g gVar) {
        g gVar2 = gVar;
        AsyncSSLSocketWrapper asyncSSLSocketWrapper = new AsyncSSLSocketWrapper(jVar, str, i11, sSLEngine, trustManagerArr, hostnameVerifier, z10);
        asyncSSLSocketWrapper.f67254j = gVar2;
        c cVar = new c(gVar2);
        j jVar2 = jVar;
        jVar.p(cVar);
        try {
            asyncSSLSocketWrapper.f67248d.beginHandshake();
            asyncSSLSocketWrapper.u(asyncSSLSocketWrapper.f67248d.getHandshakeStatus());
        } catch (SSLException e11) {
            asyncSSLSocketWrapper.F(e11);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean y(String str, SSLSession sSLSession) {
        return true;
    }

    public void C() {
        bv.a aVar;
        a0.a(this, this.f67262r);
        if (this.f67260p && !this.f67262r.r() && (aVar = this.f67265u) != null) {
            aVar.g(this.f67261q);
        }
    }

    public bv.d I() {
        return this.f67257m;
    }

    public AsyncServer a() {
        return this.f67245a.a();
    }

    public void close() {
        this.f67245a.close();
    }

    public void d() {
        this.f67245a.d();
    }

    public j i() {
        return this.f67256l;
    }

    public boolean isOpen() {
        return this.f67245a.isOpen();
    }

    public boolean isPaused() {
        return this.f67245a.isPaused();
    }

    /* access modifiers changed from: package-private */
    public void k(ByteBufferList byteBufferList, ByteBuffer byteBuffer) {
        byteBuffer.flip();
        if (byteBuffer.hasRemaining()) {
            byteBufferList.a(byteBuffer);
        } else {
            ByteBufferList.A(byteBuffer);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x008a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l(com.transsion.transfer.androidasync.ByteBufferList r7) {
        /*
            r6 = this;
            boolean r0 = r6.f67252h
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            com.transsion.transfer.androidasync.n r0 = r6.f67246b
            int r0 = r0.k()
            if (r0 <= 0) goto L_0x000e
            return
        L_0x000e:
            r0 = 1
            r6.f67252h = r0
            int r0 = r7.C()
            int r0 = r6.m(r0)
            java.nio.ByteBuffer r0 = com.transsion.transfer.androidasync.ByteBufferList.t(r0)
            r1 = 0
            r2 = r1
        L_0x001f:
            boolean r3 = r6.f67249e
            if (r3 == 0) goto L_0x002b
            int r3 = r7.C()
            if (r3 != 0) goto L_0x002b
            goto L_0x009c
        L_0x002b:
            int r3 = r7.C()
            java.nio.ByteBuffer[] r4 = r7.k()     // Catch:{ SSLException -> 0x0054 }
            javax.net.ssl.SSLEngine r5 = r6.f67248d     // Catch:{ SSLException -> 0x0054 }
            javax.net.ssl.SSLEngineResult r2 = r5.wrap(r4, r0)     // Catch:{ SSLException -> 0x0054 }
            r7.b(r4)     // Catch:{ SSLException -> 0x0054 }
            r0.flip()     // Catch:{ SSLException -> 0x0054 }
            com.transsion.transfer.androidasync.ByteBufferList r4 = r6.f67264t     // Catch:{ SSLException -> 0x0054 }
            r4.a(r0)     // Catch:{ SSLException -> 0x0054 }
            com.transsion.transfer.androidasync.ByteBufferList r4 = r6.f67264t     // Catch:{ SSLException -> 0x0054 }
            int r4 = r4.C()     // Catch:{ SSLException -> 0x0054 }
            if (r4 <= 0) goto L_0x0056
            com.transsion.transfer.androidasync.n r4 = r6.f67246b     // Catch:{ SSLException -> 0x0054 }
            com.transsion.transfer.androidasync.ByteBufferList r5 = r6.f67264t     // Catch:{ SSLException -> 0x0054 }
            r4.l(r5)     // Catch:{ SSLException -> 0x0054 }
            goto L_0x0056
        L_0x0054:
            r4 = move-exception
            goto L_0x0081
        L_0x0056:
            int r0 = r0.capacity()     // Catch:{ SSLException -> 0x0054 }
            javax.net.ssl.SSLEngineResult$Status r4 = r2.getStatus()     // Catch:{ SSLException -> 0x006a }
            javax.net.ssl.SSLEngineResult$Status r5 = javax.net.ssl.SSLEngineResult.Status.BUFFER_OVERFLOW     // Catch:{ SSLException -> 0x006a }
            if (r4 != r5) goto L_0x006d
            int r0 = r0 * 2
            java.nio.ByteBuffer r0 = com.transsion.transfer.androidasync.ByteBufferList.t(r0)     // Catch:{ SSLException -> 0x006a }
            r3 = -1
            goto L_0x0084
        L_0x006a:
            r4 = move-exception
            r0 = r1
            goto L_0x0081
        L_0x006d:
            int r0 = r7.C()     // Catch:{ SSLException -> 0x006a }
            int r0 = r6.m(r0)     // Catch:{ SSLException -> 0x006a }
            java.nio.ByteBuffer r0 = com.transsion.transfer.androidasync.ByteBufferList.t(r0)     // Catch:{ SSLException -> 0x006a }
            javax.net.ssl.SSLEngineResult$HandshakeStatus r4 = r2.getHandshakeStatus()     // Catch:{ SSLException -> 0x0054 }
            r6.u(r4)     // Catch:{ SSLException -> 0x0054 }
            goto L_0x0084
        L_0x0081:
            r6.F(r4)
        L_0x0084:
            int r4 = r7.C()
            if (r3 != r4) goto L_0x0094
            if (r2 == 0) goto L_0x009c
            javax.net.ssl.SSLEngineResult$HandshakeStatus r3 = r2.getHandshakeStatus()
            javax.net.ssl.SSLEngineResult$HandshakeStatus r4 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_WRAP
            if (r3 != r4) goto L_0x009c
        L_0x0094:
            com.transsion.transfer.androidasync.n r3 = r6.f67246b
            int r3 = r3.k()
            if (r3 == 0) goto L_0x001f
        L_0x009c:
            r7 = 0
            r6.f67252h = r7
            com.transsion.transfer.androidasync.ByteBufferList.A(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.androidasync.AsyncSSLSocketWrapper.l(com.transsion.transfer.androidasync.ByteBufferList):void");
    }

    /* access modifiers changed from: package-private */
    public int m(int i11) {
        int i12 = (i11 * 3) / 2;
        if (i12 == 0) {
            return 8192;
        }
        return i12;
    }

    public void o(j jVar) {
        this.f67256l = jVar;
    }

    public void p(bv.a aVar) {
        this.f67245a.p(aVar);
    }

    public void pause() {
        this.f67245a.pause();
    }

    public bv.a r() {
        return this.f67265u;
    }

    public void resume() {
        this.f67245a.resume();
        C();
    }

    public void s(bv.a aVar) {
        this.f67265u = aVar;
    }

    public void t(bv.d dVar) {
        this.f67257m = dVar;
    }

    public String v() {
        return null;
    }

    /* compiled from: source */
    class a implements X509TrustManager {
        a() {
        }

        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
            for (X509Certificate x509Certificate : x509CertificateArr) {
                if (!(x509Certificate == null || x509Certificate.getCriticalExtensionOIDs() == null)) {
                    x509Certificate.getCriticalExtensionOIDs().remove("2.5.29.15");
                }
            }
        }

        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }

        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }
    }

    /* compiled from: source */
    class b implements X509TrustManager {
        b() {
        }

        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }

        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }
    }
}
