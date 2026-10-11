/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$h;
import com.transsion.transfer.androidasync.http.g$g;
import com.transsion.transfer.androidasync.http.j;
import dv.a;
import java.util.concurrent.TimeoutException;

class AsyncHttpClient$2
implements Runnable {
    final /* synthetic */ AsyncHttpClient this$0;
    final /* synthetic */ a val$callback;
    final /* synthetic */ AsyncHttpClient$h val$cancel;
    final /* synthetic */ g$g val$data;
    final /* synthetic */ j val$request;

    AsyncHttpClient$2(AsyncHttpClient asyncHttpClient, g$g g9, AsyncHttpClient$h asyncHttpClient$h, j j8, a a9) {
        this.this$0 = asyncHttpClient;
        this.val$data = g9;
        this.val$cancel = asyncHttpClient$h;
        this.val$request = j8;
        this.val$callback = a9;
    }

    public void run() {
        Object object = this.val$data.d;
        if (object != null) {
            object.cancel();
            object = this.val$data.f;
            if (object != null) {
                object.close();
            }
        }
        AsyncHttpClient asyncHttpClient = this.this$0;
        AsyncHttpClient$h asyncHttpClient$h = this.val$cancel;
        TimeoutException timeoutException = new TimeoutException();
        j j8 = this.val$request;
        a a9 = this.val$callback;
        AsyncHttpClient.k(asyncHttpClient, asyncHttpClient$h, timeoutException, null, j8, a9);
    }
}

