/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$k;
import com.transsion.transfer.androidasync.http.j;
import com.transsion.transfer.androidasync.http.k;
import dv.a;

public final class c
implements a {
    public final /* synthetic */ w a;
    public final /* synthetic */ AsyncHttpClient$k b;
    public final /* synthetic */ j c;

    public /* synthetic */ c(w w8, AsyncHttpClient$k asyncHttpClient$k, j j8) {
        this.a = w8;
        this.b = asyncHttpClient$k;
        this.c = j8;
    }

    public final void a(Exception exception, k k8) {
        w w8 = this.a;
        AsyncHttpClient$k asyncHttpClient$k = this.b;
        j j8 = this.c;
        AsyncHttpClient.a(w8, asyncHttpClient$k, j8, exception, k8);
    }
}

