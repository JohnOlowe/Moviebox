/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.d$a;
import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$h;
import com.transsion.transfer.androidasync.http.k;
import java.io.File;
import java.io.OutputStream;

class AsyncHttpClient$e
extends w {
    final /* synthetic */ AsyncHttpClient$h f;
    final /* synthetic */ OutputStream g;
    final /* synthetic */ File h;
    final /* synthetic */ AsyncHttpClient i;

    AsyncHttpClient$e(AsyncHttpClient asyncHttpClient, AsyncHttpClient$h asyncHttpClient$h, OutputStream outputStream, File file) {
        this.i = asyncHttpClient;
        this.f = asyncHttpClient$h;
        this.g = outputStream;
        this.h = file;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void cancelCleanup() {
        Object object;
        try {
            object = this.f;
            object = ((w)object).get();
            object = (k)object;
            d$a d$a = new d$a();
            object.t(d$a);
            object = this.f;
            object = ((w)object).get();
            object = (k)object;
            object.close();
        }
        catch (Exception exception) {}
        try {
            object = this.g;
            ((OutputStream)object).close();
        }
        catch (Exception exception) {}
        this.h.delete();
    }
}

