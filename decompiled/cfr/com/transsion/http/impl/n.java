/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import com.transsion.http.impl.StringCallback;
import com.transsion.http.impl.o;
import java.io.UnsupportedEncodingException;

class n
implements Runnable {
    final /* synthetic */ UnsupportedEncodingException a;
    final /* synthetic */ o b;

    n(o o8, UnsupportedEncodingException unsupportedEncodingException) {
        this.b = o8;
        this.a = unsupportedEncodingException;
    }

    public void run() {
        o o8 = this.b;
        StringCallback stringCallback = o8.d;
        int n8 = o8.b;
        Throwable throwable = this.a.getCause();
        stringCallback.x(n8, null, throwable);
    }
}

