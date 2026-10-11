/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.d;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.http.HybiParser;
import com.transsion.transfer.androidasync.p;

class HybiParser$d
implements d {
    final /* synthetic */ HybiParser a;

    HybiParser$d(HybiParser hybiParser) {
        this.a = hybiParser;
    }

    public void F(p object, ByteBufferList byteBufferList) {
        object = this.a;
        int n8 = 4;
        byte[] byArray = new byte[n8];
        HybiParser.e((HybiParser)object, byArray);
        object = HybiParser.c(this.a);
        byteBufferList.h((byte[])object);
        HybiParser.g(this.a, n8);
        this.a.C();
    }
}

