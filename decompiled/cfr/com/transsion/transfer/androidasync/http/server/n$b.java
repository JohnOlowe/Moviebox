/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.http.server.n;
import com.transsion.transfer.androidasync.http.server.n$d;
import com.transsion.transfer.androidasync.http.server.q;
import com.transsion.transfer.androidasync.http.server.r;

class n$b
implements q,
r {
    final /* synthetic */ n a;

    n$b(n n8) {
        this.a = n8;
    }

    public n$d a(String string2, String string3) {
        return this.a.a(string2, string3);
    }

    public void b(b b9, d d9) {
        Object object = b9.B();
        String string2 = b9.getPath();
        if ((object = this.a((String)object, string2)) == null) {
            d9.c(404);
            d9.d();
            return;
        }
        ((n$d)object).d.b(b9, d9);
    }
}

