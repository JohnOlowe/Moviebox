/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import com.transsion.http.impl.BitmapCallback;

class c
implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ Throwable b;
    final /* synthetic */ BitmapCallback c;

    c(BitmapCallback bitmapCallback, int n8, Throwable throwable) {
        this.c = bitmapCallback;
        this.a = n8;
        this.b = throwable;
    }

    public void run() {
        BitmapCallback bitmapCallback = this.c;
        int n8 = this.a;
        Throwable throwable = this.b;
        bitmapCallback.y(n8, null, throwable);
    }
}

