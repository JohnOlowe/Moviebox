/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.util;

import com.transsion.transfer.androidasync.ByteBufferList;
import java.nio.ByteBuffer;

public class a {
    final int a;
    int b = 0;
    int c = 4096;

    public a() {
        int n8;
        this.a = n8 = ByteBufferList.f;
    }

    public ByteBuffer a() {
        int n8 = this.b;
        return this.b(n8);
    }

    public ByteBuffer b(int n8) {
        int n9 = this.c;
        n8 = Math.max(n8, n9);
        n9 = this.a;
        return ByteBufferList.t(Math.min(n8, n9));
    }

    public int c() {
        return this.c;
    }

    public a d(int n8) {
        this.c = n8 = Math.max(0, n8);
        return this;
    }

    public void e(long l8) {
        int n8;
        this.b = n8 = (int)l8 * 2;
    }
}

