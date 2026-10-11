/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.a;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.http.v;
import com.transsion.transfer.androidasync.n;

class v$a
implements a {
    final /* synthetic */ a a;
    final /* synthetic */ n b;
    final /* synthetic */ v c;

    v$a(v v8, a a9, n n8) {
        this.c = v8;
        this.a = a9;
        this.b = n8;
    }

    public void g(Exception object) {
        a a9 = this.a;
        a0.b(a9, (Exception)object);
        object = this.b;
        if (object != null) {
            a9 = null;
            ((n)object).g(false);
            object = this.b;
            ((n)object).q(0);
        }
    }
}

