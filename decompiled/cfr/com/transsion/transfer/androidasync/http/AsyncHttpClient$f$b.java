/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.a;
import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$f;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$g;
import com.transsion.transfer.androidasync.http.k;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

class AsyncHttpClient$f$b
implements a {
    final /* synthetic */ k a;
    final /* synthetic */ AsyncHttpClient$f b;

    AsyncHttpClient$f$b(AsyncHttpClient$f asyncHttpClient$f, k k8) {
        this.b = asyncHttpClient$f;
        this.a = k8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(Exception object) {
        Object object2;
        try {
            object2 = this.b;
            object2 = ((AsyncHttpClient$f)object2).b;
            ((OutputStream)object2).close();
        }
        catch (IOException iOException) {}
        Object object3 = object;
        if (object != null) {
            this.b.c.delete();
            object = this.b;
            object2 = ((AsyncHttpClient$f)object).f;
            AsyncHttpClient$g asyncHttpClient$g = ((AsyncHttpClient$f)object).d;
            w w8 = ((AsyncHttpClient$f)object).e;
            k k8 = this.a;
            Object var7_11 = null;
            AsyncHttpClient.g((AsyncHttpClient)object2, asyncHttpClient$g, w8, k8, (Exception)object3, null);
            return;
        }
        object = this.b;
        object2 = ((AsyncHttpClient$f)object).f;
        AsyncHttpClient$g asyncHttpClient$g = ((AsyncHttpClient$f)object).d;
        w w9 = ((AsyncHttpClient$f)object).e;
        k k9 = this.a;
        object3 = null;
        File file = ((AsyncHttpClient$f)object).c;
        AsyncHttpClient.g((AsyncHttpClient)object2, asyncHttpClient$g, w9, k9, null, file);
    }
}

