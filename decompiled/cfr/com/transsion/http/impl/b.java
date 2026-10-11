/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import android.graphics.Bitmap;
import com.transsion.http.impl.BitmapCallback;
import com.transsion.http.impl.a;
import com.transsion.http.impl.q;

class b
implements Runnable {
    final /* synthetic */ byte[] a;
    final /* synthetic */ int b;
    final /* synthetic */ BitmapCallback c;

    b(BitmapCallback bitmapCallback, byte[] byArray, int n8) {
        this.c = bitmapCallback;
        this.a = byArray;
        this.b = n8;
    }

    public void run() {
        Object object = this.c;
        Object object2 = this.a;
        object = BitmapCallback.w((BitmapCallback)object, (byte[])object2);
        object2 = this.c;
        a a9 = new a(this, (Bitmap)object);
        ((q)object2).h(a9);
    }
}

