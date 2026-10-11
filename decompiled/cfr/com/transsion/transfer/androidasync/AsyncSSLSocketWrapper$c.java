/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.a;
import com.transsion.transfer.androidasync.AsyncSSLSocketWrapper$g;
import javax.net.ssl.SSLException;

class AsyncSSLSocketWrapper$c
implements a {
    final /* synthetic */ AsyncSSLSocketWrapper$g a;

    AsyncSSLSocketWrapper$c(AsyncSSLSocketWrapper$g g9) {
        this.a = g9;
    }

    public void g(Exception object) {
        if (object != null) {
            AsyncSSLSocketWrapper$g asyncSSLSocketWrapper$g = this.a;
            asyncSSLSocketWrapper$g.a((Exception)object, null);
        } else {
            object = this.a;
            String string2 = "socket closed during handshake";
            SSLException sSLException = new SSLException(string2);
            object.a(sSLException, null);
        }
    }
}

