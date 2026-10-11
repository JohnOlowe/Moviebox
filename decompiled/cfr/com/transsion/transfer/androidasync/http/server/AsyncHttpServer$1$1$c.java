/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import bv.a;
import bv.a$a;
import bv.d;
import bv.d$a;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer$1$1;
import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.http.server.c;
import com.transsion.transfer.androidasync.http.server.k;
import com.transsion.transfer.androidasync.j;

class AsyncHttpServer$1$1$c
extends k {
    final /* synthetic */ AsyncHttpServer$1$1 n;

    AsyncHttpServer$1$1$c(AsyncHttpServer$1$1 asyncHttpServer$1$1, j j8, c c9) {
        this.n = asyncHttpServer$1$1;
        super(j8, c9);
    }

    protected void C() {
        this.n.u = true;
        super.C();
        this.d.s(null);
        AsyncHttpServer asyncHttpServer = this.n.C.a;
        b b9 = this.r();
        k k8 = this.n.w;
        asyncHttpServer.r(b9, k8);
        AsyncHttpServer$1$1.Z(this.n);
    }

    protected void D(Exception object) {
        super.D((Exception)object);
        if (object != null) {
            object = this.n.B;
            Object object2 = new d$a();
            object.t((d)object2);
            object = this.n.B;
            object2 = new a$a();
            object.s((a)object2);
            object = this.n.B;
            object.close();
        }
    }
}

