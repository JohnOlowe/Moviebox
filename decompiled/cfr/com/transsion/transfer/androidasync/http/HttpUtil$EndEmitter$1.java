/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.http.HttpUtil$EndEmitter;

class HttpUtil$EndEmitter$1
implements Runnable {
    final /* synthetic */ Exception val$e;
    final /* synthetic */ HttpUtil$EndEmitter val$ret;

    HttpUtil$EndEmitter$1(HttpUtil$EndEmitter endEmitter, Exception exception) {
        this.val$ret = endEmitter;
        this.val$e = exception;
    }

    public void run() {
        HttpUtil$EndEmitter httpUtil$EndEmitter = this.val$ret;
        Exception exception = this.val$e;
        HttpUtil$EndEmitter.O(httpUtil$EndEmitter, exception);
    }
}

