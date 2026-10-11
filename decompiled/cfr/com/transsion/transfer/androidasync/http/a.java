/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.k;
import dv.b;

public final class a
implements dv.a {
    public final /* synthetic */ AsyncHttpClient a;
    public final /* synthetic */ b b;
    public final /* synthetic */ w c;
    public final /* synthetic */ fv.a d;

    public /* synthetic */ a(AsyncHttpClient asyncHttpClient, b b9, w w8, fv.a a9) {
        this.a = asyncHttpClient;
        this.b = b9;
        this.c = w8;
        this.d = a9;
    }

    public final void a(Exception exception, k k8) {
        AsyncHttpClient asyncHttpClient = this.a;
        b b9 = this.b;
        w w8 = this.c;
        fv.a a9 = this.d;
        AsyncHttpClient.b(asyncHttpClient, b9, w8, a9, exception, k8);
    }
}

