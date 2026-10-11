package com.transsion.transfer.androidasync.http.server;

import bv.a;
import bv.d;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.HttpUtil;
import com.transsion.transfer.androidasync.http.Protocol;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.t;
import com.transsion.transfer.androidasync.v;
import java.io.IOException;
import java.util.HashMap;

/* compiled from: source */
public abstract class c extends t implements b, bv.a {
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public String f67575g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public Headers f67576h = new Headers();

    /* renamed from: i  reason: collision with root package name */
    j f67577i;

    /* renamed from: j  reason: collision with root package name */
    private HashMap f67578j = new HashMap();
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public bv.a f67579k = new a();

    /* renamed from: l  reason: collision with root package name */
    v.a f67580l = new b();

    /* renamed from: m  reason: collision with root package name */
    String f67581m;

    /* renamed from: n  reason: collision with root package name */
    cv.a f67582n;

    /* compiled from: source */
    class a implements bv.a {
        a() {
        }

        public void g(Exception exc) {
            c.this.g(exc);
        }
    }

    /* compiled from: source */
    class b implements v.a {
        b() {
        }

        public void a(String str) {
            if (c.this.f67575g == null) {
                c.this.f67575g = str;
                if (!c.this.f67575g.contains("HTTP/")) {
                    c.this.W();
                    c.this.f67577i.t(new d.a());
                    c.this.M(new IOException("data/header received was not not http"));
                }
            } else if (!"\r".equals(str)) {
                c.this.f67576h.b(str);
            } else {
                c cVar = c.this;
                p c11 = HttpUtil.c(cVar.f67577i, Protocol.HTTP_1_1, cVar.f67576h, true);
                c cVar2 = c.this;
                cVar2.f67582n = cVar2.U(cVar2.f67576h);
                c cVar3 = c.this;
                if (cVar3.f67582n == null) {
                    cVar3.f67582n = HttpUtil.b(c11, cVar3.f67579k, c.this.f67576h);
                    c cVar4 = c.this;
                    if (cVar4.f67582n == null) {
                        cVar4.f67582n = cVar4.X(cVar4.f67576h);
                        c cVar5 = c.this;
                        if (cVar5.f67582n == null) {
                            cVar5.f67582n = new s(cVar5.f67576h.c(HttpHeaders.CONTENT_TYPE));
                        }
                    }
                }
                c cVar6 = c.this;
                cVar6.f67582n.r(c11, cVar6.f67579k);
                c.this.V();
            }
        }
    }

    public String B() {
        return this.f67581m;
    }

    public cv.a D() {
        return this.f67582n;
    }

    public d I() {
        return this.f67577i.I();
    }

    public String T() {
        return this.f67575g;
    }

    /* access modifiers changed from: protected */
    public cv.a U(Headers headers) {
        return null;
    }

    /* access modifiers changed from: protected */
    public abstract void V();

    /* access modifiers changed from: protected */
    public void W() {
        System.out.println("not http!");
    }

    /* access modifiers changed from: protected */
    public cv.a X(Headers headers) {
        return null;
    }

    /* access modifiers changed from: package-private */
    public void Y(j jVar) {
        this.f67577i = jVar;
        v vVar = new v();
        this.f67577i.t(vVar);
        vVar.a(this.f67580l);
        this.f67577i.s(new a.C0738a());
    }

    public void g(Exception exc) {
        M(exc);
    }

    public Headers getHeaders() {
        return this.f67576h;
    }

    public j getSocket() {
        return this.f67577i;
    }

    public boolean isPaused() {
        return this.f67577i.isPaused();
    }

    public void pause() {
        this.f67577i.pause();
    }

    public void resume() {
        this.f67577i.resume();
    }

    public void t(d dVar) {
        this.f67577i.t(dVar);
    }

    public String toString() {
        Headers headers = this.f67576h;
        if (headers == null) {
            return super.toString();
        }
        return headers.g(this.f67575g);
    }
}
