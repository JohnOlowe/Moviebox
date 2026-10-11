/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import bv.a;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer$1$1;

class AsyncHttpServer$1$1$b
implements a {
    final /* synthetic */ AsyncHttpServer$1$1 a;

    AsyncHttpServer$1$1$b(AsyncHttpServer$1$1 asyncHttpServer$1$1) {
        this.a = asyncHttpServer$1$1;
    }

    public void g(Exception object) {
        AsyncHttpServer$1$1 asyncHttpServer$1$1 = this.a;
        asyncHttpServer$1$1.resume();
        if (object != null) {
            AsyncHttpServer$1$1.a0(this.a, (Exception)object);
            return;
        }
        object = this.a;
        ((AsyncHttpServer$1$1)object).x = true;
        ((AsyncHttpServer$1$1)object).V();
    }
}

