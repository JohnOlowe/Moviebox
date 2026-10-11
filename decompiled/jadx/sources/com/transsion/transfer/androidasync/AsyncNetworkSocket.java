package com.transsion.transfer.androidasync;

import android.util.Log;
import bv.d;
import bv.j;
import com.transsion.transfer.androidasync.util.a;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;

/* compiled from: source */
public class AsyncNetworkSocket implements j {

    /* renamed from: a  reason: collision with root package name */
    InetSocketAddress f67227a;

    /* renamed from: b  reason: collision with root package name */
    private o f67228b;

    /* renamed from: c  reason: collision with root package name */
    private SelectionKey f67229c;

    /* renamed from: d  reason: collision with root package name */
    private AsyncServer f67230d;

    /* renamed from: e  reason: collision with root package name */
    private ByteBufferList f67231e = new ByteBufferList();

    /* renamed from: f  reason: collision with root package name */
    a f67232f;

    /* renamed from: g  reason: collision with root package name */
    boolean f67233g;

    /* renamed from: h  reason: collision with root package name */
    j f67234h;

    /* renamed from: i  reason: collision with root package name */
    d f67235i;

    /* renamed from: j  reason: collision with root package name */
    bv.a f67236j;

    /* renamed from: k  reason: collision with root package name */
    boolean f67237k;

    /* renamed from: l  reason: collision with root package name */
    Exception f67238l;

    /* renamed from: m  reason: collision with root package name */
    private bv.a f67239m;

    /* renamed from: n  reason: collision with root package name */
    boolean f67240n = false;

    AsyncNetworkSocket() {
    }

    private void C() {
        if (this.f67231e.r()) {
            a0.a(this, this.f67231e);
        }
    }

    private void g() {
        this.f67229c.cancel();
        try {
            this.f67228b.close();
        } catch (IOException unused) {
        }
    }

    private void k(int i11) {
        if (!this.f67229c.isValid()) {
            throw new IOException(new CancelledKeyException());
        } else if (i11 > 0) {
            SelectionKey selectionKey = this.f67229c;
            selectionKey.interestOps(selectionKey.interestOps() | 4);
        } else {
            SelectionKey selectionKey2 = this.f67229c;
            selectionKey2.interestOps(selectionKey2.interestOps() & -5);
        }
    }

    public d I() {
        return this.f67235i;
    }

    public AsyncServer a() {
        return this.f67230d;
    }

    public void close() {
        g();
        r((Exception) null);
    }

    public void d() {
        this.f67228b.l();
    }

    /* access modifiers changed from: package-private */
    public void f(SocketChannel socketChannel, InetSocketAddress inetSocketAddress) {
        this.f67227a = inetSocketAddress;
        this.f67232f = new a();
        this.f67228b = new z(socketChannel);
    }

    public j i() {
        return this.f67234h;
    }

    public boolean isOpen() {
        if (!this.f67228b.h() || !this.f67229c.isValid()) {
            return false;
        }
        return true;
    }

    public boolean isPaused() {
        return this.f67240n;
    }

    /* access modifiers changed from: package-private */
    public o j() {
        return this.f67228b;
    }

    public void l(final ByteBufferList byteBufferList) {
        if (this.f67230d.o() != Thread.currentThread()) {
            this.f67230d.H(new Runnable() {
                public void run() {
                    AsyncNetworkSocket.this.l(byteBufferList);
                }
            });
        } else if (this.f67228b.h()) {
            try {
                int C = byteBufferList.C();
                ByteBuffer[] k11 = byteBufferList.k();
                this.f67228b.m(k11);
                byteBufferList.b(k11);
                k(byteBufferList.C());
                this.f67230d.C(C - byteBufferList.C());
            } catch (IOException e11) {
                g();
                w(e11);
                r(e11);
            }
        }
    }

    public void m() {
        if (!this.f67228b.d()) {
            SelectionKey selectionKey = this.f67229c;
            selectionKey.interestOps(selectionKey.interestOps() & -5);
        }
        j jVar = this.f67234h;
        if (jVar != null) {
            jVar.a();
        }
    }

    public void o(j jVar) {
        this.f67234h = jVar;
    }

    public void p(bv.a aVar) {
        this.f67236j = aVar;
    }

    public void pause() {
        if (this.f67230d.o() != Thread.currentThread()) {
            this.f67230d.H(new Runnable() {
                public void run() {
                    AsyncNetworkSocket.this.pause();
                }
            });
        } else if (!this.f67240n) {
            this.f67240n = true;
            try {
                SelectionKey selectionKey = this.f67229c;
                selectionKey.interestOps(selectionKey.interestOps() & -2);
            } catch (Exception unused) {
            }
        }
    }

    /* access modifiers changed from: package-private */
    public int q() {
        long j11;
        int i11;
        C();
        boolean z10 = false;
        if (this.f67240n) {
            return 0;
        }
        ByteBuffer a11 = this.f67232f.a();
        try {
            j11 = (long) this.f67228b.read(a11);
        } catch (Exception e11) {
            g();
            w(e11);
            r(e11);
            j11 = -1;
        }
        int i12 = (j11 > 0 ? 1 : (j11 == 0 ? 0 : -1));
        if (i12 < 0) {
            g();
            i11 = 0;
            z10 = true;
        } else {
            i11 = (int) (((long) 0) + j11);
        }
        if (i12 > 0) {
            this.f67232f.e(j11);
            a11.flip();
            this.f67231e.a(a11);
            a0.a(this, this.f67231e);
        } else {
            ByteBufferList.A(a11);
        }
        if (z10) {
            w((Exception) null);
            r((Exception) null);
        }
        return i11;
    }

    /* access modifiers changed from: protected */
    public void r(Exception exc) {
        if (!this.f67233g) {
            this.f67233g = true;
            bv.a aVar = this.f67236j;
            if (aVar != null) {
                aVar.g(exc);
                this.f67236j = null;
            }
        }
    }

    public void resume() {
        if (this.f67230d.o() != Thread.currentThread()) {
            this.f67230d.H(new Runnable() {
                public void run() {
                    AsyncNetworkSocket.this.resume();
                }
            });
        } else if (this.f67240n) {
            this.f67240n = false;
            try {
                SelectionKey selectionKey = this.f67229c;
                selectionKey.interestOps(selectionKey.interestOps() | 1);
            } catch (Exception unused) {
            }
            C();
            if (!isOpen()) {
                w(this.f67238l);
            }
        }
    }

    public void s(bv.a aVar) {
        this.f67239m = aVar;
    }

    public void t(d dVar) {
        this.f67235i = dVar;
    }

    /* access modifiers changed from: package-private */
    public void u(Exception exc) {
        if (!this.f67237k) {
            this.f67237k = true;
            bv.a aVar = this.f67239m;
            if (aVar != null) {
                aVar.g(exc);
            } else if (exc != null) {
                Log.e("NIO", "Unhandled exception", exc);
            }
        }
    }

    public String v() {
        return null;
    }

    /* access modifiers changed from: package-private */
    public void w(Exception exc) {
        if (this.f67231e.r()) {
            this.f67238l = exc;
        } else {
            u(exc);
        }
    }

    /* access modifiers changed from: package-private */
    public void y(AsyncServer asyncServer, SelectionKey selectionKey) {
        this.f67230d = asyncServer;
        this.f67229c = selectionKey;
    }
}
