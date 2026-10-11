/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.a;
import java.io.IOException;

class a0$i
implements a {
    final /* synthetic */ a a;

    a0$i(a a9) {
        this.a = a9;
    }

    public void g(Exception exception) {
        if (exception == null) {
            String string2 = "sink was closed before emitter ended";
            exception = new IOException(string2);
        }
        this.a.g(exception);
    }
}

