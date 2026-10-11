/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.http.HttpUtil$EndEmitter$1;
import com.transsion.transfer.androidasync.t;

class HttpUtil$EndEmitter
extends t {
    private HttpUtil$EndEmitter() {
    }

    static /* synthetic */ void O(HttpUtil$EndEmitter httpUtil$EndEmitter, Exception exception) {
        httpUtil$EndEmitter.M(exception);
    }

    public static HttpUtil$EndEmitter P(AsyncServer asyncServer, Exception exception) {
        HttpUtil$EndEmitter httpUtil$EndEmitter = new HttpUtil$EndEmitter();
        HttpUtil$EndEmitter$1 httpUtil$EndEmitter$1 = new HttpUtil$EndEmitter$1(httpUtil$EndEmitter, exception);
        asyncServer.D(httpUtil$EndEmitter$1);
        return httpUtil$EndEmitter;
    }
}

