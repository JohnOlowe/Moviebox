/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import bv.d$a;
import com.transsion.transfer.androidasync.AsyncSSLException;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.future.n;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$h;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.d;
import com.transsion.transfer.androidasync.http.e;
import com.transsion.transfer.androidasync.http.g;
import com.transsion.transfer.androidasync.http.g$b;
import com.transsion.transfer.androidasync.http.g$d;
import com.transsion.transfer.androidasync.http.g$f;
import com.transsion.transfer.androidasync.http.g$g;
import com.transsion.transfer.androidasync.http.g$h;
import com.transsion.transfer.androidasync.http.j;
import com.transsion.transfer.androidasync.http.l;
import com.transsion.transfer.androidasync.p;
import dv.a;
import java.net.URL;
import java.util.Iterator;

class AsyncHttpClient$b
extends l {
    final /* synthetic */ AsyncHttpClient$h q;
    final /* synthetic */ j r;
    final /* synthetic */ a s;
    final /* synthetic */ g$g t;
    final /* synthetic */ int u;
    final /* synthetic */ AsyncHttpClient v;

    AsyncHttpClient$b(AsyncHttpClient asyncHttpClient, j j8, AsyncHttpClient$h asyncHttpClient$h, j j9, a a9, g$g g$g, int n8) {
        this.v = asyncHttpClient;
        this.q = asyncHttpClient$h;
        this.r = j9;
        this.s = a9;
        this.t = g$g;
        this.u = n8;
        super(j8);
    }

    public static /* synthetic */ void U(AsyncHttpClient$b asyncHttpClient$b, j j8, int n8, AsyncHttpClient$h asyncHttpClient$h, a a9) {
        asyncHttpClient$b.W(j8, n8, asyncHttpClient$h, a9);
    }

    public static /* synthetic */ void V(AsyncHttpClient$b asyncHttpClient$b, j j8, int n8, AsyncHttpClient$h asyncHttpClient$h, a a9) {
        asyncHttpClient$b.X(j8, n8, asyncHttpClient$h, a9);
    }

    private /* synthetic */ void W(j j8, int n8, AsyncHttpClient$h asyncHttpClient$h, a a9) {
        AsyncHttpClient.d(this.v, j8, n8, asyncHttpClient$h, a9);
    }

    private /* synthetic */ void X(j j8, int n8, AsyncHttpClient$h asyncHttpClient$h, a a9) {
        AsyncHttpClient asyncHttpClient = this.v;
        AsyncHttpClient.d(asyncHttpClient, j8, ++n8, asyncHttpClient$h, a9);
    }

    protected void M(Exception object) {
        boolean bl;
        Object object2;
        Object object3;
        if (object != null) {
            object3 = this.r;
            object2 = "exception during response";
            ((j)object3).s((String)object2, (Exception)object);
        }
        if (bl = ((n)(object3 = this.q)).isCancelled()) {
            return;
        }
        bl = object instanceof AsyncSSLException;
        if (bl) {
            this.r.s("SSL Exception", (Exception)object);
            object3 = object;
            object3 = (AsyncSSLException)object;
            object2 = this.r;
            ((j)object2).v((AsyncSSLException)object3);
            bl = ((AsyncSSLException)object3).getIgnore();
            if (bl) {
                return;
            }
        }
        if ((object3 = this.socket()) == null) {
            return;
        }
        super.M((Exception)object);
        bl = object3.isOpen();
        if (!(bl && object == null || (object3 = this.e()) != null || object == null)) {
            object2 = this.v;
            AsyncHttpClient$h asyncHttpClient$h = this.q;
            j j8 = this.r;
            a a9 = this.s;
            AsyncHttpClient.k((AsyncHttpClient)object2, asyncHttpClient$h, (Exception)object, null, j8, a9);
        }
        object3 = this.t;
        ((g$g)object3).k = object;
        object = this.v.a.iterator();
        while (bl = object.hasNext()) {
            object3 = (g)object.next();
            object2 = this.t;
            object3.b((g$g)object2);
        }
    }

    public void N(p object) {
        Object object2;
        Object object3;
        Object object4;
        block15: {
            Exception exception2;
            block16: {
                long l8;
                int n8;
                Object object5;
                int n9;
                block14: {
                    int n10;
                    object4 = this.t;
                    ((g$b)object4).j = object;
                    object = this.v.a.iterator();
                    while ((n9 = object.hasNext()) != 0) {
                        object4 = (g)object.next();
                        object3 = this.t;
                        object4.d((g$b)object3);
                    }
                    object = this.t.j;
                    super.N((p)object);
                    object = this.v.a.iterator();
                    while ((n9 = object.hasNext()) != 0) {
                        int n11;
                        long l9;
                        object4 = (g)object.next();
                        object2 = object4.h((g$h)(object3 = this.t));
                        if (object2 == null) continue;
                        object = this.r;
                        ((j)object2).l = l9 = ((j)object).l;
                        ((j)object2).k = n9 = ((j)object).k;
                        ((j)object2).j = object4 = ((j)object).j;
                        ((j)object2).h = object4 = ((j)object).h;
                        ((j)object2).i = n11 = ((j)object).i;
                        AsyncHttpClient.n((j)object2);
                        this.r.t("Response intercepted by middleware");
                        ((j)object2).t("Request initiated by middleware intercept by middleware");
                        object = this.v.e;
                        int n12 = this.u;
                        AsyncHttpClient$h asyncHttpClient$h = this.q;
                        a a9 = this.s;
                        Object object6 = object4;
                        object4 = new d(this, (j)object2, n12, asyncHttpClient$h, a9);
                        ((AsyncServer)object).D((Runnable)object4);
                        object = new d$a();
                        this.t((bv.d)object);
                        return;
                    }
                    object = this.j;
                    n9 = this.b();
                    if (n9 != (n10 = 301) && n9 != (n10 = 302) && n9 != (n10 = 307) || (n9 = (int)(((j)(object4 = this.r)).g() ? 1 : 0)) == 0) break block15;
                    object4 = "Location";
                    object = ((Headers)object).c((String)object4);
                    object4 = Uri.parse((String)object);
                    object3 = ((Uri)object4).getScheme();
                    if (object3 != null) break block14;
                    object5 = this.r;
                    object5 = ((j)object5).p();
                    object5 = ((Uri)object5).toString();
                    object3 = new URL((String)object5);
                    object4 = new URL((URL)object3, (String)object);
                    object = ((URL)object4).toString();
                    try {
                        object4 = Uri.parse((String)object);
                        break block14;
                    }
                    catch (Exception exception2) {
                        object5 = exception2;
                    }
                    break block16;
                }
                if ((n8 = ((String)(object = this.r.j())).equals(object3 = "HEAD")) == 0) {
                    object3 = "GET";
                }
                object2 = new j((Uri)object4, (String)object3);
                object = this.r;
                ((j)object2).l = l8 = ((j)object).l;
                ((j)object2).k = n9 = ((j)object).k;
                ((j)object2).j = object4 = ((j)object).j;
                ((j)object2).h = object4 = ((j)object).h;
                ((j)object2).i = n8 = ((j)object).i;
                AsyncHttpClient.n((j)object2);
                AsyncHttpClient.l(this.r, (j)object2, "User-Agent");
                AsyncHttpClient.l(this.r, (j)object2, "Range");
                this.r.t("Redirecting");
                ((j)object2).t("Redirected");
                object = this.v.e;
                int n13 = this.u;
                AsyncHttpClient$h asyncHttpClient$h = this.q;
                a a10 = this.s;
                object5 = object4;
                object4 = new e(this, (j)object2, n13, asyncHttpClient$h, a10);
                ((AsyncServer)object).D((Runnable)object4);
                object = new d$a();
                this.t((bv.d)object);
                return;
            }
            object4 = this.v;
            object3 = this.q;
            object2 = this.r;
            a a11 = this.s;
            AsyncHttpClient.k((AsyncHttpClient)object4, (AsyncHttpClient$h)object3, exception2, this, (j)object2, a11);
            return;
        }
        object = this.r;
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("Final (post cache response) headers:\n");
        object3 = this.toString();
        ((StringBuilder)object4).append((String)object3);
        object4 = ((StringBuilder)object4).toString();
        ((j)object).u((String)object4);
        object3 = this.v;
        AsyncHttpClient$h asyncHttpClient$h = this.q;
        j j8 = this.r;
        a a12 = this.s;
        object2 = this;
        AsyncHttpClient.k((AsyncHttpClient)object3, asyncHttpClient$h, null, this, j8, a12);
    }

    protected void P() {
        boolean bl;
        super.P();
        Iterator iterator = this.q;
        boolean bl2 = ((n)((Object)iterator)).isCancelled();
        if (bl2) {
            return;
        }
        iterator = this.q;
        Object object = ((AsyncHttpClient$h)((Object)iterator)).h;
        if (object != null) {
            iterator = ((AsyncHttpClient$h)((Object)iterator)).g;
            iterator.cancel();
        }
        iterator = this.r;
        object = new StringBuilder();
        ((StringBuilder)object).append("Received headers:\n");
        Object object2 = this.toString();
        ((StringBuilder)object).append((String)object2);
        object = ((StringBuilder)object).toString();
        ((j)((Object)iterator)).u((String)object);
        iterator = this.v.a.iterator();
        while (bl = iterator.hasNext()) {
            object = (g)iterator.next();
            object2 = this.t;
            object.g((g$d)object2);
        }
    }

    protected void R(Exception object) {
        boolean bl;
        Object object2;
        if (object != null) {
            AsyncHttpClient asyncHttpClient = this.v;
            AsyncHttpClient$h asyncHttpClient$h = this.q;
            j j8 = this.r;
            a a9 = this.s;
            Iterator iterator = object;
            AsyncHttpClient.k(asyncHttpClient, asyncHttpClient$h, (Exception)object, null, j8, a9);
            return;
        }
        object = this.r;
        Object object3 = "request completed";
        ((j)object).u((String)object3);
        object = this.q;
        boolean bl2 = ((n)object).isCancelled();
        if (bl2) {
            return;
        }
        object = this.q;
        object3 = ((AsyncHttpClient$h)object).h;
        if (object3 != null && (object3 = this.j) == null) {
            ((AsyncHttpClient$h)object).g.cancel();
            object = this.q;
            object3 = this.v.e;
            object2 = ((AsyncHttpClient$h)object).h;
            j j9 = this.r;
            long l8 = AsyncHttpClient.m(j9);
            ((AsyncHttpClient$h)object).g = object3 = ((AsyncServer)object3).E((Runnable)object2, l8);
        }
        object = this.v.a.iterator();
        while (bl = object.hasNext()) {
            object3 = (g)object.next();
            object2 = this.t;
            object3.c((g$f)object2);
        }
    }

    public com.transsion.transfer.androidasync.j z() {
        this.r.r("Detaching socket");
        com.transsion.transfer.androidasync.j j8 = this.socket();
        if (j8 == null) {
            return null;
        }
        j8.o(null);
        j8.p(null);
        j8.s(null);
        j8.t(null);
        this.S(null);
        return j8;
    }
}

