/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import com.transsion.http.impl.StringCallback;
import com.transsion.http.impl.l;

class j
implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ l b;

    j(l l8, String string2) {
        this.b = l8;
        this.a = string2;
    }

    public void run() {
        l l8 = this.b;
        StringCallback stringCallback = l8.c;
        int n8 = l8.b;
        String string2 = this.a;
        stringCallback.y(n8, string2);
    }
}

