/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.k;
import dv.b;

class AsyncHttpClient$7
implements Runnable {
    final /* synthetic */ AsyncHttpClient this$0;
    final /* synthetic */ b val$callback;
    final /* synthetic */ Exception val$e;
    final /* synthetic */ w val$future;
    final /* synthetic */ k val$response;
    final /* synthetic */ Object val$result;

    AsyncHttpClient$7(AsyncHttpClient asyncHttpClient, b b9, w w8, k k8, Exception exception, Object object) {
        this.this$0 = asyncHttpClient;
        this.val$callback = b9;
        this.val$future = w8;
        this.val$response = k8;
        this.val$e = exception;
        this.val$result = object;
    }

    public void run() {
        AsyncHttpClient asyncHttpClient = this.this$0;
        b b9 = this.val$callback;
        w w8 = this.val$future;
        k k8 = this.val$response;
        Exception exception = this.val$e;
        Object object = this.val$result;
        AsyncHttpClient.j(asyncHttpClient, b9, w8, k8, exception, object);
    }
}

