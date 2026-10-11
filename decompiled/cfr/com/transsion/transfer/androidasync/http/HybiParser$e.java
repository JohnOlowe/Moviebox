/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.d;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.http.HybiParser;
import com.transsion.transfer.androidasync.p;
import java.io.IOException;

class HybiParser$e
implements d {
    final /* synthetic */ HybiParser a;

    HybiParser$e(HybiParser hybiParser) {
        this.a = hybiParser;
    }

    public void F(p object, ByteBufferList object2) {
        object = this.a;
        int n8 = HybiParser.a((HybiParser)object);
        byte[] byArray = new byte[n8];
        HybiParser.f((HybiParser)object, byArray);
        object = HybiParser.d(this.a);
        ((ByteBufferList)object2).h((byte[])object);
        object = this.a;
        try {
            HybiParser.h((HybiParser)object);
        }
        catch (IOException iOException) {
            object2 = this.a;
            ((HybiParser)object2).H(iOException);
            iOException.printStackTrace();
        }
        HybiParser.g(this.a, 0);
        this.a.C();
    }
}

