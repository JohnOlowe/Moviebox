/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import com.transsion.http.impl.StringCallback;
import com.transsion.http.impl.l;
import java.io.UnsupportedEncodingException;

class k
implements Runnable {
    final /* synthetic */ UnsupportedEncodingException a;
    final /* synthetic */ l b;

    k(l l8, UnsupportedEncodingException unsupportedEncodingException) {
        this.b = l8;
        this.a = unsupportedEncodingException;
    }

    public void run() {
        l l8 = this.b;
        StringCallback stringCallback = l8.c;
        int n8 = l8.b;
        Throwable throwable = this.a.getCause();
        stringCallback.x(n8, null, throwable);
    }
}

