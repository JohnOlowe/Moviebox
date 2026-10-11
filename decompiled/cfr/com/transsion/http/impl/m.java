/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import com.transsion.http.impl.StringCallback;
import com.transsion.http.impl.o;

class m
implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ o b;

    m(o o8, String string2) {
        this.b = o8;
        this.a = string2;
    }

    public void run() {
        Object object = this.b;
        StringCallback stringCallback = ((o)object).d;
        int n8 = ((o)object).b;
        String string2 = this.a;
        object = ((o)object).c;
        stringCallback.x(n8, string2, (Throwable)object);
    }
}

