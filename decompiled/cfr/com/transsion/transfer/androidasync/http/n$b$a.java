/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.a;
import bv.b;
import bv.d;
import com.transsion.transfer.androidasync.http.n$b;
import com.transsion.transfer.androidasync.http.n$b$a$a;
import com.transsion.transfer.androidasync.http.n$b$a$b;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.v;
import com.transsion.transfer.androidasync.v$a;

class n$b$a
implements a {
    final /* synthetic */ j a;
    final /* synthetic */ n$b b;

    n$b$a(n$b n$b, j j8) {
        this.b = n$b;
        this.a = j8;
    }

    public void g(Exception object) {
        if (object != null) {
            b b9 = this.b.a;
            j j8 = this.a;
            b9.a((Exception)object, j8);
            return;
        }
        object = new v();
        Object object2 = new n$b$a$a(this);
        ((v)object).a((v$a)object2);
        this.a.t((d)object);
        object = this.a;
        object2 = new n$b$a$b(this);
        object.s((a)object2);
    }
}

