/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.a;
import bv.b;
import com.transsion.transfer.androidasync.http.n$b$a;
import com.transsion.transfer.androidasync.j;
import java.io.IOException;

class n$b$a$b
implements a {
    final /* synthetic */ n$b$a a;

    n$b$a$b(n$b$a n$b$a) {
        this.a = n$b$a;
    }

    public void g(Exception exception) {
        Object object = this.a.a;
        boolean bl = object.isOpen();
        if (!bl && exception == null) {
            object = "socket closed before proxy connect response";
            exception = new IOException((String)object);
        }
        object = this.a;
        b b9 = ((n$b$a)object).b.a;
        object = ((n$b$a)object).a;
        b9.a(exception, (j)object);
    }
}

