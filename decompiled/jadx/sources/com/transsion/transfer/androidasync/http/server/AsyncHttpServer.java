package com.transsion.transfer.androidasync.http.server;

import android.util.Log;
import bv.a;
import bv.d;
import bv.f;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.HttpUtil;
import com.transsion.transfer.androidasync.http.Multimap;
import com.transsion.transfer.androidasync.http.b0;
import com.transsion.transfer.androidasync.http.server.n;
import com.transsion.transfer.androidasync.i;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.p;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.net.InetAddress;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;

/* compiled from: source */
public class AsyncHttpServer extends n {

    /* renamed from: h  reason: collision with root package name */
    private static Hashtable f67556h;

    /* renamed from: e  reason: collision with root package name */
    ArrayList f67557e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    f f67558f = new f() {
        public void g(Exception exc) {
            AsyncHttpServer.this.t(exc);
        }

        public void q(i iVar) {
            AsyncHttpServer.this.f67557e.add(iVar);
        }

        public void w(final j jVar) {
            new n.a() {
                final bv.i A = new a();

                /* renamed from: q  reason: collision with root package name */
                n.a f67561q = this;

                /* renamed from: r  reason: collision with root package name */
                q f67562r;

                /* renamed from: s  reason: collision with root package name */
                String f67563s;

                /* renamed from: t  reason: collision with root package name */
                String f67564t;

                /* renamed from: u  reason: collision with root package name */
                boolean f67565u;

                /* renamed from: v  reason: collision with root package name */
                boolean f67566v;

                /* renamed from: w  reason: collision with root package name */
                k f67567w;

                /* renamed from: x  reason: collision with root package name */
                boolean f67568x;

                /* renamed from: y  reason: collision with root package name */
                boolean f67569y;

                /* renamed from: z  reason: collision with root package name */
                final Runnable f67570z = new Runnable() {
                    public void run() {
                    }
                };

                /* renamed from: com.transsion.transfer.androidasync.http.server.AsyncHttpServer$1$1$a */
                /* compiled from: source */
                class a implements bv.i {
                    a() {
                    }
                }

                /* renamed from: com.transsion.transfer.androidasync.http.server.AsyncHttpServer$1$1$b */
                /* compiled from: source */
                class b implements bv.a {
                    b() {
                    }

                    public void g(Exception exc) {
                        AnonymousClass1.this.resume();
                        if (exc != null) {
                            AnonymousClass1.this.M(exc);
                            return;
                        }
                        AnonymousClass1 r22 = AnonymousClass1.this;
                        r22.f67568x = true;
                        r22.V();
                    }
                }

                /* renamed from: com.transsion.transfer.androidasync.http.server.AsyncHttpServer$1$1$c */
                /* compiled from: source */
                class c extends k {
                    c(j jVar, c cVar) {
                        super(jVar, cVar);
                    }

                    /* access modifiers changed from: protected */
                    public void C() {
                        AnonymousClass1.this.f67565u = true;
                        super.C();
                        this.f67599d.s((bv.a) null);
                        AsyncHttpServer.this.r(r(), AnonymousClass1.this.f67567w);
                        AnonymousClass1.this.b0();
                    }

                    /* access modifiers changed from: protected */
                    public void D(Exception exc) {
                        super.D(exc);
                        if (exc != null) {
                            jVar.t(new d.a());
                            jVar.s(new a.C0738a());
                            jVar.close();
                        }
                    }
                }

                /* renamed from: com.transsion.transfer.androidasync.http.server.AsyncHttpServer$1$1$d */
                /* compiled from: source */
                class d extends d.a {
                    d() {
                    }

                    public void F(p pVar, ByteBufferList byteBufferList) {
                        super.F(pVar, byteBufferList);
                        AnonymousClass1.this.f67577i.close();
                    }
                }

                /* access modifiers changed from: private */
                public void b0() {
                    if (this.f67566v && this.f67565u && !AsyncHttpServer.this.n(this.f67567w)) {
                        if (AsyncHttpServer.this.m(this.f67561q, this.f67567w)) {
                            AnonymousClass1.this.w(jVar);
                        } else {
                            jVar.close();
                        }
                    }
                }

                /* access modifiers changed from: protected */
                public cv.a U(Headers headers) {
                    String[] split = T().split(" ");
                    String str = split[1];
                    this.f67563s = str;
                    String decode = URLDecoder.decode(str.split("\\?")[0]);
                    this.f67564t = decode;
                    String str2 = split[0];
                    this.f67581m = str2;
                    n.d a11 = AsyncHttpServer.this.a(str2, decode);
                    if (a11 == null) {
                        return null;
                    }
                    this.f67615o = a11.f67623c;
                    this.f67562r = a11.f67624d;
                    return null;
                }

                /* access modifiers changed from: protected */
                public void V() {
                    Headers headers = getHeaders();
                    if (this.f67568x || !"100-continue".equals(headers.c("Expect"))) {
                        c cVar = new c(jVar, this);
                        this.f67567w = cVar;
                        boolean q11 = AsyncHttpServer.this.q(this, cVar);
                        this.f67569y = q11;
                        if (!q11) {
                            if (this.f67562r == null) {
                                this.f67567w.c(TTAdConstant.DEEPLINK_FALLBACK_CODE);
                                this.f67567w.d();
                            } else if (!D().K() || this.f67566v) {
                                c0();
                            }
                        }
                    } else {
                        pause();
                        a0.h(this.f67577i, "HTTP/1.1 100 Continue\r\n\r\n".getBytes(), new b());
                    }
                }

                /* access modifiers changed from: protected */
                public cv.a X(Headers headers) {
                    return AsyncHttpServer.this.s(headers);
                }

                /* access modifiers changed from: package-private */
                public void c0() {
                    AsyncHttpServer.this.p(this.f67562r, this, this.f67567w);
                }

                public void g(Exception exc) {
                    if (!AsyncHttpServer.this.n(this.f67567w)) {
                        this.f67566v = true;
                        super.g(exc);
                        this.f67577i.t(new d());
                        if (exc != null) {
                            this.f67577i.close();
                            return;
                        }
                        b0();
                        if (D().K() && !this.f67569y) {
                            c0();
                        }
                    }
                }

                public String getPath() {
                    return this.f67564t;
                }

                public Multimap h() {
                    String[] split = this.f67563s.split("\\?", 2);
                    if (split.length < 2) {
                        return new Multimap();
                    }
                    return Multimap.parseQuery(split[1]);
                }
            }.Y(jVar);
            jVar.resume();
        }
    };

    /* renamed from: g  reason: collision with root package name */
    bv.a f67559g;

    /* compiled from: source */
    public interface a {
        void a(b0 b0Var, b bVar);
    }

    static {
        Hashtable hashtable = new Hashtable();
        f67556h = hashtable;
        hashtable.put(200, "OK");
        f67556h.put(Integer.valueOf(Sdk$SDKError.Reason.AD_CONSUMED_VALUE), "Accepted");
        f67556h.put(Integer.valueOf(Sdk$SDKError.Reason.AD_ALREADY_FAILED_VALUE), "Partial Content");
        f67556h.put(101, "Switching Protocols");
        f67556h.put(Integer.valueOf(Sdk$SDKError.Reason.MRAID_ERROR_VALUE), "Moved Permanently");
        f67556h.put(Integer.valueOf(Sdk$SDKError.Reason.INVALID_IFA_STATUS_VALUE), "Found");
        f67556h.put(Integer.valueOf(Sdk$SDKError.Reason.AD_EXPIRED_VALUE), "Not Modified");
        f67556h.put(400, "Bad Request");
        f67556h.put(401, "Unauthorized");
        f67556h.put(Integer.valueOf(TTAdConstant.DEEPLINK_FALLBACK_CODE), "Not Found");
        f67556h.put(500, "Internal Server Error");
    }

    public static String l(int i11) {
        String str = (String) f67556h.get(Integer.valueOf(i11));
        if (str == null) {
            return "Unknown";
        }
        return str;
    }

    /* access modifiers changed from: private */
    public void t(Exception exc) {
        bv.a aVar = this.f67559g;
        if (aVar != null) {
            aVar.g(exc);
        }
    }

    /* access modifiers changed from: protected */
    public boolean m(b bVar, d dVar) {
        return HttpUtil.e(dVar.E(), bVar.getHeaders());
    }

    /* access modifiers changed from: protected */
    public boolean n(d dVar) {
        if (dVar.b() == 101) {
            return true;
        }
        return false;
    }

    public i o(AsyncServer asyncServer, int i11) {
        return asyncServer.y((InetAddress) null, i11, this.f67558f);
    }

    /* access modifiers changed from: protected */
    public void p(q qVar, b bVar, d dVar) {
        if (qVar != null) {
            try {
                qVar.b(bVar, dVar);
            } catch (Exception e11) {
                Log.e("AsyncHttpServer", "request callback raised uncaught exception. Catching versus crashing process", e11);
                dVar.c(500);
                dVar.d();
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean q(b bVar, d dVar) {
        return false;
    }

    /* access modifiers changed from: protected */
    public cv.a s(Headers headers) {
        return new s(headers.c(HttpHeaders.CONTENT_TYPE));
    }

    public void u() {
        ArrayList arrayList = this.f67557e;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((i) it.next()).stop();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void r(b bVar, d dVar) {
    }
}
