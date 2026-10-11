/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.w$j;
import com.transsion.transfer.androidasync.w$l;

class w$i
extends w$l {
    w$j b;

    public w$i(int n8, w$j w$j) {
        super(n8);
        if (n8 > 0) {
            this.b = w$j;
            return;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("length should be > 0");
        throw illegalArgumentException;
    }

    public w$l a(p object, ByteBufferList byteBufferList) {
        object = new byte[this.a];
        byteBufferList.h((byte[])object);
        this.b.a(object);
        return null;
    }
}

