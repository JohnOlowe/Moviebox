/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import android.graphics.Bitmap;
import com.transsion.http.impl.BitmapCallback;
import com.transsion.http.impl.b;

class a
implements Runnable {
    final /* synthetic */ Bitmap a;
    final /* synthetic */ b b;

    a(b b9, Bitmap bitmap2) {
        this.b = b9;
        this.a = bitmap2;
    }

    public void run() {
        b b9 = this.b;
        BitmapCallback bitmapCallback = b9.c;
        int n8 = b9.b;
        Bitmap bitmap2 = this.a;
        bitmapCallback.z(n8, bitmap2);
    }
}

