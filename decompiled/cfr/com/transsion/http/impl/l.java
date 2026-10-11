/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import com.transsion.http.impl.StringCallback;
import com.transsion.http.impl.j;
import com.transsion.http.impl.k;
import com.transsion.http.impl.q;
import java.io.UnsupportedEncodingException;

class l
implements Runnable {
    final /* synthetic */ byte[] a;
    final /* synthetic */ int b;
    final /* synthetic */ StringCallback c;

    l(StringCallback stringCallback, byte[] byArray, int n8) {
        this.c = stringCallback;
        this.a = byArray;
        this.b = n8;
    }

    public void run() {
        Object object = this.a;
        Object object2 = "UTF-8";
        object = StringCallback.w(object, (String)object2);
        object2 = this.c;
        Runnable runnable2 = new j(this, (String)object);
        try {
            ((q)object2).h(runnable2);
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            object2 = this.c;
            runnable2 = new k(this, unsupportedEncodingException);
            ((q)object2).h(runnable2);
        }
    }
}

