/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$h;
import com.transsion.transfer.androidasync.http.j;
import dv.a;

class AsyncHttpClient$1
implements Runnable {
    final /* synthetic */ AsyncHttpClient this$0;
    final /* synthetic */ a val$callback;
    final /* synthetic */ AsyncHttpClient.h val$cancel;
    final /* synthetic */ int val$redirectCount;
    final /* synthetic */ j val$request;

    AsyncHttpClient$1(AsyncHttpClient asyncHttpClient, j j8, int n8, AsyncHttpClient.h h9, a a9) {
        this.this$0 = asyncHttpClient;
        this.val$request = j8;
        this.val$redirectCount = n8;
        this.val$cancel = h9;
        this.val$callback = a9;
    }

    public void run() {
        AsyncHttpClient asyncHttpClient = this.this$0;
        j j8 = this.val$request;
        int n8 = this.val$redirectCount;
        AsyncHttpClient.h h9 = this.val$cancel;
        a a9 = this.val$callback;
        AsyncHttpClient.e(asyncHttpClient, j8, n8, h9, a9);
    }
}

