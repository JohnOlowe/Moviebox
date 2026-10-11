/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.a;
import bv.d;
import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$f$a;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$f$b;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$g;
import com.transsion.transfer.androidasync.http.HttpUtil;
import com.transsion.transfer.androidasync.http.k;
import dv.b;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

class AsyncHttpClient$f
implements dv.a {
    long a = 0L;
    final /* synthetic */ OutputStream b;
    final /* synthetic */ File c;
    final /* synthetic */ AsyncHttpClient$g d;
    final /* synthetic */ w e;
    final /* synthetic */ AsyncHttpClient f;

    AsyncHttpClient$f(AsyncHttpClient asyncHttpClient, OutputStream outputStream, File file, AsyncHttpClient$g asyncHttpClient$g, w w8) {
        this.f = asyncHttpClient;
        this.b = outputStream;
        this.c = file;
        this.d = asyncHttpClient$g;
        this.e = w8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Exception object, k k8) {
        if (object == null) {
            object = this.f;
            Object object2 = this.d;
            AsyncHttpClient.h((AsyncHttpClient)object, (b)object2, k8);
            long l8 = HttpUtil.a(k8.e());
            OutputStream outputStream = this.b;
            object2 = object;
            AsyncHttpClient$f asyncHttpClient$f = this;
            k k9 = k8;
            object = new AsyncHttpClient$f$a(this, outputStream, k8, l8);
            k8.t((d)object);
            object = new AsyncHttpClient$f$b(this, k8);
            k8.s((a)object);
            return;
        }
        try {
            OutputStream outputStream = this.b;
            outputStream.close();
        }
        catch (IOException iOException) {}
        this.c.delete();
        AsyncHttpClient asyncHttpClient = this.f;
        AsyncHttpClient$g asyncHttpClient$g = this.d;
        w w8 = this.e;
        AsyncHttpClient.g(asyncHttpClient, asyncHttpClient$g, w8, k8, (Exception)object, null);
    }
}

