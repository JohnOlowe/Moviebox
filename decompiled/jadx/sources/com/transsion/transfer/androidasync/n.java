package com.transsion.transfer.androidasync;

import bv.a;
import bv.j;

/* compiled from: source */
public class n implements s {

    /* renamed from: a  reason: collision with root package name */
    s f67671a;

    /* renamed from: b  reason: collision with root package name */
    boolean f67672b;

    /* renamed from: c  reason: collision with root package name */
    final ByteBufferList f67673c = new ByteBufferList();

    /* renamed from: d  reason: collision with root package name */
    j f67674d;

    /* renamed from: e  reason: collision with root package name */
    int f67675e = Integer.MAX_VALUE;

    /* renamed from: f  reason: collision with root package name */
    boolean f67676f;

    public n(s sVar) {
        m(sVar);
    }

    /* access modifiers changed from: private */
    public void r() {
        boolean s11;
        j jVar;
        if (!this.f67672b) {
            synchronized (this.f67673c) {
                this.f67671a.l(this.f67673c);
                s11 = this.f67673c.s();
            }
            if (s11 && this.f67676f) {
                this.f67671a.d();
            }
            if (s11 && (jVar = this.f67674d) != null) {
                jVar.a();
            }
        }
    }

    public AsyncServer a() {
        return this.f67671a.a();
    }

    public void d() {
        if (a().o() != Thread.currentThread()) {
            a().D(new m(this));
            return;
        }
        synchronized (this.f67673c) {
            try {
                if (this.f67673c.r()) {
                    this.f67676f = true;
                } else {
                    this.f67671a.d();
                }
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            }
        }
    }

    public void g(boolean z10) {
        this.f67672b = z10;
        if (!z10) {
            r();
        }
    }

    public boolean h() {
        if (this.f67673c.r() || this.f67672b) {
            return true;
        }
        return false;
    }

    public j i() {
        return this.f67674d;
    }

    public int k() {
        return this.f67673c.C();
    }

    public void l(ByteBufferList byteBufferList) {
        if (a().o() != Thread.currentThread()) {
            synchronized (this.f67673c) {
                try {
                    if (this.f67673c.C() < this.f67675e) {
                        j(byteBufferList);
                        byteBufferList.f(this.f67673c);
                        a().D(new l(this));
                    }
                } catch (Throwable th2) {
                    while (true) {
                        throw th2;
                    }
                }
            }
        } else {
            j(byteBufferList);
            if (!h()) {
                this.f67671a.l(byteBufferList);
            }
            synchronized (this.f67673c) {
                byteBufferList.f(this.f67673c);
            }
        }
    }

    public void m(s sVar) {
        this.f67671a = sVar;
        sVar.o(new k(this));
    }

    public void o(j jVar) {
        this.f67674d = jVar;
    }

    public void p(a aVar) {
        this.f67671a.p(aVar);
    }

    public void q(int i11) {
        this.f67675e = i11;
    }

    /* access modifiers changed from: protected */
    public void j(ByteBufferList byteBufferList) {
    }
}
