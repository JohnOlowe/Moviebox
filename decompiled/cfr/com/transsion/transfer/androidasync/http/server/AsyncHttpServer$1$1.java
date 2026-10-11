/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import bv.i;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.Multimap;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer$1;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer$1$1$1;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer$1$1$a;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer$1$1$b;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer$1$1$c;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer$1$1$d;
import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.http.server.k;
import com.transsion.transfer.androidasync.http.server.n;
import com.transsion.transfer.androidasync.http.server.n$a;
import com.transsion.transfer.androidasync.http.server.q;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.s;
import cv.a;
import java.net.URLDecoder;

class AsyncHttpServer$1$1
extends n$a {
    final i A;
    final /* synthetic */ j B;
    final /* synthetic */ AsyncHttpServer$1 C;
    n$a q;
    q r;
    String s;
    String t;
    boolean u;
    boolean v;
    k w;
    boolean x;
    boolean y;
    final Runnable z;

    AsyncHttpServer$1$1(AsyncHttpServer$1 object, j j8) {
        this.C = object;
        this.B = j8;
        object = ((AsyncHttpServer$1)object).a;
        super((n)object);
        this.q = this;
        this.z = object = new AsyncHttpServer$1$1$1(this);
        this.A = object = new AsyncHttpServer$1$1$a(this);
    }

    static /* bridge */ /* synthetic */ void Z(AsyncHttpServer$1$1 asyncHttpServer$1$1) {
        asyncHttpServer$1$1.b0();
    }

    static /* synthetic */ void a0(AsyncHttpServer$1$1 asyncHttpServer$1$1, Exception exception) {
        asyncHttpServer$1$1.M(exception);
    }

    private void b0() {
        Object object;
        Object object2;
        boolean bl = this.v;
        if (bl && (bl = this.u) && !(bl = ((AsyncHttpServer)(object2 = this.C.a)).n((d)(object = this.w)))) {
            object2 = this.C.a;
            object = this.q;
            k k8 = this.w;
            bl = ((AsyncHttpServer)object2).m((b)object, k8);
            if (bl) {
                object2 = this.C;
                object = this.B;
                ((AsyncHttpServer$1)object2).w((j)object);
            } else {
                object2 = this.B;
                object2.close();
            }
        }
    }

    protected a U(Headers object) {
        String string2;
        object = this.T().split(" ");
        this.s = string2 = object[1];
        this.t = string2 = URLDecoder.decode(string2.split("\\?")[0]);
        this.m = object = object[0];
        Object object2 = this.C.a;
        object = ((n)object2).a((String)object, string2);
        string2 = null;
        if (object == null) {
            return null;
        }
        this.o = object2 = object.c;
        this.r = object = object.d;
        return null;
    }

    protected void V() {
        Object object;
        boolean bl;
        Object object2 = this.getHeaders();
        boolean bl2 = this.x;
        if (!bl2 && (bl = ((String)(object = "100-continue")).equals(object2 = ((Headers)object2).c("Expect")))) {
            this.pause();
            object2 = this.i;
            object = "HTTP/1.1 100 Continue\r\n\r\n".getBytes();
            AsyncHttpServer$1$1$b asyncHttpServer$1$1$b = new AsyncHttpServer$1$1$b(this);
            a0.h((s)object2, (byte[])object, asyncHttpServer$1$1$b);
            return;
        }
        object = this.B;
        this.w = object2 = new AsyncHttpServer$1$1$c(this, (j)object, this);
        object = this.C.a;
        this.y = bl = ((AsyncHttpServer)object).q(this, (d)object2);
        if (bl) {
            return;
        }
        object2 = this.r;
        if (object2 == null) {
            this.w.c(404);
            this.w.d();
            return;
        }
        object2 = this.D();
        bl = object2.K();
        if (!bl || (bl = this.v)) {
            this.c0();
        }
    }

    protected a X(Headers headers) {
        return this.C.a.s(headers);
    }

    void c0() {
        AsyncHttpServer asyncHttpServer = this.C.a;
        q q8 = this.r;
        k k8 = this.w;
        asyncHttpServer.p(q8, this, k8);
    }

    public void g(Exception object) {
        Object object2 = this.C.a;
        Object object3 = this.w;
        boolean bl = ((AsyncHttpServer)object2).n((d)object3);
        if (bl) {
            return;
        }
        this.v = bl = true;
        super.g((Exception)object);
        object2 = this.i;
        object3 = new AsyncHttpServer$1$1$d(this);
        object2.t((bv.d)object3);
        if (object != null) {
            this.i.close();
            return;
        }
        this.b0();
        object = this.D();
        boolean bl2 = object.K();
        if (bl2 && !(bl2 = this.y)) {
            this.c0();
        }
    }

    public String getPath() {
        return this.t;
    }

    public Multimap h() {
        Object object = this.s;
        String string2 = "\\?";
        int n8 = 2;
        int n9 = ((String[])(object = object.split(string2, n8))).length;
        if (n9 < n8) {
            object = new Multimap();
            return object;
        }
        return Multimap.parseQuery(object[1]);
    }
}

