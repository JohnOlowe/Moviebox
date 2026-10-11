package com.transsion.transfer.androidasync.future;

import com.transsion.transfer.androidasync.c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: source */
public class w extends n implements c {

    /* renamed from: a  reason: collision with root package name */
    private c f67365a;

    /* renamed from: b  reason: collision with root package name */
    private Exception f67366b;

    /* renamed from: c  reason: collision with root package name */
    private Object f67367c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f67368d;

    /* renamed from: e  reason: collision with root package name */
    private a f67369e;

    /* compiled from: source */
    protected interface a {
        void a(Exception exc, Object obj, b bVar);
    }

    /* compiled from: source */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        Exception f67370a;

        /* renamed from: b  reason: collision with root package name */
        Object f67371b;

        /* renamed from: c  reason: collision with root package name */
        a f67372c;

        b() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            while (true) {
                a aVar = this.f67372c;
                if (aVar != null) {
                    Exception exc = this.f67370a;
                    Object obj = this.f67371b;
                    this.f67372c = null;
                    this.f67370a = null;
                    this.f67371b = null;
                    aVar.a(exc, obj, this);
                } else {
                    return;
                }
            }
        }
    }

    public w() {
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ f A(y yVar, Object obj) {
        return new w(yVar.then(obj));
    }

    private f F(f fVar, b bVar) {
        setParent(fVar);
        w wVar = new w();
        if (fVar instanceof w) {
            ((w) fVar).D(bVar, new p(this, wVar));
        } else {
            fVar.f(new q(this, wVar));
        }
        return wVar;
    }

    private boolean I(Exception exc, Object obj, b bVar) {
        synchronized (this) {
            try {
                if (!super.setComplete()) {
                    return false;
                }
                this.f67367c = obj;
                this.f67366b = exc;
                B();
                a s11 = s();
                r(bVar, s11);
                return true;
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            }
        }
    }

    private boolean n(boolean z10) {
        a s11;
        if (!super.cancel()) {
            return false;
        }
        synchronized (this) {
            this.f67366b = new CancellationException();
            B();
            s11 = s();
            this.f67368d = z10;
        }
        r((b) null, s11);
        return true;
    }

    private Object q() {
        if (this.f67366b == null) {
            return this.f67367c;
        }
        throw new ExecutionException(this.f67366b);
    }

    private void r(b bVar, a aVar) {
        boolean z10;
        if (!this.f67368d && aVar != null) {
            if (bVar == null) {
                bVar = new b();
                z10 = true;
            } else {
                z10 = false;
            }
            bVar.f67372c = aVar;
            bVar.f67370a = this.f67366b;
            bVar.f67371b = this.f67367c;
            if (z10) {
                bVar.a();
            }
        }
    }

    private a s() {
        a aVar = this.f67369e;
        this.f67369e = null;
        return aVar;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void u(w wVar, e eVar, Exception exc, Object obj, b bVar) {
        if (exc == null) {
            wVar.I(exc, obj, bVar);
            return;
        }
        try {
            wVar.F(eVar.a(exc), bVar);
        } catch (Exception e11) {
            wVar.I(e11, (Object) null, bVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(w wVar, Exception exc, Object obj, b bVar) {
        CancellationException cancellationException;
        if (I(exc, obj, bVar)) {
            cancellationException = null;
        } else {
            cancellationException = new CancellationException();
        }
        wVar.I(cancellationException, obj, bVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(w wVar, Exception exc, Object obj) {
        CancellationException cancellationException = null;
        if (!I(exc, obj, (b) null)) {
            cancellationException = new CancellationException();
        }
        wVar.G(cancellationException);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void y(x xVar, w wVar, Exception e11, Object obj, b bVar) {
        if (e11 == null) {
            try {
                xVar.a(obj);
            } catch (Exception e12) {
                e11 = e12;
            }
        }
        wVar.I(e11, obj, bVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void z(w wVar, z zVar, Exception exc, Object obj, b bVar) {
        if (exc != null) {
            wVar.I(exc, (Object) null, bVar);
            return;
        }
        try {
            wVar.F(zVar.then(obj), bVar);
        } catch (Exception e11) {
            wVar.I(e11, (Object) null, bVar);
        }
    }

    /* access modifiers changed from: package-private */
    public void B() {
        c cVar = this.f67365a;
        if (cVar != null) {
            cVar.b();
            this.f67365a = null;
        }
    }

    /* renamed from: C */
    public w reset() {
        super.reset();
        this.f67367c = null;
        this.f67366b = null;
        this.f67365a = null;
        this.f67369e = null;
        this.f67368d = false;
        return this;
    }

    /* access modifiers changed from: package-private */
    public void D(b bVar, a aVar) {
        synchronized (this) {
            try {
                this.f67369e = aVar;
                if (isDone() || isCancelled()) {
                    a s11 = s();
                    r(bVar, s11);
                }
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            }
        }
    }

    public f E(f fVar) {
        return F(fVar, (b) null);
    }

    public boolean G(Exception exc) {
        return I(exc, (Object) null, (b) null);
    }

    public boolean H(Exception exc, Object obj) {
        return I(exc, obj, (b) null);
    }

    public boolean J(Object obj) {
        return I((Exception) null, obj, (b) null);
    }

    public f a(z zVar) {
        w wVar = new w();
        wVar.setParent(this);
        D((b) null, new s(wVar, zVar));
        return wVar;
    }

    public boolean cancel(boolean z10) {
        return cancel();
    }

    public f e(d dVar) {
        return p(new t(dVar));
    }

    public void f(g gVar) {
        if (gVar == null) {
            D((b) null, (a) null);
        } else {
            D((b) null, new o(gVar));
        }
    }

    public Object get() {
        synchronized (this) {
            if (!isCancelled()) {
                if (!isDone()) {
                    c o11 = o();
                    o11.a();
                    return q();
                }
            }
            Object q11 = q();
            return q11;
        }
    }

    public f h(y yVar) {
        return a(new r(yVar));
    }

    public f j(x xVar) {
        w wVar = new w();
        wVar.setParent(this);
        D((b) null, new v(xVar, wVar));
        return wVar;
    }

    /* access modifiers changed from: package-private */
    public c o() {
        if (this.f67365a == null) {
            this.f67365a = new c();
        }
        return this.f67365a;
    }

    public f p(e eVar) {
        w wVar = new w();
        wVar.setParent(this);
        D((b) null, new u(wVar, eVar));
        return wVar;
    }

    public boolean setComplete() {
        return J((Object) null);
    }

    public boolean setParent(a aVar) {
        return super.setParent(aVar);
    }

    public w(Object obj) {
        J(obj);
    }

    public boolean cancel() {
        return n(this.f67368d);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0017, code lost:
        if (r0.c(r2, r4) == false) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001d, code lost:
        return q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0023, code lost:
        throw new java.util.concurrent.TimeoutException();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object get(long r2, java.util.concurrent.TimeUnit r4) {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.isCancelled()     // Catch:{ all -> 0x0024 }
            if (r0 != 0) goto L_0x0026
            boolean r0 = r1.isDone()     // Catch:{ all -> 0x0024 }
            if (r0 == 0) goto L_0x000e
            goto L_0x0026
        L_0x000e:
            com.transsion.transfer.androidasync.c r0 = r1.o()     // Catch:{ all -> 0x0024 }
            monitor-exit(r1)     // Catch:{ all -> 0x0024 }
            boolean r2 = r0.c(r2, r4)
            if (r2 == 0) goto L_0x001e
            java.lang.Object r2 = r1.q()
            return r2
        L_0x001e:
            java.util.concurrent.TimeoutException r2 = new java.util.concurrent.TimeoutException
            r2.<init>()
            throw r2
        L_0x0024:
            r2 = move-exception
            goto L_0x002c
        L_0x0026:
            java.lang.Object r2 = r1.q()     // Catch:{ all -> 0x0024 }
            monitor-exit(r1)     // Catch:{ all -> 0x0024 }
            return r2
        L_0x002c:
            monitor-exit(r1)     // Catch:{ all -> 0x0024 }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.androidasync.future.w.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }
}
