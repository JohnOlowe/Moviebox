/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.d;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.http.HybiParser;
import com.transsion.transfer.androidasync.p;

class HybiParser$b
implements d {
    final /* synthetic */ HybiParser a;

    HybiParser$b(HybiParser hybiParser) {
        this.a = hybiParser;
    }

    public void F(p object, ByteBufferList byteBufferList) {
        object = this.a;
        byte by = byteBufferList.e();
        HybiParser.j((HybiParser)object, by);
        this.a.C();
    }
}

