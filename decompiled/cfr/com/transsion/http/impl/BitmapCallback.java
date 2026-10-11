/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import cm.a;
import com.transsion.http.impl.b;
import com.transsion.http.impl.c;
import com.transsion.http.impl.q;
import java.nio.ByteBuffer;

public abstract class BitmapCallback
extends q {
    static /* synthetic */ Bitmap w(BitmapCallback bitmapCallback, byte[] byArray) {
        return bitmapCallback.x(byArray);
    }

    private Bitmap x(byte[] byArray) {
        return BitmapFactory.decodeStream(a.f(ByteBuffer.wrap(byArray)));
    }

    public void m(int n8, byte[] object, Throwable throwable) {
        object = new c;
        object(this, n8, throwable);
        this.h((Runnable)object);
    }

    public void s(int n8, byte[] byArray) {
        b b9 = new b(this, byArray, n8);
        n8 = this.k() ? 1 : 0;
        if (n8 == 0 && (n8 = (int)(this.j() ? 1 : 0)) == 0) {
            Thread thread = new Thread(b9);
            thread.start();
        } else {
            b9.run();
        }
    }

    public abstract void y(int var1, Bitmap var2, Throwable var3);

    public abstract void z(int var1, Bitmap var2);
}

