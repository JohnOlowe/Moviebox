/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.future.g;
import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.k;

public final class b
implements g {
    public final /* synthetic */ AsyncHttpClient a;
    public final /* synthetic */ dv.b b;
    public final /* synthetic */ w c;
    public final /* synthetic */ k d;

    public /* synthetic */ b(AsyncHttpClient asyncHttpClient, dv.b b9, w w8, k k8) {
        this.a = asyncHttpClient;
        this.b = b9;
        this.c = w8;
        this.d = k8;
    }

    public final void a(Exception exception, Object object) {
        AsyncHttpClient asyncHttpClient = this.a;
        dv.b b9 = this.b;
        w w8 = this.c;
        k k8 = this.d;
        AsyncHttpClient.c(asyncHttpClient, b9, w8, k8, exception, object);
    }
}

