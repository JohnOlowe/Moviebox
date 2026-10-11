/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.a;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.l;

class AsyncHttpClient$c
implements a {
    final /* synthetic */ l a;
    final /* synthetic */ AsyncHttpClient b;

    AsyncHttpClient$c(AsyncHttpClient asyncHttpClient, l l8) {
        this.b = asyncHttpClient;
        this.a = l8;
    }

    public void g(Exception object) {
        if (object != null) {
            l l8 = this.a;
            l8.M((Exception)object);
        } else {
            object = this.a;
            ((l)object).Q();
        }
    }
}

