/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.http.AsyncHttpClient$b;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$h;
import com.transsion.transfer.androidasync.http.j;
import dv.a;

public final class e
implements Runnable {
    public final /* synthetic */ AsyncHttpClient$b a;
    public final /* synthetic */ j b;
    public final /* synthetic */ int c;
    public final /* synthetic */ AsyncHttpClient$h d;
    public final /* synthetic */ a e;

    public /* synthetic */ e(AsyncHttpClient$b asyncHttpClient$b, j j8, int n8, AsyncHttpClient$h asyncHttpClient$h, a a9) {
        this.a = asyncHttpClient$b;
        this.b = j8;
        this.c = n8;
        this.d = asyncHttpClient$h;
        this.e = a9;
    }

    public final void run() {
        AsyncHttpClient$b asyncHttpClient$b = this.a;
        j j8 = this.b;
        int n8 = this.c;
        AsyncHttpClient$h asyncHttpClient$h = this.d;
        a a9 = this.e;
        AsyncHttpClient$b.V(asyncHttpClient$b, j8, n8, asyncHttpClient$h, a9);
    }
}

