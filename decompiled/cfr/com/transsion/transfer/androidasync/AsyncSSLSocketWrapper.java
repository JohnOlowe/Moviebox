/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.d;
import bv.d$a;
import com.transsion.transfer.androidasync.AsyncSSLException;
import com.transsion.transfer.androidasync.AsyncSSLSocketWrapper$7;
import com.transsion.transfer.androidasync.AsyncSSLSocketWrapper$a;
import com.transsion.transfer.androidasync.AsyncSSLSocketWrapper$b;
import com.transsion.transfer.androidasync.AsyncSSLSocketWrapper$c;
import com.transsion.transfer.androidasync.AsyncSSLSocketWrapper$d;
import com.transsion.transfer.androidasync.AsyncSSLSocketWrapper$e;
import com.transsion.transfer.androidasync.AsyncSSLSocketWrapper$f;
import com.transsion.transfer.androidasync.AsyncSSLSocketWrapper$g;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.a;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.b;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.n;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.s;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import org.apache.http.conn.ssl.AbstractVerifier;
import org.apache.http.conn.ssl.StrictHostnameVerifier;

public class AsyncSSLSocketWrapper
implements j,
p,
a {
    static SSLContext v;
    static SSLContext w;
    static TrustManager[] x;
    static HostnameVerifier y;
    j a;
    n b;
    boolean c;
    SSLEngine d;
    boolean e;
    private int f;
    private String g;
    private boolean h;
    HostnameVerifier i;
    AsyncSSLSocketWrapper$g j;
    X509Certificate[] k;
    bv.j l;
    d m;
    TrustManager[] n;
    boolean o;
    boolean p;
    Exception q;
    final ByteBufferList r;
    final d s;
    ByteBufferList t;
    bv.a u;

    static {
        Object object = null;
        int n8 = 1;
        Object object2 = "TLS";
        Object object3 = "Default";
        object3 = SSLContext.getInstance((String)object3);
        try {
            v = object3;
        }
        catch (Exception exception) {
            Object object4 = SSLContext.getInstance((String)object2);
            v = object4;
            object4 = new AsyncSSLSocketWrapper$a();
            TrustManager[] trustManagerArray = new TrustManager[n8];
            trustManagerArray[0] = object4;
            object4 = v;
            try {
                ((SSLContext)object4).init(null, trustManagerArray, null);
            }
            catch (Exception exception2) {
                exception.printStackTrace();
                exception2.printStackTrace();
            }
        }
        object2 = SSLContext.getInstance((String)object2);
        w = object2;
        object2 = new AsyncSSLSocketWrapper$b();
        TrustManager[] trustManagerArray = new TrustManager[n8];
        trustManagerArray[0] = object2;
        x = trustManagerArray;
        object = w;
        ((SSLContext)object).init(null, trustManagerArray, null);
        try {
            y = object = new b();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private AsyncSSLSocketWrapper(j object, String object2, int n8, SSLEngine sSLEngine, TrustManager[] trustManagerArray, HostnameVerifier hostnameVerifier, boolean bl) {
        ByteBufferList byteBufferList;
        Object object3 = new ByteBufferList();
        this.r = object3;
        this.s = object3 = new AsyncSSLSocketWrapper$f(this);
        this.t = byteBufferList = new ByteBufferList();
        this.a = object;
        this.i = hostnameVerifier;
        this.o = bl;
        this.n = trustManagerArray;
        this.d = sSLEngine;
        this.g = object2;
        this.f = n8;
        sSLEngine.setUseClientMode(bl);
        this.b = object2 = new n((s)object);
        object = new AsyncSSLSocketWrapper$d(this);
        ((n)object2).o((bv.j)object);
        object = this.a;
        object2 = new AsyncSSLSocketWrapper$e(this);
        object.s((bv.a)object2);
        this.a.t((d)object3);
    }

    private void F(Exception exception) {
        Object object = this.j;
        if (object != null) {
            this.j = null;
            j j8 = this.a;
            d$a d$a = new d$a();
            j8.t(d$a);
            this.a.d();
            this.a.p(null);
            this.a.close();
            object.a(exception, null);
            return;
        }
        object = this.r();
        if (object != null) {
            object.g(exception);
        }
    }

    public static /* synthetic */ boolean f(String string2, SSLSession sSLSession) {
        return AsyncSSLSocketWrapper.y(string2, sSLSession);
    }

    static /* bridge */ /* synthetic */ void g(AsyncSSLSocketWrapper asyncSSLSocketWrapper, SSLEngineResult.HandshakeStatus handshakeStatus) {
        asyncSSLSocketWrapper.u(handshakeStatus);
    }

    static /* bridge */ /* synthetic */ void j(AsyncSSLSocketWrapper asyncSSLSocketWrapper, Exception exception) {
        asyncSSLSocketWrapper.F(exception);
    }

    public static SSLContext q() {
        return v;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void u(SSLEngineResult.HandshakeStatus object) {
        Exception exception2;
        block14: {
            boolean bl;
            Object object2 = SSLEngineResult.HandshakeStatus.NEED_TASK;
            if (object == object2) {
                object2 = this.d.getDelegatedTask();
                object2.run();
            }
            if (object == (object2 = SSLEngineResult.HandshakeStatus.NEED_WRAP)) {
                object2 = this.t;
                this.l((ByteBufferList)object2);
            }
            if (object == (object2 = SSLEngineResult.HandshakeStatus.NEED_UNWRAP)) {
                object = this.s;
                object2 = new ByteBufferList();
                object.F(this, (ByteBufferList)object2);
            }
            try {
                bl = this.e;
                if (bl) return;
                object = this.d;
                if ((object = ((SSLEngine)object).getHandshakeStatus()) != (object2 = SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING)) {
                    object = this.d;
                    object = ((SSLEngine)object).getHandshakeStatus();
                    object2 = SSLEngineResult.HandshakeStatus.FINISHED;
                    if (object != object2) return;
                }
            }
            catch (Exception exception2) {
                break block14;
            }
            {
                bl = this.o;
                boolean bl2 = true;
                if (bl) {
                    Object object3;
                    block17: {
                        boolean bl3;
                        block15: {
                            Object object4;
                            block16: {
                                bl = false;
                                object = null;
                                try {
                                    object3 = this.d;
                                    object3 = ((SSLEngine)object3).getSession();
                                    object3 = object3.getPeerCertificates();
                                    object3 = (X509Certificate[])object3;
                                    this.k = object3;
                                    object3 = this.g;
                                    if (object3 == null) break block15;
                                    object4 = this.i;
                                    if (object4 != null) break block16;
                                    object3 = new StrictHostnameVerifier();
                                    object4 = this.g;
                                    Object object5 = this.k;
                                    object5 = object5[0];
                                    object5 = AbstractVerifier.getCNs((X509Certificate)object5);
                                    Object object6 = this.k;
                                    object6 = object6[0];
                                    object6 = AbstractVerifier.getDNSSubjectAlts((X509Certificate)object6);
                                    ((StrictHostnameVerifier)object3).verify((String)object4, (String[])object5, (String[])object6);
                                    break block15;
                                }
                                catch (SSLException sSLException) {
                                    break block17;
                                }
                            }
                            Object object7 = this.d;
                            bl3 = object4.verify((String)object3, (SSLSession)(object7 = ((SSLEngine)object7).getSession()));
                            if (!bl3) {
                                object4 = new StringBuilder();
                                object7 = "hostname <";
                                ((StringBuilder)object4).append((String)object7);
                                object7 = this.g;
                                ((StringBuilder)object4).append((String)object7);
                                object7 = "> has been denied";
                                ((StringBuilder)object4).append((String)object7);
                                object4 = ((StringBuilder)object4).toString();
                                object3 = new SSLException((String)object4);
                                throw object3;
                            }
                        }
                        bl = bl2;
                        bl3 = false;
                        object3 = null;
                    }
                    this.e = bl2;
                    if (!bl) {
                        object = new AsyncSSLException((Throwable)object3);
                        this.F((Exception)object);
                        bl2 = ((AsyncSSLException)object).getIgnore();
                        if (!bl2) throw object;
                    }
                } else {
                    this.e = bl2;
                }
                object = this.j;
                object.a(null, this);
                this.j = null;
                object = this.a;
                object.p(null);
                object = this.a();
                object2 = new AsyncSSLSocketWrapper$7(this);
                ((AsyncServer)object).D((Runnable)object2);
                this.C();
                return;
            }
        }
        this.F(exception2);
    }

    public static void w(j j8, String string2, int n8, SSLEngine sSLEngine, TrustManager[] trustManagerArray, HostnameVerifier hostnameVerifier, boolean bl, AsyncSSLSocketWrapper$g asyncSSLSocketWrapper$g) {
        AsyncSSLSocketWrapper asyncSSLSocketWrapper;
        Object object = asyncSSLSocketWrapper$g;
        Object object2 = asyncSSLSocketWrapper;
        asyncSSLSocketWrapper = new AsyncSSLSocketWrapper(j8, string2, n8, sSLEngine, trustManagerArray, hostnameVerifier, bl);
        asyncSSLSocketWrapper.j = asyncSSLSocketWrapper$g;
        object2 = new AsyncSSLSocketWrapper$c(asyncSSLSocketWrapper$g);
        object = j8;
        j8.p((bv.a)object2);
        object = asyncSSLSocketWrapper.d;
        ((SSLEngine)object).beginHandshake();
        object = asyncSSLSocketWrapper.d;
        object = ((SSLEngine)object).getHandshakeStatus();
        try {
            asyncSSLSocketWrapper.u((SSLEngineResult.HandshakeStatus)((Object)object));
        }
        catch (SSLException sSLException) {
            asyncSSLSocketWrapper.F(sSLException);
        }
    }

    private static /* synthetic */ boolean y(String string2, SSLSession sSLSession) {
        return true;
    }

    public void C() {
        Object object = this.r;
        a0.a(this, (ByteBufferList)object);
        boolean bl = this.p;
        if (bl && !(bl = ((ByteBufferList)(object = this.r)).r()) && (object = this.u) != null) {
            Exception exception = this.q;
            object.g(exception);
        }
    }

    public d I() {
        return this.m;
    }

    public AsyncServer a() {
        return this.a.a();
    }

    public void close() {
        this.a.close();
    }

    public void d() {
        this.a.d();
    }

    public bv.j i() {
        return this.l;
    }

    public boolean isOpen() {
        return this.a.isOpen();
    }

    public boolean isPaused() {
        return this.a.isPaused();
    }

    void k(ByteBufferList byteBufferList, ByteBuffer byteBuffer) {
        byteBuffer.flip();
        boolean bl = byteBuffer.hasRemaining();
        if (bl) {
            byteBufferList.a(byteBuffer);
        } else {
            ByteBufferList.A(byteBuffer);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void l(ByteBufferList byteBufferList) {
        int n8;
        int n9 = this.h;
        if (n9 != 0) {
            return;
        }
        Object object = this.b;
        n9 = ((n)object).k();
        if (n9 > 0) {
            return;
        }
        this.h = true;
        n9 = byteBufferList.C();
        n9 = this.m(n9);
        object = ByteBufferList.t(n9);
        SSLEngineResult sSLEngineResult = null;
        while ((n8 = this.e) == 0 || (n8 = byteBufferList.C()) != 0) {
            Object object2;
            int n10;
            Object object3;
            block12: {
                block10: {
                    block11: {
                        Object object4;
                        block9: {
                            n8 = byteBufferList.C();
                            try {
                                object3 = byteBufferList.k();
                                object4 = this.d;
                                sSLEngineResult = ((SSLEngine)object4).wrap((ByteBuffer[])object3, (ByteBuffer)object);
                                byteBufferList.b((ByteBuffer)object3);
                                ((ByteBuffer)object).flip();
                                object3 = this.t;
                                object3.a((ByteBuffer)object);
                                object3 = this.t;
                                n10 = object3.C();
                                if (n10 <= 0) break block9;
                                object3 = this.b;
                                object4 = this.t;
                                object3.l((ByteBufferList)object4);
                            }
                            catch (SSLException sSLException) {
                                break block10;
                            }
                        }
                        n9 = ((Buffer)object).capacity();
                        try {
                            object3 = sSLEngineResult.getStatus();
                            object4 = SSLEngineResult.Status.BUFFER_OVERFLOW;
                            if (object3 != object4) break block11;
                        }
                        catch (SSLException sSLException) {
                            n9 = 0;
                            object = null;
                            break block10;
                        }
                        object = ByteBufferList.t(n9 *= 2);
                        n8 = -1;
                        break block12;
                    }
                    n9 = byteBufferList.C();
                    n9 = this.m(n9);
                    object = ByteBufferList.t(n9);
                    {
                        object3 = sSLEngineResult.getHandshakeStatus();
                        this.u((SSLEngineResult.HandshakeStatus)((Object)object3));
                        break block12;
                    }
                }
                this.F((Exception)object3);
            }
            if ((n8 != (n10 = byteBufferList.C()) || sSLEngineResult != null && (object2 = sSLEngineResult.getHandshakeStatus()) == (object3 = SSLEngineResult.HandshakeStatus.NEED_WRAP)) && (n8 = (object2 = this.b).k()) == 0) continue;
        }
        this.h = false;
        ByteBufferList.A((ByteBuffer)object);
    }

    int m(int n8) {
        if ((n8 = n8 * 3 / 2) == 0) {
            n8 = 8192;
        }
        return n8;
    }

    public void o(bv.j j8) {
        this.l = j8;
    }

    public void p(bv.a a9) {
        this.a.p(a9);
    }

    public void pause() {
        this.a.pause();
    }

    public bv.a r() {
        return this.u;
    }

    public void resume() {
        this.a.resume();
        this.C();
    }

    public void s(bv.a a9) {
        this.u = a9;
    }

    public void t(d d9) {
        this.m = d9;
    }

    public String v() {
        return null;
    }
}

