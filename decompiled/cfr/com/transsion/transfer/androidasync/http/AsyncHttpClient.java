/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import android.text.TextUtils;
import bv.d;
import bv.d$a;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.future.f;
import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$1;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$2;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$7;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$a;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$b;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$e;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$f;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$g;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$h;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$j;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$k;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.RedirectLimitExceededException;
import com.transsion.transfer.androidasync.http.WebSocketHandshakeException;
import com.transsion.transfer.androidasync.http.a;
import com.transsion.transfer.androidasync.http.b;
import com.transsion.transfer.androidasync.http.b0;
import com.transsion.transfer.androidasync.http.c;
import com.transsion.transfer.androidasync.http.f0;
import com.transsion.transfer.androidasync.http.g;
import com.transsion.transfer.androidasync.http.g$g;
import com.transsion.transfer.androidasync.http.h;
import com.transsion.transfer.androidasync.http.j;
import com.transsion.transfer.androidasync.http.k;
import com.transsion.transfer.androidasync.http.l;
import com.transsion.transfer.androidasync.http.m;
import com.transsion.transfer.androidasync.http.n;
import com.transsion.transfer.androidasync.http.t;
import com.transsion.transfer.androidasync.http.v;
import com.transsion.transfer.androidasync.http.z;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class AsyncHttpClient {
    private static AsyncHttpClient f;
    final List a;
    n b;
    t c;
    v d;
    AsyncServer e;

    public AsyncHttpClient(AsyncServer object) {
        Object object2 = new CopyOnWriteArrayList();
        this.a = object2;
        this.e = object;
        this.c = object = new t(this);
        this.z((g)object);
        this.b = object = new n(this);
        this.z((g)object);
        this.d = object = new v();
        this.z((g)object);
        object = this.b;
        object2 = new z();
        ((n)object).A((m)object2);
    }

    private void A(dv.b b9, w w8, k k8, Exception exception, Object object) {
        AsyncHttpClient$7 asyncHttpClient$7 = new AsyncHttpClient$7(this, b9, w8, k8, exception, object);
        this.e.D(asyncHttpClient$7);
    }

    private void B(dv.b b9, k k8) {
        if (b9 != null) {
            b9.b(k8);
        }
    }

    private void C(dv.b b9, k k8, long l8, long l9) {
        if (b9 != null) {
            b9.a(k8, l8, l9);
        }
    }

    private void D(dv.b b9, w w8, k k8, Exception exception, Object object) {
        boolean bl = exception != null ? w8.G(exception) : w8.J(object);
        if (!bl) {
            return;
        }
        if (b9 != null) {
            b9.c(exception, k8, object);
        }
    }

    private /* synthetic */ void E(dv.b b9, w w8, k k8, Exception exception, Object object) {
        this.A(b9, w8, k8, exception, object);
    }

    private /* synthetic */ void F(dv.b b9, w w8, fv.a object, Exception object2, k k8) {
        if (object2 != null) {
            this.A(b9, w8, k8, (Exception)object2, null);
            return;
        }
        this.B(b9, k8);
        object = object.a(k8);
        object2 = new b(this, b9, w8, k8);
        object.f((com.transsion.transfer.androidasync.future.g)object2);
        w8.setParent((com.transsion.transfer.androidasync.future.a)object);
    }

    private static /* synthetic */ void G(w w8, AsyncHttpClient$k asyncHttpClient$k, j object, Exception exception, k k8) {
        if (exception != null) {
            boolean bl = w8.G(exception);
            if (bl && asyncHttpClient$k != null) {
                bl = false;
                w8 = null;
                asyncHttpClient$k.a(exception, null);
            }
            return;
        }
        if ((object = f0.F(((j)object).h(), k8)) == null) {
            String string2 = "Unable to complete websocket handshake";
            exception = new WebSocketHandshakeException(string2);
            k8.close();
            boolean bl = w8.G(exception);
            if (!bl) {
                return;
            }
        } else {
            boolean bl = w8.J(object);
            if (!bl) {
                return;
            }
        }
        if (asyncHttpClient$k != null) {
            asyncHttpClient$k.a(exception, (b0)object);
        }
    }

    private void H(AsyncHttpClient$h object, Exception exception, l l8, j j8, dv.a a9) {
        boolean bl;
        Object object2 = ((AsyncHttpClient$h)object).g;
        object2.cancel();
        if (exception != null) {
            object2 = "Connection error";
            j8.s((String)object2, exception);
            bl = ((w)object).G(exception);
        } else {
            object2 = "Connection successful";
            j8.r((String)object2);
            bl = ((w)object).J(l8);
        }
        if (bl) {
            a9.a(exception, l8);
            return;
        }
        if (l8 != null) {
            object = new d$a();
            l8.t((d)object);
            l8.close();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void I(j j8) {
        boolean bl;
        Object object;
        block10: {
            Proxy.Type type2;
            object = j8.h;
            if (object != null) {
                return;
            }
            try {
                object = ProxySelector.getDefault();
            }
            catch (Exception exception) {
                return;
            }
            Uri uri = j8.p();
            String string2 = uri.toString();
            URI uRI = URI.create(string2);
            object = ((ProxySelector)object).select(uRI);
            bl = object.isEmpty();
            if (bl) {
                return;
            }
            bl = false;
            Proxy.Type type3 = ((Proxy)(object = object.get(0))).type();
            if (type3 == (type2 = Proxy.Type.HTTP)) break block10;
            return;
        }
        SocketAddress socketAddress = ((Proxy)object).address();
        bl = socketAddress instanceof InetSocketAddress;
        if (!bl) {
            return;
        }
        object = (InetSocketAddress)((Proxy)object).address();
        String string3 = ((InetSocketAddress)object).getHostString();
        int n8 = ((InetSocketAddress)object).getPort();
        j8.d(string3, n8);
    }

    public static /* synthetic */ void a(w w8, AsyncHttpClient$k asyncHttpClient$k, j j8, Exception exception, k k8) {
        AsyncHttpClient.G(w8, asyncHttpClient$k, j8, exception, k8);
    }

    public static /* synthetic */ void b(AsyncHttpClient asyncHttpClient, dv.b b9, w w8, fv.a a9, Exception exception, k k8) {
        asyncHttpClient.F(b9, w8, a9, exception, k8);
    }

    public static /* synthetic */ void c(AsyncHttpClient asyncHttpClient, dv.b b9, w w8, k k8, Exception exception, Object object) {
        asyncHttpClient.E(b9, w8, k8, exception, object);
    }

    static /* bridge */ /* synthetic */ void d(AsyncHttpClient asyncHttpClient, j j8, int n8, AsyncHttpClient$h asyncHttpClient$h, dv.a a9) {
        asyncHttpClient.r(j8, n8, asyncHttpClient$h, a9);
    }

    static /* bridge */ /* synthetic */ void e(AsyncHttpClient asyncHttpClient, j j8, int n8, AsyncHttpClient$h asyncHttpClient$h, dv.a a9) {
        asyncHttpClient.s(j8, n8, asyncHttpClient$h, a9);
    }

    static /* bridge */ /* synthetic */ void f(AsyncHttpClient asyncHttpClient, j j8, int n8, AsyncHttpClient$h asyncHttpClient$h, dv.a a9, g$g g$g) {
        asyncHttpClient.u(j8, n8, asyncHttpClient$h, a9, g$g);
    }

    static /* bridge */ /* synthetic */ void g(AsyncHttpClient asyncHttpClient, dv.b b9, w w8, k k8, Exception exception, Object object) {
        asyncHttpClient.A(b9, w8, k8, exception, object);
    }

    static /* bridge */ /* synthetic */ void h(AsyncHttpClient asyncHttpClient, dv.b b9, k k8) {
        asyncHttpClient.B(b9, k8);
    }

    static /* bridge */ /* synthetic */ void i(AsyncHttpClient asyncHttpClient, dv.b b9, k k8, long l8, long l9) {
        asyncHttpClient.C(b9, k8, l8, l9);
    }

    static /* bridge */ /* synthetic */ void j(AsyncHttpClient asyncHttpClient, dv.b b9, w w8, k k8, Exception exception, Object object) {
        asyncHttpClient.D(b9, w8, k8, exception, object);
    }

    static /* bridge */ /* synthetic */ void k(AsyncHttpClient asyncHttpClient, AsyncHttpClient$h asyncHttpClient$h, Exception exception, l l8, j j8, dv.a a9) {
        asyncHttpClient.H(asyncHttpClient$h, exception, l8, j8, a9);
    }

    static /* bridge */ /* synthetic */ void l(j j8, j j9, String string2) {
        AsyncHttpClient.o(j8, j9, string2);
    }

    static /* bridge */ /* synthetic */ long m(j j8) {
        return AsyncHttpClient.y(j8);
    }

    static /* bridge */ /* synthetic */ void n(j j8) {
        AsyncHttpClient.I(j8);
    }

    private static void o(j object, j object2, String string2) {
        boolean bl = TextUtils.isEmpty((CharSequence)(object = ((j)object).h().c(string2)));
        if (!bl) {
            object2 = ((j)object2).h();
            ((Headers)object2).f(string2, (String)object);
        }
    }

    private void r(j j8, int n8, AsyncHttpClient$h asyncHttpClient$h, dv.a a9) {
        AsyncServer asyncServer = this.e;
        boolean bl = asyncServer.t();
        if (bl) {
            this.s(j8, n8, asyncHttpClient$h, a9);
        } else {
            asyncServer = this.e;
            AsyncHttpClient$1 asyncHttpClient$1 = new AsyncHttpClient$1(this, j8, n8, asyncHttpClient$h, a9);
            asyncServer.D(asyncHttpClient$1);
        }
    }

    private void s(j j8, int n8, AsyncHttpClient$h asyncHttpClient$h, dv.a a9) {
        Object object;
        Object object2;
        Object object3;
        boolean bl;
        long l8;
        AsyncHttpClient asyncHttpClient = this;
        AsyncHttpClient$h asyncHttpClient$h2 = asyncHttpClient$h;
        int n9 = 15;
        if (n8 > n9) {
            RedirectLimitExceededException redirectLimitExceededException = new RedirectLimitExceededException("too many redirects");
            AsyncHttpClient asyncHttpClient2 = this;
            AsyncHttpClient$h asyncHttpClient$h3 = asyncHttpClient$h;
            this.H(asyncHttpClient$h, redirectLimitExceededException, null, j8, a9);
            return;
        }
        j8.p();
        g$g g$g = new g$g();
        j8.l = l8 = System.currentTimeMillis();
        g$g.b = j8;
        j8.r("Executing request.");
        Object object4 = this.a.iterator();
        while (bl = object4.hasNext()) {
            object3 = (g)object4.next();
            object3.a(g$g);
        }
        n9 = j8.o();
        if (n9 > 0) {
            object4 = object2;
            object3 = this;
            object = g$g;
            asyncHttpClient$h2.h = object2 = new AsyncHttpClient$2(this, g$g, asyncHttpClient$h, j8, a9);
            object4 = asyncHttpClient.e;
            long l9 = AsyncHttpClient.y(j8);
            asyncHttpClient$h2.g = object4 = ((AsyncServer)object4).E((Runnable)object2, l9);
        }
        object4 = object2;
        object3 = this;
        object = j8;
        g$g.c = object2 = new AsyncHttpClient$a(this, j8, asyncHttpClient$h, a9, g$g, n8);
        AsyncHttpClient.I(j8);
        object4 = j8.e();
        if (object4 != null) {
            object4 = j8.h();
            object3 = "Content-Type";
            if ((object4 = ((Headers)object4).c((String)object3)) == null) {
                object4 = j8.h();
                object = j8.e().j();
                ((Headers)object4).f((String)object3, (String)object);
            }
        }
        object4 = asyncHttpClient.a.iterator();
        while (bl = object4.hasNext()) {
            object3 = ((g)object4.next()).e(g$g);
            if (object3 == null) continue;
            g$g.d = object3;
            asyncHttpClient$h.setParent((com.transsion.transfer.androidasync.future.a)object3);
            return;
        }
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("invalid uri=");
        object3 = j8.p();
        ((StringBuilder)object4).append(object3);
        ((StringBuilder)object4).append(" middlewares=");
        object3 = asyncHttpClient.a;
        ((StringBuilder)object4).append(object3);
        object4 = ((StringBuilder)object4).toString();
        object = new IllegalArgumentException((String)object4);
        object4 = this;
        object3 = asyncHttpClient$h;
        this.H(asyncHttpClient$h, (Exception)object, null, j8, a9);
    }

    private void u(j iterator, int n8, AsyncHttpClient$h asyncHttpClient$h, dv.a a9, g$g g$g) {
        g g9;
        AsyncHttpClient$b asyncHttpClient$b = new AsyncHttpClient$b(this, (j)((Object)iterator), asyncHttpClient$h, (j)((Object)iterator), a9, g$g, n8);
        iterator = new Iterator(this, asyncHttpClient$b);
        g$g.h = iterator;
        iterator = new Iterator(this, asyncHttpClient$b);
        g$g.i = iterator;
        g$g.g = asyncHttpClient$b;
        iterator = g$g.f;
        asyncHttpClient$b.S((com.transsion.transfer.androidasync.j)((Object)iterator));
        iterator = this.a.iterator();
        while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0 && (n8 = (int)((g9 = (g)iterator.next()).f(g$g) ? 1 : 0)) == 0) {
        }
    }

    public static AsyncHttpClient w() {
        AsyncHttpClient asyncHttpClient = f;
        if (asyncHttpClient == null) {
            AsyncServer asyncServer = AsyncServer.r();
            f = asyncHttpClient = new AsyncHttpClient(asyncServer);
        }
        return f;
    }

    private static long y(j j8) {
        return j8.o();
    }

    public f J(j j8, String string2, AsyncHttpClient$k asyncHttpClient$k) {
        String[] stringArray;
        if (string2 != null) {
            int n8 = 1;
            stringArray = new String[n8];
            stringArray[0] = string2;
        } else {
            boolean bl = false;
            stringArray = null;
        }
        return this.K(j8, stringArray, asyncHttpClient$k);
    }

    public f K(j object, String[] object2, AsyncHttpClient$k asyncHttpClient$k) {
        f0.C((j)object, (String[])object2);
        object2 = new w();
        c c9 = new c((w)object2, asyncHttpClient$k, (j)object);
        object = this.p((j)object, c9);
        ((w)object2).setParent((com.transsion.transfer.androidasync.future.a)object);
        return object2;
    }

    public f L(String string2, String string3, AsyncHttpClient$k asyncHttpClient$k) {
        string2 = string2.replace("ws://", "http://").replace("wss://", "https://");
        h h9 = new h(string2);
        return this.J(h9, string3, asyncHttpClient$k);
    }

    public f p(j j8, dv.a a9) {
        AsyncHttpClient$h asyncHttpClient$h = new AsyncHttpClient$h(this, null);
        this.r(j8, 0, asyncHttpClient$h, a9);
        return asyncHttpClient$h;
    }

    public w q(j j8, fv.a a9, dv.b b9) {
        AsyncHttpClient$h asyncHttpClient$h = new AsyncHttpClient$h(this, null);
        w w8 = new w();
        a a10 = new a(this, b9, w8, a9);
        this.r(j8, 0, asyncHttpClient$h, a10);
        w8.setParent(asyncHttpClient$h);
        return w8;
    }

    public f t(j j8, String object, AsyncHttpClient$g asyncHttpClient$g) {
        int n8;
        File file = new File((String)object);
        object = file.getParentFile();
        ((File)object).mkdirs();
        try {
            object = new FileOutputStream(file);
            n8 = 8192;
        }
        catch (FileNotFoundException fileNotFoundException) {
            object = new w();
            ((w)object).G(fileNotFoundException);
            return object;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream((OutputStream)object, n8);
        object = new AsyncHttpClient$h(this, null);
        AsyncHttpClient$e asyncHttpClient$e = new AsyncHttpClient$e(this, (AsyncHttpClient$h)object, bufferedOutputStream, file);
        asyncHttpClient$e.setParent((com.transsion.transfer.androidasync.future.a)object);
        AsyncHttpClient$f asyncHttpClient$f = new AsyncHttpClient$f(this, bufferedOutputStream, file, asyncHttpClient$g, asyncHttpClient$e);
        this.r(j8, 0, (AsyncHttpClient$h)object, asyncHttpClient$f);
        return asyncHttpClient$e;
    }

    public f v(j j8, AsyncHttpClient$j asyncHttpClient$j) {
        fv.f f9 = new fv.f();
        return this.q(j8, f9, asyncHttpClient$j);
    }

    public AsyncServer x() {
        return this.e;
    }

    public void z(g g9) {
        this.a.add(0, g9);
    }
}

