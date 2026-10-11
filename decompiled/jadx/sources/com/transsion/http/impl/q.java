package com.transsion.http.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import bm.c;
import cm.b;
import java.io.IOException;

/* compiled from: source */
public abstract class q implements r {

    /* renamed from: a  reason: collision with root package name */
    private Handler f55033a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f55034b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f55035c;

    /* renamed from: d  reason: collision with root package name */
    private Looper f55036d;

    /* compiled from: source */
    private static class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final q f55037a;

        a(q qVar, Looper looper) {
            super(looper);
            this.f55037a = qVar;
        }

        public void handleMessage(Message message) {
            this.f55037a.g(message);
        }
    }

    public q() {
        this((Looper) null);
    }

    public void a() {
        i(f(2, (Object) null));
    }

    public void b() {
        i(f(3, (Object) null));
    }

    public void c(int i11, byte[] bArr) {
        if (Thread.currentThread().isInterrupted()) {
            return;
        }
        if (i11 >= 300) {
            d(i11, bArr, new IOException());
        } else {
            v(i11, bArr);
        }
    }

    public void d(int i11, byte[] bArr, Throwable th2) {
        i(f(1, new Object[]{Integer.valueOf(i11), bArr, th2}));
    }

    public final void e() {
        i(f(6, (Object) null));
    }

    /* access modifiers changed from: protected */
    public Message f(int i11, Object obj) {
        return Message.obtain(this.f55033a, i11, obj);
    }

    /* access modifiers changed from: protected */
    public void g(Message message) {
        try {
            switch (message.what) {
                case 0:
                    Object[] objArr = (Object[]) message.obj;
                    if (objArr == null || objArr.length < 2) {
                        bm.a.f50361a.e("HttpCallbackImpl", "SUCCESS_MESSAGE didn't got enough params");
                        return;
                    } else {
                        s(((Integer) objArr[0]).intValue(), (byte[]) objArr[1]);
                        return;
                    }
                case 1:
                    Object[] objArr2 = (Object[]) message.obj;
                    if (objArr2 == null || objArr2.length < 3) {
                        bm.a.f50361a.e("HttpCallbackImpl", "FAILURE_MESSAGE didn't got enough params");
                        return;
                    } else {
                        m(((Integer) objArr2[0]).intValue(), (byte[]) objArr2[1], (Throwable) objArr2[2]);
                        return;
                    }
                case 2:
                    r();
                    return;
                case 3:
                    n();
                    return;
                case 4:
                    Object[] objArr3 = (Object[]) message.obj;
                    if (objArr3 == null || objArr3.length < 2) {
                        bm.a.f50361a.e("HttpCallbackImpl", "PROGRESS_MESSAGE didn't got enough params");
                        return;
                    } else {
                        p(((Long) objArr3[0]).longValue(), ((Long) objArr3[1]).longValue());
                        return;
                    }
                case 5:
                    Object[] objArr4 = (Object[]) message.obj;
                    if (objArr4 == null || objArr4.length != 1) {
                        bm.a.f50361a.e("HttpCallbackImpl", "RETRY_MESSAGE didn't get enough params");
                        return;
                    } else {
                        q(((Integer) objArr4[0]).intValue());
                        return;
                    }
                case 6:
                    l();
                    return;
                case 7:
                    o();
                    return;
                default:
                    return;
            }
        } catch (Throwable th2) {
            t(th2);
        }
        t(th2);
    }

    /* access modifiers changed from: protected */
    public void h(Runnable runnable) {
        Handler handler;
        if (runnable == null) {
            return;
        }
        if (k() || (handler = this.f55033a) == null) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    /* access modifiers changed from: protected */
    public void i(Message message) {
        boolean z10;
        if (k() || this.f55033a == null) {
            g(message);
        } else if (!Thread.currentThread().isInterrupted()) {
            if (this.f55033a != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            b.a(z10, "handler should not be null!");
            this.f55033a.sendMessage(message);
        }
    }

    public boolean j() {
        return this.f55035c;
    }

    public boolean k() {
        return this.f55034b;
    }

    public void l() {
        bm.a.f50361a.d("HttpCallbackImpl", "Request got cancelled");
    }

    public abstract void m(int i11, byte[] bArr, Throwable th2);

    public void o() {
        bm.a.f50361a.d("HttpCallbackImpl", "Request got onPaused");
    }

    public void p(long j11, long j12) {
        double d11;
        c cVar = bm.a.f50361a;
        Long valueOf = Long.valueOf(j11);
        Long valueOf2 = Long.valueOf(j12);
        if (j12 > 0) {
            d11 = ((((double) j11) * 1.0d) / ((double) j12)) * 100.0d;
        } else {
            d11 = -1.0d;
        }
        cVar.v("HttpCallbackImpl", String.format("Progress %d from %d (%2.0f%%)", new Object[]{valueOf, valueOf2, Double.valueOf(d11)}));
    }

    public void q(int i11) {
        bm.a.f50361a.d("HttpCallbackImpl", String.format("Request retry no. %d", new Object[]{Integer.valueOf(i11)}));
    }

    public abstract void s(int i11, byte[] bArr);

    public void t(Throwable th2) {
        bm.a.f50361a.e("HttpCallbackImpl", "User-space exception detected!", th2);
        throw new RuntimeException(th2);
    }

    public void u() {
        i(f(7, (Object) null));
    }

    public void v(int i11, byte[] bArr) {
        i(f(0, new Object[]{Integer.valueOf(i11), bArr}));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public q(Looper looper) {
        this(looper == null ? Looper.myLooper() : looper, false);
    }

    private q(Looper looper, boolean z10) {
        this.f55036d = null;
        boolean z11 = false;
        if (!z10) {
            b.a(looper != null ? true : z11, "use looper thread, must call Looper.prepare() first!");
            this.f55036d = looper;
            this.f55033a = new a(this, looper);
        } else {
            b.a(looper == null ? true : z11, "use pool thread, looper should be null!");
            this.f55036d = null;
            this.f55033a = null;
        }
        this.f55035c = z10;
    }

    public void n() {
    }

    public void r() {
    }
}
