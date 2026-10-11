/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import android.util.Log;
import bv.a;
import bv.f;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.HttpUtil;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer$1;
import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.http.server.n;
import com.transsion.transfer.androidasync.http.server.q;
import com.transsion.transfer.androidasync.http.server.s;
import com.transsion.transfer.androidasync.i;
import java.util.ArrayList;
import java.util.Hashtable;

public class AsyncHttpServer
extends n {
    private static Hashtable h;
    ArrayList e;
    f f;
    a g;

    static {
        Hashtable hashtable;
        h = hashtable = new Hashtable();
        Integer n8 = 200;
        hashtable.put(n8, "OK");
        hashtable = h;
        n8 = 202;
        hashtable.put(n8, "Accepted");
        hashtable = h;
        n8 = 206;
        hashtable.put(n8, "Partial Content");
        hashtable = h;
        n8 = 101;
        hashtable.put(n8, "Switching Protocols");
        hashtable = h;
        n8 = 301;
        hashtable.put(n8, "Moved Permanently");
        hashtable = h;
        n8 = 302;
        hashtable.put(n8, "Found");
        hashtable = h;
        n8 = 304;
        hashtable.put(n8, "Not Modified");
        hashtable = h;
        n8 = 400;
        hashtable.put(n8, "Bad Request");
        hashtable = h;
        n8 = 401;
        hashtable.put(n8, "Unauthorized");
        hashtable = h;
        n8 = 404;
        hashtable.put(n8, "Not Found");
        hashtable = h;
        n8 = 500;
        hashtable.put(n8, "Internal Server Error");
    }

    public AsyncHttpServer() {
        Object object = new ArrayList();
        this.e = object;
        this.f = object = new AsyncHttpServer$1(this);
    }

    static /* bridge */ /* synthetic */ void k(AsyncHttpServer asyncHttpServer, Exception exception) {
        asyncHttpServer.t(exception);
    }

    public static String l(int n8) {
        Hashtable hashtable = h;
        Object object = n8;
        if ((object = (String)hashtable.get(object)) == null) {
            object = "Unknown";
        }
        return object;
    }

    private void t(Exception exception) {
        a a9 = this.g;
        if (a9 != null) {
            a9.g(exception);
        }
    }

    protected boolean m(b object, d object2) {
        object2 = object2.E();
        object = object.getHeaders();
        return HttpUtil.e((String)object2, (Headers)object);
    }

    protected boolean n(d d9) {
        int n8;
        int n9 = d9.b();
        if (n9 == (n8 = 101)) {
            n9 = 1;
        } else {
            n9 = 0;
            d9 = null;
        }
        return n9 != 0;
    }

    public i o(AsyncServer asyncServer, int n8) {
        f f9 = this.f;
        return asyncServer.y(null, n8, f9);
    }

    protected void p(q q8, b object, d d9) {
        if (q8 != null) {
            try {
                q8.b((b)object, d9);
            }
            catch (Exception exception) {
                object = "AsyncHttpServer";
                String string2 = "request callback raised uncaught exception. Catching versus crashing process";
                Log.e((String)object, string2, exception);
                int n8 = 500;
                d9.c(n8);
                d9.d();
            }
        }
    }

    protected boolean q(b b9, d d9) {
        return false;
    }

    protected void r(b b9, d d9) {
    }

    protected cv.a s(Headers object) {
        object = ((Headers)object).c("Content-Type");
        s s8 = new s((String)object);
        return s8;
    }

    public void u() {
        Object object = this.e;
        if (object != null) {
            boolean bl;
            object = ((ArrayList)object).iterator();
            while (bl = object.hasNext()) {
                i i8 = (i)object.next();
                i8.stop();
            }
        }
    }
}

