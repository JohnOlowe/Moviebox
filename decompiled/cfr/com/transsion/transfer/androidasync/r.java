/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.d;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.p;

public class r
implements d {
    d a;
    int b;
    ByteBufferList c;

    public r() {
        ByteBufferList byteBufferList;
        this.c = byteBufferList = new ByteBufferList();
    }

    private boolean a(p p8) {
        int n8 = this.b;
        ByteBufferList byteBufferList = this.c;
        int n9 = byteBufferList.C();
        if (n8 > n9) {
            return false;
        }
        d d9 = this.a;
        this.a = null;
        byteBufferList = this.c;
        d9.F(p8, byteBufferList);
        return true;
    }

    public void F(p p8, ByteBufferList byteBufferList) {
        d d9;
        int n8;
        do {
            n8 = byteBufferList.C();
            int n9 = this.b;
            ByteBufferList byteBufferList2 = this.c;
            int n10 = byteBufferList2.C();
            n8 = Math.min(n8, n9 -= n10);
            ByteBufferList byteBufferList3 = this.c;
            byteBufferList.g(byteBufferList3, n8);
            byteBufferList.C();
        } while ((n8 = (int)(this.a(p8) ? 1 : 0)) != 0 && (d9 = this.a) != null);
        byteBufferList.C();
    }

    public void b(int n8, d d9) {
        this.b = n8;
        this.a = d9;
        this.c.B();
    }
}

