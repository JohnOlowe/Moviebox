/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import bv.d$a;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.http.server.AsyncHttpServer$1$1;
import com.transsion.transfer.androidasync.p;

class AsyncHttpServer$1$1$d
extends d$a {
    final /* synthetic */ AsyncHttpServer$1$1 a;

    AsyncHttpServer$1$1$d(AsyncHttpServer$1$1 asyncHttpServer$1$1) {
        this.a = asyncHttpServer$1$1;
    }

    public void F(p p8, ByteBufferList byteBufferList) {
        super.F(p8, byteBufferList);
        this.a.i.close();
    }
}

