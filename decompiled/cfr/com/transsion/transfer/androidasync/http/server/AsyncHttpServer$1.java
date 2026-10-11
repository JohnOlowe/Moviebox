/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import bv.f;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer$1$1;
import com.transsion.transfer.androidasync.i;
import com.transsion.transfer.androidasync.j;

class AsyncHttpServer$1
implements f {
    final /* synthetic */ AsyncHttpServer a;

    AsyncHttpServer$1(AsyncHttpServer asyncHttpServer) {
        this.a = asyncHttpServer;
    }

    public void g(Exception exception) {
        AsyncHttpServer.k(this.a, exception);
    }

    public void q(i i8) {
        this.a.e.add(i8);
    }

    public void w(j j8) {
        AsyncHttpServer$1$1 asyncHttpServer$1$1 = new AsyncHttpServer$1$1(this, j8);
        asyncHttpServer$1$1.Y(j8);
        j8.resume();
    }
}

