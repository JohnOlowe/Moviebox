/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$f;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$g;
import com.transsion.transfer.androidasync.http.k;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.stream.a;
import java.io.OutputStream;

class AsyncHttpClient$f$a
extends a {
    final /* synthetic */ k b;
    final /* synthetic */ long c;
    final /* synthetic */ AsyncHttpClient$f d;

    AsyncHttpClient$f$a(AsyncHttpClient$f f9, OutputStream outputStream, k k8, long l8) {
        this.d = f9;
        this.b = k8;
        this.c = l8;
        super(outputStream);
    }

    public void F(p object, ByteBufferList byteBufferList) {
        Object object2 = this.d;
        long l8 = ((AsyncHttpClient$f)object2).a;
        long l9 = byteBufferList.C();
        ((AsyncHttpClient$f)object2).a = l8 += l9;
        super.F((p)object, byteBufferList);
        object = this.d;
        object2 = ((AsyncHttpClient$f)object).f;
        AsyncHttpClient$g asyncHttpClient$g = ((AsyncHttpClient$f)object).d;
        k k8 = this.b;
        l9 = ((AsyncHttpClient$f)object).a;
        long l10 = this.c;
        AsyncHttpClient.i((AsyncHttpClient)object2, asyncHttpClient$g, k8, l9, l10);
    }
}

