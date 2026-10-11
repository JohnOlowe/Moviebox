package com.transsion.transfer.androidasync.http;

import bv.d;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.http.g;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.s;
import com.transsion.transfer.androidasync.t;
import java.nio.charset.Charset;

/* compiled from: source */
abstract class l extends t implements p, k, g.i {

    /* renamed from: g  reason: collision with root package name */
    private bv.a f67511g = new b();

    /* renamed from: h  reason: collision with root package name */
    private j f67512h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public j f67513i;

    /* renamed from: j  reason: collision with root package name */
    protected Headers f67514j;

    /* renamed from: k  reason: collision with root package name */
    boolean f67515k = false;

    /* renamed from: l  reason: collision with root package name */
    int f67516l;

    /* renamed from: m  reason: collision with root package name */
    String f67517m;

    /* renamed from: n  reason: collision with root package name */
    String f67518n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f67519o = true;

    /* renamed from: p  reason: collision with root package name */
    s f67520p;

    /* compiled from: source */
    class a implements bv.a {
        a() {
        }

        public void g(Exception exc) {
            l.this.R(exc);
        }
    }

    /* compiled from: source */
    class b implements bv.a {
        b() {
        }

        public void g(Exception exc) {
            if (l.this.e() == null) {
                l.this.M(new ConnectionClosedException("connection closed before headers received.", exc));
                return;
            }
            if (exc != null) {
                l lVar = l.this;
                if (!lVar.f67515k) {
                    lVar.M(new ConnectionClosedException("connection closed before response completed.", exc));
                    return;
                }
            }
            l.this.M(exc);
        }
    }

    /* compiled from: source */
    class c extends d.a {
        c() {
        }

        public void F(p pVar, ByteBufferList byteBufferList) {
            super.F(pVar, byteBufferList);
            l.this.f67513i.close();
        }
    }

    public l(j jVar) {
        this.f67512h = jVar;
    }

    private void T() {
        this.f67513i.t(new c());
    }

    public s H() {
        return this.f67520p;
    }

    /* access modifiers changed from: protected */
    public void M(Exception exc) {
        super.M(exc);
        T();
        this.f67513i.o((bv.j) null);
        this.f67513i.p((bv.a) null);
        this.f67513i.s((bv.a) null);
        this.f67515k = true;
    }

    /* access modifiers changed from: protected */
    public void Q() {
        cv.a e11 = this.f67512h.e();
        if (e11 != null) {
            e11.C(this.f67512h, this.f67520p, new a());
        } else {
            R((Exception) null);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void R(Exception exc);

    /* access modifiers changed from: package-private */
    public void S(j jVar) {
        this.f67513i = jVar;
        if (jVar != null) {
            jVar.s(this.f67511g);
        }
    }

    public AsyncServer a() {
        return this.f67513i.a();
    }

    public int b() {
        return this.f67516l;
    }

    public g.i c(int i11) {
        this.f67516l = i11;
        return this;
    }

    public void close() {
        super.close();
        T();
    }

    public Headers e() {
        return this.f67514j;
    }

    public g.i f(s sVar) {
        this.f67520p = sVar;
        return this;
    }

    public g.i k(String str) {
        this.f67517m = str;
        return this;
    }

    public g.i m(p pVar) {
        N(pVar);
        return this;
    }

    public String protocol() {
        return this.f67517m;
    }

    public j socket() {
        return this.f67513i;
    }

    public String toString() {
        Headers headers = this.f67514j;
        if (headers == null) {
            return super.toString();
        }
        return headers.g(this.f67517m + " " + this.f67516l + " " + this.f67518n);
    }

    public g.i u(String str) {
        this.f67518n = str;
        return this;
    }

    public String v() {
        String string;
        Multimap parseSemicolonDelimited = Multimap.parseSemicolonDelimited(e().c(HttpHeaders.CONTENT_TYPE));
        if (parseSemicolonDelimited == null || (string = parseSemicolonDelimited.getString("charset")) == null || !Charset.isSupported(string)) {
            return null;
        }
        return string;
    }

    public g.i y(Headers headers) {
        this.f67514j = headers;
        return this;
    }

    /* access modifiers changed from: protected */
    public void P() {
    }
}
