/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import android.util.Log;
import bv.d;
import com.transsion.transfer.androidasync.AsyncNetworkSocket$1;
import com.transsion.transfer.androidasync.AsyncNetworkSocket$2;
import com.transsion.transfer.androidasync.AsyncNetworkSocket$3;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.o;
import com.transsion.transfer.androidasync.util.a;
import com.transsion.transfer.androidasync.z;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;

public class AsyncNetworkSocket
implements j {
    InetSocketAddress a;
    private o b;
    private SelectionKey c;
    private AsyncServer d;
    private ByteBufferList e;
    a f;
    boolean g;
    bv.j h;
    d i;
    bv.a j;
    boolean k;
    Exception l;
    private bv.a m;
    boolean n;

    AsyncNetworkSocket() {
        ByteBufferList byteBufferList;
        this.e = byteBufferList = new ByteBufferList();
        this.n = false;
    }

    private void C() {
        ByteBufferList byteBufferList = this.e;
        boolean bl = byteBufferList.r();
        if (bl) {
            byteBufferList = this.e;
            a0.a(this, byteBufferList);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void g() {
        Object object = this.c;
        ((SelectionKey)object).cancel();
        try {
            object = this.b;
        }
        catch (IOException iOException) {
            return;
        }
        ((o)object).close();
    }

    private void k(int n8) {
        Object object = this.c;
        boolean n9 = ((SelectionKey)object).isValid();
        if (n9) {
            if (n8 > 0) {
                SelectionKey iOException = this.c;
                int n10 = iOException.interestOps() | 4;
                iOException.interestOps(n10);
            } else {
                SelectionKey selectionKey = this.c;
                int n11 = selectionKey.interestOps() & 0xFFFFFFFB;
                selectionKey.interestOps(n11);
            }
            return;
        }
        object = new CancelledKeyException();
        IOException iOException = new IOException((Throwable)object);
        throw iOException;
    }

    public d I() {
        return this.i;
    }

    public AsyncServer a() {
        return this.d;
    }

    public void close() {
        this.g();
        this.r(null);
    }

    public void d() {
        this.b.l();
    }

    void f(SocketChannel socketChannel, InetSocketAddress object) {
        this.a = object;
        this.f = object = new a();
        this.b = object = new z(socketChannel);
    }

    public bv.j i() {
        return this.h;
    }

    public boolean isOpen() {
        Object object = this.b;
        boolean bl = ((o)object).h();
        if (bl && (bl = ((SelectionKey)(object = this.c)).isValid())) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public boolean isPaused() {
        return this.n;
    }

    o j() {
        return this.b;
    }

    public void l(ByteBufferList byteBufferList) {
        Object object;
        Object object2 = this.d.o();
        if (object2 != (object = Thread.currentThread())) {
            object2 = this.d;
            object = new AsyncNetworkSocket$1(this, byteBufferList);
            ((AsyncServer)object2).H((Runnable)object);
            return;
        }
        object2 = this.b;
        boolean n8 = ((o)object2).h();
        if (!n8) {
            return;
        }
        int n9 = byteBufferList.C();
        object = byteBufferList.k();
        o o8 = this.b;
        o8.m((ByteBuffer[])object);
        byteBufferList.b((ByteBuffer[])object);
        int n10 = byteBufferList.C();
        this.k(n10);
        object = this.d;
        int n11 = byteBufferList.C();
        int n12 = n9 - n11;
        try {
            ((AsyncServer)object).C(n12);
        }
        catch (IOException iOException) {
            this.g();
            this.w(iOException);
            this.r(iOException);
        }
    }

    public void m() {
        Object object = this.b;
        boolean bl = ((o)object).d();
        if (!bl) {
            object = this.c;
            int n8 = ((SelectionKey)object).interestOps() & 0xFFFFFFFB;
            ((SelectionKey)object).interestOps(n8);
        }
        if ((object = this.h) != null) {
            object.a();
        }
    }

    public void o(bv.j j8) {
        this.h = j8;
    }

    public void p(bv.a a9) {
        this.j = a9;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void pause() {
        Thread thread;
        Object object = this.d.o();
        if (object != (thread = Thread.currentThread())) {
            object = this.d;
            AsyncNetworkSocket$2 asyncNetworkSocket$2 = new AsyncNetworkSocket$2(this);
            ((AsyncServer)object).H(asyncNetworkSocket$2);
            return;
        }
        boolean bl = this.n;
        if (bl) {
            return;
        }
        this.n = bl = true;
        try {
            object = this.c;
        }
        catch (Exception exception) {
            return;
        }
        int n8 = ((SelectionKey)object).interestOps() & 0xFFFFFFFE;
        ((SelectionKey)object).interestOps(n8);
    }

    int q() {
        int n8;
        long l8;
        int n9;
        this.C();
        boolean bl = this.n;
        boolean bl2 = false;
        if (bl) {
            return 0;
        }
        Object object = this.f.a();
        Object object2 = this.b;
        try {
            n9 = object2.read((ByteBuffer)object);
        }
        catch (Exception exception) {
            this.g();
            this.w(exception);
            this.r(exception);
            l8 = -1;
        }
        l8 = n9;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 < 0) {
            this.g();
            boolean bl3 = true;
            n8 = 0;
            bl2 = bl3;
        } else {
            long l11 = (long)0 + l8;
            n8 = (int)l11;
        }
        if (l10 > 0) {
            a a9 = this.f;
            a9.e(l8);
            ((ByteBuffer)object).flip();
            object2 = this.e;
            ((ByteBufferList)object2).a((ByteBuffer)object);
            object = this.e;
            a0.a(this, (ByteBufferList)object);
        } else {
            ByteBufferList.A((ByteBuffer)object);
        }
        if (bl2) {
            bl = false;
            object = null;
            this.w(null);
            this.r(null);
        }
        return n8;
    }

    protected void r(Exception exception) {
        boolean bl = this.g;
        if (bl) {
            return;
        }
        this.g = bl = true;
        bv.a a9 = this.j;
        if (a9 != null) {
            a9.g(exception);
            exception = null;
            this.j = null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void resume() {
        Thread thread;
        Object object = this.d.o();
        if (object != (thread = Thread.currentThread())) {
            object = this.d;
            AsyncNetworkSocket$3 asyncNetworkSocket$3 = new AsyncNetworkSocket$3(this);
            ((AsyncServer)object).H(asyncNetworkSocket$3);
            return;
        }
        boolean bl = this.n;
        if (!bl) {
            return;
        }
        bl = false;
        object = null;
        this.n = false;
        try {
            object = this.c;
            int n8 = ((SelectionKey)object).interestOps() | 1;
            ((SelectionKey)object).interestOps(n8);
        }
        catch (Exception exception) {}
        this.C();
        bl = this.isOpen();
        if (!bl) {
            object = this.l;
            this.w((Exception)object);
        }
    }

    public void s(bv.a a9) {
        this.m = a9;
    }

    public void t(d d9) {
        this.i = d9;
    }

    void u(Exception exception) {
        boolean bl = this.k;
        if (bl) {
            return;
        }
        this.k = bl = true;
        Object object = this.m;
        if (object != null) {
            object.g(exception);
        } else if (exception != null) {
            object = "NIO";
            String string2 = "Unhandled exception";
            Log.e((String)object, string2, exception);
        }
    }

    public String v() {
        return null;
    }

    void w(Exception exception) {
        ByteBufferList byteBufferList = this.e;
        boolean bl = byteBufferList.r();
        if (bl) {
            this.l = exception;
            return;
        }
        this.u(exception);
    }

    void y(AsyncServer asyncServer, SelectionKey selectionKey) {
        this.d = asyncServer;
        this.c = selectionKey;
    }
}

