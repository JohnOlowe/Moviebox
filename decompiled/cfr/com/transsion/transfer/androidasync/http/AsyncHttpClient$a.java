/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.a;
import bv.a$a;
import bv.b;
import bv.d;
import bv.d$a;
import com.transsion.transfer.androidasync.future.n;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.AsyncHttpClient$h;
import com.transsion.transfer.androidasync.http.g$g;
import com.transsion.transfer.androidasync.http.j;

class AsyncHttpClient$a
implements b {
    boolean a;
    final /* synthetic */ j b;
    final /* synthetic */ AsyncHttpClient$h c;
    final /* synthetic */ dv.a d;
    final /* synthetic */ g$g e;
    final /* synthetic */ int f;
    final /* synthetic */ AsyncHttpClient g;

    AsyncHttpClient$a(AsyncHttpClient asyncHttpClient, j j8, AsyncHttpClient$h asyncHttpClient$h, dv.a a9, g$g g$g, int n8) {
        this.g = asyncHttpClient;
        this.b = j8;
        this.c = asyncHttpClient$h;
        this.d = a9;
        this.e = g$g;
        this.f = n8;
    }

    public void a(Exception object, com.transsion.transfer.androidasync.j j8) {
        boolean bl = this.a;
        if (bl && j8 != null) {
            object = new d$a();
            j8.t((d)object);
            object = new a$a();
            j8.s((a)object);
            j8.close();
            object = new AssertionError((Object)"double connect callback");
            throw object;
        }
        this.a = true;
        Object object2 = this.b;
        Object object3 = "socket connected";
        ((j)object2).u((String)object3);
        object2 = this.c;
        bl = ((n)object2).isCancelled();
        if (bl) {
            if (j8 != null) {
                j8.close();
            }
            return;
        }
        object2 = this.c;
        object3 = ((AsyncHttpClient$h)object2).h;
        if (object3 != null) {
            object2 = ((AsyncHttpClient$h)object2).g;
            object2.cancel();
        }
        if (object != null) {
            object3 = this.g;
            AsyncHttpClient$h asyncHttpClient$h = this.c;
            j j9 = this.b;
            dv.a a9 = this.d;
            AsyncHttpClient.k((AsyncHttpClient)object3, asyncHttpClient$h, (Exception)object, null, j9, a9);
            return;
        }
        g$g g$g = this.e;
        g$g.f = j8;
        AsyncHttpClient$h asyncHttpClient$h = this.c;
        asyncHttpClient$h.f = j8;
        AsyncHttpClient asyncHttpClient = this.g;
        j j10 = this.b;
        int n8 = this.f;
        dv.a a10 = this.d;
        AsyncHttpClient.f(asyncHttpClient, j10, n8, asyncHttpClient$h, a10, g$g);
    }
}

