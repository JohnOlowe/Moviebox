/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.d;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.http.HybiParser;
import com.transsion.transfer.androidasync.http.HybiParser$ProtocolError;
import com.transsion.transfer.androidasync.p;

class HybiParser$c
implements d {
    final /* synthetic */ HybiParser a;

    HybiParser$c(HybiParser hybiParser) {
        this.a = hybiParser;
    }

    public void F(p object, ByteBufferList object2) {
        int n8 = HybiParser.b(this.a);
        object = new byte[n8];
        ((ByteBufferList)object2).h((byte[])object);
        object2 = this.a;
        try {
            HybiParser.i((HybiParser)object2, (byte[])object);
        }
        catch (HybiParser$ProtocolError hybiParser$ProtocolError) {
            object2 = this.a;
            ((HybiParser)object2).H(hybiParser$ProtocolError);
            hybiParser$ProtocolError.printStackTrace();
        }
        this.a.C();
    }
}

