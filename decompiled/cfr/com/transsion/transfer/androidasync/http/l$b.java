/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.a;
import com.transsion.transfer.androidasync.http.ConnectionClosedException;
import com.transsion.transfer.androidasync.http.l;

class l$b
implements a {
    final /* synthetic */ l a;

    l$b(l l8) {
        this.a = l8;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void g(Exception exception) {
        Object object = this.a.e();
        if (object == null) {
            object = this.a;
            String string2 = "connection closed before headers received.";
            ConnectionClosedException connectionClosedException = new ConnectionClosedException(string2, exception);
            ((l)object).M(connectionClosedException);
            return;
        }
        if (exception != null) {
            object = this.a;
            boolean bl = ((l)object).k;
            if (!bl) {
                String string3 = "connection closed before response completed.";
                ConnectionClosedException connectionClosedException = new ConnectionClosedException(string3, exception);
                ((l)object).M(connectionClosedException);
                return;
            }
        }
        object = this.a;
        ((l)object).M(exception);
    }
}

