/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.interceptor;

import com.transsion.api.gateway.interceptor.GatewayInterceptor;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.GzipSink;
import okio.Okio;

public class GatewayInterceptor$1
extends RequestBody {
    public final /* synthetic */ GatewayInterceptor this$0;
    public final /* synthetic */ RequestBody val$body;

    public GatewayInterceptor$1(GatewayInterceptor gatewayInterceptor, RequestBody requestBody) {
        this.this$0 = gatewayInterceptor;
        this.val$body = requestBody;
    }

    public MediaType contentType() {
        return this.val$body.contentType();
    }

    public void writeTo(BufferedSink bufferedSink) {
        GzipSink gzipSink = new GzipSink(bufferedSink);
        bufferedSink = Okio.buffer(gzipSink);
        this.val$body.writeTo(bufferedSink);
        bufferedSink.close();
    }
}

