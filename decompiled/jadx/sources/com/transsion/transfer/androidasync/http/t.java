package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import bv.d;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.future.f;
import com.transsion.transfer.androidasync.future.l;
import com.transsion.transfer.androidasync.future.n;
import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.http.g;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.util.ArrayDeque;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.Hashtable;
import java.util.Locale;

/* compiled from: source */
public class t extends a0 {

    /* renamed from: a  reason: collision with root package name */
    String f67630a;

    /* renamed from: b  reason: collision with root package name */
    int f67631b;

    /* renamed from: c  reason: collision with root package name */
    int f67632c;

    /* renamed from: d  reason: collision with root package name */
    protected AsyncHttpClient f67633d;

    /* renamed from: e  reason: collision with root package name */
    boolean f67634e;

    /* renamed from: f  reason: collision with root package name */
    String f67635f;

    /* renamed from: g  reason: collision with root package name */
    int f67636g;

    /* renamed from: h  reason: collision with root package name */
    Hashtable f67637h;

    /* renamed from: i  reason: collision with root package name */
    int f67638i;

    /* compiled from: source */
    class a implements bv.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayDeque f67639a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f67640b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f67641c;

        a(ArrayDeque arrayDeque, e eVar, String str) {
            this.f67639a = arrayDeque;
            this.f67640b = eVar;
            this.f67641c = str;
        }

        public void g(Exception exc) {
            synchronized (t.this) {
                this.f67639a.remove(this.f67640b);
                t.this.w(this.f67641c);
            }
        }
    }

    /* compiled from: source */
    class b implements bv.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f67643a;

        b(j jVar) {
            this.f67643a = jVar;
        }

        public void g(Exception exc) {
            this.f67643a.p((bv.a) null);
            this.f67643a.close();
        }
    }

    /* compiled from: source */
    class c extends d.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f67645a;

        c(j jVar) {
            this.f67645a = jVar;
        }

        public void F(p pVar, ByteBufferList byteBufferList) {
            super.F(pVar, byteBufferList);
            byteBufferList.B();
            this.f67645a.p((bv.a) null);
            this.f67645a.close();
        }
    }

    /* compiled from: source */
    static class d {

        /* renamed from: a  reason: collision with root package name */
        int f67647a;

        /* renamed from: b  reason: collision with root package name */
        ArrayDeque f67648b = new ArrayDeque();

        /* renamed from: c  reason: collision with root package name */
        ArrayDeque f67649c = new ArrayDeque();

        d() {
        }
    }

    /* compiled from: source */
    class e {

        /* renamed from: a  reason: collision with root package name */
        j f67650a;

        /* renamed from: b  reason: collision with root package name */
        long f67651b = System.currentTimeMillis();

        public e(j jVar) {
            this.f67650a = jVar;
        }
    }

    public t(AsyncHttpClient asyncHttpClient, String str, int i11) {
        this.f67632c = 300000;
        this.f67637h = new Hashtable();
        this.f67638i = Integer.MAX_VALUE;
        this.f67633d = asyncHttpClient;
        this.f67630a = str;
        this.f67631b = i11;
    }

    private d o(String str) {
        d dVar = (d) this.f67637h.get(str);
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d();
        this.f67637h.put(str, dVar2);
        return dVar2;
    }

    private void q(j jVar) {
        jVar.s(new b(jVar));
        jVar.o((bv.j) null);
        jVar.t(new c(jVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ f s(int i11, g.a aVar, InetAddress inetAddress) {
        w wVar = new w();
        String format = String.format(Locale.ENGLISH, "%s:%s", new Object[]{inetAddress, Integer.valueOf(i11)});
        j jVar = aVar.f67496b;
        jVar.u("attempting connection to " + format);
        this.f67633d.x().n(new InetSocketAddress(inetAddress, i11), new s(wVar));
        return wVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ f t(int i11, g.a aVar, InetAddress[] inetAddressArr) {
        return l.d(inetAddressArr, new r(this, i11, aVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(g.a aVar, Uri uri, int i11, Exception exc) {
        z(aVar, uri, i11, false, aVar.f67487c).a(exc, (j) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(g.a aVar, Uri uri, int i11, Exception exc, j jVar) {
        if (jVar != null) {
            if (exc == null) {
                z(aVar, uri, i11, false, aVar.f67487c).a((Exception) null, jVar);
                return;
            }
            aVar.f67496b.r("Recycling extra socket leftover from cancelled operation");
            q(jVar);
            y(jVar, aVar.f67496b);
        }
    }

    /* access modifiers changed from: private */
    public void w(String str) {
        d dVar = (d) this.f67637h.get(str);
        if (dVar != null) {
            while (!dVar.f67649c.isEmpty()) {
                e eVar = (e) dVar.f67649c.peekLast();
                j jVar = eVar.f67650a;
                if (eVar.f67651b + ((long) this.f67632c) > System.currentTimeMillis()) {
                    break;
                }
                dVar.f67649c.pop();
                jVar.p((bv.a) null);
                jVar.close();
            }
            if (dVar.f67647a == 0 && dVar.f67648b.isEmpty() && dVar.f67649c.isEmpty()) {
                this.f67637h.remove(str);
            }
        }
    }

    private void x(j jVar) {
        Uri p11 = jVar.p();
        String n11 = n(p11, p(p11), jVar.l(), jVar.m());
        synchronized (this) {
            try {
                d dVar = (d) this.f67637h.get(n11);
                if (dVar != null) {
                    dVar.f67647a--;
                    while (dVar.f67647a < this.f67638i && dVar.f67648b.size() > 0) {
                        g.a aVar = (g.a) dVar.f67648b.remove();
                        n nVar = (n) aVar.f67488d;
                        if (!nVar.isCancelled()) {
                            nVar.setParent(e(aVar));
                        }
                    }
                    w(n11);
                }
            } finally {
            }
        }
    }

    private void y(j jVar, j jVar2) {
        ArrayDeque arrayDeque;
        if (jVar != null) {
            Uri p11 = jVar2.p();
            String n11 = n(p11, p(p11), jVar2.l(), jVar2.m());
            e eVar = new e(jVar);
            synchronized (this) {
                arrayDeque = o(n11).f67649c;
                arrayDeque.push(eVar);
            }
            jVar.p(new a(arrayDeque, eVar, n11));
        }
    }

    public void b(g.C0760g gVar) {
        if (gVar.f67495a.a("socket-owner") == this) {
            try {
                q(gVar.f67491f);
                if (gVar.f67497k == null) {
                    if (gVar.f67491f.isOpen()) {
                        if (!r(gVar)) {
                            gVar.f67496b.u("closing out socket (not keep alive)");
                            gVar.f67491f.p((bv.a) null);
                            gVar.f67491f.close();
                        }
                        gVar.f67496b.r("Recycling keep-alive socket");
                        y(gVar.f67491f, gVar.f67496b);
                        x(gVar.f67496b);
                        return;
                    }
                }
                gVar.f67496b.u("closing out socket (exception)");
                gVar.f67491f.p((bv.a) null);
                gVar.f67491f.close();
            } finally {
                x(gVar.f67496b);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0091, code lost:
        if (r11.f67634e == false) goto L_0x00d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0095, code lost:
        if (r11.f67635f != null) goto L_0x00d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x009d, code lost:
        if (r12.f67496b.l() == null) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00a0, code lost:
        r12.f67496b.u("Resolving domain and connecting to all available addresses");
        r0 = new com.transsion.transfer.androidasync.future.w();
        r0.E(r11.f67633d.x().p(r3.getHost()).a(new com.transsion.transfer.androidasync.http.o(r11, r4, r12)).e(new com.transsion.transfer.androidasync.http.p(r11, r12, r3, r4))).f(new com.transsion.transfer.androidasync.http.q(r11, r12, r3, r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00d8, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00d9, code lost:
        r12.f67496b.r("Connecting socket");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00e6, code lost:
        if (r12.f67496b.l() != null) goto L_0x00f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00e8, code lost:
        r0 = r11.f67635f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00ea, code lost:
        if (r0 == null) goto L_0x00f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ec, code lost:
        r12.f67496b.d(r0, r11.f67636g);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00f9, code lost:
        if (r12.f67496b.l() == null) goto L_0x0109;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00fb, code lost:
        r0 = r12.f67496b.l();
        r7 = r12.f67496b.m();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0109, code lost:
        r0 = r3.getHost();
        r5 = false;
        r7 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0110, code lost:
        if (r5 == false) goto L_0x0130;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0112, code lost:
        r12.f67496b.u("Using proxy: " + r0 + ":" + r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0142, code lost:
        return r11.f67633d.x().m(r0, r7, z(r12, r3, r4, r5, r12.f67487c));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.transsion.transfer.androidasync.future.a e(com.transsion.transfer.androidasync.http.g.a r12) {
        /*
            r11 = this;
            com.transsion.transfer.androidasync.http.j r0 = r12.f67496b
            android.net.Uri r3 = r0.p()
            com.transsion.transfer.androidasync.http.j r0 = r12.f67496b
            android.net.Uri r0 = r0.p()
            int r4 = r11.p(r0)
            r0 = -1
            r1 = 0
            if (r4 != r0) goto L_0x0015
            return r1
        L_0x0015:
            com.transsion.transfer.androidasync.util.e r0 = r12.f67495a
            java.lang.String r2 = "socket-owner"
            r0.b(r2, r11)
            com.transsion.transfer.androidasync.http.j r0 = r12.f67496b
            java.lang.String r0 = r0.l()
            com.transsion.transfer.androidasync.http.j r2 = r12.f67496b
            int r2 = r2.m()
            java.lang.String r0 = r11.n(r3, r4, r0, r2)
            com.transsion.transfer.androidasync.http.t$d r0 = r11.o(r0)
            monitor-enter(r11)
            int r2 = r0.f67647a     // Catch:{ all -> 0x0043 }
            int r5 = r11.f67638i     // Catch:{ all -> 0x0043 }
            if (r2 < r5) goto L_0x0046
            com.transsion.transfer.androidasync.future.n r1 = new com.transsion.transfer.androidasync.future.n     // Catch:{ all -> 0x0043 }
            r1.<init>()     // Catch:{ all -> 0x0043 }
            com.transsion.transfer.androidasync.util.ArrayDeque r0 = r0.f67648b     // Catch:{ all -> 0x0043 }
            r0.add(r12)     // Catch:{ all -> 0x0043 }
            monitor-exit(r11)     // Catch:{ all -> 0x0043 }
            return r1
        L_0x0043:
            r12 = move-exception
            goto L_0x0143
        L_0x0046:
            r5 = 1
            int r2 = r2 + r5
            r0.f67647a = r2     // Catch:{ all -> 0x0043 }
        L_0x004a:
            com.transsion.transfer.androidasync.util.ArrayDeque r2 = r0.f67649c     // Catch:{ all -> 0x0043 }
            boolean r2 = r2.isEmpty()     // Catch:{ all -> 0x0043 }
            if (r2 != 0) goto L_0x008e
            com.transsion.transfer.androidasync.util.ArrayDeque r2 = r0.f67649c     // Catch:{ all -> 0x0043 }
            java.lang.Object r2 = r2.pop()     // Catch:{ all -> 0x0043 }
            com.transsion.transfer.androidasync.http.t$e r2 = (com.transsion.transfer.androidasync.http.t.e) r2     // Catch:{ all -> 0x0043 }
            com.transsion.transfer.androidasync.j r6 = r2.f67650a     // Catch:{ all -> 0x0043 }
            long r7 = r2.f67651b     // Catch:{ all -> 0x0043 }
            int r2 = r11.f67632c     // Catch:{ all -> 0x0043 }
            long r9 = (long) r2     // Catch:{ all -> 0x0043 }
            long r7 = r7 + r9
            long r9 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0043 }
            int r2 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r2 >= 0) goto L_0x0071
            r6.p(r1)     // Catch:{ all -> 0x0043 }
            r6.close()     // Catch:{ all -> 0x0043 }
            goto L_0x004a
        L_0x0071:
            boolean r2 = r6.isOpen()     // Catch:{ all -> 0x0043 }
            if (r2 != 0) goto L_0x0078
            goto L_0x004a
        L_0x0078:
            com.transsion.transfer.androidasync.http.j r0 = r12.f67496b     // Catch:{ all -> 0x0043 }
            java.lang.String r2 = "Reusing keep-alive socket"
            r0.r(r2)     // Catch:{ all -> 0x0043 }
            bv.b r12 = r12.f67487c     // Catch:{ all -> 0x0043 }
            r12.a(r1, r6)     // Catch:{ all -> 0x0043 }
            com.transsion.transfer.androidasync.future.n r12 = new com.transsion.transfer.androidasync.future.n     // Catch:{ all -> 0x0043 }
            r12.<init>()     // Catch:{ all -> 0x0043 }
            r12.setComplete()     // Catch:{ all -> 0x0043 }
            monitor-exit(r11)     // Catch:{ all -> 0x0043 }
            return r12
        L_0x008e:
            monitor-exit(r11)     // Catch:{ all -> 0x0043 }
            boolean r0 = r11.f67634e
            if (r0 == 0) goto L_0x00d9
            java.lang.String r0 = r11.f67635f
            if (r0 != 0) goto L_0x00d9
            com.transsion.transfer.androidasync.http.j r0 = r12.f67496b
            java.lang.String r0 = r0.l()
            if (r0 == 0) goto L_0x00a0
            goto L_0x00d9
        L_0x00a0:
            com.transsion.transfer.androidasync.http.j r0 = r12.f67496b
            java.lang.String r1 = "Resolving domain and connecting to all available addresses"
            r0.u(r1)
            com.transsion.transfer.androidasync.future.w r0 = new com.transsion.transfer.androidasync.future.w
            r0.<init>()
            com.transsion.transfer.androidasync.http.AsyncHttpClient r1 = r11.f67633d
            com.transsion.transfer.androidasync.AsyncServer r1 = r1.x()
            java.lang.String r2 = r3.getHost()
            com.transsion.transfer.androidasync.future.f r1 = r1.p(r2)
            com.transsion.transfer.androidasync.http.o r2 = new com.transsion.transfer.androidasync.http.o
            r2.<init>(r11, r4, r12)
            com.transsion.transfer.androidasync.future.f r1 = r1.a(r2)
            com.transsion.transfer.androidasync.http.p r2 = new com.transsion.transfer.androidasync.http.p
            r2.<init>(r11, r12, r3, r4)
            com.transsion.transfer.androidasync.future.f r1 = r1.e(r2)
            com.transsion.transfer.androidasync.future.f r1 = r0.E(r1)
            com.transsion.transfer.androidasync.http.q r2 = new com.transsion.transfer.androidasync.http.q
            r2.<init>(r11, r12, r3, r4)
            r1.f(r2)
            return r0
        L_0x00d9:
            com.transsion.transfer.androidasync.http.j r0 = r12.f67496b
            java.lang.String r1 = "Connecting socket"
            r0.r(r1)
            com.transsion.transfer.androidasync.http.j r0 = r12.f67496b
            java.lang.String r0 = r0.l()
            if (r0 != 0) goto L_0x00f3
            java.lang.String r0 = r11.f67635f
            if (r0 == 0) goto L_0x00f3
            com.transsion.transfer.androidasync.http.j r1 = r12.f67496b
            int r2 = r11.f67636g
            r1.d(r0, r2)
        L_0x00f3:
            com.transsion.transfer.androidasync.http.j r0 = r12.f67496b
            java.lang.String r0 = r0.l()
            if (r0 == 0) goto L_0x0109
            com.transsion.transfer.androidasync.http.j r0 = r12.f67496b
            java.lang.String r0 = r0.l()
            com.transsion.transfer.androidasync.http.j r1 = r12.f67496b
            int r1 = r1.m()
            r7 = r1
            goto L_0x0110
        L_0x0109:
            java.lang.String r0 = r3.getHost()
            r1 = 0
            r5 = r1
            r7 = r4
        L_0x0110:
            if (r5 == 0) goto L_0x0130
            com.transsion.transfer.androidasync.http.j r1 = r12.f67496b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r6 = "Using proxy: "
            r2.append(r6)
            r2.append(r0)
            java.lang.String r6 = ":"
            r2.append(r6)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            r1.u(r2)
        L_0x0130:
            com.transsion.transfer.androidasync.http.AsyncHttpClient r1 = r11.f67633d
            com.transsion.transfer.androidasync.AsyncServer r8 = r1.x()
            bv.b r6 = r12.f67487c
            r1 = r11
            r2 = r12
            bv.b r12 = r1.z(r2, r3, r4, r5, r6)
            com.transsion.transfer.androidasync.future.a r12 = r8.m(r0, r7, r12)
            return r12
        L_0x0143:
            monitor-exit(r11)     // Catch:{ all -> 0x0043 }
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.androidasync.http.t.e(com.transsion.transfer.androidasync.http.g$a):com.transsion.transfer.androidasync.future.a");
    }

    /* access modifiers changed from: package-private */
    public String n(Uri uri, int i11, String str, int i12) {
        String str2;
        if (str != null) {
            str2 = str + ":" + i12;
        } else {
            str2 = "";
        }
        if (str != null) {
            str2 = str + ":" + i12;
        }
        return uri.getScheme() + "//" + uri.getHost() + ":" + i11 + "?proxy=" + str2;
    }

    public int p(Uri uri) {
        if (uri.getScheme() == null || !uri.getScheme().equals(this.f67630a)) {
            return -1;
        }
        if (uri.getPort() == -1) {
            return this.f67631b;
        }
        return uri.getPort();
    }

    /* access modifiers changed from: protected */
    public boolean r(g.C0760g gVar) {
        if (!HttpUtil.e(gVar.f67492g.protocol(), gVar.f67492g.e()) || !HttpUtil.d(Protocol.HTTP_1_1, gVar.f67496b.h())) {
            return false;
        }
        return true;
    }

    public t(AsyncHttpClient asyncHttpClient) {
        this(asyncHttpClient, "http", 80);
    }

    /* access modifiers changed from: protected */
    public bv.b z(g.a aVar, Uri uri, int i11, boolean z10, bv.b bVar) {
        return bVar;
    }
}
