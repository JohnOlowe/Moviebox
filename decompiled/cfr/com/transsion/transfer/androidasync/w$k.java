/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.d;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.w$l;
import java.nio.ByteBuffer;

class w$k
extends w$l {
    byte b;
    d c;

    public w$k(byte by, d d9) {
        super(1);
        this.b = by;
        this.c = d9;
    }

    public w$l a(p p8, ByteBufferList object) {
        int n8;
        byte by;
        ByteBufferList byteBufferList = new ByteBufferList();
        byte by2 = by = 1;
        while ((n8 = ((ByteBufferList)object).E()) > 0) {
            int n9;
            ByteBuffer byteBuffer = ((ByteBufferList)object).D();
            byteBuffer.mark();
            int n10 = 0;
            while ((n9 = byteBuffer.remaining()) > 0 && (by2 = (by2 = byteBuffer.get()) == (n9 = (int)this.b) ? by : (byte)0) == 0) {
                ++n10;
            }
            byteBuffer.reset();
            if (by2 != 0) {
                ((ByteBufferList)object).c(byteBuffer);
                ((ByteBufferList)object).g(byteBufferList, n10);
                ((ByteBufferList)object).e();
                break;
            }
            byteBufferList.a(byteBuffer);
        }
        object = this.c;
        object.F(p8, byteBufferList);
        if (by2 != 0) {
            return null;
        }
        return this;
    }
}

