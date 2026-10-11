/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import com.transsion.http.impl.StringCallback;
import com.transsion.http.impl.m;
import com.transsion.http.impl.n;
import com.transsion.http.impl.q;
import java.io.UnsupportedEncodingException;

class o
implements Runnable {
    final /* synthetic */ byte[] a;
    final /* synthetic */ int b;
    final /* synthetic */ Throwable c;
    final /* synthetic */ StringCallback d;

    o(StringCallback stringCallback, byte[] byArray, int n8, Throwable throwable) {
        this.d = stringCallback;
        this.a = byArray;
        this.b = n8;
        this.c = throwable;
    }

    public void run() {
        Object object = this.a;
        Object object2 = "UTF-8";
        object = StringCallback.w(object, (String)object2);
        object2 = this.d;
        Runnable runnable2 = new m(this, (String)object);
        try {
            ((q)object2).h(runnable2);
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            object2 = this.d;
            runnable2 = new n(this, unsupportedEncodingException);
            ((q)object2).h(runnable2);
        }
    }
}

