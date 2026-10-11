/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.d$a;
import com.transsion.transfer.androidasync.future.a;
import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.f;
import com.transsion.transfer.androidasync.j;

class AsyncHttpClient$h
extends w {
    public j f;
    public a g;
    public Runnable h;
    final /* synthetic */ AsyncHttpClient i;

    private AsyncHttpClient$h(AsyncHttpClient asyncHttpClient) {
        this.i = asyncHttpClient;
    }

    /* synthetic */ AsyncHttpClient$h(AsyncHttpClient asyncHttpClient, f f9) {
        this(asyncHttpClient);
    }

    public boolean cancel() {
        boolean bl = super.cancel();
        if (!bl) {
            return false;
        }
        Object object = this.f;
        if (object != null) {
            d$a d$a = new d$a();
            object.t(d$a);
            object = this.f;
            object.close();
        }
        if ((object = this.g) != null) {
            object.cancel();
        }
        return true;
    }
}

